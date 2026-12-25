package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.utils.LogUtils;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SupportedPackagesListManager {
    public final ArrayList mCheckedAppList;
    public final Context mContext;
    public PackageManager mPackageManager;
    public final ArrayList mSupportAppList;

    public SupportedPackagesListManager(Context context, PackageManager packageManager) {
        this.mContext = context;
        ArrayList<String> supportInstalledAppList = ConfigurationManager.getSupportInstalledAppList(context);
        this.mSupportAppList = supportInstalledAppList;
        supportInstalledAppList.remove(ConfigurationManager.PACKAGENAME_AIRVIEW);
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("SupportedPackagesListManager", "support list size" + this.mSupportAppList.size());
        }
        this.mCheckedAppList = ConfigurationManager.getCheckedAppList(this.mContext);
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d("SupportedPackagesListManager", "checked list size" + this.mCheckedAppList.size());
        }
        this.mPackageManager = packageManager;
    }

    public ArrayList<String> getSupportAppList() {
        return this.mSupportAppList;
    }

    public void setCheckedOnClick(String str) throws PackageManager.NameNotFoundException {
        ConfigurationManager.setCheckedOnClick(this.mContext, str);
        ConfigurationManager.getCheckedAppList(this.mContext);
    }

    public void setFeatureEnabledOnClick(boolean z) {
        ConfigurationManager.setFeatureEnable(this.mContext, z);
    }
}
