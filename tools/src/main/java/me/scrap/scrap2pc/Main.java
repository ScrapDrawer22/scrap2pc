package me.scrap.scrap2pc;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        String gameAssets = "./assets";
        String gameJar = "./gamejar/game.jar";
        String apkDir = "./apk";
        String gameApk = findGameApk(apkDir);


        int nextFiletype = 0;
        for (String arg : args) {
            if (nextFiletype != 0) {
                switch (nextFiletype) {
                    case 1:
                        gameAssets = arg;
                        break;
                    case 2:
                        gameJar = arg;
                        break;
                    case 3:
                        apkDir = arg;
                        gameApk = findGameApk(apkDir);
                        if (gameApk == null) {
                            System.err.println("No APK files found in \""+(new File(apkDir).getAbsolutePath())+"\"");
                            System.exit(1);
                        }
                        break;
                    case 4:
                        if (!new File(arg).isFile()) {
                            System.err.println("File not found: \""+new File(arg).getAbsolutePath()+"\"");
                            System.exit(1);
                        } else {
                            gameApk = arg;
                        }
                        break;
                }
                nextFiletype = 0;
                continue;
            }

            Result result = null;
            switch (arg) {
                case "-s":
                    nextFiletype = 1; // assets
                    break;
                case "-j":
                    nextFiletype = 2; // game jar
                    break;
                case "-a":
                    nextFiletype = 3; // apk dir
                    break;
                case "-f":
                    nextFiletype = 4; // apk file
                    break;
                case "do_jar":
                    if (gameApk == null) {
                        System.err.println("No apk found");
                        System.exit(1);
                    }
                    result = createJar(gameApk, gameJar);
                    break;
                case "do_assets":
                    if (gameApk == null) {
                        System.err.println("No apk found");
                        System.exit(1);
                    }
                    result = extractAssets(gameApk, gameAssets);
                    break;
                default:
                    System.err.println("Unkown argument: " + arg);
                    System.exit(1);
            }
            Result.printResult(result);
            if (result != null && !result.success) {
                System.exit(1);
            }
        }
        if (nextFiletype != 0) {
            System.err.println("Missing value for last option");
            System.exit(1);
        }
    }

    public static Result createJar(String gameApk, String gameJar) {
        return Apk2Jar.apk2Jar(gameApk, gameJar);
    }

    public static Result extractAssets(String gameApk, String assetsDir) {
        return Apk2Assets.apk2Assets(new File(gameApk), new File(assetsDir));
    }

    public static String findGameApk(String apkDirPath) {
        File apkDir = new File(apkDirPath);
        File[] files = apkDir.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".apk")
        );

        if (files == null || files.length == 0) {
            return null;
        }

        return files[0].getPath();
    }

}