package com.oplus.systemui;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISubDisplayCallBack extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.systemui.ISubDisplayCallBack";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISubDisplayCallBack {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.systemui.ISubDisplayCallBack
        public boolean isFaceUnlockEnable() {
            return false;
        }

        @Override // com.oplus.systemui.ISubDisplayCallBack
        public boolean isFingerUnlockEnable() {
            return false;
        }

        @Override // com.oplus.systemui.ISubDisplayCallBack
        public void onHomeCardVisibleChange(boolean z) {
        }

        @Override // com.oplus.systemui.ISubDisplayCallBack
        public void requestDozeState(long j) {
        }

        @Override // com.oplus.systemui.ISubDisplayCallBack
        public void updateFaceDetect(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISubDisplayCallBack {
        static final int TRANSACTION_isFaceUnlockEnable = 2;
        static final int TRANSACTION_isFingerUnlockEnable = 3;
        static final int TRANSACTION_onHomeCardVisibleChange = 5;
        static final int TRANSACTION_requestDozeState = 4;
        static final int TRANSACTION_updateFaceDetect = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ISubDisplayCallBack {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return ISubDisplayCallBack.DESCRIPTOR;
            }

            @Override // com.oplus.systemui.ISubDisplayCallBack
            public boolean isFaceUnlockEnable() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayCallBack.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayCallBack
            public boolean isFingerUnlockEnable() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayCallBack.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayCallBack
            public void onHomeCardVisibleChange(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayCallBack.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayCallBack
            public void requestDozeState(long j) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayCallBack.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubDisplayCallBack
            public void updateFaceDetect(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubDisplayCallBack.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISubDisplayCallBack.DESCRIPTOR);
        }

        public static ISubDisplayCallBack asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISubDisplayCallBack.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISubDisplayCallBack)) ? new Proxy(iBinder) : (ISubDisplayCallBack) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISubDisplayCallBack.DESCRIPTOR);
            }
            if (i == 1) {
                boolean z = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                updateFaceDetect(z);
                parcel2.writeNoException();
            } else if (i == 2) {
                boolean zIsFaceUnlockEnable = isFaceUnlockEnable();
                parcel2.writeNoException();
                parcel2.writeBoolean(zIsFaceUnlockEnable);
            } else if (i == 3) {
                boolean zIsFingerUnlockEnable = isFingerUnlockEnable();
                parcel2.writeNoException();
                parcel2.writeBoolean(zIsFingerUnlockEnable);
            } else if (i == 4) {
                long j = parcel.readLong();
                parcel.enforceNoDataAvail();
                requestDozeState(j);
                parcel2.writeNoException();
            } else {
                if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                boolean z2 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                onHomeCardVisibleChange(z2);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    boolean isFaceUnlockEnable();

    boolean isFingerUnlockEnable();

    void onHomeCardVisibleChange(boolean z);

    void requestDozeState(long j);

    void updateFaceDetect(boolean z);
}
