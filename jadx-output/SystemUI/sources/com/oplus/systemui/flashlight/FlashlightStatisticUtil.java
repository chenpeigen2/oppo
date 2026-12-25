package com.oplus.systemui.flashlight;

import android.content.Context;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightStatisticUtil {
    private static final String EVENT_FLASHLIGHT_LEVEL_WHEN_OFF = "flashlight_level_when_off";
    private static final String EVENT_FLASHLIGHT_SWITCH_ENABLED = "flashlight_switch_enabled";
    private static final String EVENT_FLASHLIGHT_TURN_ON_DURATION = "flashlight_turn_on_duration";
    private static final String EVENT_NIGHT_LIGHT_ENABLED = "event_night_light_enabled";
    public static final FlashlightStatisticUtil INSTANCE = new FlashlightStatisticUtil();
    private static final String KEY_OPENED_STATE = "night_light_opened_state";
    private static final String KEY_SWITCH_STATE = "night_light_switch_state";
    private static final String LOG_TAG = "20082";
    private static final String QS_FLASHLIGHT_OFF_EVENT_ID = "qs_flashlight_off";
    public static long flashLightTurnedOnTime;

    public static final void collectNightLightOpenedEvent(Context context, String str) {
        HashMap map = new HashMap();
        map.put(KEY_OPENED_STATE, str);
        OplusTrackProxyUtil.onCommon(context, "20082", EVENT_NIGHT_LIGHT_ENABLED, map);
    }

    public static final void collectNightLightSwitchEvent(Context context, String str) {
        HashMap map = new HashMap();
        map.put(KEY_SWITCH_STATE, str);
        OplusTrackProxyUtil.onCommon(context, "20082", EVENT_NIGHT_LIGHT_ENABLED, map);
    }

    public static final void collectQsFlashlightStatusEvent(Context context, int i, boolean z) {
        HashMap map = new HashMap();
        if (z) {
            flashLightTurnedOnTime = System.currentTimeMillis();
            map.put(EVENT_FLASHLIGHT_SWITCH_ENABLED, "1");
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis() - flashLightTurnedOnTime;
            map.put(EVENT_FLASHLIGHT_SWITCH_ENABLED, "0");
            map.put(EVENT_FLASHLIGHT_TURN_ON_DURATION, String.valueOf(jCurrentTimeMillis / 1000));
            map.put(EVENT_FLASHLIGHT_LEVEL_WHEN_OFF, String.valueOf(i));
        }
        OplusTrackProxyUtil.onCommon(context, "20082", QS_FLASHLIGHT_OFF_EVENT_ID, map);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "20082-->".concat("collectQsFlashlightStatusEvent ,eventMap = " + map));
        }
    }
}
