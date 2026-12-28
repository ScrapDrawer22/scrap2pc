package me.scrap.launcher;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;

public class Processor {
    public File rootProj = null;
    public File apkFile = null;
    public File assetsDir = null;
    public File jarFile = null;
    public File gameDir = null;
    public File wrapperJar = null;
    public File wrapperLibs = null;

    // build d2j
    //  build tools
    //   Apk2Jar
    //   Apk2Assets
    // build wrapper

    // run wrapper

    public Consumer<Result> callback$pre_error     = null;
    public Consumer<Result> callback$build_d2j     = null;
    public Consumer<Result> callback$build_tools   = null;
    public Consumer<Result> callback$apk2jar       = null;
    public Consumer<Result> callback$apk2assets    = null;
    public Consumer<Result> callback$build_wrapper = null;
    public Consumer<Result> callback$prepare_libs  = null;

    public Consumer<Result> callback$run_error     = null; // probably not needed
    public Consumer<Result> callback$run_pre_error = null;
    public Consumer<Result> callback$run_success   = null; // probably not needed

    public Result begin() {
        Result result;

        if (apkFile == null) {
            result = Result.of(false, 4, "Must provide an APK file");
            call(callback$pre_error, result);
            return result;
        } else if (assetsDir == null) {
            result = Result.of(false, 5, "Must provide an assets directory");
            call(callback$pre_error, result);
            return result;
        } else if (jarFile == null || !jarFile.getParentFile().isDirectory()) {
            result = Result.of(false, 6, "Must provide a jar file");
            call(callback$pre_error, result);
            return result;
        }

        result = build_d2j();
        call(callback$build_d2j, result);
        if (!result.success) return result;

        result = build_tools();
        call(callback$build_tools, result);
        if (!result.success) return result;

        result = apk2jar();
        call(callback$apk2jar, result);
        if (!result.success) return result;

        result = apk2assets();
        call(callback$apk2assets, result);
        if (!result.success) return result;

        result = build_wrapper();
        call(callback$build_wrapper, result);
        if (!result.success) return result;

        result = prepare_libs();
        call(callback$prepare_libs, result);
        return result;
    }

    public Result build_d2j() {
        return runGradleTask(":d2j:build");
    }

    public Result build_tools() {
        return runGradleTask(":tools:build");
    }

    public Result apk2jar() {
        Result result;
        if (apkFile == null) {
            result = Result.of(false, 4, "Must provide an APK file");
            call(callback$pre_error, result);
            return result;
        } else if (jarFile == null || !jarFile.getParentFile().isDirectory()) {
            result = Result.of(false, 6, "Must provide a jar file");
            call(callback$pre_error, result);
            return result;
        }
        return runTools(
                "-f", apkFile.getAbsolutePath(),
                "-j", jarFile.getAbsolutePath(),
                "do_jar"
        );
    }

    public Result apk2assets() {
        Result result;
        if (apkFile == null || !apkFile.isFile()) {
            result = Result.of(false, 4, "Must provide an APK file");
            call(callback$pre_error, result);
            return result;
        } else if (assetsDir == null || !assetsDir.isDirectory()) {
            result = Result.of(false, 5, "Must provide an assets directory");
            call(callback$pre_error, result);
            return result;
        }
        return runTools(
                "-f", apkFile.getAbsolutePath(),
                "-s", assetsDir.getAbsolutePath(),
                "do_assets"
        );
    }

    public Result build_wrapper() {
        Result result;
        if (jarFile == null || !jarFile.isFile()) {
            result = Result.of(false, 6, "Must provide a jar file");
            call(callback$pre_error, result);
            return result;
        }
        return result = runGradleTask(":wrapper:build");
    }

    public Result prepare_libs() {
        return runGradleTask(":wrapper:prepareLibs");
    }

