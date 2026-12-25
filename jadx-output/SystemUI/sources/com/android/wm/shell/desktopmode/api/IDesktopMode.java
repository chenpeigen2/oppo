package com.android.wm.shell.desktopmode.api;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.window.RemoteTransition;
import com.android.wm.shell.desktopmode.IDesktopTaskListener;
import com.android.wm.shell.desktopmode.IMoveToDesktopCallback;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopTaskToFrontReason;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IDesktopMode extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.desktopmode.api.IDesktopMode";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IDesktopMode {
        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void activateDesk(int i, RemoteTransition remoteTransition, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void createDesk(int i) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        @Deprecated
        public void hideStashedDesktopApps(int i) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void minimizeDesktopApp(int i) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void moveToDesktop(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void moveToExternalDisplay(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void moveToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void onDesktopSplitSelectChoice(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void onSplitSelectAnimationStarted(int i) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void removeAllDesks(DesktopModeTransitionSource desktopModeTransitionSource) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        @Deprecated
        public void removeDefaultDeskInDisplay(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void removeDesk(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void setTaskListener(IDesktopTaskListener iDesktopTaskListener) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void showDesktopApp(int i, RemoteTransition remoteTransition, DesktopTaskToFrontReason desktopTaskToFrontReason) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void showDesktopApps(int i, RemoteTransition remoteTransition, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        public void startLaunchIntentTransition(PendingIntent pendingIntent, Bundle bundle, int i) {
        }

        @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
        @Deprecated
        public void stashDesktopApps(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IDesktopMode {
        static final int TRANSACTION_activateDesk = 2;
        static final int TRANSACTION_createDesk = 1;
        static final int TRANSACTION_hideStashedDesktopApps = 7;
        static final int TRANSACTION_minimizeDesktopApp = 9;
        static final int TRANSACTION_moveToDesktop = 14;
        static final int TRANSACTION_moveToExternalDisplay = 16;
        static final int TRANSACTION_moveToFullscreen = 10;
        static final int TRANSACTION_onDesktopSplitSelectChoice = 11;
        static final int TRANSACTION_onSplitSelectAnimationStarted = 12;
        static final int TRANSACTION_removeAllDesks = 4;
        static final int TRANSACTION_removeDefaultDeskInDisplay = 15;
        static final int TRANSACTION_removeDesk = 3;
        static final int TRANSACTION_setTaskListener = 13;
        static final int TRANSACTION_showDesktopApp = 8;
        static final int TRANSACTION_showDesktopApps = 5;
        static final int TRANSACTION_startLaunchIntentTransition = 17;
        static final int TRANSACTION_stashDesktopApps = 6;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IDesktopMode {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void activateDesk(int i, RemoteTransition remoteTransition, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void createDesk(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IDesktopMode.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            @Deprecated
            public void hideStashedDesktopApps(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void minimizeDesktopApp(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void moveToDesktop(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeStrongInterface(iMoveToDesktopCallback);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void moveToExternalDisplay(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void moveToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void onDesktopSplitSelectChoice(ActivityManager.RunningTaskInfo runningTaskInfo) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeTypedObject(runningTaskInfo, 0);
                    this.mRemote.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void onSplitSelectAnimationStarted(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void removeAllDesks(DesktopModeTransitionSource desktopModeTransitionSource) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            @Deprecated
            public void removeDefaultDeskInDisplay(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    this.mRemote.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void removeDesk(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void setTaskListener(IDesktopTaskListener iDesktopTaskListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iDesktopTaskListener);
                    this.mRemote.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void showDesktopApp(int i, RemoteTransition remoteTransition, DesktopTaskToFrontReason desktopTaskToFrontReason) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeTypedObject(desktopTaskToFrontReason, 0);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void showDesktopApps(int i, RemoteTransition remoteTransition, int i2, DesktopModeTransitionSource desktopModeTransitionSource) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeTypedObject(desktopModeTransitionSource, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            public void startLaunchIntentTransition(PendingIntent pendingIntent, Bundle bundle, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeTypedObject(pendingIntent, 0);
                    parcelObtain.writeTypedObject(bundle, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.desktopmode.api.IDesktopMode
            @Deprecated
            public void stashDesktopApps(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDesktopMode.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDesktopMode.DESCRIPTOR);
        }

        public static IDesktopMode asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDesktopMode.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDesktopMode)) ? new Proxy(iBinder) : (IDesktopMode) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDesktopMode.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    int i3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    createDesk(i3);
                    return true;
                case 2:
                    int i4 = parcel.readInt();
                    RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    int i5 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    activateDesk(i4, remoteTransition, i5, desktopModeTransitionSource);
                    return true;
                case 3:
                    int i6 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource2 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    removeDesk(i6, desktopModeTransitionSource2);
                    return true;
                case 4:
                    DesktopModeTransitionSource desktopModeTransitionSource3 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    removeAllDesks(desktopModeTransitionSource3);
                    return true;
                case 5:
                    int i7 = parcel.readInt();
                    RemoteTransition remoteTransition2 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    int i8 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource4 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    showDesktopApps(i7, remoteTransition2, i8, desktopModeTransitionSource4);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    int i9 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    stashDesktopApps(i9);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    int i10 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    hideStashedDesktopApps(i10);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    int i11 = parcel.readInt();
                    RemoteTransition remoteTransition3 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    DesktopTaskToFrontReason desktopTaskToFrontReason = (DesktopTaskToFrontReason) parcel.readTypedObject(DesktopTaskToFrontReason.CREATOR);
                    parcel.enforceNoDataAvail();
                    showDesktopApp(i11, remoteTransition3, desktopTaskToFrontReason);
                    return true;
                case 9:
                    int i12 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    minimizeDesktopApp(i12);
                    return true;
                case 10:
                    int i13 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource5 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    RemoteTransition remoteTransition4 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    moveToFullscreen(i13, desktopModeTransitionSource5, remoteTransition4);
                    return true;
                case 11:
                    ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    parcel.enforceNoDataAvail();
                    onDesktopSplitSelectChoice(runningTaskInfo);
                    return true;
                case 12:
                    int i14 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    onSplitSelectAnimationStarted(i14);
                    return true;
                case 13:
                    IDesktopTaskListener iDesktopTaskListenerAsInterface = IDesktopTaskListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    setTaskListener(iDesktopTaskListenerAsInterface);
                    return true;
                case 14:
                    int i15 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource6 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    RemoteTransition remoteTransition5 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    IMoveToDesktopCallback iMoveToDesktopCallbackAsInterface = IMoveToDesktopCallback.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    moveToDesktop(i15, desktopModeTransitionSource6, remoteTransition5, iMoveToDesktopCallbackAsInterface);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    int i16 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource7 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    removeDefaultDeskInDisplay(i16, desktopModeTransitionSource7);
                    return true;
                case 16:
                    int i17 = parcel.readInt();
                    DesktopModeTransitionSource desktopModeTransitionSource8 = (DesktopModeTransitionSource) parcel.readTypedObject(DesktopModeTransitionSource.CREATOR);
                    parcel.enforceNoDataAvail();
                    moveToExternalDisplay(i17, desktopModeTransitionSource8);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    PendingIntent pendingIntent = (PendingIntent) parcel.readTypedObject(PendingIntent.CREATOR);
                    Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    int i18 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    startLaunchIntentTransition(pendingIntent, bundle, i18);
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void activateDesk(int i, RemoteTransition remoteTransition, int i2, DesktopModeTransitionSource desktopModeTransitionSource);

    void createDesk(int i);

    @Deprecated
    void hideStashedDesktopApps(int i);

    void minimizeDesktopApp(int i);

    void moveToDesktop(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition, IMoveToDesktopCallback iMoveToDesktopCallback);

    void moveToExternalDisplay(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void moveToFullscreen(int i, DesktopModeTransitionSource desktopModeTransitionSource, RemoteTransition remoteTransition);

    void onDesktopSplitSelectChoice(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onSplitSelectAnimationStarted(int i);

    void removeAllDesks(DesktopModeTransitionSource desktopModeTransitionSource);

    @Deprecated
    void removeDefaultDeskInDisplay(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void removeDesk(int i, DesktopModeTransitionSource desktopModeTransitionSource);

    void setTaskListener(IDesktopTaskListener iDesktopTaskListener);

    void showDesktopApp(int i, RemoteTransition remoteTransition, DesktopTaskToFrontReason desktopTaskToFrontReason);

    void showDesktopApps(int i, RemoteTransition remoteTransition, int i2, DesktopModeTransitionSource desktopModeTransitionSource);

    void startLaunchIntentTransition(PendingIntent pendingIntent, Bundle bundle, int i);

    @Deprecated
    void stashDesktopApps(int i);
}
