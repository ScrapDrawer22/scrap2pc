package android.os;

import java.util.ArrayList;
import java.util.List;

public class Parcel {
    private final List<Object> data = new ArrayList<>();
    public int dataPosition() { return 0; }
    public void setDataPosition(int p) {}
    public int dataSize() { return data.size(); }
    public void writeInt(int v) { data.add(v); }
    public int readInt() { return (Integer)data.remove(0); }
    public void writeLong(long v) { data.add(v); }
    public long readLong() { return (Long)data.remove(0); }
    public void writeFloat(float v) { data.add(v); }
    public float readFloat() { return (Float)data.remove(0); }
    public void writeDouble(double v) { data.add(v); }
    public double readDouble() { return (Double)data.remove(0); }
    public void writeString(String v) { data.add(v); }
    public String readString() { return (String)data.remove(0); }
    public void writeByteArray(byte[] v) { data.add(v); }
    public byte[] createByteArray() { return (byte[])data.remove(0); }
    public void writeStrongBinder(IBinder v) { data.add(v); }
    public IBinder readStrongBinder() { return (IBinder)data.remove(0); }
    public void writeParcelable(Parcelable v, int flags) { data.add(v); }
    public <T> T readParcelable(ClassLoader loader) { return (T)data. remove(0); }
    public void recycle() { data.clear(); }
}
