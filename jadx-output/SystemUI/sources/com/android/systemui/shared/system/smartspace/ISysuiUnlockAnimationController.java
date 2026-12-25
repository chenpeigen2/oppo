package com.android.systemui.shared.system.smartspace;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ISysuiUnlockAnimationController extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public class Default implements ISysuiUnlockAnimationController {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
        public void onLauncherSmartspaceStateUpdated(SmartspaceState smartspaceState) {
        }

        @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
        public void setLauncherUnlockController(String str, ILauncherUnlockAnimationController iLauncherUnlockAnimationController) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISysuiUnlockAnimationController {
        static final int TRANSACTION_onLauncherSmartspaceStateUpdated = 2;
        static final int TRANSACTION_setLauncherUnlockController = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        final class Proxy implements ISysuiUnlockAnimationController {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return ISysuiUnlockAnimationController.DESCRIPTOR;
            }

            @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
            public void onLauncherSmartspaceStateUpdated(SmartspaceState smartspaceState) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISysuiUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeTypedObject(smartspaceState, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController
            public void setLauncherUnlockController(String str, ILauncherUnlockAnimationController iLauncherUnlockAnimationController) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(ISysuiUnlockAnimationController.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iLauncherUnlockAnimationController);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISysuiUnlockAnimationController.DESCRIPTOR);
        }

        public static ISysuiUnlockAnimationController asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISysuiUnlockAnimationController.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISysuiUnlockAnimationController)) ? new Proxy(iBinder) : (ISysuiUnlockAnimationController) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISysuiUnlockAnimationController.DESCRIPTOR);
            }
            if (i == 1) {
                String string = parcel.readString();
                ILauncherUnlockAnimationController iLauncherUnlockAnimationControllerAsInterface = ILauncherUnlockAnimationController.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                setLauncherUnlockController(string, iLauncherUnlockAnimationControllerAsInterface);
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                SmartspaceState smartspaceState = (SmartspaceState) parcel.readTypedObject(SmartspaceState.CREATOR);
                parcel.enforceNoDataAvail();
                onLauncherSmartspaceStateUpdated(smartspaceState);
            }
            return true;
        }
    }

    void onLauncherSmartspaceStateUpdated(SmartspaceState smartspaceState);

    void setLauncherUnlockController(String str, ILauncherUnlockAnimationController iLauncherUnlockAnimationController);
}
