package com.android.wm.shell.shared;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IOverviewOverlayLeashInvalidationCallback extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOverviewOverlayLeashInvalidationCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback
        public void onOverviewOverlayLeashInvalidated() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOverviewOverlayLeashInvalidationCallback {
        static final int TRANSACTION_onOverviewOverlayLeashInvalidated = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IOverviewOverlayLeashInvalidationCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IOverviewOverlayLeashInvalidationCallback.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback
            public void onOverviewOverlayLeashInvalidated() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOverviewOverlayLeashInvalidationCallback.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOverviewOverlayLeashInvalidationCallback.DESCRIPTOR);
        }

        public static IOverviewOverlayLeashInvalidationCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOverviewOverlayLeashInvalidationCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOverviewOverlayLeashInvalidationCallback)) ? new Proxy(iBinder) : (IOverviewOverlayLeashInvalidationCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOverviewOverlayLeashInvalidationCallback.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onOverviewOverlayLeashInvalidated();
            return true;
        }
    }

    void onOverviewOverlayLeashInvalidated();
}
