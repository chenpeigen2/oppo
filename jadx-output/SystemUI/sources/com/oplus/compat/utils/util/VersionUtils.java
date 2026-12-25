package com.oplus.compat.utils.util;

import android.util.Log;
import com.oplus.os.OplusBuild;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class VersionUtils {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        getDispatcherProviderUri();
        getAppPlatformPackageName();
    }

    private static String getAppPlatformPackageName() {
        return isOsVersion11_3() ? "com.oplus.appplatform" : (String) getAppPlatformPackageNameForCompat();
    }

    private static Object getAppPlatformPackageNameForCompat() {
        return null;
    }

    private static String getDispatcherProviderUri() {
        return isOsVersion11_3() ? "com.oplus.appplatform.dispatcher" : (String) getDispatcherProviderUriForCompat();
    }

    private static Object getDispatcherProviderUriForCompat() {
        return null;
    }

    public static boolean isOsVersion11_3() {
        try {
            return OplusBuild.getOplusOSVERSION() >= 22;
        } catch (Throwable th) {
            Log.d("VersionUtils", "Get OsVersion Exception : " + th.toString());
            return false;
        }
    }
}
