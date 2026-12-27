import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

import java.awt.*;
import java.net.URI;

public class AndroidLauncher extends android.app.Activity {
    public a3 g;
    public qd h;
    public dh2 j;
    public cs k, x;
    public ja2 y;
    public fs3 r = fs3.g;
    public u2 i = fs3.g;
    public final g5 n = new g5(), o = new g5(), q = new g5();
    public final i40 p;
    public String A = "0;";
    public short B = 1450;


    private final int width, height;

    public AndroidLauncher(int width, int height) throws Exception {
        this.width = width;
        this.height = height;
        p = Wrapper.alloc(i40.class);
        Wrapper.set(p, "g", new r2[0]);
        y = new ja2();
        y.d = this;
        y.a = true;
        y.e = new uh1();

        //z80 consent = Wrapper.alloc(z80.class);
        //Wrapper.set(consent, "g", (byte)1);
        //Wrapper.set(consent, "h", y);
        //Wrapper.set(consent, "i", this);
        //y.c = consent;
    }

    public static void j(boolean showKeyboard) {}

    public void i(Runnable runnable) {
        synchronized (n) {
            n.b(runnable);
        }
    }

    public void runOnUiThread(Runnable runnable) {
        i(runnable);
    }
    public boolean isDestroyed() { return false; }
    public boolean isFinishing() { return false; }

    public void b(int product) {
        System.out.println("In-app purchases are not available on PC");
    }
    public void c(String title, String text) {
        System.out.println(title + ": " + text);
    }
    public void d(String tag, String message) {
        System.out.println("[" + tag + "] " + message);
    }
    public void f() {}
    public void g() {
        h("https://www.reddit.com/r/scrapclicker");
    }

    public void h(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            System.out.println(url);
        }
    }

    public WindowManager getWindowManager() {
        return () -> new Display() {
            @Override
            public void getMetrics(DisplayMetrics m) {
                m.widthPixels = width;
                m.heightPixels = height;
            }
        };
    }
}
