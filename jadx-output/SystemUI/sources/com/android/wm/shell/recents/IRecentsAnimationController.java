package com.android.wm.shell.recents;

import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.PictureInPictureSurfaceTransaction;
import android.window.WindowAnimationState;
import android.window.WindowContainerTransaction;
import com.android.internal.os.IResultReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IRecentsAnimationController extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.recents.IRecentsAnimationController";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IRecentsAnimationController {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void detachNavigationBarFromApp(boolean z) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void enterZoomFromRecent(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, Rect rect, Rect rect2, Bundle bundle) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finish(boolean z, boolean z2, IResultReceiver iResultReceiver) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishExtended(boolean z, boolean z2, long j) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishPutt(int i, int i2, Rect rect, int i3, Bundle bundle) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishWithWCT(boolean z, boolean z2, long j, WindowContainerTransaction windowContainerTransaction) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void finishZoom(boolean z, boolean z2, int i, int i2, Rect rect, int i3, Bundle bundle) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void notifyRecentsTransitionScene(int i) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public boolean removeTask(int i) {
            return false;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setFinishTaskTransaction(int i, PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction, SurfaceControl surfaceControl) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setInputConsumerEnabled(boolean z) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setTriggerPreBootLimitSize(int i) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationController
        public void setWillFinishToHome(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class Stub extends Binder implements IRecentsAnimationController {
        static final int TRANSACTION_detachNavigationBarFromApp = 6;
        static final int TRANSACTION_enterZoomFromRecent = 9;
        static final int TRANSACTION_finish = 2;
        static final int TRANSACTION_finishExtended = 11;
        static final int TRANSACTION_finishPutt = 10;
        static final int TRANSACTION_finishWithWCT = 13;
        static final int TRANSACTION_finishZoom = 8;
        static final int TRANSACTION_handOffAnimation = 7;
        static final int TRANSACTION_notifyRecentsTransitionScene = 14;
        static final int TRANSACTION_removeTask = 5;
        static final int TRANSACTION_setFinishTaskTransaction = 1;
        static final int TRANSACTION_setInputConsumerEnabled = 3;
        static final int TRANSACTION_setTriggerPreBootLimitSize = 12;
        static final int TRANSACTION_setWillFinishToHome = 4;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IRecentsAnimationController {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void detachNavigationBarFromApp(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void enterZoomFromRecent(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, Rect rect, Rect rect2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeTypedObject(surfaceControl, 0);
                    parcelObtain.writeTypedObject(surfaceControl2, 0);
                    parcelObtain.writeTypedObject(surfaceControl3, 0);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeTypedObject(rect2, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void finish(boolean z, boolean z2, IResultReceiver iResultReceiver) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeStrongInterface(iResultReceiver);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void finishExtended(boolean z, boolean z2, long j) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void finishPutt(int i, int i2, Rect rect, int i3, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void finishWithWCT(boolean z, boolean z2, long j, WindowContainerTransaction windowContainerTransaction) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeTypedObject(windowContainerTransaction, 0);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void finishZoom(boolean z, boolean z2, int i, int i2, Rect rect, int i3, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IRecentsAnimationController.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
                    parcelObtain.writeTypedArray(windowAnimationStateArr, 0);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void notifyRecentsTransitionScene(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public boolean removeTask(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readBoolean();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void setFinishTaskTransaction(int i, PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction, SurfaceControl surfaceControl) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(pictureInPictureSurfaceTransaction, 0);
                    parcelObtain.writeTypedObject(surfaceControl, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void setInputConsumerEnabled(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void setTriggerPreBootLimitSize(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationController
            public void setWillFinishToHome(boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRecentsAnimationController.DESCRIPTOR);
        }

        public static IRecentsAnimationController asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRecentsAnimationController.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRecentsAnimationController)) ? new Proxy(iBinder) : (IRecentsAnimationController) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRecentsAnimationController.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    int i3 = parcel.readInt();
                    PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction = (PictureInPictureSurfaceTransaction) parcel.readTypedObject(PictureInPictureSurfaceTransaction.CREATOR);
                    SurfaceControl surfaceControl = (SurfaceControl) parcel.readTypedObject(SurfaceControl.CREATOR);
                    parcel.enforceNoDataAvail();
                    setFinishTaskTransaction(i3, pictureInPictureSurfaceTransaction, surfaceControl);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    boolean z = parcel.readBoolean();
                    boolean z2 = parcel.readBoolean();
                    IResultReceiver iResultReceiverAsInterface = IResultReceiver.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    finish(z, z2, iResultReceiverAsInterface);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    boolean z3 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    setInputConsumerEnabled(z3);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    boolean z4 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    setWillFinishToHome(z4);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    boolean zRemoveTask = removeTask(i4);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(zRemoveTask);
                    return true;
                case 6:
                    boolean z5 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    detachNavigationBarFromApp(z5);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) parcel.createTypedArray(RemoteAnimationTarget.CREATOR);
                    WindowAnimationState[] windowAnimationStateArr = (WindowAnimationState[]) parcel.createTypedArray(WindowAnimationState.CREATOR);
                    parcel.enforceNoDataAvail();
                    handOffAnimation(remoteAnimationTargetArr, windowAnimationStateArr);
                    return true;
                case 8:
                    boolean z6 = parcel.readBoolean();
                    boolean z7 = parcel.readBoolean();
                    int i5 = parcel.readInt();
                    int i6 = parcel.readInt();
                    Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
                    int i7 = parcel.readInt();
                    Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    finishZoom(z6, z7, i5, i6, rect, i7, bundle);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    Parcelable.Creator creator = SurfaceControl.CREATOR;
                    SurfaceControl surfaceControl2 = (SurfaceControl) parcel.readTypedObject(creator);
                    SurfaceControl surfaceControl3 = (SurfaceControl) parcel.readTypedObject(creator);
                    SurfaceControl surfaceControl4 = (SurfaceControl) parcel.readTypedObject(creator);
                    Parcelable.Creator creator2 = Rect.CREATOR;
                    Rect rect2 = (Rect) parcel.readTypedObject(creator2);
                    Rect rect3 = (Rect) parcel.readTypedObject(creator2);
                    Bundle bundle2 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    enterZoomFromRecent(surfaceControl2, surfaceControl3, surfaceControl4, rect2, rect3, bundle2);
                    return true;
                case 10:
                    int i8 = parcel.readInt();
                    int i9 = parcel.readInt();
                    Rect rect4 = (Rect) parcel.readTypedObject(Rect.CREATOR);
                    int i10 = parcel.readInt();
                    Bundle bundle3 = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    finishPutt(i8, i9, rect4, i10, bundle3);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    boolean z8 = parcel.readBoolean();
                    boolean z9 = parcel.readBoolean();
                    long j = parcel.readLong();
                    parcel.enforceNoDataAvail();
                    finishExtended(z8, z9, j);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    int i11 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setTriggerPreBootLimitSize(i11);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    boolean z10 = parcel.readBoolean();
                    boolean z11 = parcel.readBoolean();
                    long j2 = parcel.readLong();
                    WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) parcel.readTypedObject(WindowContainerTransaction.CREATOR);
                    parcel.enforceNoDataAvail();
                    finishWithWCT(z10, z11, j2, windowContainerTransaction);
                    parcel2.writeNoException();
                    return true;
                case 14:
                    int i12 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    notifyRecentsTransitionScene(i12);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void detachNavigationBarFromApp(boolean z);

    void enterZoomFromRecent(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, Rect rect, Rect rect2, Bundle bundle);

    void finish(boolean z, boolean z2, IResultReceiver iResultReceiver);

    void finishExtended(boolean z, boolean z2, long j);

    void finishPutt(int i, int i2, Rect rect, int i3, Bundle bundle);

    void finishWithWCT(boolean z, boolean z2, long j, WindowContainerTransaction windowContainerTransaction);

    void finishZoom(boolean z, boolean z2, int i, int i2, Rect rect, int i3, Bundle bundle);

    void handOffAnimation(RemoteAnimationTarget[] remoteAnimationTargetArr, WindowAnimationState[] windowAnimationStateArr);

    void notifyRecentsTransitionScene(int i);

    boolean removeTask(int i);

    void setFinishTaskTransaction(int i, PictureInPictureSurfaceTransaction pictureInPictureSurfaceTransaction, SurfaceControl surfaceControl);

    void setInputConsumerEnabled(boolean z);

    void setTriggerPreBootLimitSize(int i);

    void setWillFinishToHome(boolean z);
}
