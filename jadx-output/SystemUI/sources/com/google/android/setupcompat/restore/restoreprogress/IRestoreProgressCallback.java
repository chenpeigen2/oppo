package com.google.android.setupcompat.restore.restoreprogress;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IRestoreProgressCallback extends IInterface {
    public static final String DESCRIPTOR = "com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IRestoreProgressCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressCallback
        public void onProgressUpdated(RestoreProgressUiData restoreProgressUiData) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IRestoreProgressCallback {
        static final int TRANSACTION_onProgressUpdated = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IRestoreProgressCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IRestoreProgressCallback.DESCRIPTOR;
            }

            @Override // com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressCallback
            public void onProgressUpdated(RestoreProgressUiData restoreProgressUiData) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRestoreProgressCallback.DESCRIPTOR);
                    if (restoreProgressUiData != null) {
                        parcelObtain.writeInt(1);
                        restoreProgressUiData.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRestoreProgressCallback.DESCRIPTOR);
        }

        public static IRestoreProgressCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRestoreProgressCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRestoreProgressCallback)) ? new Proxy(iBinder) : (IRestoreProgressCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRestoreProgressCallback.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onProgressUpdated(parcel.readInt() != 0 ? RestoreProgressUiData.CREATOR.createFromParcel(parcel) : null);
            return true;
        }
    }

    void onProgressUpdated(RestoreProgressUiData restoreProgressUiData);
}
