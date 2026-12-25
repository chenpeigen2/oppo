package com.android.systemui.unfold.progress;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IUnfoldTransitionListener extends IInterface {
    public static final String DESCRIPTOR = "com.android.systemui.unfold.progress.IUnfoldTransitionListener";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IUnfoldTransitionListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
        public void onTransitionFinished() {
        }

        @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
        public void onTransitionProgress(float f) {
        }

        @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
        public void onTransitionStarted() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IUnfoldTransitionListener {
        static final int TRANSACTION_onTransitionFinished = 4;
        static final int TRANSACTION_onTransitionProgress = 3;
        static final int TRANSACTION_onTransitionStarted = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements IUnfoldTransitionListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IUnfoldTransitionListener.DESCRIPTOR;
            }

            @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
            public void onTransitionFinished() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IUnfoldTransitionListener.DESCRIPTOR);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
            public void onTransitionProgress(float f) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IUnfoldTransitionListener.DESCRIPTOR);
                    parcelObtain.writeFloat(f);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.android.systemui.unfold.progress.IUnfoldTransitionListener
            public void onTransitionStarted() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                try {
                    parcelObtain.writeInterfaceToken(IUnfoldTransitionListener.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IUnfoldTransitionListener.DESCRIPTOR);
        }

        public static IUnfoldTransitionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IUnfoldTransitionListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUnfoldTransitionListener)) ? new Proxy(iBinder) : (IUnfoldTransitionListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IUnfoldTransitionListener.DESCRIPTOR);
            }
            if (i == 2) {
                onTransitionStarted();
            } else if (i == 3) {
                float f = parcel.readFloat();
                parcel.enforceNoDataAvail();
                onTransitionProgress(f);
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onTransitionFinished();
            }
            return true;
        }
    }

    void onTransitionFinished();

    void onTransitionProgress(float f);

    void onTransitionStarted();
}
