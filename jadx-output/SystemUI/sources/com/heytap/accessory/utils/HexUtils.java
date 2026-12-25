package com.heytap.accessory.utils;

import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HexUtils {
    public static String byteArrayToHexStr(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        int length = bArr.length;
        if (bArr.length == 0) {
            return "";
        }
        if (length > bArr.length) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(length, "convert byte array, out of index, offset:0, length:", ", byteLength:");
            sbM.append(bArr.length);
            return sbM.toString();
        }
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[length * 2];
        for (int i = 0; i < length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            cArr2[i2] = cArr[(b & FastPairConstants.GO_INTENT_NOT_SET) >>> 4];
            cArr2[i2 + 1] = cArr[b & FastPairConstants.GO_INTENT_MAX];
        }
        return new String(cArr2);
    }

    public static byte[] hexStrToByteArray(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return new byte[0];
        }
        try {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
            }
            return bArr;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String hide(int i, String str) {
        int length;
        if (TextUtils.isEmpty(str) || (length = str.length()) == 1) {
            return str;
        }
        if (length <= 8) {
            StringBuilder sb = new StringBuilder();
            int i2 = length - (length / 2);
            for (int i3 = 0; i3 < length; i3++) {
                if (i3 < i2) {
                    sb.append("*");
                } else {
                    sb.append(str.charAt(i3));
                }
            }
            return sb.toString();
        }
        if (i > 8) {
            i = 8;
        }
        StringBuilder sb2 = new StringBuilder("*(" + (length - i) + ")");
        for (int i4 = length + (-4); i4 < length; i4++) {
            sb2.append(str.charAt(i4));
        }
        return sb2.toString();
    }

    public static String intToHexStr(int i) {
        return "0x" + Integer.toHexString(i);
    }

    public static String hide(byte[] bArr) {
        return hide(4, byteArrayToHexStr(bArr));
    }
}
