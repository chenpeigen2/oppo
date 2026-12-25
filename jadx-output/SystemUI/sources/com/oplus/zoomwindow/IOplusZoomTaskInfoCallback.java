package com.oplus.zoomwindow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IOplusZoomTaskInfoCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.zoomwindow.IOplusZoomTaskInfoCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOplusZoomTaskInfoCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskInfoCallback
        public void onZoomInfoCallback(OplusZoomTaskInfo oplusZoomTaskInfo) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusZoomTaskInfoCallback {
        static final int TRANSACTION_onZoomInfoCallback = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IOplusZoomTaskInfoCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IOplusZoomTaskInfoCallback.DESCRIPTOR;
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskInfoCallback
            public void onZoomInfoCallback(OplusZoomTaskInfo oplusZoomTaskInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskInfoCallback.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusZoomTaskInfo, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusZoomTaskInfoCallback.DESCRIPTOR);
        }

        public static IOplusZoomTaskInfoCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusZoomTaskInfoCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusZoomTaskInfoCallback)) ? new Proxy(iBinder) : (IOplusZoomTaskInfoCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusZoomTaskInfoCallback.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            OplusZoomTaskInfo oplusZoomTaskInfo = (OplusZoomTaskInfo) parcel.readTypedObject(OplusZoomTaskInfo.CREATOR);
            parcel.enforceNoDataAvail();
            onZoomInfoCallback(oplusZoomTaskInfo);
            return true;
        }
    }

    void onZoomInfoCallback(OplusZoomTaskInfo oplusZoomTaskInfo);
}
