package android.app;

import android.view.WindowManager;

/** The game calls inherited methods through this class, so AndroidLauncher must extend it */
public class Activity extends android.content.Context {
    public WindowManager getWindowManager() { return null; }
    public void runOnUiThread(Runnable r) { r.run(); }
    public boolean isDestroyed() { return false; }
    public boolean isFinishing() { return false; }
}
