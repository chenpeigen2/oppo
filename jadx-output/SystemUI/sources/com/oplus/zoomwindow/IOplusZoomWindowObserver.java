package com.oplus.zoomwindow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IOplusZoomWindowObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.zoomwindow.IOplusZoomWindowObserver";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements IOplusZoomWindowObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onInputMethodChanged(boolean z) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowDied(String str) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOplusZoomWindowObserver {
        static final int TRANSACTION_onInputMethodChanged = 4;
        static final int TRANSACTION_onZoomWindowDied = 3;
        static final int TRANSACTION_onZoomWindowHide = 2;
        static final int TRANSACTION_onZoomWindowShow = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        class Proxy implements IOplusZoomWindowObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusZoomWindowObserver.DESCRIPTOR;
            }

            @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
            public void onInputMethodChanged(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomWindowObserver.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
            public void onZoomWindowDied(String str) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomWindowObserver.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
            public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomWindowObserver.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, oplusZoomWindowInfo, 0);
                    this.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
            public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOplusZoomWindowObserver.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, oplusZoomWindowInfo, 0);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOplusZoomWindowObserver.DESCRIPTOR);
        }

        public static IOplusZoomWindowObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOplusZoomWindowObserver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOplusZoomWindowObserver)) ? new Proxy(iBinder) : (IOplusZoomWindowObserver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOplusZoomWindowObserver.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOplusZoomWindowObserver.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onZoomWindowShow((OplusZoomWindowInfo) _Parcel.readTypedObject(parcel, OplusZoomWindowInfo.CREATOR));
            } else if (i == 2) {
                onZoomWindowHide((OplusZoomWindowInfo) _Parcel.readTypedObject(parcel, OplusZoomWindowInfo.CREATOR));
            } else if (i == 3) {
                onZoomWindowDied(parcel.readString());
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onInputMethodChanged(parcel.readInt() != 0);
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void onInputMethodChanged(boolean z);

    void onZoomWindowDied(String str);

    void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo);

    void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo);
}
