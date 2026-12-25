package com.android.wm.shell.shared;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.SurfaceControl;
import android.window.RemoteTransition;
import com.android.wm.shell.shared.IFocusTransitionListener;
import com.android.wm.shell.shared.IHomeTransitionListener;
import com.android.wm.shell.shared.IOplusTaskListener;
import com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IShellTransitions extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.shared.IShellTransitions";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IShellTransitions {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void forceCancelRecentsTransition() {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public SurfaceControl getHomeTaskOverlayContainer() {
            return null;
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public SurfaceControl getOverviewOverlayContainer(int i) {
            return null;
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public IBinder getShellApplyToken() {
            return null;
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void notifyLauncherStateChange(int i, Bundle bundle) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerRemote(RemoteTransition remoteTransition) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerRemoteForTakeover(RemoteTransition remoteTransition) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void setFocusTransitionListener(IFocusTransitionListener iFocusTransitionListener) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void setHomeTransitionListener(IHomeTransitionListener iHomeTransitionListener, int i) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void unregisterOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void unregisterRemote(RemoteTransition remoteTransition) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void unregisterRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void updateRemoteTransitionState(IBinder iBinder) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IShellTransitions {
        static final int TRANSACTION_forceCancelRecentsTransition = 14;
        static final int TRANSACTION_getHomeTaskOverlayContainer = 6;
        static final int TRANSACTION_getOverviewOverlayContainer = 9;
        static final int TRANSACTION_getShellApplyToken = 4;
        static final int TRANSACTION_notifyLauncherStateChange = 16;
        static final int TRANSACTION_registerOverviewOverlayLeashInvalidationCallback = 10;
        static final int TRANSACTION_registerRemote = 2;
        static final int TRANSACTION_registerRemoteForTakeover = 7;
        static final int TRANSACTION_registerRemoteTaskListener = 12;
        static final int TRANSACTION_setFocusTransitionListener = 8;
        static final int TRANSACTION_setHomeTransitionListener = 5;
        static final int TRANSACTION_unregisterOverviewOverlayLeashInvalidationCallback = 11;
        static final int TRANSACTION_unregisterRemote = 3;
        static final int TRANSACTION_unregisterRemoteTaskListener = 13;
        static final int TRANSACTION_updateRemoteTransitionState = 15;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IShellTransitions {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void forceCancelRecentsTransition() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    this.mRemote.transact(14, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public SurfaceControl getHomeTaskOverlayContainer() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SurfaceControl) parcelObtain2.readTypedObject(SurfaceControl.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IShellTransitions.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public SurfaceControl getOverviewOverlayContainer(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (SurfaceControl) parcelObtain2.readTypedObject(SurfaceControl.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public IBinder getShellApplyToken() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readStrongBinder();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void notifyLauncherStateChange(int i, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(16, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void registerOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(iOverviewOverlayLeashInvalidationCallback);
                    this.mRemote.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void registerRemote(RemoteTransition remoteTransition) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void registerRemoteForTakeover(RemoteTransition remoteTransition) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void registerRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusTaskListener);
                    this.mRemote.transact(12, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void setFocusTransitionListener(IFocusTransitionListener iFocusTransitionListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iFocusTransitionListener);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void setHomeTransitionListener(IHomeTransitionListener iHomeTransitionListener, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iHomeTransitionListener);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void unregisterOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongInterface(iOverviewOverlayLeashInvalidationCallback);
                    this.mRemote.transact(11, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void unregisterRemote(RemoteTransition remoteTransition) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void unregisterRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOplusTaskListener);
                    this.mRemote.transact(13, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IShellTransitions
            public void updateRemoteTransitionState(IBinder iBinder) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IShellTransitions.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(15, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IShellTransitions.DESCRIPTOR);
        }

        public static IShellTransitions asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IShellTransitions.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IShellTransitions)) ? new Proxy(iBinder) : (IShellTransitions) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IShellTransitions.DESCRIPTOR);
            }
            switch (i) {
                case 2:
                    RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    registerRemote(remoteTransition);
                    return true;
                case 3:
                    RemoteTransition remoteTransition2 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    unregisterRemote(remoteTransition2);
                    return true;
                case 4:
                    IBinder shellApplyToken = getShellApplyToken();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(shellApplyToken);
                    return true;
                case 5:
                    IHomeTransitionListener iHomeTransitionListenerAsInterface = IHomeTransitionListener.Stub.asInterface(parcel.readStrongBinder());
                    int i3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setHomeTransitionListener(iHomeTransitionListenerAsInterface, i3);
                    return true;
                case 6:
                    SurfaceControl homeTaskOverlayContainer = getHomeTaskOverlayContainer();
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(homeTaskOverlayContainer, 1);
                    return true;
                case 7:
                    RemoteTransition remoteTransition3 = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                    parcel.enforceNoDataAvail();
                    registerRemoteForTakeover(remoteTransition3);
                    return true;
                case 8:
                    IFocusTransitionListener iFocusTransitionListenerAsInterface = IFocusTransitionListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    setFocusTransitionListener(iFocusTransitionListenerAsInterface);
                    return true;
                case 9:
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    SurfaceControl overviewOverlayContainer = getOverviewOverlayContainer(i4);
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(overviewOverlayContainer, 1);
                    return true;
                case 10:
                    int i5 = parcel.readInt();
                    IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallbackAsInterface = IOverviewOverlayLeashInvalidationCallback.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    registerOverviewOverlayLeashInvalidationCallback(i5, iOverviewOverlayLeashInvalidationCallbackAsInterface);
                    return true;
                case 11:
                    int i6 = parcel.readInt();
                    IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallbackAsInterface2 = IOverviewOverlayLeashInvalidationCallback.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    unregisterOverviewOverlayLeashInvalidationCallback(i6, iOverviewOverlayLeashInvalidationCallbackAsInterface2);
                    return true;
                case 12:
                    IOplusTaskListener iOplusTaskListenerAsInterface = IOplusTaskListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    registerRemoteTaskListener(iOplusTaskListenerAsInterface);
                    return true;
                case 13:
                    IOplusTaskListener iOplusTaskListenerAsInterface2 = IOplusTaskListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    unregisterRemoteTaskListener(iOplusTaskListenerAsInterface2);
                    return true;
                case 14:
                    forceCancelRecentsTransition();
                    return true;
                case 15:
                    IBinder strongBinder = parcel.readStrongBinder();
                    parcel.enforceNoDataAvail();
                    updateRemoteTransitionState(strongBinder);
                    return true;
                case 16:
                    int i7 = parcel.readInt();
                    Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                    parcel.enforceNoDataAvail();
                    notifyLauncherStateChange(i7, bundle);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void forceCancelRecentsTransition();

    SurfaceControl getHomeTaskOverlayContainer();

    SurfaceControl getOverviewOverlayContainer(int i);

    IBinder getShellApplyToken();

    void notifyLauncherStateChange(int i, Bundle bundle);

    void registerOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback);

    void registerRemote(RemoteTransition remoteTransition);

    void registerRemoteForTakeover(RemoteTransition remoteTransition);

    void registerRemoteTaskListener(IOplusTaskListener iOplusTaskListener);

    void setFocusTransitionListener(IFocusTransitionListener iFocusTransitionListener);

    void setHomeTransitionListener(IHomeTransitionListener iHomeTransitionListener, int i);

    void unregisterOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback);

    void unregisterRemote(RemoteTransition remoteTransition);

    void unregisterRemoteTaskListener(IOplusTaskListener iOplusTaskListener);

    void updateRemoteTransitionState(IBinder iBinder);
}
