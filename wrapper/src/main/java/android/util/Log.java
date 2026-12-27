package android.util;

public final class Log {
    private static int log(String level, String tag, String msg, Throwable t) {
        System.out.println(level + "/" + tag + ": " + msg);
        if (t != null) t.printStackTrace();
        return 0;
    }
    public static int v(String tag, String msg) { return log("V", tag, msg, null); }
    public static int d(String tag, String msg) { return log("V", tag, msg, null); }
    public static int i(String tag, String msg) { return log("V", tag, msg, null); }
    public static int i(String tag, String msg, Throwable t) { return log("V", tag, msg, t); }
    public static int w(String tag, String msg) { return log("V", tag, msg, null); }
    public static int w(String tag, String msg, Throwable t) { return log("V", tag, msg, t); }
    public static int e(String tag, String msg) { return log("V", tag, msg, null); }
    public static int e(String tag, String msg, Throwable t) { return log("V", tag, msg, t); }
}
