package com.oplus.sysuiinlineview;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.KeyEvent;
import android.view.SurfaceControlViewHost;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISysUiInlineCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.sysuiinlineview.ISysUiInlineCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements ISysUiInlineCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
        public void onInlineViewCreate(SurfaceControlViewHost.SurfacePackage surfacePackage) {
        }

        @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
        public void onInlineViewKeyEvent(int i, KeyEvent keyEvent) {
        }

        @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
        public void onInlineViewRequest(Bundle bundle) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class Stub extends Binder implements ISysUiInlineCallback {
        static final int TRANSACTION_onInlineViewCreate = 1;
        static final int TRANSACTION_onInlineViewKeyEvent = 2;
        static final int TRANSACTION_onInlineViewRequest = 3;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        class Proxy implements ISysUiInlineCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISysUiInlineCallback.DESCRIPTOR;
            }

            @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
            public void onInlineViewCreate(SurfaceControlViewHost.SurfacePackage surfacePackage) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISysUiInlineCallback.DESCRIPTOR);
                    if (surfacePackage != null) {
                        parcelObtain.writeInt(1);
                        surfacePackage.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
            public void onInlineViewKeyEvent(int i, KeyEvent keyEvent) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISysUiInlineCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (keyEvent != null) {
                        parcelObtain.writeInt(1);
                        keyEvent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.sysuiinlineview.ISysUiInlineCallback
            public void onInlineViewRequest(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISysUiInlineCallback.DESCRIPTOR);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISysUiInlineCallback.DESCRIPTOR);
        }

        public static ISysUiInlineCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISysUiInlineCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISysUiInlineCallback)) ? new Proxy(iBinder) : (ISysUiInlineCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISysUiInlineCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISysUiInlineCallback.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onInlineViewCreate((SurfaceControlViewHost.SurfacePackage) (parcel.readInt() != 0 ? SurfaceControlViewHost.SurfacePackage.CREATOR.createFromParcel(parcel) : null));
                return true;
            }
            if (i == 2) {
                onInlineViewKeyEvent(parcel.readInt(), (KeyEvent) (parcel.readInt() != 0 ? KeyEvent.CREATOR.createFromParcel(parcel) : null));
                return true;
            }
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onInlineViewRequest((Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            return true;
        }
    }

    void onInlineViewCreate(SurfaceControlViewHost.SurfacePackage surfacePackage);

    void onInlineViewKeyEvent(int i, KeyEvent keyEvent);

    void onInlineViewRequest(Bundle bundle);
}
