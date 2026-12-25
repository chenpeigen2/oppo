package com.android.wm.shell.fullscreen;

import android.content.ComponentName;
import android.content.Context;
import java.util.HashMap;
import oplus.util.OplusStatistics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SmartMultiWindowStatisticHelper {
    private static final int DEFAULT_FULL_WINDOW_MAP_SIZE = 1;
    private static final int DEFAULT_INSIDE_APP_MAP_SIZE = 3;
    private static final String INSIDE_APP_PS_RECOMMENDATION = "inside_app_ps_recommendation_button";
    private static final String ON_CANCELED_EVENT_VALUE = "2";
    private static final String ON_CONFIRMED_EVENT_VALUE = "1";
    private static final String SPLIT_SCREEN_EVENT_GROUP_ID = "20232004";
    private static final String SPLIT_SCREEN_EVENT_ID = "full_window_bar_menu";
    private static final String STATISTICS_APP_ID = "20232";
    private static final String TAG = "SmartMultiWindowStatisticHelper";
    private static final int TYPE_POLICY_APP_TOGGLE = 0;
    private static final String TYPE_POLICY_APP_TOGGLE_EVENT_ID = "ps_recommendation_button_for_loop";
    private static final int TYPE_POLICY_NEW_TASK_LAUNCH = 1;
    private static final String TYPE_POLICY_NEW_TASK_LAUNCH_EVENT_ID = "ps_recommendation_button_for_link";

    public static void eventTracking(Context context, String str, String str2, int i, boolean z) {
        HashMap<String, String> map = getMap(str, str2, z);
        if (i == 0) {
            OplusStatistics.onCommon(context, STATISTICS_APP_ID, SPLIT_SCREEN_EVENT_GROUP_ID, TYPE_POLICY_APP_TOGGLE_EVENT_ID, map, false);
        } else if (i == 1) {
            OplusStatistics.onCommon(context, STATISTICS_APP_ID, SPLIT_SCREEN_EVENT_GROUP_ID, TYPE_POLICY_NEW_TASK_LAUNCH_EVENT_ID, map, false);
        }
    }

    public static void eventTrackingFullWindowBarMenu(Context context, String str) {
        HashMap map = new HashMap(1);
        map.put("button_click", str);
        OplusStatistics.onCommon(context, STATISTICS_APP_ID, SPLIT_SCREEN_EVENT_GROUP_ID, SPLIT_SCREEN_EVENT_ID, map, false);
    }

    public static void eventTrackingInsideAppPs(Context context, ComponentName componentName) {
        if (componentName != null) {
            HashMap map = new HashMap(3);
            map.put("trigger_activity", componentName.getClassName());
            map.put("package_name", componentName.getPackageName());
            OplusStatistics.onCommon(context, STATISTICS_APP_ID, SPLIT_SCREEN_EVENT_GROUP_ID, INSIDE_APP_PS_RECOMMENDATION, map, false);
        }
    }

    private static HashMap<String, String> getMap(String str, String str2, boolean z) {
        HashMap<String, String> map = new HashMap<>();
        if (z) {
            map.put("button_operation", "1");
        } else {
            map.put("button_operation", "2");
        }
        map.put("package_name_a", str);
        map.put("package_name_b", str2);
        return map;
    }
}
