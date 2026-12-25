package com.oplusos.wallpaperserver;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplusos.wallpaperserver.ITaskCallBack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDyWallpaperProxy extends IInterface {
    public static final String DESCRIPTOR = "com.oplusos.wallpaperserver.IDyWallpaperProxy";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements IDyWallpaperProxy {
        @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
        public void aodVisibilityChangeFinished() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
        public void register(ITaskCallBack iTaskCallBack) {
        }

        @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
        public void unregister(ITaskCallBack iTaskCallBack) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IDyWallpaperProxy {
        static final int TRANSACTION_aodVisibilityChangeFinished = 3;
        static final int TRANSACTION_register = 1;
        static final int TRANSACTION_unregister = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        final class Proxy implements IDyWallpaperProxy {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
            public void aodVisibilityChangeFinished() {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDyWallpaperProxy.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return IDyWallpaperProxy.DESCRIPTOR;
            }

            @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
            public void register(ITaskCallBack iTaskCallBack) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDyWallpaperProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iTaskCallBack);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
            public void unregister(ITaskCallBack iTaskCallBack) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDyWallpaperProxy.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iTaskCallBack);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDyWallpaperProxy.DESCRIPTOR);
        }

        public static IDyWallpaperProxy asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDyWallpaperProxy.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDyWallpaperProxy)) ? new Proxy(iBinder) : (IDyWallpaperProxy) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDyWallpaperProxy.DESCRIPTOR);
            }
            if (i == 1) {
                ITaskCallBack iTaskCallBackAsInterface = ITaskCallBack.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                register(iTaskCallBackAsInterface);
                parcel2.writeNoException();
            } else if (i == 2) {
                ITaskCallBack iTaskCallBackAsInterface2 = ITaskCallBack.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                unregister(iTaskCallBackAsInterface2);
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                aodVisibilityChangeFinished();
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void aodVisibilityChangeFinished();

    void register(ITaskCallBack iTaskCallBack);

    void unregister(ITaskCallBack iTaskCallBack);
}
