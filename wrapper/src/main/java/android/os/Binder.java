package android.os;

public class Binder implements IBinder {
    public void attachInterface(IInterface owner, String descriptor) {}
    public String getInterfaceDescriptor() {
        return null;
    }
    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        return false;
    }

    @Override
    public boolean transact(int code, Parcel data, Parcel reply, int flags) {
        return false;
    }
    @Override
    public void linkToDeath(DeathRecipient recipient, int flags) {

    }
    @Override
    public boolean unlinkToDeath(DeathRecipient recipient, int flags) {
        return false;
    }
}
