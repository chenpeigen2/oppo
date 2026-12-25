package com.android.wm.shell.common.pip;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;
import com.android.wm.shell.common.pip.IPipAnimationListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IPip extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.common.pip.IPip";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class Default implements IPip {
        @Override // com.android.wm.shell.common.pip.IPip
        public void abortSwipePipToHome(int i, ComponentName componentName) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setLauncherAppIconSize(int i) {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setLauncherKeepClearAreaHeight(boolean z, int i) {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setPipAnimationListener(IPipAnimationListener iPipAnimationListener) {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setPipAnimationTypeToAlpha() {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setShelfHeight(boolean z, int i) {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
            return null;
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IPip {
        static final int TRANSACTION_abortSwipePipToHome = 4;
        static final int TRANSACTION_setLauncherAppIconSize = 9;
        static final int TRANSACTION_setLauncherKeepClearAreaHeight = 8;
        static final int TRANSACTION_setPipAnimationListener = 5;
        static final int TRANSACTION_setPipAnimationTypeToAlpha = 7;
        static final int TRANSACTION_setShelfHeight = 6;
        static final int TRANSACTION_startSwipePipToHome = 2;
        static final int TRANSACTION_stopSwipePipToHome = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        final class Proxy implements IPip {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void abortSwipePipToHome(int i, ComponentName componentName) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(componentName, 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IPip.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void setLauncherAppIconSize(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(9, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void setLauncherKeepClearAreaHeight(boolean z, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(8, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void setPipAnimationListener(IPipAnimationListener iPipAnimationListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iPipAnimationListener);
                    this.mRemote.transact(5, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void setPipAnimationTypeToAlpha() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    this.mRemote.transact(7, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void setShelfHeight(boolean z, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeTypedObject(runningTaskInfo, 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(rect, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Rect) parcelObtain2.readTypedObject(Rect.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.common.pip.IPip
            public void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IPip.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeTypedObject(componentName, 0);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeTypedObject(surfaceControl, 0);
                    parcelObtain.writeTypedObject(rect2, 0);
                    parcelObtain.writeTypedObject(rect3, 0);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IPip.DESCRIPTOR);
        }

        public static IPip asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPip.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPip)) ? new Proxy(iBinder) : (IPip) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPip.DESCRIPTOR);
            }
            switch (i) {
                case 2:
                    ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) parcel.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    int i3 = parcel.readInt();
                    Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
                    parcel.enforceNoDataAvail();
                    Rect rectStartSwipePipToHome = startSwipePipToHome(runningTaskInfo, i3, rect);
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(rectStartSwipePipToHome, 1);
                    return true;
                case 3:
                    int i4 = parcel.readInt();
                    ComponentName componentName = (ComponentName) parcel.readTypedObject(ComponentName.CREATOR);
                    Parcelable.Creator creator = Rect.CREATOR;
                    Rect rect2 = (Rect) parcel.readTypedObject(creator);
                    SurfaceControl surfaceControl = (SurfaceControl) parcel.readTypedObject(SurfaceControl.CREATOR);
                    Rect rect3 = (Rect) parcel.readTypedObject(creator);
                    Rect rect4 = (Rect) parcel.readTypedObject(creator);
                    parcel.enforceNoDataAvail();
                    stopSwipePipToHome(i4, componentName, rect2, surfaceControl, rect3, rect4);
                    return true;
                case 4:
                    int i5 = parcel.readInt();
                    ComponentName componentName2 = (ComponentName) parcel.readTypedObject(ComponentName.CREATOR);
                    parcel.enforceNoDataAvail();
                    abortSwipePipToHome(i5, componentName2);
                    return true;
                case 5:
                    IPipAnimationListener iPipAnimationListenerAsInterface = IPipAnimationListener.Stub.asInterface(parcel.readStrongBinder());
                    parcel.enforceNoDataAvail();
                    setPipAnimationListener(iPipAnimationListenerAsInterface);
                    return true;
                case 6:
                    boolean z = parcel.readBoolean();
                    int i6 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setShelfHeight(z, i6);
                    return true;
                case 7:
                    setPipAnimationTypeToAlpha();
                    return true;
                case 8:
                    boolean z2 = parcel.readBoolean();
                    int i7 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setLauncherKeepClearAreaHeight(z2, i7);
                    return true;
                case 9:
                    int i8 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setLauncherAppIconSize(i8);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void abortSwipePipToHome(int i, ComponentName componentName);

    void setLauncherAppIconSize(int i);

    void setLauncherKeepClearAreaHeight(boolean z, int i);

    void setPipAnimationListener(IPipAnimationListener iPipAnimationListener);

    void setPipAnimationTypeToAlpha();

    void setShelfHeight(boolean z, int i);

    Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect);

    void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3);
}
