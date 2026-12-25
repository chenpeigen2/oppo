package com.oplus.systemui.aod.plugin;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodApkUtil {
    public static String mEnginePath = "";
    public static boolean mIsAodInstalled;
    public static AodApkUtil sAodUtil;

    public static AodApkUtil getInstance(Context context) throws PackageManager.NameNotFoundException {
        boolean z;
        ApplicationInfo applicationInfo;
        if (sAodUtil == null) {
            AodApkUtil aodApkUtil = new AodApkUtil();
            if (context == null) {
                z = false;
            } else {
                try {
                } catch (PackageManager.NameNotFoundException e) {
                    LogUtil.w(LogUtil.TAG_AOD, "AodApkUtil", "isAodApkInstalled error: " + e.getMessage());
                }
                z = context.getPackageManager().getApplicationInfo("com.oplus.aod", 0) != null;
                TaskbarDelegate$1$$ExternalSyntheticOutline0.m("isAodApkInstalled: ", LogUtil.TAG_AOD, "AodApkUtil", z);
            }
            mIsAodInstalled = z;
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(KeyguardUtils.OPLUS_UIENGINE_UNLOCK_CHANGE_PKG, 0);
                if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                    mEnginePath = applicationInfo.sourceDir;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                LogUtil.w(LogUtil.TAG_AOD, "AodApkUtil", "getEnginePath error: " + e2.getMessage());
            }
            sAodUtil = aodApkUtil;
        }
        return sAodUtil;
    }
}
