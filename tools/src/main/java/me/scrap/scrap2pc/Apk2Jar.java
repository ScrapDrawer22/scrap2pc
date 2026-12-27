package me.scrap.scrap2pc;

import java.io.File;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class Apk2Jar {
    private static final File D2J_JAR = new File("d2j/d2j.jar");

    public static Result apk2Jar(String inputPath, String outputPath) {
        try {
            if (!D2J_JAR.isFile()) {
                return Result.of(false, "d2j.jar not found at: '" + D2J_JAR.getAbsolutePath() + "'");
            }

            String java = Paths.get(System.getProperty("java.home"), "bin", "java").toString();

            List<String> command = Arrays.asList(
                java,
                "-cp", D2J_JAR.getPath(),
                "com.googlecode.dex2jar.tools.Dex2jarCmd",
                "-f",
                "-o", outputPath,
                inputPath
            );

            Process process = new ProcessBuilder(command)
                    .inheritIO()
                    .start();

            int exitCode = process.waitFor();

            if (exitCode == 0) {
                return Result.of(true);
            } else {
                return Result.of(false, exitCode);
            }
        } catch (Exception e) {
            return Result.of(false, e.getMessage());
        }
    }
}
