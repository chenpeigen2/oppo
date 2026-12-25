package com.oplus.systemui.qs.base.util;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QsDateClickUtil {
    private static final String DATE_PACKAGE_NAME = "com.google.android.calendar";
    public static final QsDateClickUtil INSTANCE = new QsDateClickUtil();
    private static final String KEY_CALENDAR_ENTER_TYPE = "calendar_enter_type";
    private static final String KEY_CHECK_PASSWORK = "KEY_CHECK_PASSWORD";
    private static final String TAG = "QsDateClickUtil";

    public static final Intent buildIntent(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        Intent intent = new Intent();
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.APP_CALENDAR");
        String string = context.getString(R.string.calendar_cn_package);
        PackageInfo packageInfo2 = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(string, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("handleDateOnClick：", string, "QsDateClickUtil-->", "SystemUi--QuickSettings");
            }
            intent.setPackage(string);
            intent.putExtra("KEY_CHECK_PASSWORD", true);
            intent.putExtra("calendar_enter_type", 2).getClass();
        } else {
            QSFeatureOption.INSTANCE.getClass();
            if (!QSFeatureOption.isCalendarCn) {
                try {
                    packageInfo2 = context.getPackageManager().getPackageInfo("com.google.android.calendar", 0);
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo2 != null) {
                    intent.setPackage("com.google.android.calendar").getClass();
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "QsDateClickUtil-->handleDateOnClick to google error");
                }
            }
        }
        intent.addFlags(32768);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        return intent;
    }

    public static final void onDateClick(Context context, ActivityStarter activityStarter) {
        activityStarter.postStartActivityDismissingKeyguard(buildIntent(context), 0);
    }
}
