package vendor.display.config.V2_0;

import android.hidl.base.V1_0.DebugInfo;
import android.hidl.base.V1_0.IBase;
import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IDisplayConfig extends IBase {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Proxy implements IDisplayConfig {
        public IHwBinder mRemote;

        public final IHwBinder asBinder() {
            return this.mRemote;
        }

        public final boolean equals(Object obj) {
            return HidlSupport.interfacesEqual(this, obj);
        }

        @Override // vendor.display.config.V2_0.IDisplayConfig, android.hidl.base.V1_0.IBase
        public DebugInfo getDebugInfo() {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(257049926, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                DebugInfo debugInfo = new DebugInfo();
                debugInfo.readFromParcel(hwParcel2);
                return debugInfo;
            } finally {
                hwParcel2.release();
            }
        }

        @Override // vendor.display.config.V2_0.IDisplayConfig, android.hidl.base.V1_0.IBase
        public ArrayList<byte[]> getHashChain() {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(256398152, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ArrayList<byte[]> arrayList = new ArrayList<>();
                HwBlob buffer = hwParcel2.readBuffer(16L);
                int int32 = buffer.getInt32(8L);
                HwBlob embeddedBuffer = hwParcel2.readEmbeddedBuffer(int32 * 32, buffer.handle(), 0L, true);
                arrayList.clear();
                for (int i = 0; i < int32; i++) {
                    byte[] bArr = new byte[32];
                    embeddedBuffer.copyToInt8Array(i * 32, bArr, 32);
                    arrayList.add(bArr);
                }
                return arrayList;
            } finally {
                hwParcel2.release();
            }
        }

        public final int hashCode() {
            return this.mRemote.hashCode();
        }

        public final void perform(ArrayList arrayList, ArrayList arrayList2) {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("vendor.display.config@2.0::IDisplayConfig");
            hwParcel.writeInt64(0L);
            hwParcel.writeInt32(11);
            hwParcel.writeInt8Vector(arrayList);
            hwParcel.writeNativeHandleVector(arrayList2);
            HwParcel hwParcel2 = new HwParcel();
            try {
                this.mRemote.transact(2, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                hwParcel2.readInt32();
                hwParcel2.readInt8Vector();
                hwParcel2.readNativeHandleVector();
            } finally {
                hwParcel2.release();
            }
        }

        public final String toString() {
            try {
                StringBuilder sb = new StringBuilder();
                HwParcel hwParcel = new HwParcel();
                hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
                HwParcel hwParcel2 = new HwParcel();
                try {
                    this.mRemote.transact(256136003, hwParcel, hwParcel2, 0);
                    hwParcel2.verifySuccess();
                    hwParcel.releaseTemporaryStorage();
                    String string = hwParcel2.readString();
                    hwParcel2.release();
                    sb.append(string);
                    sb.append("@Proxy");
                    return sb.toString();
                } catch (Throwable th) {
                    hwParcel2.release();
                    throw th;
                }
            } catch (RemoteException unused) {
                return "[class or subclass of vendor.display.config@2.0::IDisplayConfig]@Proxy";
            }
        }
    }

    @Deprecated
    static IDisplayConfig getService() {
        IHwBinder service = HwBinder.getService("vendor.display.config@2.0::IDisplayConfig", "default");
        if (service == null) {
            return null;
        }
        IHwInterface iHwInterfaceQueryLocalInterface = service.queryLocalInterface("vendor.display.config@2.0::IDisplayConfig");
        if (iHwInterfaceQueryLocalInterface != null && (iHwInterfaceQueryLocalInterface instanceof IDisplayConfig)) {
            return (IDisplayConfig) iHwInterfaceQueryLocalInterface;
        }
        Proxy proxy = new Proxy();
        proxy.mRemote = service;
        try {
            HwParcel hwParcel = new HwParcel();
            hwParcel.writeInterfaceToken("android.hidl.base@1.0::IBase");
            HwParcel hwParcel2 = new HwParcel();
            int i = 0;
            try {
                service.transact(256067662, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                ArrayList stringVector = hwParcel2.readStringVector();
                hwParcel2.release();
                int size = stringVector.size();
                while (i < size) {
                    Object obj = stringVector.get(i);
                    i++;
                    if (((String) obj).equals("vendor.display.config@2.0::IDisplayConfig")) {
                        return proxy;
                    }
                }
                return null;
            } catch (Throwable th) {
                hwParcel2.release();
                throw th;
            }
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // android.hidl.base.V1_0.IBase
    DebugInfo getDebugInfo();

    @Override // android.hidl.base.V1_0.IBase
    ArrayList<byte[]> getHashChain();
}
