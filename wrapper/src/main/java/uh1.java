import android.app.Activity;
import android.content.Context;

/**
 * Games reward-ad object.
 * The game stores an instance in ja2.e.
 * When the player chooses to watch an ad, it calls b(activity, listener).
 * We immediately invoke the completion listener so the game grants the reward,
 *  this skips the ad and grants the reward without an ad actually playing.
 * */
public class uh1 {
    public lh1 a;
    public Context b;
    public ai1 c = newAi1();
    public long d;

    private static ai1 newAi1() {
        try {
            return Wrapper.alloc(ai1.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public uh1() {}

    public static void a(Context context, String adUnitId, c2 c2Var, uo uoVar) {
        // pretend the ad loaded instantly
        if (uoVar != null) {
            uoVar.j(new uh1());
        }
    }

    public void b(Activity activity, fw fwVar) {
        if (fwVar != null) {
            fwVar.b();
        }
    }

    public void c(i62 i62Var, uo uoVar) {
        a(null, null, null, uoVar);
    }
}
