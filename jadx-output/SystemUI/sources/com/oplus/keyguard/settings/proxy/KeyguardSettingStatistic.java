package com.oplus.keyguard.settings.proxy;

import android.content.Context;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardSettingStatistic {
    private static final String EVENT_SWIPE_AFFORDANCE_TO_START = "swipe_affordance_to_start";
    private static final String EVNET_DYNAMIC_LUNAR_CALENDAR = "keyguard_lunar_calendar_switch_change";
    private static final String EVNET_DYNAMIC_PICTORIAL_SCREEN = "keyguard_magazine_switch";
    private static final String EVNET_DYNAMIC_PREVENT_MODE = "keyguard_prevent_mode_change";
    private static final String EVNET_DYNAMIC_SHOW_MEDIA_ON_LOCKSCREEN = "keyguard_show_media_on_lockscreen";
    private static final String EVNET_LUNAR_CALENDAR_SCREEN = "keyguard_lunar_calendar_switch_status";
    private static final String FIELD_DYNAMIC_LUNAR_CALENDAR_AFTER = "lunar_calendar_change_after";
    private static final String FIELD_DYNAMIC_LUNAR_CALENDAR_BEFORE = "lunar_calendar_change_before";
    private static final String FIELD_DYNAMIC_PREVENT_MODE_NOW = "keyguard_prevent_mode_now";
    private static final String FIELD_DYNAMIC_SHOW_MEDIA_ON_LOCKSCREEN_ENABLE = "keyguard_show_media_on_lockscreen_enable";
    private static final String FIELD_LUNAR_CALENDAR_SCREEN = "lunar_calendar_status";
    private static final String FIELD_SWIPE_AFFORDANCE_ID = "key_affordance_id";
    private static final String KEYGUARD_SETTING_LAST_STATISTIC_TIME = "keyguard_setting_last_statistic_time";
    public static final String STATUS_OFF = "OFF";
    public static final String STATUS_ON = "ON";
    private static final String VALUE_SHOW_MEDIA_ON_LOCKSCREEN_DISABLE = "disable";
    private static final String VALUE_SHOW_MEDIA_ON_LOCKSCREEN_ENABLE = "enable";
    public static long mLastSendTime;
    public static final KeyguardSettingStatistic INSTANCE = new KeyguardSettingStatistic();
    private static final HashMap<String, Integer> affordanceLaunchInfoMap = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.settings.proxy.KeyguardSettingStatistic$onTimeChanged$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            KeyguardSettingStatistic keyguardSettingStatistic = KeyguardSettingStatistic.INSTANCE;
            Context context = this.$context;
            keyguardSettingStatistic.getClass();
            long longData = KeyguardSettingStatistic.mLastSendTime;
            if (longData <= 0) {
                longData = DataStorageHelper.Companion.getInstance(context).getLongData(KeyguardSettingStatistic.KEYGUARD_SETTING_LAST_STATISTIC_TIME, -1L);
                KeyguardSettingStatistic.mLastSendTime = longData;
            }
            if (jCurrentTimeMillis - longData > 86400000) {
                HashMap map = new HashMap();
                map.put(KeyguardSettingStatistic.FIELD_SWIPE_AFFORDANCE_ID, CollectionsKt___CollectionsKt.joinToString$default(KeyguardSettingStatistic.affordanceLaunchInfoMap.entrySet(), "|", null, null, new KeyguardSettingStatistic$onTimeChanged$1$$ExternalSyntheticLambda0(), 30));
                KeyguardStatistic.sendEventData(this.$context, KeyguardSettingStatistic.EVENT_SWIPE_AFFORDANCE_TO_START, map);
                KeyguardSettingStatistic.affordanceLaunchInfoMap.clear();
                Context context2 = this.$context;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                DataStorageHelper.Companion.getInstance(context2).saveLongData(KeyguardSettingStatistic.KEYGUARD_SETTING_LAST_STATISTIC_TIME, jCurrentTimeMillis2);
                KeyguardSettingStatistic.mLastSendTime = jCurrentTimeMillis2;
            }
        }
    }

    public static final void collectLunarCalendarSwitchChange(Context context, String str, String str2) {
        KeyguardStatistic.sendEventData(context, EVNET_DYNAMIC_LUNAR_CALENDAR, OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(FIELD_DYNAMIC_LUNAR_CALENDAR_BEFORE, str, FIELD_DYNAMIC_LUNAR_CALENDAR_AFTER, str2));
    }

    public static final void collectPictorialSwitchChange(Context context) {
        KeyguardStatistic.sendEventData(context, EVNET_DYNAMIC_PICTORIAL_SCREEN, new HashMap());
    }

    public static final void collectPreventModeSwitchChange(Context context, String str) {
        HashMap map = new HashMap();
        map.put(FIELD_DYNAMIC_PREVENT_MODE_NOW, str);
        KeyguardStatistic.sendEventData(context, EVNET_DYNAMIC_PREVENT_MODE, map);
    }

    public static final void collectShowMediaOnLockscreenSwitchChange(Context context, boolean z) {
        HashMap map = new HashMap();
        map.put(FIELD_DYNAMIC_SHOW_MEDIA_ON_LOCKSCREEN_ENABLE, z ? "enable" : VALUE_SHOW_MEDIA_ON_LOCKSCREEN_DISABLE);
        KeyguardStatistic.sendEventData(context, EVNET_DYNAMIC_SHOW_MEDIA_ON_LOCKSCREEN, map);
    }

    public static final void onTimeChanged(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public static final void uploadAffordanceLaunchInfo(Context context, String str) {
        HashMap<String, Integer> map = affordanceLaunchInfoMap;
        Integer num = map.get(str);
        map.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
    }

    public static final void uploadSettingStatic(Context context) {
        HashMap map = new HashMap();
        map.put(FIELD_LUNAR_CALENDAR_SCREEN, KeyguardSettingUtil.Companion.getLunarCalendarSettings(context) ? "ON" : "OFF");
        KeyguardStatistic.sendEventData(context, EVNET_LUNAR_CALENDAR_SCREEN, map);
    }
}
