package com.oplus.shield.utils;

import com.heytap.accessory.constant.FastPairConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class SystemUtils {
    public static int byte2int(byte[] bArr) {
        return ((bArr[3] & FastPairConstants.GO_INTENT_NOT_SET) << 24) | (bArr[0] & FastPairConstants.GO_INTENT_NOT_SET) | ((bArr[1] & FastPairConstants.GO_INTENT_NOT_SET) << 8) | ((bArr[2] & FastPairConstants.GO_INTENT_NOT_SET) << 16);
    }

    public static String[] getCallerName() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        boolean z = false;
        for (int i = 0; i < stackTrace.length; i++) {
            String className = stackTrace[i].getClassName();
            if (className.startsWith("android")) {
                z = true;
            }
            if (!className.startsWith("android") && z) {
                int i2 = i - 1;
                return new String[]{stackTrace[i2].getClassName(), stackTrace[i2].getMethodName()};
            }
        }
        return new String[0];
    }

    public static List getSplitString(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return arrayList;
    }
}
