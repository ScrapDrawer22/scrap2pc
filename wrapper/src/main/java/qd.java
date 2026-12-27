/** Replaces the game's Android input class. Fed by GLFW, everything runs on one thread. */
public class qd {
    public cs L;
    public int[] r = new int[20], s = new int[20];
    private final int[] x = new int[20], y = new int[20], dx = new int[20], dy = new int[20];
    private boolean touched;

    public int b(int p) { return x[p]; }
    public int c(int p) { return y[p]; }
    public boolean e(int p) { return p == 0 && touched; }

    void touch(boolean down, int nx, int ny) {
        touched = down;
        x[0] = nx;
        y[0] = ny;
    }

    void move(int nx, int ny) {
        dx[0] += nx - x[0];
        dy[0] += ny - y[0];
        x[0] = nx;
        y[0] = ny;
    }

    /** Called by the game once per frame. */
    public void m() {
        r[0] = dx[0];
        s[0] = dy[0];
        dx[0] = dy[0] = 0;
    }
}
