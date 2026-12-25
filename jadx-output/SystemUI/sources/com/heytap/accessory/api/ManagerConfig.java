package com.heytap.accessory.api;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.logging.SdkLog;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ManagerConfig {
    public static final String ACCESSORY_FRAMEWORK_PACKAGE = "com.heytap.accessory";
    public static final String INTENT_BASE_FRAMEWORK_SERVICE = "com.heytap.accessory.action.BASE_FRAMEWORK_MANAGER";
    private static final String TAG = "ManagerConfig";
    private static final int VERSION_FAST_PAIR = 20000;
    private static int sFrameworkVersion = 1;

    public ManagerConfig(Context context) throws SdkUnsupportedException, PackageManager.NameNotFoundException {
        if (context == null) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid Context");
            throw null;
        }
        if (!Initializer.useOAFApp()) {
            SdkLog.w(TAG, "is not AppMode,ignore");
            return;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.heytap.accessory", 0);
            if (packageInfo == null) {
                throw new SdkUnsupportedException("Accessory Framework Not installed", 2);
            }
            synchronized (ManagerConfig.class) {
                sFrameworkVersion = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new SdkUnsupportedException("Accessory Framework Not installed", 2);
        }
    }

    public static int getFrameworkVersion() {
        return sFrameworkVersion;
    }

    public boolean isSupportFastPair() {
        return sFrameworkVersion >= VERSION_FAST_PAIR;
    }
}
