package android.content.res;

import java.io.*;

public class AssetManager {
    private final File root;

    public AssetManager(File root) {
        this.root = root;
    }

    public InputStream open(String path) throws IOException {
        return new BufferedInputStream(new FileInputStream(new File(root, path)));
    }

    public String[] list(String path) throws IOException {
        String[] names = new File(root, path).list();
        return names == null ? new String[0] : names;
    }

    public AssetFileDescriptor openFd(String path) throws IOException {
        File f = new File(root, path);
        if (!f.isFile()) throw new FileNotFoundException(path);
        return new AssetFileDescriptor(f.length());
    }
}
