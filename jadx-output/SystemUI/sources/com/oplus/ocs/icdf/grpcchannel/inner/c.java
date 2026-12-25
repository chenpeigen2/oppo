package com.oplus.ocs.icdf.grpcchannel.inner;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.google.common.base.Preconditions;
import com.heytap.accessory.constant.FastPairConstants;
import io.grpc.Status;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class c {
    private static final Map<Integer, Status> a = new HashMap();
    public static final /* synthetic */ int b = 0;

    static {
        a(Status.OK);
        a(Status.CANCELLED);
        a(Status.UNKNOWN);
        a(Status.INVALID_ARGUMENT);
        a(Status.DEADLINE_EXCEEDED);
        a(Status.NOT_FOUND);
        a(Status.ALREADY_EXISTS);
        a(Status.PERMISSION_DENIED);
        a(Status.RESOURCE_EXHAUSTED);
        a(Status.FAILED_PRECONDITION);
        a(Status.ABORTED);
        a(Status.OUT_OF_RANGE);
        a(Status.UNIMPLEMENTED);
        a(Status.INTERNAL);
        a(Status.UNAVAILABLE);
        a(Status.DATA_LOSS);
        a(Status.UNAUTHENTICATED);
    }

    public static byte[] a(int i, byte b2, byte[] bArr, boolean z) {
        int i2 = z ? 4 : 0;
        int length = (bArr == null ? 0 : bArr.length) + 11 + i2;
        byte[] bArr2 = new byte[length];
        int i3 = (length - 8) - i2;
        bArr2[i2] = 73;
        bArr2[i2 + 1] = 67;
        bArr2[i2 + 2] = 68;
        bArr2[i2 + 3] = 70;
        bArr2[i2 + 4] = (byte) ((i3 >> 24) & 255);
        bArr2[i2 + 5] = (byte) ((i3 >> 16) & 255);
        bArr2[i2 + 6] = (byte) ((i3 >> 8) & 255);
        bArr2[i2 + 7] = (byte) (i3 & 255);
        bArr2[i2 + 8] = (byte) (i >> 8);
        bArr2[i2 + 9] = (byte) i;
        bArr2[i2 + 10] = b2;
        if (bArr != null && bArr.length > 0) {
            System.arraycopy(bArr, 0, bArr2, i2 + 11, bArr.length);
        }
        return bArr2;
    }

    public static InputStream b(byte[] bArr, a aVar) {
        int iA = aVar.a();
        if (iA + 4 > bArr.length) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(iA, "netToInputStream, pos ", " > netBytes.length ");
            sbM.append(bArr.length);
            Log.println(6, "ICDF.GlobalUtil", sbM.toString());
            return null;
        }
        int i = (bArr[aVar.a() + 3] & 255) + ((bArr[aVar.a() + 2] & 255) << 8) + ((bArr[aVar.a() + 1] & 255) << 16) + ((bArr[aVar.a()] & 255) << 24);
        if (i < 0) {
            Log.println(6, "ICDF.GlobalUtil", "netToInputStream, length " + i + " < 0");
            return null;
        }
        int iA2 = aVar.a() + 4;
        int iA3 = aVar.a(i + 4);
        if (iA3 <= bArr.length) {
            return new ByteArrayInputStream(bArr, iA2, i);
        }
        StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(iA3, "netToInputStream, pos ", " > netBytes.length ");
        sbM2.append(bArr.length);
        Log.println(6, "ICDF.GlobalUtil", sbM2.toString());
        return null;
    }

    public static byte[] c(byte[] bArr, a aVar) {
        if (aVar.a() + 4 > bArr.length) {
            Log.println(6, "ICDF.GlobalUtil", "byteArr_netToLocal, invalid length " + bArr.length);
            return null;
        }
        int i = (bArr[aVar.a() + 3] & 255) + ((bArr[aVar.a() + 2] & 255) << 8) + ((bArr[aVar.a() + 1] & 255) << 16) + ((bArr[aVar.a()] & 255) << 24);
        if (i >= 0) {
            int iA = aVar.a() + 4;
            if (aVar.a(i + 4) > bArr.length) {
                return null;
            }
            return Arrays.copyOfRange(bArr, iA, aVar.a());
        }
        Log.println(6, "ICDF.GlobalUtil", "byteArr_netToLocal, length " + i + " < 0");
        return null;
    }

    public static int d(byte[] bArr, a aVar) {
        if (bArr == null) {
            Log.println(6, "ICDF.GlobalUtil", "int_netToLocal, invalid netBytes");
            return -1;
        }
        if (bArr.length - aVar.a() >= 4) {
            int i = ((bArr[aVar.a()] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArr[aVar.a() + 1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArr[aVar.a() + 2] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[aVar.a() + 3] & FastPairConstants.GO_INTENT_NOT_SET);
            aVar.a(4);
            return i;
        }
        Log.println(6, "ICDF.GlobalUtil", "int_netToLocal, invalid length " + bArr.length);
        return -1;
    }

    public static short e(byte[] bArr, a aVar) {
        if (bArr.length - aVar.a() >= 2) {
            short s = (short) (((short) ((bArr[aVar.a()] & FastPairConstants.GO_INTENT_NOT_SET) << 8)) + (bArr[aVar.a() + 1] & FastPairConstants.GO_INTENT_NOT_SET));
            aVar.a(2);
            return s;
        }
        Log.println(6, "ICDF.GlobalUtil", "int_netToLocal, invalid length " + bArr.length);
        return (short) -1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a {
        private int a;

        public a(int i) {
            this.a = i;
        }

        public int a(int i) {
            int i2 = this.a + i;
            this.a = i2;
            return i2;
        }

        public int a() {
            return this.a;
        }
    }

    private static void a(Status status) {
        a.put(Integer.valueOf(status.getCode().value()), status);
    }

    public static Status a(byte b2) {
        Status status = (Status) ((HashMap) a).get(Integer.valueOf(b2));
        Preconditions.checkState(status != null, "client cancel : writeNetData fault!");
        return status;
    }

    public static byte[] a(int i) {
        return new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i};
    }

    public static byte[] a(short s) {
        return new byte[]{(byte) (s >> 8), (byte) s};
    }

    public static byte[] a(byte[] bArr) {
        int length = bArr == null ? -1 : bArr.length;
        byte[] bArr2 = new byte[length + 4];
        bArr2[0] = (byte) (length >> 24);
        bArr2[1] = (byte) (length >> 16);
        bArr2[2] = (byte) (length >> 8);
        bArr2[3] = (byte) length;
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        }
        return bArr2;
    }

    public static byte[][] a(byte[] bArr, a aVar) {
        if (aVar.a() + 4 > bArr.length) {
            Log.println(6, "ICDF.GlobalUtil", "byteArr2D_netToLocal, invalid length " + bArr.length);
            return null;
        }
        int i = (bArr[aVar.a() + 3] & 255) + ((bArr[aVar.a() + 2] & 255) << 8) + ((bArr[aVar.a() + 1] & 255) << 16) + ((bArr[aVar.a()] & 255) << 24);
        if (i < 0) {
            return null;
        }
        byte[][] bArr2 = new byte[i][];
        aVar.a(4);
        for (int i2 = 0; i2 < i; i2++) {
            bArr2[i2] = c(bArr, aVar);
        }
        return bArr2;
    }

    public static byte[] a(byte[][] bArr) {
        int length;
        int length2 = 4;
        if (bArr != null) {
            length = 0;
            for (byte[] bArr2 : bArr) {
                length += bArr2.length + 4;
            }
        } else {
            length = 0;
        }
        byte[] bArr3 = new byte[length + 4];
        int length3 = bArr == null ? -1 : bArr.length;
        bArr3[0] = (byte) (length3 >> 24);
        bArr3[1] = (byte) (length3 >> 16);
        bArr3[2] = (byte) (length3 >> 8);
        bArr3[3] = (byte) length3;
        if (bArr != null) {
            for (byte[] bArr4 : bArr) {
                byte[] bArrA = a(bArr4);
                System.arraycopy(bArrA, 0, bArr3, length2, bArrA.length);
                length2 += bArrA.length;
            }
        }
        return bArr3;
    }

    public static byte b(Status status) {
        if (status != null) {
            return (byte) status.getCode().value();
        }
        return (byte) -1;
    }
}
