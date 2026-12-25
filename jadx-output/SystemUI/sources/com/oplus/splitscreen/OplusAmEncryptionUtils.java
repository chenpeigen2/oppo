package com.oplus.splitscreen;

import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.heytap.accessory.constant.FastPairConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusAmEncryptionUtils {
    public static final char[] HEX_ARRAY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final LruCache sPackageNameEncryptionMap = new LruCache(200);

    public static String bytesToHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            int i3 = (b & FastPairConstants.GO_INTENT_NOT_SET) >>> 4;
            char[] cArr2 = HEX_ARRAY;
            cArr[i2] = cArr2[i3];
            cArr[i2 + 1] = cArr2[b & FastPairConstants.GO_INTENT_MAX];
        }
        return new String(cArr);
    }

    public static String getPackageNameHash(String str) throws NoSuchAlgorithmException {
        byte[] bArrDigest;
        if (str == null || "".equals(str)) {
            return str;
        }
        String str2 = SystemProperties.get("ro.build.version.release", "null");
        LruCache lruCache = sPackageNameEncryptionMap;
        String str3 = (String) lruCache.get(str);
        if (!TextUtils.isEmpty(str3)) {
            return str3;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            if (messageDigest != null) {
                Charset charset = StandardCharsets.UTF_8;
                byte[] bArrDigest2 = messageDigest.digest(str2.getBytes(charset));
                if (bArrDigest2 != null && bArrDigest2.length > 0 && (bArrDigest = messageDigest.digest(str.concat(bytesToHex(bArrDigest2)).getBytes(charset))) != null && bArrDigest.length > 0) {
                    String strBytesToHex = bytesToHex(bArrDigest);
                    lruCache.put(str, strBytesToHex);
                    return strBytesToHex;
                }
            }
        } catch (Exception e) {
            Log.e("OplusAmEncryptionUtils", "CatchException getHashPackageName():" + e.toString());
        }
        return "";
    }
}
