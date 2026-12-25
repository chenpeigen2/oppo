package com.oplus.systemui.statusbar.clock;

import android.content.Context;
import android.provider.Settings;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockSecondsStatisticsUtil {
    private static final String CTA_USER_EXPERIENCE = "oplus_customize_cta_user_experience";
    public static final Companion Companion = new Companion();
    private static final String EVENT_TRIGGER = "clock_seconds_trigger";
    private static final String KEY_SOURCE = "clock_seconds_source";
    private static final String KEY_VISIBLE = "clock_seconds_visible";
    private static final String LOG_TAG = "20082";
    public static final String SOURCE_NOTIFICATION_CENTER = "notification_center";
    public static final String SOURCE_SETTINGS = "settings";
    public static final String SOURCE_STATUSBAR = "statusbar";
    private static final String VALUE_HIDE = "hide";
    private static final String VALUE_SHOW = "show";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ClockSecondsStatisticsUtil(Context context) {
        this.context = context;
    }

    public final void trackModeChange(boolean z, String str) {
        if (Settings.System.getInt(this.context.getContentResolver(), CTA_USER_EXPERIENCE, 0) == 1) {
            OplusTrackProxyUtil.onCommon(this.context, "20082", EVENT_TRIGGER, MapsKt__MapsKt.hashMapOf(TuplesKt.to(KEY_VISIBLE, z ? VALUE_SHOW : VALUE_HIDE), TuplesKt.to(KEY_SOURCE, str)));
        }
    }
}