    public Result run() {
        Result result;
        if (jarFile == null || !jarFile.isFile()) {
            result = Result.of(false, 2, "Must provide a jar file");
            call(callback$run_pre_error, result);
            return result;
        } else if (assetsDir == null || !assetsDir.isDirectory()) {
            result = Result.of(false, 3, "Must provide an assets directory");
            call(callback$run_pre_error, result);
            return result;
        } else if (gameDir == null || !gameDir.isDirectory()) {
            result = Result.of(false, 4, "Must provide a game directory");
            call(callback$run_pre_error, result);
            return result;
        } else if (wrapperJar == null || !wrapperJar.isFile()) {
            return Result.of(false, 5, "Wrapper not found");
        }

        result = runWrapper();
        if (!result.success) {
            call(callback$run_error, result);
        } else {
            call(callback$run_success, result);
        }
        return result;
    }

    private Result runWrapper() {
        try {
            String java = getJavaExecutable();

            String classpath =
                     wrapperJar.getAbsolutePath() +
                     File.pathSeparator +
                     new File(rootProj, "data/libs").getAbsolutePath() + File.separator + "*" +
                     File.pathSeparator +
                     jarFile.getAbsolutePath();

            String mainClass = "Wrapper";

            List<String> command = new ArrayList<>();

            command.add(java);

            command.add("-Xverify:none");

            command.add("-Dgamedata="+gameDir);
            command.add("-Dassets="+assetsDir);

            command.add("-cp");
            command.add(classpath);

            command.add(mainClass);


            ProcessBuilder builder = new ProcessBuilder(command);
            builder.directory(gameDir);
            builder.inheritIO();

            int exitCode = builder.start().waitFor();

            if (exitCode != 0) {
                return Result.of(false, exitCode);
            } else {
                return Result.of(true);
            }
        } catch (Exception e) {
            return Result.of(false, 1, e.getMessage());
        }
    }

    private Result runTools(String... args) {
        try {
            String java = getJavaExecutable();

            List<String> command = new ArrayList<>();
            command.add(java);
            command.add("-cp");
            command.add(new File(rootProj, "tools/build/libs/tools.jar").getAbsolutePath());
            command.add("me.scrap.scrap2pc.Main");
            Collections.addAll(command, args);

            ProcessBuilder process = new ProcessBuilder(command);
            process.directory(new File(rootProj, "data"));
            process.inheritIO();

            int exitCode = process.start().waitFor();

            return Result.of(exitCode == 0, exitCode, "Tools failed. Args: \"" + String.join(" ", args) + "\"");
        } catch (IOException | InterruptedException e) {
            return Result.of(false, 2, e.getMessage());
        }
    }
    private Result runGradleTask(String task)  {
        try {
            if (rootProj == null || !rootProj.isDirectory()) {
                return Result.of(false, 3, "The system property \"rootproj\" must be set");
            }

            boolean windows = System.getProperty("os.name").toLowerCase().contains("win");

            String wrapper = windows ? "gradlew.bat" : "gradlew";

            List<String> command = new ArrayList<>();

            if (windows) {
                command.add("cmd.exe");
                command.add("/c");
            }

            String path = new File(rootProj, wrapper).getAbsolutePath();
            if (windows) {
                command.add("call");
                command.add("\""+path+"\"");
            } else {
                command.add(path);
            }

            command.add("--no-daemon");
            command.add(task);

            ProcessBuilder builder = new ProcessBuilder(command);
            builder.directory(rootProj);
            builder.inheritIO();

            int exitCode = builder.start().waitFor();

            return Result.of(exitCode == 0, exitCode, exitCode == 0 ? "" : "Gradle task \""+task+"\" failed");
        } catch (IOException | InterruptedException e) {
            return Result.of(false, 2, e.getMessage());
        }
    }

    private static String getJavaExecutable() {
        String j = "java";
        if (System.getProperty("os.name").toLowerCase().contains("win")) {
            j = j+".exe";
        }
        return Paths.get(System.getProperty("java.home"), "bin", j).toString();
    }

    private void call(Consumer<Result> func, Result result) {
        if (func != null) {
            func.accept(result);
        }
    }
}
