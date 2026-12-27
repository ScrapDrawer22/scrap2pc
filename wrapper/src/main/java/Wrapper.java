import javax.microedition.khronos.opengles.GL10;

import android.content.res.AssetManager;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import sun.misc.Unsafe;

import java.io.File;
import java.lang.reflect.Field;

import static org.lwjgl.glfw.GLFW.*;

public class Wrapper {
    private static int width, height;
    private static int mouseX, mouseY;
    private static boolean down;

    public static void main(String[] args) throws Throwable {
        File assets = new File(System.getProperty("assets", "./assets"));
        if (!new File(assets, "drawable/atlas.atlas").isFile()) {
            throw new IllegalStateException("Assets not found in '" + assets.getAbsolutePath() + "'");
        }

        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) throw new IllegalStateException("glfwInit failed");
        glfwWindowHint(GLFW_RESIZABLE, GLFW_FALSE);
        int h = Integer.getInteger("height", 960);
        int w = Integer.getInteger("width", h * 9 / 16);
        long window = glfwCreateWindow(w, h, "Scrap Clicker 2", 0, 0);
        if (window == 0) throw new IllegalStateException("Could not create window");
        glfwMakeContextCurrent(window);
        glfwSwapInterval(1); // vsync already implemented in a3.onDrawFrame
        GL.createCapabilities();
        int[] ww = new int[1], hh = new int[1];
        glfwGetFramebufferSize(window, ww, hh);
        width = ww[0];
        height = hh[0];

        // Loads natives
        h30.e();

        // What AndroidLauncher.onCreate used to build
        AndroidLauncher launcher = new AndroidLauncher(width, height);

        File save = new File(System.getProperty("gamedata", "./"));
        save.mkdirs();
        dh2 files = alloc(dh2.class);
        set(files, "i", new AssetManager(assets));
        set(files, "h", save.getAbsolutePath() + File.separator);
        set(files, "g", save.getAbsolutePath() + File.separator);

        z80 gl = alloc(z80.class);
        set(gl, "g", (byte)2);
        set(gl, "h", new int[1]);
        set(gl, "i", new int[1]);
        set(gl, "j", new int[1]);
        set(gl, "k", new byte[512]);

        // a3 is the original renderer and main loop, we skip its constructor
        a3 graphics = alloc(a3.class);
        set(graphics, "f", launcher);
        set(graphics, "g", gl);
        set(graphics, "t", new Object());
        set(graphics, "s", new int[1]);
        set(graphics, "i", System.nanoTime());
        set(graphics, "k", System.nanoTime());

        qd input = new qd();

        launcher.g = graphics;
        launcher.h = input;
        launcher.j = files;

        // reflection, these expect com.scrap.clicker.android.AndroidLauncher, which only exists after the build step. See: "build.gradle" at "compileJava" block
        vo.class.getField("m").set(null, launcher);
        vo.n = graphics;
        vo.o = input;
        vo.p = files;
        vo.q = gl;
        vo.r = gl;

        cs game = (cs)cs.class.getConstructors()[0]
                .newInstance(launcher, System.getProperty("lang", "en"), "0;");
        launcher.k = game;
        launcher.x = game;

        GL10 gl10 = new GL10() {
            public void glViewport(int x, int y, int vw, int vh) {
                GL11.glViewport(x, y, vw, vh);
            }
        };
        // this calls cs.a(), the games init function
        graphics.onSurfaceChanged(gl10, width, height);

        hookInput(window, game);

        // main loop
        while (!glfwWindowShouldClose(window)) {
            glfwPollEvents();
            graphics.onDrawFrame(gl10);
            glfwSwapBuffers(window);
        }

        graphics.n = true;
        graphics.onDrawFrame(gl10);
        glfwDestroyWindow(window);
        glfwTerminate();
        System.exit(0); // the game leaves background threads running, we must KILL THEM ALL
    }

    private static void hookInput(long window, cs game) {
        glfwSetCursorPosCallback(window, (win, x, y) -> {
            int[] ww = new int[1], wh = new int[1];
            glfwGetWindowSize(win, ww, wh);
            mouseX = (int)(x * width / ww[0]);
            mouseY = (int)(y * height / wh[0]);
            if (down) {
                vo.o.move(mouseX, mouseY);
                safely(() -> game.i(mouseX, mouseY, 0));
            }
        });
        glfwSetMouseButtonCallback(window, (win, button, action, mods) -> {
            if (button != GLFW_MOUSE_BUTTON_LEFT) return;
            down = action == GLFW_PRESS;
            vo.o.touch(down, mouseX, mouseY);
            if (down) {
                safely(() -> game.h(mouseX, mouseY, 0));
            } else {
                safely(() -> game.j(mouseX, mouseY, 0));
            }
        });
        glfwSetCharCallback(window, (win, c) -> safely(() -> cs.f((char)c)));
        glfwSetKeyCallback(window, (win, key, scancode, action, mods) -> {
            if (action == GLFW_RELEASE) return;
            if (key == GLFW_KEY_BACKSPACE) safely(() -> cs.f('\b'));
            if (key == GLFW_KEY_ENTER) safely(() -> cs.f('\n'));
            if (key == GLFW_KEY_ESCAPE) safely(() -> game.g()); // Android "back" button
        });
    }

    private interface Action { void run() throws Throwable; }

    private static void safely(Action a) {
        try {
            a.run();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T alloc(Class<T> type) throws Exception {
        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        return (T)((Unsafe)f.get(null)).allocateInstance(type);
    }

    public static void set(Object target, String name, Object value) throws Exception {
        for (Class<?> c = target.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                f.set(target, value);
                return;
            } catch (NoSuchFieldException ignored) {}
        }
        throw new NoSuchFieldException(target.getClass().getName() + "." + name);
    }
}
