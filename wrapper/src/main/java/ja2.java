import android.content.Context;

/** Replaces the ads/consent manager. a=true and e!=null means "Ad available" */
public class ja2 {
    public boolean a = true;
    public int b;
    public Object c;
    public Object d, e;
    public static ja2 f;

    public ja2() {
        e = new uh1();
    }

    public void a() {}

    public void b() {
        // keep an ad instance loaded at all times
        if (e == null) {
            e = new uh1();
        }
    }

    public int d() {
        return 1;
    }

    public void e(int i) {
        this.b = i;
    }

    public static synchronized ja2 c(Context context) {
        if (f == null) {
            f = new ja2();
        }
        return f;
    }
}
