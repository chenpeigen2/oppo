package vendor.pixelworks.hardware.display;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import vendor.pixelworks.hardware.display.IIrisCallback;
import vendor.pixelworks.hardware.display.ISoftIrisClient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IIris extends IInterface {
    public static final String DESCRIPTOR = "vendor$pixelworks$hardware$display$IIris".replace('$', '.');
    public static final String HASH = "2ed43099f6182037b92810fc501bddd223a0f0b5";
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Default implements IIris {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void buildLayerStack(long j, LayerStack layerStack) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void changeLayerType(long j, long j2) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int commitLayerStack(long j, int i) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void configureIrisHdrMode(int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int configureIrisMaxcll(int i) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void createLayer(long j, long j2) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void destroyLayer(long j, long j2) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void enableSecondaryDisplay(boolean z) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public IrisFixedConfig getCurrentConfig(long j) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public String getDumpString(long j) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public String getInterfaceHash() {
            return "";
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public LutData getLayerToneMappingLut(long j, int i) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int getOsdStatus(int i) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int handleDisplayEvent(long j, int i, int i2) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void initialize(DisplayConfigVariableInfo displayConfigVariableInfo) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public String irisConfigureBatch(int i, String str) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int irisConfigureBuffer(int i, long j, ParcelFileDescriptor parcelFileDescriptor, int i2) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int[] irisConfigureGet(int i, int[] iArr) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int irisConfigureSet(int i, int[] iArr) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public byte[] panelReadWrite(boolean z, int i, int i2, boolean z2, byte[] bArr, int i3) {
            return null;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int present(long j) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int presentDisplay(long j) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void registerCallback(long j, IIrisCallback iIrisCallback) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void registerSoftIrisClient(long j, ISoftIrisClient iSoftIrisClient) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void reportDualChannelStatus(int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setActiveConfig(long j, DisplayConfigVariableInfo displayConfigVariableInfo) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setClientTarget(long j, int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int setColorModeWithRenderIntent(long j, int i, int i2) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int setColorTransform(float[] fArr) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setDisplayConnected(long j, boolean z) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerBuffer(long j, long j2, BufferInfo bufferInfo) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerCompositionType(long j, long j2, int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerDisplayFrame(long j, long j2, HwcRect hwcRect) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerProperty(long j, int i, long j2) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerSetEmpty(long j, boolean z) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerSourceCrop(long j, long j2, HwcRect hwcRect) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerTransform(long j, long j2, int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public void setLayerZOrder(long j, long j2, int i) {
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int setOsdAutoRefresh(int i) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int setPowerMode(long j, int i, boolean z, boolean z2) {
            return 0;
        }

        @Override // vendor.pixelworks.hardware.display.IIris
        public int[] updateDisplayBrightness(long j, int i, int[] iArr) {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends Binder implements IIris {
        static final int TRANSACTION_buildLayerStack = 1;
        static final int TRANSACTION_changeLayerType = 2;
        static final int TRANSACTION_commitLayerStack = 3;
        static final int TRANSACTION_configureIrisHdrMode = 40;
        static final int TRANSACTION_configureIrisMaxcll = 4;
        static final int TRANSACTION_createLayer = 5;
        static final int TRANSACTION_destroyLayer = 6;
        static final int TRANSACTION_enableSecondaryDisplay = 7;
        static final int TRANSACTION_getCurrentConfig = 8;
        static final int TRANSACTION_getDumpString = 9;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_getLayerToneMappingLut = 10;
        static final int TRANSACTION_getOsdStatus = 11;
        static final int TRANSACTION_handleDisplayEvent = 12;
        static final int TRANSACTION_initialize = 13;
        static final int TRANSACTION_irisConfigureBatch = 14;
        static final int TRANSACTION_irisConfigureBuffer = 15;
        static final int TRANSACTION_irisConfigureGet = 16;
        static final int TRANSACTION_irisConfigureSet = 17;
        static final int TRANSACTION_panelReadWrite = 18;
        static final int TRANSACTION_present = 19;
        static final int TRANSACTION_presentDisplay = 20;
        static final int TRANSACTION_registerCallback = 21;
        static final int TRANSACTION_registerSoftIrisClient = 22;
        static final int TRANSACTION_reportDualChannelStatus = 23;
        static final int TRANSACTION_setActiveConfig = 24;
        static final int TRANSACTION_setClientTarget = 25;
        static final int TRANSACTION_setColorModeWithRenderIntent = 26;
        static final int TRANSACTION_setColorTransform = 39;
        static final int TRANSACTION_setDisplayConnected = 27;
        static final int TRANSACTION_setLayerBuffer = 28;
        static final int TRANSACTION_setLayerCompositionType = 29;
        static final int TRANSACTION_setLayerDisplayFrame = 30;
        static final int TRANSACTION_setLayerProperty = 31;
        static final int TRANSACTION_setLayerSetEmpty = 32;
        static final int TRANSACTION_setLayerSourceCrop = 33;
        static final int TRANSACTION_setLayerTransform = 34;
        static final int TRANSACTION_setLayerZOrder = 35;
        static final int TRANSACTION_setOsdAutoRefresh = 36;
        static final int TRANSACTION_setPowerMode = 37;
        static final int TRANSACTION_updateDisplayBrightness = 38;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class Proxy implements IIris {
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

            @Override // vendor.pixelworks.hardware.display.IIris
            public void buildLayerStack(long j, LayerStack layerStack) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeTypedObject(layerStack, 0);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method buildLayerStack is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void changeLayerType(long j, long j2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method changeLayerType is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int commitLayerStack(long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method commitLayerStack is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void configureIrisHdrMode(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(40, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method configureIrisHdrMode is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int configureIrisMaxcll(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method configureIrisMaxcll is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void createLayer(long j, long j2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method createLayer is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void destroyLayer(long j, long j2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method destroyLayer is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void enableSecondaryDisplay(boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method enableSecondaryDisplay is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public IrisFixedConfig getCurrentConfig(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getCurrentConfig is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return (IrisFixedConfig) parcelObtain2.readTypedObject(IrisFixedConfig.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public String getDumpString(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getDumpString is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IIris.DESCRIPTOR;
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public synchronized String getInterfaceHash() {
                try {
                    if ("-1".equals(this.mCachedHash)) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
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

            @Override // vendor.pixelworks.hardware.display.IIris
            public int getInterfaceVersion() {
                if (this.mCachedVersion == -1) {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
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

            @Override // vendor.pixelworks.hardware.display.IIris
            public LutData getLayerToneMappingLut(long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getLayerToneMappingLut is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return (LutData) parcelObtain2.readTypedObject(LutData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int getOsdStatus(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method getOsdStatus is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int handleDisplayEvent(long j, int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method handleDisplayEvent is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void initialize(DisplayConfigVariableInfo displayConfigVariableInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeTypedObject(displayConfigVariableInfo, 0);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method initialize is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public String irisConfigureBatch(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method irisConfigureBatch is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int irisConfigureBuffer(int i, long j, ParcelFileDescriptor parcelFileDescriptor, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeTypedObject(parcelFileDescriptor, 0);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method irisConfigureBuffer is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int[] irisConfigureGet(int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(16, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method irisConfigureGet is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int irisConfigureSet(int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(17, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method irisConfigureSet is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public byte[] panelReadWrite(boolean z, int i, int i2, boolean z2, byte[] bArr, int i3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeBoolean(z2);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i3);
                    if (!this.mRemote.transact(18, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method panelReadWrite is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int present(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(19, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method present is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int presentDisplay(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(20, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method presentDisplay is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void registerCallback(long j, IIrisCallback iIrisCallback) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeStrongInterface(iIrisCallback);
                    if (!this.mRemote.transact(21, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method registerCallback is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void registerSoftIrisClient(long j, ISoftIrisClient iSoftIrisClient) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeStrongInterface(iSoftIrisClient);
                    if (!this.mRemote.transact(22, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method registerSoftIrisClient is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void reportDualChannelStatus(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(23, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method reportDualChannelStatus is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setActiveConfig(long j, DisplayConfigVariableInfo displayConfigVariableInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeTypedObject(displayConfigVariableInfo, 0);
                    if (!this.mRemote.transact(24, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setActiveConfig is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setClientTarget(long j, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(25, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setClientTarget is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int setColorModeWithRenderIntent(long j, int i, int i2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(26, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setColorModeWithRenderIntent is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int setColorTransform(float[] fArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeFloatArray(fArr);
                    if (!this.mRemote.transact(39, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setColorTransform is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setDisplayConnected(long j, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeBoolean(z);
                    if (!this.mRemote.transact(27, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setDisplayConnected is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerBuffer(long j, long j2, BufferInfo bufferInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeTypedObject(bufferInfo, 0);
                    if (!this.mRemote.transact(28, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerBuffer is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerCompositionType(long j, long j2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(29, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerCompositionType is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerDisplayFrame(long j, long j2, HwcRect hwcRect) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeTypedObject(hwcRect, 0);
                    if (!this.mRemote.transact(30, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerDisplayFrame is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerProperty(long j, int i, long j2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j2);
                    if (!this.mRemote.transact(31, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerProperty is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerSetEmpty(long j, boolean z) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeBoolean(z);
                    if (!this.mRemote.transact(32, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerSetEmpty is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerSourceCrop(long j, long j2, HwcRect hwcRect) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeTypedObject(hwcRect, 0);
                    if (!this.mRemote.transact(33, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerSourceCrop is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerTransform(long j, long j2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(34, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerTransform is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public void setLayerZOrder(long j, long j2, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(35, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setLayerZOrder is unimplemented.");
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int setOsdAutoRefresh(int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(36, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setOsdAutoRefresh is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int setPowerMode(long j, int i, boolean z, boolean z2) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeBoolean(z);
                    parcelObtain.writeBoolean(z2);
                    if (!this.mRemote.transact(37, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method setPowerMode is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // vendor.pixelworks.hardware.display.IIris
            public int[] updateDisplayBrightness(long j, int i, int[] iArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IIris.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    if (!this.mRemote.transact(38, parcelObtain, parcelObtain2, 0)) {
                        throw new RemoteException("Method updateDisplayBrightness is unimplemented.");
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            markVintfStability();
            attachInterface(this, IIris.DESCRIPTOR);
        }

        public static IIris asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IIris.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IIris)) ? new Proxy(iBinder) : (IIris) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = IIris.DESCRIPTOR;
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
                    switch (i) {
                        case 1:
                            long j = parcel.readLong();
                            LayerStack layerStack = (LayerStack) parcel.readTypedObject(LayerStack.CREATOR);
                            parcel.enforceNoDataAvail();
                            buildLayerStack(j, layerStack);
                            parcel2.writeNoException();
                            return true;
                        case 2:
                            long j2 = parcel.readLong();
                            long j3 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            changeLayerType(j2, j3);
                            parcel2.writeNoException();
                            return true;
                        case 3:
                            long j4 = parcel.readLong();
                            int i3 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int iCommitLayerStack = commitLayerStack(j4, i3);
                            parcel2.writeNoException();
                            parcel2.writeInt(iCommitLayerStack);
                            return true;
                        case 4:
                            int i4 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int iConfigureIrisMaxcll = configureIrisMaxcll(i4);
                            parcel2.writeNoException();
                            parcel2.writeInt(iConfigureIrisMaxcll);
                            return true;
                        case 5:
                            long j5 = parcel.readLong();
                            long j6 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            createLayer(j5, j6);
                            parcel2.writeNoException();
                            return true;
                        case 6:
                            long j7 = parcel.readLong();
                            long j8 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            destroyLayer(j7, j8);
                            parcel2.writeNoException();
                            return true;
                        case 7:
                            boolean z = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            enableSecondaryDisplay(z);
                            parcel2.writeNoException();
                            return true;
                        case 8:
                            long j9 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            IrisFixedConfig currentConfig = getCurrentConfig(j9);
                            parcel2.writeNoException();
                            parcel2.writeTypedObject(currentConfig, 1);
                            return true;
                        case 9:
                            long j10 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            String dumpString = getDumpString(j10);
                            parcel2.writeNoException();
                            parcel2.writeString(dumpString);
                            return true;
                        case 10:
                            long j11 = parcel.readLong();
                            int i5 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            LutData layerToneMappingLut = getLayerToneMappingLut(j11, i5);
                            parcel2.writeNoException();
                            parcel2.writeTypedObject(layerToneMappingLut, 1);
                            return true;
                        case 11:
                            int i6 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int osdStatus = getOsdStatus(i6);
                            parcel2.writeNoException();
                            parcel2.writeInt(osdStatus);
                            return true;
                        case 12:
                            long j12 = parcel.readLong();
                            int i7 = parcel.readInt();
                            int i8 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int iHandleDisplayEvent = handleDisplayEvent(j12, i7, i8);
                            parcel2.writeNoException();
                            parcel2.writeInt(iHandleDisplayEvent);
                            return true;
                        case 13:
                            DisplayConfigVariableInfo displayConfigVariableInfo = (DisplayConfigVariableInfo) parcel.readTypedObject(DisplayConfigVariableInfo.CREATOR);
                            parcel.enforceNoDataAvail();
                            initialize(displayConfigVariableInfo);
                            parcel2.writeNoException();
                            return true;
                        case 14:
                            int i9 = parcel.readInt();
                            String string = parcel.readString();
                            parcel.enforceNoDataAvail();
                            String strIrisConfigureBatch = irisConfigureBatch(i9, string);
                            parcel2.writeNoException();
                            parcel2.writeString(strIrisConfigureBatch);
                            return true;
                        case 15:
                            int i10 = parcel.readInt();
                            long j13 = parcel.readLong();
                            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) parcel.readTypedObject(ParcelFileDescriptor.CREATOR);
                            int i11 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int iIrisConfigureBuffer = irisConfigureBuffer(i10, j13, parcelFileDescriptor, i11);
                            parcel2.writeNoException();
                            parcel2.writeInt(iIrisConfigureBuffer);
                            return true;
                        case 16:
                            int i12 = parcel.readInt();
                            int[] iArrCreateIntArray = parcel.createIntArray();
                            parcel.enforceNoDataAvail();
                            int[] iArrIrisConfigureGet = irisConfigureGet(i12, iArrCreateIntArray);
                            parcel2.writeNoException();
                            parcel2.writeIntArray(iArrIrisConfigureGet);
                            return true;
                        case 17:
                            int i13 = parcel.readInt();
                            int[] iArrCreateIntArray2 = parcel.createIntArray();
                            parcel.enforceNoDataAvail();
                            int iIrisConfigureSet = irisConfigureSet(i13, iArrCreateIntArray2);
                            parcel2.writeNoException();
                            parcel2.writeInt(iIrisConfigureSet);
                            return true;
                        case 18:
                            boolean z2 = parcel.readBoolean();
                            int i14 = parcel.readInt();
                            int i15 = parcel.readInt();
                            boolean z3 = parcel.readBoolean();
                            byte[] bArrCreateByteArray = parcel.createByteArray();
                            int i16 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            byte[] bArrPanelReadWrite = panelReadWrite(z2, i14, i15, z3, bArrCreateByteArray, i16);
                            parcel2.writeNoException();
                            parcel2.writeByteArray(bArrPanelReadWrite);
                            return true;
                        case 19:
                            long j14 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            int iPresent = present(j14);
                            parcel2.writeNoException();
                            parcel2.writeInt(iPresent);
                            return true;
                        case 20:
                            long j15 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            int iPresentDisplay = presentDisplay(j15);
                            parcel2.writeNoException();
                            parcel2.writeInt(iPresentDisplay);
                            return true;
                        case 21:
                            long j16 = parcel.readLong();
                            IIrisCallback iIrisCallbackAsInterface = IIrisCallback.Stub.asInterface(parcel.readStrongBinder());
                            parcel.enforceNoDataAvail();
                            registerCallback(j16, iIrisCallbackAsInterface);
                            parcel2.writeNoException();
                            return true;
                        case 22:
                            long j17 = parcel.readLong();
                            ISoftIrisClient iSoftIrisClientAsInterface = ISoftIrisClient.Stub.asInterface(parcel.readStrongBinder());
                            parcel.enforceNoDataAvail();
                            registerSoftIrisClient(j17, iSoftIrisClientAsInterface);
                            parcel2.writeNoException();
                            return true;
                        case 23:
                            int i17 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            reportDualChannelStatus(i17);
                            parcel2.writeNoException();
                            return true;
                        case 24:
                            long j18 = parcel.readLong();
                            DisplayConfigVariableInfo displayConfigVariableInfo2 = (DisplayConfigVariableInfo) parcel.readTypedObject(DisplayConfigVariableInfo.CREATOR);
                            parcel.enforceNoDataAvail();
                            setActiveConfig(j18, displayConfigVariableInfo2);
                            parcel2.writeNoException();
                            return true;
                        case 25:
                            long j19 = parcel.readLong();
                            int i18 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            setClientTarget(j19, i18);
                            parcel2.writeNoException();
                            return true;
                        case 26:
                            long j20 = parcel.readLong();
                            int i19 = parcel.readInt();
                            int i20 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int colorModeWithRenderIntent = setColorModeWithRenderIntent(j20, i19, i20);
                            parcel2.writeNoException();
                            parcel2.writeInt(colorModeWithRenderIntent);
                            return true;
                        case 27:
                            long j21 = parcel.readLong();
                            boolean z4 = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            setDisplayConnected(j21, z4);
                            parcel2.writeNoException();
                            return true;
                        case 28:
                            long j22 = parcel.readLong();
                            long j23 = parcel.readLong();
                            BufferInfo bufferInfo = (BufferInfo) parcel.readTypedObject(BufferInfo.CREATOR);
                            parcel.enforceNoDataAvail();
                            setLayerBuffer(j22, j23, bufferInfo);
                            parcel2.writeNoException();
                            return true;
                        case 29:
                            long j24 = parcel.readLong();
                            long j25 = parcel.readLong();
                            int i21 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            setLayerCompositionType(j24, j25, i21);
                            parcel2.writeNoException();
                            return true;
                        case 30:
                            long j26 = parcel.readLong();
                            long j27 = parcel.readLong();
                            HwcRect hwcRect = (HwcRect) parcel.readTypedObject(HwcRect.CREATOR);
                            parcel.enforceNoDataAvail();
                            setLayerDisplayFrame(j26, j27, hwcRect);
                            parcel2.writeNoException();
                            return true;
                        case 31:
                            long j28 = parcel.readLong();
                            int i22 = parcel.readInt();
                            long j29 = parcel.readLong();
                            parcel.enforceNoDataAvail();
                            setLayerProperty(j28, i22, j29);
                            parcel2.writeNoException();
                            return true;
                        case 32:
                            long j30 = parcel.readLong();
                            boolean z5 = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            setLayerSetEmpty(j30, z5);
                            parcel2.writeNoException();
                            return true;
                        case 33:
                            long j31 = parcel.readLong();
                            long j32 = parcel.readLong();
                            HwcRect hwcRect2 = (HwcRect) parcel.readTypedObject(HwcRect.CREATOR);
                            parcel.enforceNoDataAvail();
                            setLayerSourceCrop(j31, j32, hwcRect2);
                            parcel2.writeNoException();
                            return true;
                        case 34:
                            long j33 = parcel.readLong();
                            long j34 = parcel.readLong();
                            int i23 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            setLayerTransform(j33, j34, i23);
                            parcel2.writeNoException();
                            return true;
                        case 35:
                            long j35 = parcel.readLong();
                            long j36 = parcel.readLong();
                            int i24 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            setLayerZOrder(j35, j36, i24);
                            parcel2.writeNoException();
                            return true;
                        case 36:
                            int i25 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            int osdAutoRefresh = setOsdAutoRefresh(i25);
                            parcel2.writeNoException();
                            parcel2.writeInt(osdAutoRefresh);
                            return true;
                        case 37:
                            long j37 = parcel.readLong();
                            int i26 = parcel.readInt();
                            boolean z6 = parcel.readBoolean();
                            boolean z7 = parcel.readBoolean();
                            parcel.enforceNoDataAvail();
                            int powerMode = setPowerMode(j37, i26, z6, z7);
                            parcel2.writeNoException();
                            parcel2.writeInt(powerMode);
                            return true;
                        case 38:
                            long j38 = parcel.readLong();
                            int i27 = parcel.readInt();
                            int[] iArrCreateIntArray3 = parcel.createIntArray();
                            parcel.enforceNoDataAvail();
                            int[] iArrUpdateDisplayBrightness = updateDisplayBrightness(j38, i27, iArrCreateIntArray3);
                            parcel2.writeNoException();
                            parcel2.writeIntArray(iArrUpdateDisplayBrightness);
                            return true;
                        case 39:
                            float[] fArrCreateFloatArray = parcel.createFloatArray();
                            parcel.enforceNoDataAvail();
                            int colorTransform = setColorTransform(fArrCreateFloatArray);
                            parcel2.writeNoException();
                            parcel2.writeInt(colorTransform);
                            return true;
                        case 40:
                            int i28 = parcel.readInt();
                            parcel.enforceNoDataAvail();
                            configureIrisHdrMode(i28);
                            parcel2.writeNoException();
                            return true;
                        default:
                            return super.onTransact(i, parcel, parcel2, i2);
                    }
            }
        }
    }

    void buildLayerStack(long j, LayerStack layerStack);

    void changeLayerType(long j, long j2);

    int commitLayerStack(long j, int i);

    void configureIrisHdrMode(int i);

    int configureIrisMaxcll(int i);

    void createLayer(long j, long j2);

    void destroyLayer(long j, long j2);

    void enableSecondaryDisplay(boolean z);

    IrisFixedConfig getCurrentConfig(long j);

    String getDumpString(long j);

    String getInterfaceHash();

    int getInterfaceVersion();

    LutData getLayerToneMappingLut(long j, int i);

    int getOsdStatus(int i);

    int handleDisplayEvent(long j, int i, int i2);

    void initialize(DisplayConfigVariableInfo displayConfigVariableInfo);

    String irisConfigureBatch(int i, String str);

    int irisConfigureBuffer(int i, long j, ParcelFileDescriptor parcelFileDescriptor, int i2);

    int[] irisConfigureGet(int i, int[] iArr);

    int irisConfigureSet(int i, int[] iArr);

    byte[] panelReadWrite(boolean z, int i, int i2, boolean z2, byte[] bArr, int i3);

    int present(long j);

    int presentDisplay(long j);

    void registerCallback(long j, IIrisCallback iIrisCallback);

    void registerSoftIrisClient(long j, ISoftIrisClient iSoftIrisClient);

    void reportDualChannelStatus(int i);

    void setActiveConfig(long j, DisplayConfigVariableInfo displayConfigVariableInfo);

    void setClientTarget(long j, int i);

    int setColorModeWithRenderIntent(long j, int i, int i2);

    int setColorTransform(float[] fArr);

    void setDisplayConnected(long j, boolean z);

    void setLayerBuffer(long j, long j2, BufferInfo bufferInfo);

    void setLayerCompositionType(long j, long j2, int i);

    void setLayerDisplayFrame(long j, long j2, HwcRect hwcRect);

    void setLayerProperty(long j, int i, long j2);

    void setLayerSetEmpty(long j, boolean z);

    void setLayerSourceCrop(long j, long j2, HwcRect hwcRect);

    void setLayerTransform(long j, long j2, int i);

    void setLayerZOrder(long j, long j2, int i);

    int setOsdAutoRefresh(int i);

    int setPowerMode(long j, int i, boolean z, boolean z2);

    int[] updateDisplayBrightness(long j, int i, int[] iArr);
}
