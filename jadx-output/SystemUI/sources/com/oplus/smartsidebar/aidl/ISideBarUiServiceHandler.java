package com.oplus.smartsidebar.aidl;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.smartsidebar.aidl.ISystemUiHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISideBarUiServiceHandler extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.smartsidebar.aidl.ISideBarUiServiceHandler";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISideBarUiServiceHandler {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.smartsidebar.aidl.ISideBarUiServiceHandler
        public void registerSystemuiHandler(ISystemUiHandler iSystemUiHandler) {
        }

        @Override // com.oplus.smartsidebar.aidl.ISideBarUiServiceHandler
        public void toShowSideBar(Bundle bundle) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISideBarUiServiceHandler {
        static final int TRANSACTION_registerSystemuiHandler = 1;
        static final int TRANSACTION_toShowSideBar = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class Proxy implements ISideBarUiServiceHandler {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public final String getInterfaceDescriptor() {
                return ISideBarUiServiceHandler.DESCRIPTOR;
            }

            @Override // com.oplus.smartsidebar.aidl.ISideBarUiServiceHandler
            public void registerSystemuiHandler(ISystemUiHandler iSystemUiHandler) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISideBarUiServiceHandler.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iSystemUiHandler);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.smartsidebar.aidl.ISideBarUiServiceHandler
            public void toShowSideBar(Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain(asBinder());
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISideBarUiServiceHandler.DESCRIPTOR);
                    parcelObtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISideBarUiServiceHandler.DESCRIPTOR);
        }

        public static ISideBarUiServiceHandler asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISideBarUiServiceHandler.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISideBarUiServiceHandler)) ? new Proxy(iBinder) : (ISideBarUiServiceHandler) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISideBarUiServiceHandler.DESCRIPTOR);
            }
            if (i == 1) {
                ISystemUiHandler iSystemUiHandlerAsInterface = ISystemUiHandler.Stub.asInterface(parcel.readStrongBinder());
                parcel.enforceNoDataAvail();
                registerSystemuiHandler(iSystemUiHandlerAsInterface);
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                Bundle bundle = (Bundle) parcel.readTypedObject(Bundle.CREATOR);
                parcel.enforceNoDataAvail();
                toShowSideBar(bundle);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void registerSystemuiHandler(ISystemUiHandler iSystemUiHandler);

    void toShowSideBar(Bundle bundle);
}
