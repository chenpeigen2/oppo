package com.heytap.accessory.file;

import android.content.Context;
import android.content.pm.PackageManager;
import com.heytap.accessory.Config;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.logging.SdkLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FTInitializer {
    public static final String FILE_TRANSFER_SERVICE_INTENT = "com.heytap.accessory.IAfFtManager";
    private static final String TAG = "FTInitializer";
    private static boolean sInitialized;

    private FTInitializer() {
    }

    public static String getFileTransferPackageName(Context context) {
        return Initializer.useOAFApp() ? "com.heytap.accessory" : context.getPackageName();
    }

    public static void init(Context context) {
        if (sInitialized) {
            return;
        }
        if (!Initializer.useOAFApp()) {
            SdkLog.w(TAG, "aar mode, no need to check package info");
            sInitialized = true;
            return;
        }
        try {
            if (context.getPackageManager().getPackageInfo("com.heytap.accessory", 0) == null) {
                throw new SdkUnsupportedException("Accessory Framework not installed", 2);
            }
            SdkLog.d(TAG, "Accessory File Transfer SDK version: " + Config.getSdkVersionName());
            sInitialized = true;
        } catch (PackageManager.NameNotFoundException unused) {
            SdkLog.e(TAG, "Accessory Framework not installed");
            throw new SdkUnsupportedException("Accessory Framework not installed", 2);
        }
    }
}
