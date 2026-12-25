package com.oplusos.systemui.smartlock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplusos.systemui.smartlock.ISmartLockCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISmartLockInterface extends IInterface {
    public static final String DESCRIPTOR = "com.oplusos.systemui.smartlock.ISmartLockInterface";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISmartLockInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
        public int getSmartLockMode() {
            return 0;
        }

        @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
        public boolean isSmartLockActiveMode() {
            return false;
        }

        @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
        public void notifySmartLock(int i) {
        }

        @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
        public void register(ISmartLockCallback iSmartLockCallback) {
        }

        @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
        public void unregister(ISmartLockCallback iSmartLockCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISmartLockInterface {
        static final int TRANSACTION_getSmartLockMode = 2;
        static final int TRANSACTION_isSmartLockActiveMode = 1;
        static final int TRANSACTION_notifySmartLock = 3;
        static final int TRANSACTION_register = 4;
        static final int TRANSACTION_unregister = 5;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ISmartLockInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return ISmartLockInterface.DESCRIPTOR;
            }

            @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
            public int getSmartLockMode() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartLockInterface.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
            public boolean isSmartLockActiveMode() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartLockInterface.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
            public void notifySmartLock(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartLockInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
            public void register(ISmartLockCallback iSmartLockCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartLockInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSmartLockCallback);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplusos.systemui.smartlock.ISmartLockInterface
            public void unregister(ISmartLockCallback iSmartLockCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISmartLockInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSmartLockCallback);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISmartLockInterface.DESCRIPTOR);
        }

        public static ISmartLockInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISmartLockInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISmartLockInterface)) ? new Proxy(iBinder) : (ISmartLockInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISmartLockInterface.DESCRIPTOR);
            }
            if (i == 1) {
                boolean zIsSmartLockActiveMode = isSmartLockActiveMode();
                parcel2.writeNoException();
                parcel2.writeBoolean(zIsSmartLockActiveMode);
            } else if (i == 2) {
                int smartLockMode = getSmartLockMode();
                parcel2.writeNoException();
                parcel2.writeInt(smartLockMode);
            } else if (i == 3) {
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                notifySmartLock(i3);
                parcel2.writeNoException();
            } else if (i == 4) {
                ISmartLockCallback iSmartLockCallbackAsInterface = ISmartLockCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                register(iSmartLockCallbackAsInterface);
                parcel2.writeNoException();
            } else {
                if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                ISmartLockCallback iSmartLockCallbackAsInterface2 = ISmartLockCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregister(iSmartLockCallbackAsInterface2);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    int getSmartLockMode();

    boolean isSmartLockActiveMode();

    void notifySmartLock(int i);

    void register(ISmartLockCallback iSmartLockCallback);

    void unregister(ISmartLockCallback iSmartLockCallback);
}
