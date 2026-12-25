package com.oplus.blur.session;

import android.hardware.HardwareBuffer;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IBlurConnection extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.blur.session.IBlurConnection";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements IBlurConnection {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onBlurComplete(List list, HardwareBuffer hardwareBuffer) {
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onBlurReady(Bundle bundle) {
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onCaptureTargetStopped(long j) {
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onDrawableRemoved(List list) {
        }

        @Override // com.oplus.blur.session.IBlurConnection
        public void onDrawableResourcesReleased(List list) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IBlurConnection {
        static final int TRANSACTION_onBlurComplete = 1;
        static final int TRANSACTION_onBlurReady = 4;
        static final int TRANSACTION_onCaptureTargetStopped = 5;
        static final int TRANSACTION_onDrawableRemoved = 2;
        static final int TRANSACTION_onDrawableResourcesReleased = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        class Proxy implements IBlurConnection {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBlurConnection.DESCRIPTOR;
            }

            @Override // com.oplus.blur.session.IBlurConnection
            public void onBlurComplete(List list, HardwareBuffer hardwareBuffer) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurConnection.DESCRIPTOR);
                    parcelObtain.writeList(list);
                    if (hardwareBuffer != null) {
                        parcelObtain.writeInt(1);
                        hardwareBuffer.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurConnection
            public void onBlurReady(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurConnection.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurConnection
            public void onCaptureTargetStopped(long j) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurConnection.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurConnection
            public void onDrawableRemoved(List list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurConnection.DESCRIPTOR);
                    parcelObtain.writeList(list);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.blur.session.IBlurConnection
            public void onDrawableResourcesReleased(List list) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBlurConnection.DESCRIPTOR);
                    parcelObtain.writeList(list);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBlurConnection.DESCRIPTOR);
        }

        public static IBlurConnection asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBlurConnection.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBlurConnection)) ? new Proxy(iBinder) : (IBlurConnection) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBlurConnection.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IBlurConnection.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onBlurComplete(parcel.readArrayList(getClass().getClassLoader()), (HardwareBuffer) (parcel.readInt() != 0 ? HardwareBuffer.CREATOR.createFromParcel(parcel) : null));
                return true;
            }
            if (i == 2) {
                onDrawableRemoved(parcel.readArrayList(getClass().getClassLoader()));
                return true;
            }
            if (i == 3) {
                onDrawableResourcesReleased(parcel.readArrayList(getClass().getClassLoader()));
                return true;
            }
            if (i == 4) {
                onBlurReady((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
                return true;
            }
            if (i != 5) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onCaptureTargetStopped(parcel.readLong());
            return true;
        }
    }

    void onBlurComplete(List list, HardwareBuffer hardwareBuffer);

    void onBlurReady(Bundle bundle);

    void onCaptureTargetStopped(long j);

    void onDrawableRemoved(List list);

    void onDrawableResourcesReleased(List list);
}
