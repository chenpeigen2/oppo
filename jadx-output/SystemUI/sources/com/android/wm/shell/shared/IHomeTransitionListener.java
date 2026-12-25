package com.android.wm.shell.shared;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.InsetsState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IHomeTransitionListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.wm.shell.shared.IHomeTransitionListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IHomeTransitionListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.wm.shell.shared.IHomeTransitionListener
        public void onDisplayInsetsChanged(InsetsState insetsState) {
        }

        @Override // com.android.wm.shell.shared.IHomeTransitionListener
        public void onHomeVisibilityChanged(boolean z, boolean z2, boolean z3) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IHomeTransitionListener {
        static final int TRANSACTION_onDisplayInsetsChanged = 2;
        static final int TRANSACTION_onHomeVisibilityChanged = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IHomeTransitionListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IHomeTransitionListener.DESCRIPTOR;
            }

            @Override // com.android.wm.shell.shared.IHomeTransitionListener
            public void onDisplayInsetsChanged(InsetsState insetsState) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IHomeTransitionListener.DESCRIPTOR);
                    parcelObtain.writeTypedObject(insetsState, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.wm.shell.shared.IHomeTransitionListener
            public void onHomeVisibilityChanged(boolean z, boolean z2, boolean z3) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IHomeTransitionListener.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeBoolean(z3);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IHomeTransitionListener.DESCRIPTOR);
        }

        public static IHomeTransitionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IHomeTransitionListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHomeTransitionListener)) ? new Proxy(iBinder) : (IHomeTransitionListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IHomeTransitionListener.DESCRIPTOR);
            }
            if (i == 1) {
                boolean z = parcel.readBoolean();
                boolean z2 = parcel.readBoolean();
                boolean z3 = parcel.readBoolean();
                parcel.enforceNoDataAvail();
                onHomeVisibilityChanged(z, z2, z3);
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                InsetsState insetsState = (InsetsState) parcel.readTypedObject(InsetsState.CREATOR);
                parcel.enforceNoDataAvail();
                onDisplayInsetsChanged(insetsState);
            }
            return true;
        }
    }

    void onDisplayInsetsChanged(InsetsState insetsState);

    void onHomeVisibilityChanged(boolean z, boolean z2, boolean z3);
}
