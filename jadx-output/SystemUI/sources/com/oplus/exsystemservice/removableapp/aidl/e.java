package com.oplus.exsystemservice.removableapp.aidl;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class e extends Binder implements f {
    static final int TRANSACTION_onRestoreFinished = 1;

    public e() {
        attachInterface(this, "com.oplus.exsystemservice.removableapp.aidl.IRemovableAppClient");
    }

    public static f asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.exsystemservice.removableapp.aidl.IRemovableAppClient");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof f)) ? new d(iBinder) : (f) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.oplus.exsystemservice.removableapp.aidl.IRemovableAppClient");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.oplus.exsystemservice.removableapp.aidl.IRemovableAppClient");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        onRestoreFinished(parcel.readInt(), parcel.readString(), (Intent) (parcel.readInt() != 0 ? Intent.CREATOR.createFromParcel(parcel) : null));
        parcel2.writeNoException();
        return true;
    }
}
