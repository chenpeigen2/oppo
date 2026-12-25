package com.oplus.drs.statistics.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ApkInfoUtil {
    public static String getAppName(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        CharSequence charSequenceLoadLabel;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (charSequenceLoadLabel = applicationInfo.loadLabel(packageManager)) == null) ? "0" : charSequenceLoadLabel.toString();
        } catch (Exception e) {
            LogUtil.e("ApkInfoUtil", e.toString());
            return "0";
        }
    }

    public static String getPackageName(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (Exception e) {
            LogUtil.e("ApkInfoUtil", e.toString());
            return "0";
        }
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e) {
            LogUtil.e("ApkInfoUtil", e.toString());
            return 0;
        }
    }

    public static String getVersionName(Context context) throws PackageManager.NameNotFoundException {
        String str = "0";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                String str2 = packageInfo.versionName;
                if (str2 != null) {
                    try {
                        LogUtil.i("ApkInfoUtil", "versionName=" + packageInfo.versionName);
                        return str2;
                    } catch (Exception e) {
                        e = e;
                        str = str2;
                        LogUtil.e("ApkInfoUtil", e.toString());
                        return str;
                    }
                }
            }
            return "0";
        } catch (Exception e2) {
            e = e2;
        }
    }
}
