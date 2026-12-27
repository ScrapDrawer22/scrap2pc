package android.content.res;

public class AssetFileDescriptor {
    private final long length;
    AssetFileDescriptor(long length) { this.length = length; }
    public long getLength() { return length; }
    public void close() throws java.io.IOException {}
}
