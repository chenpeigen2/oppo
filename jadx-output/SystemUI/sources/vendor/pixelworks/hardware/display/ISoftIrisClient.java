package vendor.pixelworks.hardware.display;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ISoftIrisClient extends IInterface {
    public static final String DESCRIPTOR = "vendor$pixelworks$hardware$display$ISoftIrisClient".replace('$', '.');
    public static final String HASH = "2ed43099f6182037b92810fc501bddd223a0f0b5";
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements ISoftIrisClient {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
        public int[] getConfig(long j, int i, int[] iArr) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
        public String getInterfaceHash() {
            return "";
        }

        @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
        public String setBatchConfig(int i, String str) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
        public int setConfig(long j, int i, int[] iArr) {
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements ISoftIrisClient {
        static final int TRANSACTION_getConfig = 2;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_setBatchConfig = 3;
        static final int TRANSACTION_setConfig = 1;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements ISoftIrisClient {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
            public int[] getConfig(long j, int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISoftIrisClient.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getConfig is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISoftIrisClient.DESCRIPTOR;
            }

            @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
            public synchronized String getInterfaceHash() {
                try {
                    if ("-1".equals(this.mCachedHash)) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(ISoftIrisClient.DESCRIPTOR);
                            this.mRemote.transact(Stub.TRANSACTION_getInterfaceHash, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            this.mCachedHash = parcelObtain2.readString();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } catch (Throwable th) {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
                return this.mCachedHash;
            }

            @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
            public int getInterfaceVersion() {
                if (this.mCachedVersion == -1) {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(ISoftIrisClient.DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceVersion, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        this.mCachedVersion = parcelObtain2.readInt();
                    } finally {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
            public String setBatchConfig(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISoftIrisClient.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setBatchConfig is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.ISoftIrisClient
            public int setConfig(long j, int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISoftIrisClient.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setConfig is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            markVintfStability();
            attachInterface(this, ISoftIrisClient.DESCRIPTOR);
        }

        public static ISoftIrisClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISoftIrisClient.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISoftIrisClient)) ? new Proxy(iBinder) : (ISoftIrisClient) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = ISoftIrisClient.DESCRIPTOR;
            if (i >= 1 && i <= TRANSACTION_getInterfaceVersion) {
                parcel.enforceInterface(str);
            }
            switch (i) {
                case TRANSACTION_getInterfaceHash /* 16777214 */:
                    parcel2.writeNoException();
                    parcel2.writeString(getInterfaceHash());
                    return true;
                case TRANSACTION_getInterfaceVersion /* 16777215 */:
                    parcel2.writeNoException();
                    parcel2.writeInt(getInterfaceVersion());
                    return true;
                case 1598968902:
                    parcel2.writeString(str);
                    return true;
                default:
                    if (i == 1) {
                        long j = parcel.readLong();
                        int i3 = parcel.readInt();
                        int[] iArrCreateIntArray = parcel.createIntArray();
                        parcel.enforceNoDataAvail();
                        int config = setConfig(j, i3, iArrCreateIntArray);
                        parcel2.writeNoException();
                        parcel2.writeInt(config);
                    } else if (i == 2) {
                        long j2 = parcel.readLong();
                        int i4 = parcel.readInt();
                        int[] iArrCreateIntArray2 = parcel.createIntArray();
                        parcel.enforceNoDataAvail();
                        int[] config2 = getConfig(j2, i4, iArrCreateIntArray2);
                        parcel2.writeNoException();
                        parcel2.writeIntArray(config2);
                    } else {
                        if (i != 3) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        int i5 = parcel.readInt();
                        String string = parcel.readString();
                        parcel.enforceNoDataAvail();
                        String batchConfig = setBatchConfig(i5, string);
                        parcel2.writeNoException();
                        parcel2.writeString(batchConfig);
                    }
                    return true;
            }
        }
    }

    int[] getConfig(long j, int i, int[] iArr);

    String getInterfaceHash();

    int getInterfaceVersion();

    String setBatchConfig(int i, String str);

    int setConfig(long j, int i, int[] iArr);
}
