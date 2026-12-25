package com.android.systemui.unfold.progress;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.unfold.progress.IUnfoldTransitionListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IUnfoldAnimation extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.unfold.progress.IUnfoldAnimation";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IUnfoldAnimation {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.unfold.progress.IUnfoldAnimation
        public void setListener(IUnfoldTransitionListener iUnfoldTransitionListener) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IUnfoldAnimation {
        static final int TRANSACTION_setListener = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IUnfoldAnimation {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IUnfoldAnimation.DESCRIPTOR;
            }

            @Override // com.android.systemui.unfold.progress.IUnfoldAnimation
            public void setListener(IUnfoldTransitionListener iUnfoldTransitionListener) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IUnfoldAnimation.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iUnfoldTransitionListener);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IUnfoldAnimation.DESCRIPTOR);
        }

        public static IUnfoldAnimation asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IUnfoldAnimation.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUnfoldAnimation)) ? new Proxy(iBinder) : (IUnfoldAnimation) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IUnfoldAnimation.DESCRIPTOR);
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            IUnfoldTransitionListener iUnfoldTransitionListenerAsInterface = IUnfoldTransitionListener.Stub.asInterface(parcel.readStrongBinder());
            parcel.enforceNoDataAvail();
            setListener(iUnfoldTransitionListenerAsInterface);
            return true;
        }
    }

    void setListener(IUnfoldTransitionListener iUnfoldTransitionListener);
}
