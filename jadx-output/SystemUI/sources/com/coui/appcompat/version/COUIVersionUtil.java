package com.coui.appcompat.version;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class COUIVersionUtil {
    public static String mVersionWrapperName;

    public static boolean checkOPlusViewSubSDK(int i, int i2) {
        if (getOSVersionCode() > i) {
            return true;
        }
        return getOSVersionCode() == i && getSDKSubVersion() >= i2;
    }

    public static int getOSVersionCode() throws ClassNotFoundException {
        String osBuildName;
        try {
            Class.forName("com.oplus.os.OplusBuild");
            osBuildName = "com.oplus.os.OplusBuild";
        } catch (Exception unused) {
            osBuildName = COUICompatUtil.getInstance().getOsBuildName();
        }
        mVersionWrapperName = osBuildName;
        try {
            Class.forName("com.oplus.os.OplusBuild");
        } catch (Exception unused2) {
            COUICompatUtil.getInstance().getOsVersionMethodName();
        }
        try {
            Class.forName(mVersionWrapperName);
            return OplusBuild.VERSION.SDK_VERSION;
        } catch (Throwable th) {
            Log.e("COUIVersionUtil", "getOSVersionCode failed. error = " + th.getMessage());
            return 0;
        }
    }

    public static int getSDKSubVersion() {
        try {
            return OplusBuild.VERSION.SDK_SUB_VERSION;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
