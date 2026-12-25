package com.oplus.zoomwindow;

import android.app.ActivityManager;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import com.oplus.zoomwindow.IOplusZoomTaskInfoCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusZoomTaskListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.zoomwindow.IOplusZoomTaskListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements IOplusZoomTaskListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void getCurrentZoomInfo(int i, IOplusZoomTaskInfoCallback iOplusZoomTaskInfoCallback) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void notifyShowCompatibilityToast(int i, int i2, String str, String str2, Bundle bundle) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void notifySystemEvent(int i) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void notifyZoomTaskEvent(int i, int i2) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void onRemoteTransitionCancel(int i, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void onRemoteTransitionStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void onZoomEnter(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void onZoomExit(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void onZoomTaskChanged(OplusZoomTaskInfo oplusZoomTaskInfo) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
        public void requestChangeZoomState(int i, int i2, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusZoomTaskListener {
        static final int TRANSACTION_getCurrentZoomInfo = 10;
        static final int TRANSACTION_notifyShowCompatibilityToast = 9;
        static final int TRANSACTION_notifySystemEvent = 5;
        static final int TRANSACTION_notifyZoomTaskEvent = 4;
        static final int TRANSACTION_onRemoteTransitionCancel = 8;
        static final int TRANSACTION_onRemoteTransitionStart = 7;
        static final int TRANSACTION_onZoomEnter = 1;
        static final int TRANSACTION_onZoomExit = 3;
        static final int TRANSACTION_onZoomTaskChanged = 2;
        static final int TRANSACTION_requestChangeZoomState = 6;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        final class Proxy implements IOplusZoomTaskListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void getCurrentZoomInfo(int i, IOplusZoomTaskInfoCallback iOplusZoomTaskInfoCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(iOplusZoomTaskInfoCallback);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IOplusZoomTaskListener.DESCRIPTOR;
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void notifyShowCompatibilityToast(int i, int i2, String str, String str2, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void notifySystemEvent(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void notifyZoomTaskEvent(int i, int i2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void onRemoteTransitionCancel(int i, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(iRemoteAnimationFinishedCallback);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void onRemoteTransitionStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void onZoomEnter(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusZoomTaskInfo, 0);
                    parcelObtain.writeTypedObject(runningTaskInfo, 0);
                    parcelObtain.writeTypedObject(surfaceControl, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void onZoomExit(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusZoomTaskInfo, 0);
                    parcelObtain.writeTypedObject(runningTaskInfo, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void onZoomTaskChanged(OplusZoomTaskInfo oplusZoomTaskInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(oplusZoomTaskInfo, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomTaskListener
            public void requestChangeZoomState(int i, int i2, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomTaskListener.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusZoomTaskListener.DESCRIPTOR);
        }

        public static IOplusZoomTaskListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusZoomTaskListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusZoomTaskListener)) ? new Proxy(iBinder) : (IOplusZoomTaskListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusZoomTaskListener.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    OplusZoomTaskInfo oplusZoomTaskInfo = (OplusZoomTaskInfo) parcel.readTypedObject(OplusZoomTaskInfo.CREATOR);
                    ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    SurfaceControl surfaceControl = (SurfaceControl) parcel.readTypedObject(SurfaceControl.CREATOR);
                    parcel.enforceNoDataAvail();
                    onZoomEnter(oplusZoomTaskInfo, runningTaskInfo, surfaceControl);
                    return true;
                case 2:
                    OplusZoomTaskInfo oplusZoomTaskInfo2 = (OplusZoomTaskInfo) parcel.readTypedObject(OplusZoomTaskInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    onZoomTaskChanged(oplusZoomTaskInfo2);
                    return true;
                case 3:
                    OplusZoomTaskInfo oplusZoomTaskInfo3 = (OplusZoomTaskInfo) parcel.readTypedObject(OplusZoomTaskInfo.CREATOR);
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    onZoomExit(oplusZoomTaskInfo3, runningTaskInfo2);
                    return true;
                case 4:
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    notifyZoomTaskEvent(i3, i4);
                    return true;
                case 5:
                    int i5 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    notifySystemEvent(i5);
                    return true;
                case 6:
                    int i6 = parcel.readInt();
                    int i7 = parcel.readInt();
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    requestChangeZoomState(i6, i7, z);
                    return true;
                case 7:
                    int i8 = parcel.readInt();
                    RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) parcel.createTypedArray(RemoteAnimationTarget.CREATOR);
                    parcel.enforceNoDataAvail();
                    onRemoteTransitionStart(i8, remoteAnimationTargetArr);
                    return true;
                case 8:
                    int i9 = parcel.readInt();
                    IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallbackAsInterface = IRemoteAnimationFinishedCallback.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    onRemoteTransitionCancel(i9, iRemoteAnimationFinishedCallbackAsInterface);
                    return true;
                case 9:
                    int i10 = parcel.readInt();
                    int i11 = parcel.readInt();
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    notifyShowCompatibilityToast(i10, i11, string, string2, bundle);
                    return true;
                case 10:
                    int i12 = parcel.readInt();
                    IOplusZoomTaskInfoCallback iOplusZoomTaskInfoCallbackAsInterface = IOplusZoomTaskInfoCallback.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    getCurrentZoomInfo(i12, iOplusZoomTaskInfoCallbackAsInterface);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void getCurrentZoomInfo(int i, IOplusZoomTaskInfoCallback iOplusZoomTaskInfoCallback);

    void notifyShowCompatibilityToast(int i, int i2, String str, String str2, Bundle bundle);

    void notifySystemEvent(int i);

    void notifyZoomTaskEvent(int i, int i2);

    void onRemoteTransitionCancel(int i, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback);

    void onRemoteTransitionStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr);

    void onZoomEnter(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl);

    void onZoomExit(OplusZoomTaskInfo oplusZoomTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo);

    void onZoomTaskChanged(OplusZoomTaskInfo oplusZoomTaskInfo);

    void requestChangeZoomState(int i, int i2, boolean z);
}
