package com.felicanetworks.felica;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.felicanetworks.felica.IFelicaAdapterExtra;
import com.felicanetworks.felica.IFelicaRf;
import com.felicanetworks.felica.IFelicaSe;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface IFelicaAdapter extends IInterface {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IFelicaAdapter {
        private static final String DESCRIPTOR = "com.felicanetworks.felica.IFelicaAdapter";
        static final int TRANSACTION_getFelicaAdapterExtraInterface = 3;
        static final int TRANSACTION_getFelicaRfInterface = 2;
        static final int TRANSACTION_getFelicaSeInterface = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IFelicaAdapter {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.felicanetworks.felica.IFelicaAdapter
            public IFelicaAdapterExtra getFelicaAdapterExtraInterface(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IFelicaAdapterExtra.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.felicanetworks.felica.IFelicaAdapter
            public IFelicaRf getFelicaRfInterface(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IFelicaRf.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.felicanetworks.felica.IFelicaAdapter
            public IFelicaSe getFelicaSeInterface(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IFelicaSe.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IFelicaAdapter asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFelicaAdapter)) ? new Proxy(iBinder) : (IFelicaAdapter) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                IFelicaSe felicaSeInterface = getFelicaSeInterface(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(felicaSeInterface != null ? felicaSeInterface.asBinder() : null);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                IFelicaRf felicaRfInterface = getFelicaRfInterface(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongBinder(felicaRfInterface != null ? felicaRfInterface.asBinder() : null);
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            IFelicaAdapterExtra felicaAdapterExtraInterface = getFelicaAdapterExtraInterface(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeStrongBinder(felicaAdapterExtraInterface != null ? felicaAdapterExtraInterface.asBinder() : null);
            return true;
        }
    }

    IFelicaAdapterExtra getFelicaAdapterExtraInterface(String str);

    IFelicaRf getFelicaRfInterface(String str);

    IFelicaSe getFelicaSeInterface(String str);
}
