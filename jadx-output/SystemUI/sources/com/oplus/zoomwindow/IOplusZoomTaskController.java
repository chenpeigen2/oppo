package com.oplus.zoomwindow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.window.WindowContainerToken;
import com.oplus.zoomwindow.IOplusZoomTaskListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IOplusZoomTaskController extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.zoomwindow.IOplusZoomTaskController";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOplusZoomTaskController {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public void onTransitionEnd(int i) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public void onTransitionStart() {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public void onZoomRotateChanged(int i, int i2, OplusZoomTaskInfo oplusZoomTaskInfo) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public void onZoomStateChanged(OplusZoomTaskInfo oplusZoomTaskInfo) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public boolean registerZoomTaskListener(IOplusZoomTaskListener iOplusZoomTaskListener) {
            return false;
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public void requestChangeZoomTask(WindowContainerToken windowContainerToken, int i, boolean z) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public void setInputToken(WindowContainerToken windowContainerToken, IBinder iBinder) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskController
        public boolean unregisterZoomTaskListener(IOplusZoomTaskListener iOplusZoomTaskListener) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusZoomTaskController {
        static final int TRANSACTION_onTransitionEnd = 6;
        static final int TRANSACTION_onTransitionStart = 8;
        static final int TRANSACTION_onZoomRotateChanged = 4;
        static final int TRANSACTION_onZoomStateChanged = 3;
        static final int TRANSACTION_registerZoomTaskListener = 1;
        static final int TRANSACTION_requestChangeZoomTask = 5;
        static final int TRANSACTION_setInputToken = 7;
        static final int TRANSACTION_unregisterZoomTaskListener = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IOplusZoomTaskController {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IOplusZoomTaskController.DESCRIPTOR;
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public void onTransitionEnd(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public void onTransitionStart() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public void onZoomRotateChanged(int i, int i2, OplusZoomTaskInfo oplusZoomTaskInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(oplusZoomTaskInfo, 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public void onZoomStateChanged(OplusZoomTaskInfo oplusZoomTaskInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusZoomTaskInfo, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public boolean registerZoomTaskListener(IOplusZoomTaskListener iOplusZoomTaskListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusZoomTaskListener);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public void requestChangeZoomTask(WindowContainerToken windowContainerToken, int i, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeTypedObject(windowContainerToken, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public void setInputToken(WindowContainerToken windowContainerToken, IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeTypedObject(windowContainerToken, 0);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskController
            public boolean unregisterZoomTaskListener(IOplusZoomTaskListener iOplusZoomTaskListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskController.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusZoomTaskListener);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusZoomTaskController.DESCRIPTOR);
        }

        public static IOplusZoomTaskController asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusZoomTaskController.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusZoomTaskController)) ? new Proxy(iBinder) : (IOplusZoomTaskController) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusZoomTaskController.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    IOplusZoomTaskListener iOplusZoomTaskListenerAsInterface = IOplusZoomTaskListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    boolean zRegisterZoomTaskListener = registerZoomTaskListener(iOplusZoomTaskListenerAsInterface);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(zRegisterZoomTaskListener);
                    return true;
                case 2:
                    IOplusZoomTaskListener iOplusZoomTaskListenerAsInterface2 = IOplusZoomTaskListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    boolean zUnregisterZoomTaskListener = unregisterZoomTaskListener(iOplusZoomTaskListenerAsInterface2);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(zUnregisterZoomTaskListener);
                    return true;
                case 3:
                    OplusZoomTaskInfo oplusZoomTaskInfo = (OplusZoomTaskInfo) parcel.readTypedObject(OplusZoomTaskInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    onZoomStateChanged(oplusZoomTaskInfo);
                    return true;
                case 4:
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    OplusZoomTaskInfo oplusZoomTaskInfo2 = (OplusZoomTaskInfo) parcel.readTypedObject(OplusZoomTaskInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    onZoomRotateChanged(i3, i4, oplusZoomTaskInfo2);
                    return true;
                case 5:
                    WindowContainerToken windowContainerToken = (WindowContainerToken) parcel.readTypedObject(WindowContainerToken.CREATOR);
                    int i5 = parcel.readInt();
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    requestChangeZoomTask(windowContainerToken, i5, z);
                    return true;
                case 6:
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onTransitionEnd(i6);
                    return true;
                case 7:
                    WindowContainerToken windowContainerToken2 = (WindowContainerToken) parcel.readTypedObject(WindowContainerToken.CREATOR);
                    IBinder strongBinder = parcel.readStrongBinder();
                    parcel.enforceNoDataAvail();
                    setInputToken(windowContainerToken2, strongBinder);
                    return true;
                case 8:
                    onTransitionStart();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void onTransitionEnd(int i);

    void onTransitionStart();

    void onZoomRotateChanged(int i, int i2, OplusZoomTaskInfo oplusZoomTaskInfo);

    void onZoomStateChanged(OplusZoomTaskInfo oplusZoomTaskInfo);

    boolean registerZoomTaskListener(IOplusZoomTaskListener iOplusZoomTaskListener);

    void requestChangeZoomTask(WindowContainerToken windowContainerToken, int i, boolean z);

    void setInputToken(WindowContainerToken windowContainerToken, IBinder iBinder);

    boolean unregisterZoomTaskListener(IOplusZoomTaskListener iOplusZoomTaskListener);
}
