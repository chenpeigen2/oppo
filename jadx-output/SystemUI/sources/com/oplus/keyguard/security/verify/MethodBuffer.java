package com.oplus.keyguard.security.verify;

import android.util.Log;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MethodBuffer {
    public byte[] mBuffer;
    public final MethodType mMethodType;
    public int mParamNum;

    public MethodBuffer(MethodType methodType) {
        this.mMethodType = methodType;
    }

    public static byte[] concat(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bArr2.length);
        System.arraycopy(bArr2, 0, bArrCopyOf, bArr.length, bArr2.length);
        return bArrCopyOf;
    }

    public static byte[] getParamBuffer(MethodParamType methodParamType, byte[] bArr) {
        try {
            boolean zIsArrayEmpty = KeyguardUtils.isArrayEmpty(bArr);
            if (zIsArrayEmpty) {
                Log.e("MethodBuffer", "getParamBuffer methodParamType = " + methodParamType + ", isParamBufferArrayEmpty = " + zIsArrayEmpty);
                return null;
            }
            byte[] bArrIntToByteArray = KeyguardUtils.intToByteArray(methodParamType.getCode());
            byte[] bArrIntToByteArray2 = KeyguardUtils.intToByteArray(bArr.length);
            if (!KeyguardUtils.isArrayEmpty(bArrIntToByteArray) && !KeyguardUtils.isArrayEmpty(bArrIntToByteArray2)) {
                return concat(concat(bArrIntToByteArray, bArrIntToByteArray2), bArr);
            }
            Log.e("MethodBuffer", "getParamBuffer at least one array is empty");
            return null;
        } catch (Exception e) {
            KgdLogUtil.e("MethodBuffer", "getParamBuffer e = " + e.getMessage(), e);
            return null;
        }
    }

    public final void appendBytes(byte[] bArr) {
        if (KeyguardUtils.isArrayEmpty(bArr)) {
            Log.e("MethodBuffer", "appendBytes bytes is empty");
            return;
        }
        byte[] bArr2 = this.mBuffer;
        if (bArr2 == null) {
            this.mBuffer = bArr;
        } else {
            this.mBuffer = concat(bArr2, bArr);
        }
        this.mParamNum++;
    }

    public final void appendIntParam(MethodParamType methodParamType, int i) {
        appendBytes(getParamBuffer(methodParamType, KeyguardUtils.intToByteArray(i)));
    }

    public final byte[] buildBuffer() {
        byte[] bArrConcat = concat(KeyguardUtils.intToByteArray(this.mMethodType.getCode()), KeyguardUtils.intToByteArray(StageCoordinatorExt.MIRAGE_ID_BASE));
        byte[] bArrIntToByteArray = KeyguardUtils.intToByteArray(this.mParamNum);
        return concat(concat(bArrConcat, bArrIntToByteArray), this.mBuffer);
    }

    public int getParamNum() {
        return this.mParamNum;
    }
}
