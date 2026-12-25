package com.oplus.drs.statistics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.oplus.drs.statistics.OTrackConfig;
import com.oplus.drs.statistics.util.ApkInfoUtil;
import com.oplus.drs.statistics.util.LogUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OTrackContext {
    public static boolean isCatPassed;
    public static final Map sTrackContextMap = new HashMap();
    public final String mAppId;
    public OTrackConfig mConfig;
    public final Context mContext;

    public OTrackContext(String str, Context context, OTrackConfig oTrackConfig) throws PackageManager.NameNotFoundException {
        this.mAppId = str;
        this.mContext = context;
        if (oTrackConfig != null) {
            if (TextUtils.isEmpty(oTrackConfig.getPackageName())) {
                oTrackConfig.setPackageName(ApkInfoUtil.getPackageName(context));
            }
            if (TextUtils.isEmpty(oTrackConfig.getVersionName())) {
                oTrackConfig.setVersionName(ApkInfoUtil.getVersionName(context));
            }
            if (TextUtils.isEmpty(oTrackConfig.getAppName())) {
                oTrackConfig.setAppName(ApkInfoUtil.getAppName(context));
            }
        } else {
            oTrackConfig = createDefaultConfig(context);
        }
        this.mConfig = oTrackConfig;
    }

    public static OTrackConfig createDefaultConfig(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.w("OTrackContext", "createDefaultConfig PackageManager.NameNotFoundException.");
            packageInfo = null;
        }
        return packageInfo == null ? OTrackConfig.DUMMY : new OTrackConfig.Builder().setPackageName(packageInfo.packageName).setVersionName(packageInfo.versionName).setAppName(packageInfo.applicationInfo.loadLabel(packageManager).toString()).build();
    }

    public static synchronized OTrackContext createIfNeed(String str, Context context, OTrackConfig oTrackConfig) {
        OTrackContext oTrackContext;
        oTrackContext = get(str);
        if (oTrackContext == null) {
            oTrackContext = new OTrackContext(str, context, oTrackConfig);
            sTrackContextMap.put(str, oTrackContext);
        }
        return oTrackContext;
    }

    public static synchronized OTrackContext get(String str) {
        return (OTrackContext) sTrackContextMap.get(str);
    }

    public static boolean isCatPassed() {
        return isCatPassed;
    }

    public static void setCatPassed(boolean z) {
        isCatPassed = z;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public OTrackConfig getConfig() {
        if (OTrackConfig.DUMMY.equals(this.mConfig)) {
            this.mConfig = createDefaultConfig(this.mContext);
        }
        return this.mConfig;
    }

    public Context getContext() {
        return this.mContext;
    }
}
