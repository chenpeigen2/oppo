package com.android.wm.shell.recents;

import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.RemoteAnimationTarget;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TaskSnapshot;
import android.window.TransitionInfo;
import com.android.wm.shell.recents.IRecentsAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IRecentsAnimationRunner extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.recents.IRecentsAnimationRunner";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IRecentsAnimationRunner {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
        public void notifyInterceptKeyEvent(KeyEvent keyEvent) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
        public void onAnimationCanceled(int[] iArr, TaskSnapshot[] taskSnapshotArr) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
        public void onAnimationStart(IRecentsAnimationController iRecentsAnimationController, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Bundle bundle, TransitionInfo transitionInfo) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
        public void onTasksAppeared(RemoteAnimationTarget[] remoteAnimationTargetArr, TransitionInfo transitionInfo) {
        }

        @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
        public void onTasksAppearedCallback(RemoteAnimationTarget[] remoteAnimationTargetArr, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IRecentsAnimationRunner {
        static final int TRANSACTION_notifyInterceptKeyEvent = 5;
        static final int TRANSACTION_onAnimationCanceled = 2;
        static final int TRANSACTION_onAnimationStart = 3;
        static final int TRANSACTION_onTasksAppeared = 4;
        static final int TRANSACTION_onTasksAppearedCallback = 6;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        final class Proxy implements IRecentsAnimationRunner {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IRecentsAnimationRunner.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
            public void notifyInterceptKeyEvent(KeyEvent keyEvent) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationRunner.DESCRIPTOR);
                    parcelObtain.writeTypedObject(keyEvent, 0);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
            public void onAnimationCanceled(int[] iArr, TaskSnapshot[] taskSnapshotArr) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationRunner.DESCRIPTOR);
                    parcelObtain.writeIntArray(iArr);
                    parcelObtain.writeTypedArray(taskSnapshotArr, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
            public void onAnimationStart(IRecentsAnimationController iRecentsAnimationController, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Bundle bundle, TransitionInfo transitionInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationRunner.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iRecentsAnimationController);
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr2, 0);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeTypedObject(transitionInfo, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
            public void onTasksAppeared(RemoteAnimationTarget[] remoteAnimationTargetArr, TransitionInfo transitionInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationRunner.DESCRIPTOR);
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
                    parcelObtain.writeTypedObject(transitionInfo, 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.recents.IRecentsAnimationRunner
            public void onTasksAppearedCallback(RemoteAnimationTarget[] remoteAnimationTargetArr, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IRecentsAnimationRunner.DESCRIPTOR);
                    parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
                    parcelObtain.writeStrongInterface(iRemoteTransitionFinishedCallback);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRecentsAnimationRunner.DESCRIPTOR);
        }

        public static IRecentsAnimationRunner asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRecentsAnimationRunner.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRecentsAnimationRunner)) ? new Proxy(iBinder) : (IRecentsAnimationRunner) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRecentsAnimationRunner.DESCRIPTOR);
            }
            if (i == 2) {
                int[] iArrCreateIntArray = parcel.createIntArray();
                TaskSnapshot[] taskSnapshotArr = (TaskSnapshot[]) parcel.createTypedArray(TaskSnapshot.CREATOR);
                parcel.enforceNoDataAvail();
                onAnimationCanceled(iArrCreateIntArray, taskSnapshotArr);
            } else if (i == 3) {
                IRecentsAnimationController iRecentsAnimationControllerAsInterface = IRecentsAnimationController.Stub.asInterface(parcel.readStrongBinder());
                Parcelable.Creator creator = RemoteAnimationTarget.CREATOR;
                RemoteAnimationTarget[] remoteAnimationTargetArr = (RemoteAnimationTarget[]) parcel.createTypedArray(creator);
                RemoteAnimationTarget[] remoteAnimationTargetArr2 = (RemoteAnimationTarget[]) parcel.createTypedArray(creator);
                Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                TransitionInfo transitionInfo = (TransitionInfo) parcel.readTypedObject(TransitionInfo.CREATOR);
                parcel.enforceNoDataAvail();
                onAnimationStart(iRecentsAnimationControllerAsInterface, remoteAnimationTargetArr, remoteAnimationTargetArr2, rect, bundle, transitionInfo);
            } else if (i == 4) {
                RemoteAnimationTarget[] remoteAnimationTargetArr3 = (RemoteAnimationTarget[]) parcel.createTypedArray(RemoteAnimationTarget.CREATOR);
                TransitionInfo transitionInfo2 = (TransitionInfo) parcel.readTypedObject(TransitionInfo.CREATOR);
                parcel.enforceNoDataAvail();
                onTasksAppeared(remoteAnimationTargetArr3, transitionInfo2);
            } else if (i == 5) {
                KeyEvent keyEvent = (KeyEvent) parcel.readTypedObject(KeyEvent.CREATOR);
                parcel.enforceNoDataAvail();
                notifyInterceptKeyEvent(keyEvent);
            } else {
                if (i != 6) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                RemoteAnimationTarget[] remoteAnimationTargetArr4 = (RemoteAnimationTarget[]) parcel.createTypedArray(RemoteAnimationTarget.CREATOR);
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallbackAsInterface = IRemoteTransitionFinishedCallback.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                onTasksAppearedCallback(remoteAnimationTargetArr4, iRemoteTransitionFinishedCallbackAsInterface);
            }
            return true;
        }
    }

    void notifyInterceptKeyEvent(KeyEvent keyEvent);

    void onAnimationCanceled(int[] iArr, TaskSnapshot[] taskSnapshotArr);

    void onAnimationStart(IRecentsAnimationController iRecentsAnimationController, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Bundle bundle, TransitionInfo transitionInfo);

    void onTasksAppeared(RemoteAnimationTarget[] remoteAnimationTargetArr, TransitionInfo transitionInfo);

    void onTasksAppearedCallback(RemoteAnimationTarget[] remoteAnimationTargetArr, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback);
}
