package com.oplus.systemui.statusbar.notification.helper;

import android.app.OplusNotificationManager;
import android.content.Context;
import com.android.systemui.R;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmartDriverHelper {
    public Context mContext;
    public OplusNotificationManager mManager;
    public String mSmartDriverPkg;

    public final boolean getSmartDriverBannerBlocked(String str) {
        if (this.mContext.getString(R.string.smart_driver_package).equals(str)) {
            return false;
        }
        try {
            if (this.mManager == null) {
                this.mManager = new OplusNotificationManager();
            }
            return this.mManager.isSuppressedByDriveMode(-1);
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "Notification--SmartDriverHelper", "Notification--getSmartDriverBannerBlocked--" + e.getMessage(), e);
            return false;
        }
    }

    public final boolean isNavigationMode() {
        try {
            if (this.mManager == null) {
                this.mManager = new OplusNotificationManager();
            }
            return this.mManager.isNavigationMode(-1);
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_COMMON, "Notification--SmartDriverHelper", "Notification--isNavigationMode--" + e.getMessage(), e);
            return false;
        }
    }
}
