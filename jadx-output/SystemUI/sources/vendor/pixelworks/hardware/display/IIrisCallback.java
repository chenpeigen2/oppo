package vendor.pixelworks.hardware.display;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IIrisCallback extends IInterface {
    public static final String DESCRIPTOR = "vendor$pixelworks$hardware$display$IIrisCallback".replace('$', '.');
    public static final String HASH = "2ed43099f6182037b92810fc501bddd223a0f0b5";
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IIrisCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public String getInterfaceHash() {
            return "";
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public int onCalibratePatternChanged(long j, int i) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public ContentSamples onContentSamplingRequested(long j, int i, long j2) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public void onDisplayPowerChanged(long j, int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public void onFeatureChanged(int i, int[] iArr) {
        }

        @Override // vendor.pixelworks.hardware.display.IIrisCallback
        public void onRefreshRequested(long j) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IIrisCallback {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_onCalibratePatternChanged = 3;
        static final int TRANSACTION_onContentSamplingRequested = 5;
        static final int TRANSACTION_onDisplayPowerChanged = 4;
        static final int TRANSACTION_onFeatureChanged = 1;
        static final int TRANSACTION_onRefreshRequested = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IIrisCallback {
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

            public String getInterfaceDescriptor() {
                return IIrisCallback.DESCRIPTOR;
            }

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public synchronized String getInterfaceHash() {
                try {
                    if ("-1".equals(this.mCachedHash)) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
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

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public int getInterfaceVersion() {
                if (this.mCachedVersion == -1) {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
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

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public int onCalibratePatternChanged(long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onCalibratePatternChanged is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public ContentSamples onContentSamplingRequested(long j, int i, long j2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onContentSamplingRequested is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return (ContentSamples) parcelObtain2.readTypedObject(ContentSamples.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public void onDisplayPowerChanged(long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onDisplayPowerChanged is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public void onFeatureChanged(int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onFeatureChanged is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIrisCallback
            public void onRefreshRequested(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIrisCallback.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method onRefreshRequested is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            markVintfStability();
            attachInterface(this, IIrisCallback.DESCRIPTOR);
        }

        public static IIrisCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IIrisCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IIrisCallback)) ? new Proxy(iBinder) : (IIrisCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = IIrisCallback.DESCRIPTOR;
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
                        int i3 = parcel.readInt();
                        int[] iArrCreateIntArray = parcel.createIntArray();
                        parcel.enforceNoDataAvail();
                        onFeatureChanged(i3, iArrCreateIntArray);
                        parcel2.writeNoException();
                    } else if (i == 2) {
                        long j = parcel.readLong();
                        parcel.enforceNoDataAvail();
                        onRefreshRequested(j);
                        parcel2.writeNoException();
                    } else if (i == 3) {
                        long j2 = parcel.readLong();
                        int i4 = parcel.readInt();
                        parcel.enforceNoDataAvail();
                        int iOnCalibratePatternChanged = onCalibratePatternChanged(j2, i4);
                        parcel2.writeNoException();
                        parcel2.writeInt(iOnCalibratePatternChanged);
                    } else if (i == 4) {
                        long j3 = parcel.readLong();
                        int i5 = parcel.readInt();
                        parcel.enforceNoDataAvail();
                        onDisplayPowerChanged(j3, i5);
                        parcel2.writeNoException();
                    } else {
                        if (i != 5) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        long j4 = parcel.readLong();
                        int i6 = parcel.readInt();
                        long j5 = parcel.readLong();
                        parcel.enforceNoDataAvail();
                        ContentSamples contentSamplesOnContentSamplingRequested = onContentSamplingRequested(j4, i6, j5);
                        parcel2.writeNoException();
                        parcel2.writeTypedObject(contentSamplesOnContentSamplingRequested, 1);
                    }
                    return true;
            }
        }
    }

    String getInterfaceHash();

    int getInterfaceVersion();

    int onCalibratePatternChanged(long j, int i);

    ContentSamples onContentSamplingRequested(long j, int i, long j2);

    void onDisplayPowerChanged(long j, int i);

    void onFeatureChanged(int i, int[] iArr);

    void onRefreshRequested(long j);
}
