package com.oplus.drs.statistics.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class VersionUtil {
    public static final String DCS_PKG_NAME = new String(Base64.decode("Y29tLm5lYXJtZS5zdGF0aXN0aWNzLnJvbQ==", 0), StandardCharsets.UTF_8);

    public static boolean isSupportPeriodData(Context context) {
        long longVersionCode;
        try {
            longVersionCode = context.getPackageManager().getPackageInfo(DCS_PKG_NAME, 1).getLongVersionCode();
        } catch (PackageManager.NameNotFoundException e) {
            LogUtil.w("VersionUtil", "getDataCollectionAppVersion exception: " + e.toString());
            longVersionCode = -1L;
        }
        return longVersionCode >= 5118000 || longVersionCode == -1;
    }
}
