package com.oplus.ocs.icdf.grpcchannel.inner;

import android.util.Log;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.ocs.icdf.BaseAgent$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class o {
    private byte[] a = null;
    private int b = 0;
    private int c = 0;
    private int d = 0;

    private byte[] b(byte[] bArr) {
        if (bArr.length <= 8) {
            Log.println(6, "ICDF.PacketAssemble", "invalid msg length: " + bArr.length);
            return null;
        }
        int i = ((bArr[0] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArr[1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArr[2] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[3] & FastPairConstants.GO_INTENT_NOT_SET);
        if (1229145158 != i) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, 6, "invalid msg header flag: ", "ICDF.PacketAssemble");
            return null;
        }
        int i2 = ((bArr[4] & 255) << 24) + ((bArr[5] & 255) << 16) + ((bArr[6] & 255) << 8) + (bArr[7] & 255);
        if (i2 <= 0 || i2 > 4194336) {
            BaseAgent$$ExternalSyntheticOutline0.m(i2, 6, "invalid msg body length: ", "ICDF.PacketAssemble");
            return null;
        }
        int i3 = i2 + 8;
        int i4 = i3 / 64888;
        if (i3 % 64888 != 0) {
            i4++;
        }
        if (i4 <= 1) {
            return bArr;
        }
        this.c = i3;
        this.b = i4 - 1;
        this.d = bArr.length;
        byte[] bArr2 = new byte[i3];
        this.a = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return null;
    }

    public byte[] a(byte[] bArr) {
        int i;
        int i2 = this.b;
        if (i2 == 0) {
            return b(bArr);
        }
        if (bArr.length > 8 && 1229145158 == (i = ((bArr[0] & FastPairConstants.GO_INTENT_NOT_SET) << 24) + ((bArr[1] & FastPairConstants.GO_INTENT_NOT_SET) << 16) + ((bArr[2] & FastPairConstants.GO_INTENT_NOT_SET) << 8) + (bArr[3] & FastPairConstants.GO_INTENT_NOT_SET))) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, 6, "invalid msg header flag: ", "ICDF.PacketAssemble");
            a();
            return b(bArr);
        }
        if (1 < i2 && bArr.length != 64888) {
            Log.println(6, "ICDF.PacketAssemble", "invalid middle message fragment length " + bArr.length + ", drop cached message");
            a();
            return null;
        }
        if (1 != i2 || bArr.length == this.c - this.d) {
            System.arraycopy(bArr, 0, this.a, this.d, bArr.length);
            int i3 = this.b - 1;
            this.b = i3;
            this.d += bArr.length;
            if (i3 != 0) {
                return null;
            }
            byte[] bArr2 = this.a;
            a();
            return bArr2;
        }
        Log.println(4, "ICDF.PacketAssemble", "mMsgTotalLen " + this.c + ", mMsgRecvLen " + this.d + ", recvBlockLen " + bArr.length);
        StringBuilder sb = new StringBuilder("invalid tail message fragment length ");
        sb.append(bArr.length);
        sb.append(", drop cached message");
        Log.println(6, "ICDF.PacketAssemble", sb.toString());
        a();
        return null;
    }

    private void a() {
        this.a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
    }
}
