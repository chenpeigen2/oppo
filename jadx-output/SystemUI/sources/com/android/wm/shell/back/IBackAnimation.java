package com.android.wm.shell.back;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.IRemoteAnimationRunner;
import android.window.IOnBackInvokedCallback;
import android.window.RemoteTransition;
import com.android.internal.view.AppearanceRegion;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IBackAnimation extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.back.IBackAnimation";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IBackAnimation {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void clearBackToLauncherCallback() {
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void setBackToLauncherCallback(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner) {
        }

        @Override // com.android.wm.shell.back.IBackAnimation
        public void setRemoteBackToLauncher(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, RemoteTransition remoteTransition) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IBackAnimation {
        static final int TRANSACTION_clearBackToLauncherCallback = 2;
        static final int TRANSACTION_customizeStatusBarAppearance = 3;
        static final int TRANSACTION_setBackToLauncherCallback = 1;
        static final int TRANSACTION_setRemoteBackToLauncher = 4;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IBackAnimation {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.wm.shell.back.IBackAnimation
            public void clearBackToLauncherCallback() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBackAnimation.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.back.IBackAnimation
            public void customizeStatusBarAppearance(AppearanceRegion appearanceRegion) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBackAnimation.DESCRIPTOR);
                    parcelObtain.writeTypedObject(appearanceRegion, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return IBackAnimation.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.back.IBackAnimation
            public void setBackToLauncherCallback(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBackAnimation.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnBackInvokedCallback);
                    parcelObtain.writeStrongInterface(iRemoteAnimationRunner);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.back.IBackAnimation
            public void setRemoteBackToLauncher(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, RemoteTransition remoteTransition) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IBackAnimation.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOnBackInvokedCallback);
                    parcelObtain.writeStrongInterface(iRemoteAnimationRunner);
                    parcelObtain.writeTypedObject(remoteTransition, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IBackAnimation.DESCRIPTOR);
        }

        public static IBackAnimation asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IBackAnimation.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBackAnimation)) ? new Proxy(iBinder) : (IBackAnimation) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IBackAnimation.DESCRIPTOR);
            }
            if (i == 1) {
                IOnBackInvokedCallback iOnBackInvokedCallbackAsInterface = IOnBackInvokedCallback.Stub.asInterface(parcel.readStrongBinder());
                IRemoteAnimationRunner iRemoteAnimationRunnerAsInterface = IRemoteAnimationRunner.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                setBackToLauncherCallback(iOnBackInvokedCallbackAsInterface, iRemoteAnimationRunnerAsInterface);
                parcel2.writeNoException();
            } else if (i == 2) {
                clearBackToLauncherCallback();
                parcel2.writeNoException();
            } else if (i == 3) {
                AppearanceRegion appearanceRegion = (AppearanceRegion) parcel.readTypedObject(AppearanceRegion.CREATOR);
                parcel.enforceNoDataAvail();
                customizeStatusBarAppearance(appearanceRegion);
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                IOnBackInvokedCallback iOnBackInvokedCallbackAsInterface2 = IOnBackInvokedCallback.Stub.asInterface(parcel.readStrongBinder());
                IRemoteAnimationRunner iRemoteAnimationRunnerAsInterface2 = IRemoteAnimationRunner.Stub.asInterface(parcel.readStrongBinder());
                RemoteTransition remoteTransition = (RemoteTransition) parcel.readTypedObject(RemoteTransition.CREATOR);
                parcel.enforceNoDataAvail();
                setRemoteBackToLauncher(iOnBackInvokedCallbackAsInterface2, iRemoteAnimationRunnerAsInterface2, remoteTransition);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void clearBackToLauncherCallback();

    void customizeStatusBarAppearance(AppearanceRegion appearanceRegion);

    void setBackToLauncherCallback(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner);

    void setRemoteBackToLauncher(IOnBackInvokedCallback iOnBackInvokedCallback, IRemoteAnimationRunner iRemoteAnimationRunner, RemoteTransition remoteTransition);
}
