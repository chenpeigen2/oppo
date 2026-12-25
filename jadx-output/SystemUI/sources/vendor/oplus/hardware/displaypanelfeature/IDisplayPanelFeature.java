package vendor.oplus.hardware.displaypanelfeature;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IDisplayPanelFeature extends IInterface {
    public static final String DESCRIPTOR = "vendor$oplus$hardware$displaypanelfeature$IDisplayPanelFeature".replace('$', '.');
    public static final String HASH = "86d5512f98a34fe15c70d7bb459d3f7e853bcde3";
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class Default implements IDisplayPanelFeature {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
        public int getDisplayPanelFeatureValue(int i, int[] iArr) {
            return 0;
        }

        @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
        public int getDisplayPanelInfo(int i, String[] strArr) {
            return 0;
        }

        @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
        public String getInterfaceHash() {
            return "";
        }

        @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
        public int setDisplayPanelFeatureValue(int i, int[] iArr) {
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public abstract class Stub extends Binder implements IDisplayPanelFeature {
        static final int TRANSACTION_getDisplayPanelFeatureValue = 1;
        static final int TRANSACTION_getDisplayPanelInfo = 3;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_setDisplayPanelFeatureValue = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IDisplayPanelFeature {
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

            @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
            public int getDisplayPanelFeatureValue(int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDisplayPanelFeature.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (iArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(iArr.length);
                    }
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getDisplayPanelFeatureValue is unimplemented.");
                    }
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    parcelObtain2.readIntArray(iArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i2;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
            public int getDisplayPanelInfo(int i, String[] strArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDisplayPanelFeature.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (strArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(strArr.length);
                    }
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getDisplayPanelInfo is unimplemented.");
                    }
                    parcelObtain2.readException();
                    int i2 = parcelObtain2.readInt();
                    parcelObtain2.readStringArray(strArr);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i2;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return IDisplayPanelFeature.DESCRIPTOR;
            }

            @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
            public synchronized String getInterfaceHash() {
                try {
                    if ("-1".equals(this.mCachedHash)) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(IDisplayPanelFeature.DESCRIPTOR);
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

            @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
            public int getInterfaceVersion() {
                if (this.mCachedVersion == -1) {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(IDisplayPanelFeature.DESCRIPTOR);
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

            @Override // vendor.oplus.hardware.displaypanelfeature.IDisplayPanelFeature
            public int setDisplayPanelFeatureValue(int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDisplayPanelFeature.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setDisplayPanelFeatureValue is unimplemented.");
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
            attachInterface(this, IDisplayPanelFeature.DESCRIPTOR);
        }

        public static IDisplayPanelFeature asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDisplayPanelFeature.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDisplayPanelFeature)) ? new Proxy(iBinder) : (IDisplayPanelFeature) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = IDisplayPanelFeature.DESCRIPTOR;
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
                        int i4 = parcel.readInt();
                        int[] iArr = i4 >= 0 ? new int[i4] : null;
                        parcel.enforceNoDataAvail();
                        int displayPanelFeatureValue = getDisplayPanelFeatureValue(i3, iArr);
                        parcel2.writeNoException();
                        parcel2.writeInt(displayPanelFeatureValue);
                        parcel2.writeIntArray(iArr);
                    } else if (i == 2) {
                        int i5 = parcel.readInt();
                        int[] iArrCreateIntArray = parcel.createIntArray();
                        parcel.enforceNoDataAvail();
                        int displayPanelFeatureValue2 = setDisplayPanelFeatureValue(i5, iArrCreateIntArray);
                        parcel2.writeNoException();
                        parcel2.writeInt(displayPanelFeatureValue2);
                    } else {
                        if (i != 3) {
                            return super.onTransact(i, parcel, parcel2, i2);
                        }
                        int i6 = parcel.readInt();
                        int i7 = parcel.readInt();
                        String[] strArr = i7 >= 0 ? new String[i7] : null;
                        parcel.enforceNoDataAvail();
                        int displayPanelInfo = getDisplayPanelInfo(i6, strArr);
                        parcel2.writeNoException();
                        parcel2.writeInt(displayPanelInfo);
                        parcel2.writeStringArray(strArr);
                    }
                    return true;
            }
        }
    }

    int getDisplayPanelFeatureValue(int i, int[] iArr);

    int getDisplayPanelInfo(int i, String[] strArr);

    String getInterfaceHash();

    int getInterfaceVersion();

    int setDisplayPanelFeatureValue(int i, int[] iArr);
}
