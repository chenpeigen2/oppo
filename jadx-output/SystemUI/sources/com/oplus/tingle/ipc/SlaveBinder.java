package com.oplus.tingle.ipc;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.ShellCallback;
import com.oplus.shield.utils.SystemUtils;
import com.oplus.tingle.Constants;
import java.io.FileDescriptor;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SlaveBinder implements IBinder {
    public final IBinder original;

    public SlaveBinder(IBinder iBinder) {
        Objects.requireNonNull(iBinder);
        this.original = iBinder;
    }

    @Override // android.os.IBinder
    public final void dump(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
        try {
            this.original.dump(fileDescriptor, strArr);
        } catch (RemoteException e) {
            SlaveBinder$$ExternalSyntheticBUOutline0.m(e.getClass().getSimpleName(), e);
        }
    }

    @Override // android.os.IBinder
    public final void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
        try {
            this.original.dumpAsync(fileDescriptor, strArr);
        } catch (RemoteException e) {
            SlaveBinder$$ExternalSyntheticBUOutline0.m(e.getClass().getSimpleName(), e);
        }
    }

    @Override // android.os.IBinder
    public String getInterfaceDescriptor() {
        try {
            return this.original.getInterfaceDescriptor();
        } catch (RemoteException e) {
            SlaveBinder$$ExternalSyntheticBUOutline0.m(e.getClass().getSimpleName(), e);
            return null;
        }
    }

    @Override // android.os.IBinder
    public final boolean isBinderAlive() {
        return this.original.isBinderAlive();
    }

    @Override // android.os.IBinder
    public final void linkToDeath(IBinder.DeathRecipient deathRecipient, int i) throws RemoteException {
        try {
            this.original.linkToDeath(deathRecipient, i);
        } catch (RemoteException e) {
            SlaveBinder$$ExternalSyntheticBUOutline0.m(e.getClass().getSimpleName(), e);
        }
    }

    @Override // android.os.IBinder
    public final boolean pingBinder() {
        return this.original.pingBinder();
    }

    @Override // android.os.IBinder
    public final IInterface queryLocalInterface(String str) {
        return null;
    }

    public final void shellCommand(FileDescriptor fileDescriptor, FileDescriptor fileDescriptor2, FileDescriptor fileDescriptor3, String[] strArr, ShellCallback shellCallback, ResultReceiver resultReceiver) {
    }

    @Override // android.os.IBinder
    public final boolean transact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(Constants.getBinderDescriptor());
            parcelObtain.writeStrongBinder(this.original);
            parcelObtain.writeInt(i);
            parcelObtain.writeStringArray(SystemUtils.getCallerName());
            parcelObtain.appendFrom(parcel, 0, parcel.dataSize());
            if (Slave.sMaster == null && !Slave.getMaster(Slave.mApp)) {
                throw new IllegalStateException("Can not find master... Try again");
            }
            Slave.sMaster.transact(1, parcelObtain, parcel2, i2);
            return true;
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IBinder
    public final boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int i) {
        return this.original.unlinkToDeath(deathRecipient, i);
    }
}
