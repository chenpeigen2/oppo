package com.heytap.accessory.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import com.heytap.accessory.logging.SdkLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PackageUtils {
    public static int getUid(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).uid;
        } catch (PackageManager.NameNotFoundException e) {
            SdkLog.w("PackageUtils", "getUid failed:" + e);
            return 0;
        }
    }
}
