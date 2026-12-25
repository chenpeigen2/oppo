package com.heytap.accessory.api;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.heytap.accessory.api.IOOBKAidlCallback;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IOOBKService extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.accessory.api.IOOBKService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IOOBKService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.accessory.api.IOOBKService
        public void registerOOBKListener(IOOBKAidlCallback iOOBKAidlCallback) {
        }

        @Override // com.heytap.accessory.api.IOOBKService
        public void sendOOBKNego(int i, byte[] bArr) {
        }

        @Override // com.heytap.accessory.api.IOOBKService
        public void setupOOBK(byte[] bArr) {
        }

        @Override // com.heytap.accessory.api.IOOBKService
        public void unregisterOOBKListener(IOOBKAidlCallback iOOBKAidlCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IOOBKService {
        static final int TRANSACTION_registerOOBKListener = 1;
        static final int TRANSACTION_sendOOBKNego = 3;
        static final int TRANSACTION_setupOOBK = 4;
        static final int TRANSACTION_unregisterOOBKListener = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IOOBKService {
            public static IOOBKService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOOBKService.DESCRIPTOR;
            }

            @Override // com.heytap.accessory.api.IOOBKService
            public void registerOOBKListener(IOOBKAidlCallback iOOBKAidlCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOOBKService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iOOBKAidlCallback != null ? iOOBKAidlCallback.asBinder() : null);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().registerOOBKListener(iOOBKAidlCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IOOBKService
            public void sendOOBKNego(int i, byte[] bArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOOBKService.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeByteArray(bArr);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendOOBKNego(i, bArr);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IOOBKService
            public void setupOOBK(byte[] bArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOOBKService.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().setupOOBK(bArr);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IOOBKService
            public void unregisterOOBKListener(IOOBKAidlCallback iOOBKAidlCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOOBKService.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iOOBKAidlCallback != null ? iOOBKAidlCallback.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    } else {
                        Stub.getDefaultImpl().unregisterOOBKListener(iOOBKAidlCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, IOOBKService.DESCRIPTOR);
        }

        public static IOOBKService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOOBKService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOOBKService)) ? new Proxy(iBinder) : (IOOBKService) iInterfaceQueryLocalInterface;
        }

        public static IOOBKService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IOOBKService iOOBKService) {
            if (Proxy.sDefaultImpl != null) {
                Path$$ExternalSyntheticBUOutline0.m$1("setDefaultImpl() called twice");
                return false;
            }
            if (iOOBKService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iOOBKService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IOOBKService.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                parcel.enforceInterface(IOOBKService.DESCRIPTOR);
                registerOOBKListener(IOOBKAidlCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(IOOBKService.DESCRIPTOR);
                unregisterOOBKListener(IOOBKAidlCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i == 3) {
                parcel.enforceInterface(IOOBKService.DESCRIPTOR);
                sendOOBKNego(parcel.readInt(), parcel.createByteArray());
                parcel2.writeNoException();
                return true;
            }
            if (i != 4) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel.enforceInterface(IOOBKService.DESCRIPTOR);
            setupOOBK(parcel.createByteArray());
            parcel2.writeNoException();
            return true;
        }
    }

    void registerOOBKListener(IOOBKAidlCallback iOOBKAidlCallback);

    void sendOOBKNego(int i, byte[] bArr);

    void setupOOBK(byte[] bArr);

    void unregisterOOBKListener(IOOBKAidlCallback iOOBKAidlCallback);
}
