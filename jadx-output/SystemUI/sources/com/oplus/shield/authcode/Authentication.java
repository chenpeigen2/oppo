package com.oplus.shield.authcode;

import android.content.Context;
import android.util.Log;
import com.oplus.shield.utils.PLog;
import com.oplus.shield.utils.SignVerifyUtils;
import com.oplus.shield.utils.SystemUtils;
import java.util.Base64;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class Authentication {
    public static byte[][] checkSingleAuthCode(Context context, String str, String str2) {
        byte[][] bArr = {new byte[]{0}};
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(str2);
            byte[] bArr2 = {bArrDecode[0]};
            byte[] bArr3 = {8};
            byte[] bArr4 = new byte[4];
            System.arraycopy(bArrDecode, bArrDecode.length - 4, bArr4, 0, 4);
            int iByte2int = SystemUtils.byte2int(bArr4);
            byte[] bArr5 = new byte[iByte2int];
            System.arraycopy(bArrDecode, (bArrDecode.length - iByte2int) - 4, bArr5, 0, iByte2int);
            byte[] bArr6 = new byte[4];
            System.arraycopy(bArrDecode, (bArrDecode.length - iByte2int) - 8, bArr6, 0, 4);
            byte[] bArr7 = new byte[(bArrDecode.length - iByte2int) - 9];
            System.arraycopy(bArrDecode, 1, bArr7, 0, (bArrDecode.length - iByte2int) - 9);
            if (!SignVerifyUtils.isVerify(context, str, bArr2, iByte2int, bArr3, bArr6, bArr5, bArr7)) {
                if (PLog.mIsDebug) {
                    Log.i("AppPlatform.Shield", "Signature verify failed.");
                }
                return bArr;
            }
            byte[] bArr8 = {1};
            byte[] bArrDecode2 = Base64.getDecoder().decode(str2);
            byte[] bArr9 = new byte[4];
            System.arraycopy(bArrDecode2, bArrDecode2.length - 4, bArr9, 0, 4);
            int iByte2int2 = SystemUtils.byte2int(bArr9);
            byte[] bArr10 = new byte[iByte2int2];
            System.arraycopy(bArrDecode2, (bArrDecode2.length - iByte2int2) - 4, bArr10, 0, iByte2int2);
            byte[] bArrDecode3 = Base64.getDecoder().decode(str2);
            byte[] bArr11 = new byte[4];
            System.arraycopy(bArrDecode3, bArrDecode3.length - 4, bArr11, 0, 4);
            byte[] bArr12 = new byte[4];
            System.arraycopy(bArrDecode3, (bArrDecode3.length - SystemUtils.byte2int(bArr11)) - 8, bArr12, 0, 4);
            return new byte[][]{bArr8, bArr10, bArr12};
        } catch (Exception e) {
            PLog.e("Check key get exception " + e.getMessage());
            return bArr;
        }
    }
}
