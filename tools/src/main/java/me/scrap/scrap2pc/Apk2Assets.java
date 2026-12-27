package me.scrap.scrap2pc;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class Apk2Assets {
    public static Result apk2Assets(File apkFile, File outputDir) {
        try {
            if (!apkFile.isFile()) {
                return Result.of(false, "Apk not found at: '" + apkFile.getAbsolutePath() + "'");
            }

            try (ZipFile zip = new ZipFile(apkFile)) {
                Enumeration<? extends ZipEntry> entries = zip.entries();

                while (entries.hasMoreElements()) {
                    ZipEntry entry = entries.nextElement();

                    String name = entry.getName();

                    if (!name.startsWith("assets/") || entry.isDirectory()) {
                        continue;
                    }

                    String relativePath = name.substring("assets/".length());
                    File outputFile = new File(outputDir, relativePath);

                    File parent = outputFile.getParentFile();
                    if (!outputFile.toPath().normalize().startsWith(outputDir.toPath().normalize())) {
                        return Result.of(false, "Bad asset path: \""+name+"\"");
                    }
                    if (parent != null) {
                        parent.mkdirs();
                    }

                    try (InputStream in = zip.getInputStream(entry);
                         OutputStream out = Files.newOutputStream(outputFile.toPath())) {
                        byte[] buffer = new byte[8192];
                        int length;

                        while ((length = in.read(buffer)) != -1) {
                            out.write(buffer, 0, length);
                        }
                    }
                }
            }
            return Result.of(true);
        } catch (Exception e) {
            return Result.of(false, e.getMessage());
        }
    }
}
