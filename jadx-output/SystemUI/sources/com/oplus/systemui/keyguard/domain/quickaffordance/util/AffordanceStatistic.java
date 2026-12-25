package com.oplus.systemui.keyguard.domain.quickaffordance.util;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceStatistic {
    private static final String EVENT_ID_SHORTCUT = "keyguard_shortcut_value";
    private static final String EVENT_ID_SHORTCUT_QUERY_DIALOG = "keyguard_shortcut_query_dialog";
    private static final String EVENT_ID_SHORTCUT_SETTING_OPERATION = "keyguard_shortcut_setting_operation_change";
    private static final String EVENT_ID_SHORTCUT_SHOW_DIALOG = "keyguard_shortcut_show_dialog";
    public static final AffordanceStatistic INSTANCE = new AffordanceStatistic();
    private static final String PACKAGE_NAME = "packageName";
    private static final String RESULT = "result";
    private static final String RESULT_CHANGE = "change";
    private static final String RESULT_DISABLE = "disable";
    private static final String RESULT_ENABLE = "enable";
    private static final String RESULT_FAIL = "fail";
    private static final String RESULT_NO_CHANGE = "no_change";
    private static final String RESULT_SUCCESS = "success";
    private static final String SHORTCUT_LEFT = "left";
    private static final String SHORTCUT_RIGHT = "right";
    private static final String TAG = "AffordanceStatistic";

    public static final void collectShortcutQueryDialogStatistic(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("packageName", str), TuplesKt.to("result", z ? "enable" : RESULT_DISABLE));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("query result = ", "AffordanceStatistic-->", "SystemUi--Keyguard", z);
        }
        KeyguardStatistic.sendEventData(context, EVENT_ID_SHORTCUT_QUERY_DIALOG, mapHashMapOf);
    }

    public static final void collectShortcutSettingOperationStatistic(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("packageName", str), TuplesKt.to("result", z ? RESULT_CHANGE : RESULT_NO_CHANGE));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("operation changed = ", "AffordanceStatistic-->", "SystemUi--Keyguard", z);
        }
        KeyguardStatistic.sendEventData(context, EVENT_ID_SHORTCUT_SETTING_OPERATION, mapHashMapOf);
    }

    public static final void collectShortcutShowDialogStatistic(Context context, String str, boolean z) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("packageName", str), TuplesKt.to("result", z ? RESULT_SUCCESS : RESULT_FAIL));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("show dialog result = ", "AffordanceStatistic-->", "SystemUi--Keyguard", z);
        }
        KeyguardStatistic.sendEventData(context, EVENT_ID_SHORTCUT_SHOW_DIALOG, mapHashMapOf);
    }

    public static final void uploadShortcutStatistic(Context context) {
        if (context == null) {
            return;
        }
        AffordanceSqlHelper.Companion companion = AffordanceSqlHelper.Companion;
        String strQueryStartSelection = companion.getInstance().queryStartSelection(context);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to(SHORTCUT_LEFT, strQueryStartSelection), TuplesKt.to(SHORTCUT_RIGHT, companion.getInstance().queryEndSelection(context)));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("left = ", strQueryStartSelection, ", right = ", strQueryStartSelection, "AffordanceStatistic-->"));
        }
        KeyguardStatistic.sendEventData(context, EVENT_ID_SHORTCUT, mapHashMapOf);
    }
}
