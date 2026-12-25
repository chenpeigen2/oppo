package com.oplus.putt;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IPuttObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.putt.IPuttObserver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements IPuttObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.putt.IPuttObserver
        public void onPuttEnter(OplusPuttEnterInfo oplusPuttEnterInfo) {
        }

        @Override // com.oplus.putt.IPuttObserver
        public void onPuttExit(OplusPuttExitInfo oplusPuttExitInfo) {
        }

        @Override // com.oplus.putt.IPuttObserver
        public void onPuttReplace(OplusPuttEnterInfo oplusPuttEnterInfo, int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IPuttObserver {
        static final int TRANSACTION_onPuttEnter = 1;
        static final int TRANSACTION_onPuttExit = 2;
        static final int TRANSACTION_onPuttReplace = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        final class Proxy implements IPuttObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IPuttObserver.DESCRIPTOR;
            }

            @Override // com.oplus.putt.IPuttObserver
            public void onPuttEnter(OplusPuttEnterInfo oplusPuttEnterInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPuttObserver.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusPuttEnterInfo, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.putt.IPuttObserver
            public void onPuttExit(OplusPuttExitInfo oplusPuttExitInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPuttObserver.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusPuttExitInfo, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.putt.IPuttObserver
            public void onPuttReplace(OplusPuttEnterInfo oplusPuttEnterInfo, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPuttObserver.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusPuttEnterInfo, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPuttObserver.DESCRIPTOR);
        }

        public static IPuttObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPuttObserver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPuttObserver)) ? new Proxy(iBinder) : (IPuttObserver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPuttObserver.DESCRIPTOR);
            }
            if (i == 1) {
                OplusPuttEnterInfo oplusPuttEnterInfo = (OplusPuttEnterInfo) parcel.readTypedObject(OplusPuttEnterInfo.CREATOR);
                parcel.enforceNoDataAvail();
                onPuttEnter(oplusPuttEnterInfo);
            } else if (i == 2) {
                OplusPuttExitInfo oplusPuttExitInfo = (OplusPuttExitInfo) parcel.readTypedObject(OplusPuttExitInfo.CREATOR);
                parcel.enforceNoDataAvail();
                onPuttExit(oplusPuttExitInfo);
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                OplusPuttEnterInfo oplusPuttEnterInfo2 = (OplusPuttEnterInfo) parcel.readTypedObject(OplusPuttEnterInfo.CREATOR);
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onPuttReplace(oplusPuttEnterInfo2, i3);
            }
            return true;
        }
    }

    void onPuttEnter(OplusPuttEnterInfo oplusPuttEnterInfo);

    void onPuttExit(OplusPuttExitInfo oplusPuttExitInfo);

    void onPuttReplace(OplusPuttEnterInfo oplusPuttEnterInfo, int i);
}
