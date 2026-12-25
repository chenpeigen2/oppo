package vendor.pixelworks.hardware.display.V1_0;

import android.hidl.base.V1_0.DebugInfo;
import android.hidl.base.V1_0.IBase;
import android.os.Bundle;
import android.os.Handler;
import android.os.HidlSupport;
import android.os.HwBinder;
import android.os.HwBlob;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.IHwInterface;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.pixelworks.hardware.IrisHalHidlImpl;
import java.util.ArrayList;
import java.util.Arrays;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IIrisCallback extends IBase {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Proxy implements IIrisCallback {
        public IHwBinder mRemote;

        public final IHwBinder asBinder() {
            return this.mRemote;
        }

        public final boolean equals(Object obj) {
            return HidlSupport.interfacesEqual(this, obj);
        }

        @Override // vendor.pixelworks.hardware.display.V1_0.IIrisCallback, android.hidl.base.V1_0.IBase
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

        @Override // vendor.pixelworks.hardware.display.V1_0.IIrisCallback, android.hidl.base.V1_0.IBase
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
                return "[class or subclass of vendor.pixelworks.hardware.display@1.0::IIrisCallback]@Proxy";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends HwBinder implements IIrisCallback {
        public final IHwBinder asBinder() {
            return this;
        }

        @Override // vendor.pixelworks.hardware.display.V1_0.IIrisCallback, android.hidl.base.V1_0.IBase
        public final DebugInfo getDebugInfo() {
            DebugInfo debugInfo = new DebugInfo();
            debugInfo.pid = HidlSupport.getPidIfSharable();
            debugInfo.ptr = 0L;
            debugInfo.arch = 0;
            return debugInfo;
        }

        @Override // vendor.pixelworks.hardware.display.V1_0.IIrisCallback, android.hidl.base.V1_0.IBase
        public final ArrayList<byte[]> getHashChain() {
            return new ArrayList<>(Arrays.asList(new byte[]{40, -119, 3, -47, 42, -27, 10, -12, -27, -37, 41, 108, 68, 88, 93, -47, -107, -54, 34, -39, -49, -62, 74, 104, 25, -63, 26, -108, 81, 26, 90, -71}, new byte[]{-20, 127, -41, -98, -48, 45, -6, -123, -68, 73, -108, 38, -83, -82, 62, -66, 35, -17, 5, 36, -13, -51, 105, 87, 19, -109, 36, -72, 59, 24, -54, 76}));
        }

        public final boolean linkToDeath(IHwBinder.DeathRecipient deathRecipient, long j) {
            return true;
        }

        public final void onTransact(int i, HwParcel hwParcel, HwParcel hwParcel2, int i2) {
            switch (i) {
                case 1:
                    hwParcel.enforceInterface("vendor.pixelworks.hardware.display@1.0::IIrisCallback");
                    int int32 = hwParcel.readInt32();
                    ArrayList<Integer> int32Vector = hwParcel.readInt32Vector();
                    IrisHalHidlImpl.IrisCallback irisCallback = (IrisHalHidlImpl.IrisCallback) this;
                    for (int i3 = 0; i3 < IrisHalHidlImpl.this.mServiceReportHandlers.size(); i3++) {
                        Handler handler = (Handler) IrisHalHidlImpl.this.mServiceReportHandlers.get(i3);
                        if (handler != null) {
                            Message messageObtain = Message.obtain();
                            messageObtain.what = int32;
                            if (int32Vector.size() > 0) {
                                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(int32, "onFeatureChanged: ", "=");
                                sbM.append(int32Vector.get(0));
                                Log.d("IrisHal", sbM.toString());
                                messageObtain.arg1 = int32Vector.get(0).intValue();
                                Bundle bundle = new Bundle();
                                bundle.putIntegerArrayList("values", int32Vector);
                                messageObtain.setData(bundle);
                            } else {
                                ExifInterface$$ExternalSyntheticOutline1.m(int32, "onFeatureChanged: ", "IrisHal");
                                messageObtain.arg1 = 0;
                            }
                            handler.sendMessage(messageObtain);
                        }
                    }
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    break;
                case 256067662:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ArrayList arrayList = new ArrayList(Arrays.asList("vendor.pixelworks.hardware.display@1.0::IIrisCallback", "android.hidl.base@1.0::IBase"));
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeStringVector(arrayList);
                    hwParcel2.send();
                    break;
                case 256131655:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    hwParcel.readNativeHandle();
                    hwParcel.readStringVector();
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    break;
                case 256136003:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    hwParcel2.writeStatus(0);
                    hwParcel2.writeString("vendor.pixelworks.hardware.display@1.0::IIrisCallback");
                    hwParcel2.send();
                    break;
                case 256398152:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    ArrayList<byte[]> hashChain = getHashChain();
                    hwParcel2.writeStatus(0);
                    HwBlob hwBlob = new HwBlob(16);
                    int size = hashChain.size();
                    hwBlob.putInt32(8L, size);
                    hwBlob.putBool(12L, false);
                    HwBlob hwBlob2 = new HwBlob(size * 32);
                    for (int i4 = 0; i4 < size; i4++) {
                        long j = i4 * 32;
                        byte[] bArr = hashChain.get(i4);
                        if (bArr == null || bArr.length != 32) {
                            Path$$ExternalSyntheticBUOutline0.m("Array element is not of the expected length");
                            break;
                        } else {
                            hwBlob2.putInt8Array(j, bArr);
                        }
                    }
                    hwBlob.putBlob(0L, hwBlob2);
                    hwParcel2.writeBuffer(hwBlob);
                    hwParcel2.send();
                    break;
                case 256462420:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    break;
                case 256921159:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    hwParcel2.writeStatus(0);
                    hwParcel2.send();
                    break;
                case 257049926:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    DebugInfo debugInfo = getDebugInfo();
                    hwParcel2.writeStatus(0);
                    debugInfo.getClass();
                    HwBlob hwBlob3 = new HwBlob(24);
                    hwBlob3.putInt32(0L, debugInfo.pid);
                    hwBlob3.putInt64(8L, debugInfo.ptr);
                    hwBlob3.putInt32(16L, debugInfo.arch);
                    hwParcel2.writeBuffer(hwBlob3);
                    hwParcel2.send();
                    break;
                case 257120595:
                    hwParcel.enforceInterface("android.hidl.base@1.0::IBase");
                    HwBinder.enableInstrumentation();
                    break;
            }
        }

        public final IHwInterface queryLocalInterface(String str) {
            if ("vendor.pixelworks.hardware.display@1.0::IIrisCallback".equals(str)) {
                return this;
            }
            return null;
        }

        public final String toString() {
            return "vendor.pixelworks.hardware.display@1.0::IIrisCallback@Stub";
        }

        public final boolean unlinkToDeath(IHwBinder.DeathRecipient deathRecipient) {
            return true;
        }
    }

    @Deprecated
    static IIrisCallback getService() {
        IHwBinder service = HwBinder.getService("vendor.pixelworks.hardware.display@1.0::IIrisCallback", "default");
        if (service == null) {
            return null;
        }
        IHwInterface iHwInterfaceQueryLocalInterface = service.queryLocalInterface("vendor.pixelworks.hardware.display@1.0::IIrisCallback");
        if (iHwInterfaceQueryLocalInterface != null && (iHwInterfaceQueryLocalInterface instanceof IIrisCallback)) {
            return (IIrisCallback) iHwInterfaceQueryLocalInterface;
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
                    if (((String) obj).equals("vendor.pixelworks.hardware.display@1.0::IIrisCallback")) {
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
