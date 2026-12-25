package com.oplus.systemui.qs;

import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.ContentResolver;
import android.content.Context;
import android.net.NetworkPolicyManager;
import android.net.NetworkTemplate;
import android.net.Uri;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.format.Formatter;
import com.android.settingslib.net.DataUsageController;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.oplus.transition.OplusAnimationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusDataUsageController {
    public static final Uri DAILY_ALERT_PROVIDER_URI = Uri.parse("content://com.android.phone.DailyAlertProvider");
    public final Context mContext;
    public final DataUsageController mDataController;
    public final NetworkController mNetworkController;
    public final NetworkStatsManager mNetworkStatsManager;
    public final NetworkPolicyManager mPolicyManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class DataUsageInfo {
        public long limitLevel;
        public long usageLevel;
    }

    public OplusDataUsageController(Context context, NetworkController networkController) {
        this.mDataController = networkController.getMobileDataController();
        this.mNetworkStatsManager = (NetworkStatsManager) context.getSystemService(NetworkStatsManager.class);
        this.mPolicyManager = NetworkPolicyManager.from(context);
        this.mNetworkController = networkController;
        this.mContext = context;
        ContentResolver contentResolver = context.getContentResolver();
        int i = Settings.Global.getInt(contentResolver, "daily_alert_version", 0);
        if ((i & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 65536) {
            i |= OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
            Settings.Global.putInt(contentResolver, "daily_alert_version", i);
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusDataUsageController", "syncDailyAlertVersion version: 0x" + Integer.toHexString(i));
        }
    }

    private int getActiveDataSubscriptionId() {
        int activeDataSubscriptionId = SubscriptionManager.getActiveDataSubscriptionId();
        int subscriptionId = -1;
        if (activeDataSubscriptionId != -1) {
            return activeDataSubscriptionId;
        }
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(this.mContext);
        if (subscriptionManagerFrom != null) {
            SubscriptionInfo defaultDataSubscriptionInfo = subscriptionManagerFrom.getDefaultDataSubscriptionInfo();
            if (defaultDataSubscriptionInfo != null) {
                subscriptionId = defaultDataSubscriptionInfo.getSubscriptionId();
            } else {
                List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManagerFrom.getActiveSubscriptionInfoList();
                if (activeSubscriptionInfoList != null && activeSubscriptionInfoList.size() > 0) {
                    defaultDataSubscriptionInfo = activeSubscriptionInfoList.get(0);
                    subscriptionId = defaultDataSubscriptionInfo.getSubscriptionId();
                }
            }
        }
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(subscriptionId, "getActiveDataSubscriptionId return -1, getDefaultSubscriptionId: ", LogUtil.TAG_STATUSBAR, "OplusDataUsageController");
        }
        return subscriptionId;
    }

    private String getActiveSubscriberId() {
        TelephonyManager telephonyManagerFrom = TelephonyManager.from(this.mContext);
        int activeDataSubscriptionId = getActiveDataSubscriptionId();
        if (activeDataSubscriptionId == -1) {
            activeDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
        }
        return telephonyManagerFrom.getSubscriberId(activeDataSubscriptionId);
    }

    private long getStartTimeOfDay() {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    private long getTodayEnd() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        calendar.set(14, 999);
        return calendar.getTime().getTime();
    }

    public final String formatBytes(long j) {
        Context context = this.mContext;
        if (j < 0) {
            j = 0;
        }
        return Formatter.formatFileSize(context, j, 8).replace('k', 'K');
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getDataUsageInfo(int r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 653
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusDataUsageController.getDataUsageInfo(int, java.lang.String):java.lang.String");
    }

    public final long getUsageLevel(NetworkTemplate networkTemplate, long j, long j2) {
        NetworkStats.Bucket bucketQuerySummaryForDevice = this.mNetworkStatsManager.querySummaryForDevice(networkTemplate, j, j2);
        if (bucketQuerySummaryForDevice != null) {
            return bucketQuerySummaryForDevice.getTxBytes() + bucketQuerySummaryForDevice.getRxBytes();
        }
        if (!LogUtil.getNormalDebug()) {
            return -1L;
        }
        LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusDataUsageController", "Failed to get data usage, no entry data");
        return -1L;
    }

    public final String getDataUsageInfo(int i) {
        if (SubscriptionManager.isValidSubscriptionId(i)) {
            return getDataUsageInfo(i, "QS_CARRIER");
        }
        return getDataUsageInfo(i, "QS_CELLULAR");
    }

    public String getDataUsageInfo() {
        return getDataUsageInfo(-1, "QS_CARRIER");
    }
}
