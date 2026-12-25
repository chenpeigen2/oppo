package com.oplus.exsystemservice.removableapp.aidl;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.oplus.base.ocrscanner.oseesdk.uninstall.RemovableAppServiceSystemVersionT;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class a implements c {
    public final IBinder a;

    public a(IBinder iBinder) {
        this.a = iBinder;
    }

    public final boolean a(String str, RemovableAppServiceSystemVersionT.BinderC19411 binderC19411, Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.oplus.exsystemservice.removableapp.aidl.IRemovableApp");
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(binderC19411);
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
