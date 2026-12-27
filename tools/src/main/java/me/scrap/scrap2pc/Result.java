package me.scrap.scrap2pc;

import org.omg.CORBA.OBJ_ADAPTER;

import java.util.Objects;

public class Result {
    public final boolean success;
    public final int code;
    public final String msg;

    private static final Result SUCCESS_EMPTY = new Result(true,  0, "");
    private static final Result FAILURE_EMPTY = new Result(false, 1, "");

    private Result(boolean success, int code, String msg) {
        this.success = success;
        this.code = code;
        this.msg = msg;
    }

    public static Result of(boolean success) {
        return success ? SUCCESS_EMPTY : FAILURE_EMPTY;
    }
    public static Result of(boolean success, int code) {
        return of(success, code, "");
    }
    public static Result of(boolean success, String msg) {
        return of(success, success ? 0 : 1, msg);
    }
    public static Result of(boolean success, int code, String msg) {
        if (code == (success ? 0 : 1) && (msg == null || msg.isEmpty())) {
            return of(success);
        }
        return new Result(success, code, msg == null ? "" : msg);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Result)) return false;
        Result result = (Result)o;
        return success == result.success
                && code == result.code
                && msg.equals(result.msg);
    }

    @Override
    public int hashCode() {
        return Objects.hash(success, code, msg);
    }

    @Override
    public String toString() {
        return "Result{" +
                "success=" + success +
                ", code=" + code +
                ", msg='" + msg + '\'' +
                "}";
    }


    public static void printResult(Result result) {
        if (result == null || (result.success && result.msg.isEmpty() && result.code == 0)) {
            // nothing to report
             return;
        }
        StringBuilder sb = new StringBuilder(128);

        // Title
        sb.append(result.success ? "Success report:\n" : "Failure report:\n");
        // Code
        sb.append("  Code: ")
          .append(result.code)
          .append("\n");
        // Message
        sb.append("  Message: \"")
          .append(result.msg)
          .append("\"");

        if (result.success) {
            System.out.println(sb.toString());
        } else {
            System.err.println(sb.toString());
        }
    }
}
