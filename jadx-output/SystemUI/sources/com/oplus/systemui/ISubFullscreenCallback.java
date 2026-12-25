package com.oplus.systemui;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISubFullscreenCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.systemui.ISubFullscreenCallback";
    public static final int SCENE_AOD_FROM_HOMEPAGE = 1;
    public static final int SCENE_AOD_FROM_NONHOMEPAGE = 2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISubFullscreenCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.systemui.ISubFullscreenCallback
        public void onVisibilityChangeFinished() {
        }

        @Override // com.oplus.systemui.ISubFullscreenCallback
        public void onVisibilityChangeReady(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISubFullscreenCallback {
        static final int TRANSACTION_onVisibilityChangeFinished = 1;
        static final int TRANSACTION_onVisibilityChangeReady = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ISubFullscreenCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return ISubFullscreenCallback.DESCRIPTOR;
            }

            @Override // com.oplus.systemui.ISubFullscreenCallback
            public void onVisibilityChangeFinished() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubFullscreenCallback.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.systemui.ISubFullscreenCallback
            public void onVisibilityChangeReady(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISubFullscreenCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISubFullscreenCallback.DESCRIPTOR);
        }

        public static ISubFullscreenCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISubFullscreenCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISubFullscreenCallback)) ? new Proxy(iBinder) : (ISubFullscreenCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISubFullscreenCallback.DESCRIPTOR);
            }
            if (i == 1) {
                onVisibilityChangeFinished();
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int i3 = parcel.readInt();
                parcel.enforceNoDataAvail();
                onVisibilityChangeReady(i3);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onVisibilityChangeFinished();

    void onVisibilityChangeReady(int i);
}
