package com.android.systemui.shared.system.smartspace;

import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ILauncherUnlockAnimationController extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ILauncherUnlockAnimationController {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
        public void dispatchSmartspaceStateToSysui() {
        }

        @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
        public void playUnlockAnimation(boolean z, long j, long j2) {
        }

        @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
        public void prepareForUnlock(boolean z, Rect rect, int i) {
        }

        @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
        public void setSmartspaceSelectedPage(int i) {
        }

        @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
        public void setSmartspaceVisibility(int i) {
        }

        @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
        public void setUnlockAmount(float f, boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ILauncherUnlockAnimationController {
        static final int TRANSACTION_dispatchSmartspaceStateToSysui = 6;
        static final int TRANSACTION_playUnlockAnimation = 3;
        static final int TRANSACTION_prepareForUnlock = 1;
        static final int TRANSACTION_setSmartspaceSelectedPage = 4;
        static final int TRANSACTION_setSmartspaceVisibility = 5;
        static final int TRANSACTION_setUnlockAmount = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ILauncherUnlockAnimationController {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
            public void dispatchSmartspaceStateToSysui() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherUnlockAnimationController.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public final String getInterfaceDescriptor() {
                return ILauncherUnlockAnimationController.DESCRIPTOR;
            }

            @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
            public void playUnlockAnimation(boolean z, long j, long j2) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
            public void prepareForUnlock(boolean z, Rect rect, int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILauncherUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeTypedObject(rect, 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
            public void setSmartspaceSelectedPage(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
            public void setSmartspaceVisibility(int i) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ILauncherUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController
            public void setUnlockAmount(float f, boolean z) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ILauncherUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    parcelObtain.writeBoolean(z);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ILauncherUnlockAnimationController.DESCRIPTOR);
        }

        public static ILauncherUnlockAnimationController asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ILauncherUnlockAnimationController.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILauncherUnlockAnimationController)) ? new Proxy(iBinder) : (ILauncherUnlockAnimationController) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ILauncherUnlockAnimationController.DESCRIPTOR);
            }
            switch (i) {
                case 1:
                    boolean z = parcel.readBoolean();
                    Rect rect = (Rect) parcel.readTypedObject(Rect.CREATOR);
                    int i3 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    prepareForUnlock(z, rect, i3);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    float f = parcel.readFloat();
                    boolean z2 = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    setUnlockAmount(f, z2);
                    return true;
                case 3:
                    boolean z3 = parcel.readBoolean();
                    long j = parcel.readLong();
                    long j2 = parcel.readLong();
                    parcel.enforceNoDataAvail();
                    playUnlockAnimation(z3, j, j2);
                    return true;
                case 4:
                    int i4 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setSmartspaceSelectedPage(i4);
                    return true;
                case 5:
                    int i5 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    setSmartspaceVisibility(i5);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    dispatchSmartspaceStateToSysui();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void dispatchSmartspaceStateToSysui();

    void playUnlockAnimation(boolean z, long j, long j2);

    void prepareForUnlock(boolean z, Rect rect, int i);

    void setSmartspaceSelectedPage(int i);

    void setSmartspaceVisibility(int i);

    void setUnlockAmount(float f, boolean z);
}
