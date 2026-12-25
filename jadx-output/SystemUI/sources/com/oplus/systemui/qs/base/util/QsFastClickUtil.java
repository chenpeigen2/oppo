package com.oplus.systemui.qs.base.util;

import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QsFastClickUtil {
    private static final String TAG = "QsFastClickUtil";
    public static final QsFastClickUtil INSTANCE = new QsFastClickUtil();
    public static final String TYPE_HOTSPOT = "HOTSPOT";
    public static final String TYPE_CELLULAR = "CELLULAR";
    public static final String TYPE_DARK_MODE = "DARK_MODE";
    public static final String TYPE_USERSWITCH = "USER_SWITCH";
    public static final String TYPE_QS_TILE_HIGHLIGHT = "QS_TILE_HIGHLIGHT";
    public static final String TYPE_QS_TILE_FLASHLIGHT = "QS_TILE_FLASHLIGHT";
    public static final String TYPE_QS_SHOW_DIALOG = "QS_SHOW_DIALOG";
    public static final String TYPE_AIRPLANMODE = "AIR_PLAN_MODE";
    public static final String TYPE_QS_EDIT_CLICK = "QS_EDIT_CLICK";
    public static final String TYPE_QS_ADD_TILE_CLICK = "QS_ADD_TILE_CLICK";
    private static final Map<String, Long> lastTimeMap = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(TYPE_HOTSPOT, 0L), TuplesKt.to(TYPE_CELLULAR, 0L), TuplesKt.to(TYPE_DARK_MODE, 0L), TuplesKt.to(TYPE_USERSWITCH, 0L), TuplesKt.to(TYPE_QS_TILE_HIGHLIGHT, 0L), TuplesKt.to(TYPE_QS_TILE_FLASHLIGHT, 0L), TuplesKt.to(TYPE_QS_SHOW_DIALOG, 0L), TuplesKt.to(TYPE_AIRPLANMODE, 0L), TuplesKt.to(TYPE_QS_EDIT_CLICK, 0L), TuplesKt.to(TYPE_QS_ADD_TILE_CLICK, 0L));

    public static final boolean isFastClick(String str) {
        Map<String, Long> map = lastTimeMap;
        long jLongValue = map.getOrDefault(str, 0L).longValue();
        int i = Intrinsics.areEqual(str, TYPE_QS_ADD_TILE_CLICK) ? 200 : Intrinsics.areEqual(str, TYPE_DARK_MODE) ? 900 : 600;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - jLongValue) < i) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
                return true;
            }
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("isFastClick = true, type = ", str, "QsFastClickUtil-->", "SystemUi--QuickSettings");
            return true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("isFastClick = false, type = ", str, "QsFastClickUtil-->", "SystemUi--QuickSettings");
        }
        map.put(str, Long.valueOf(jCurrentTimeMillis));
        return false;
    }
}
