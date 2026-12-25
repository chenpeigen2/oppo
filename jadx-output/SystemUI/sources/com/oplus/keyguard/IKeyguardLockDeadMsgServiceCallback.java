package com.oplus.keyguard;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IKeyguardLockDeadMsgServiceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IKeyguardLockDeadMsgServiceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback
        public void updateLockDeadRemoteView(Bundle bundle) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IKeyguardLockDeadMsgServiceCallback {
        static final int TRANSACTION_updateLockDeadRemoteView = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IKeyguardLockDeadMsgServiceCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IKeyguardLockDeadMsgServiceCallback.DESCRIPTOR;
            }

            @Override // com.oplus.keyguard.IKeyguardLockDeadMsgServiceCallback
            public void updateLockDeadRemoteView(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IKeyguardLockDeadMsgServiceCallback.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    if (parcelObtain2.readInt() != 0) {
                        bundle.readFromParcel(parcelObtain2);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IKeyguardLockDeadMsgServiceCallback.DESCRIPTOR);
        }

        public static IKeyguardLockDeadMsgServiceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IKeyguardLockDeadMsgServiceCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IKeyguardLockDeadMsgServiceCallback)) ? new Proxy(iBinder) : (IKeyguardLockDeadMsgServiceCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IKeyguardLockDeadMsgServiceCallback.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
            parcel.enforceNoDataAvail();
            updateLockDeadRemoteView(bundle);
            parcel2.writeNoException();
            parcel2.writeTypedObject(bundle, 1);
            return true;
        }
    }

    void updateLockDeadRemoteView(Bundle bundle);
}
