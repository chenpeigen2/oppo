package com.oplus.systemui.viewdialog.ui.utils;

import android.content.Context;
import android.os.Trace;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.systemui.util.JankUtils;
import com.android.wm.shell.putt.OnePuttTransitionHandler;
import com.oplus.systemui.qs.media.OplusQsMediaDialogController;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewDialogJankTrace {
    public static final ViewDialogJankTrace INSTANCE = new ViewDialogJankTrace();
    private static final Map<String, Pair<String, Integer>> dialogTraceParams = MapsKt__MapsKt.mapOf(TuplesKt.to("bt", new Pair(JankUtils.CLICK_TO_BLUETOOTH_SECOND_PAGE, 91)), TuplesKt.to("wifi", new Pair(JankUtils.CLICK_TO_WLAN_SECOND_PAGE, 90)), TuplesKt.to(OplusQsMediaDialogController.TAG, new Pair(JankUtils.MUSIC_PANEL_OPEN_DESC, 94)));
    private static final Map<String, Pair<Integer, Integer>> dialogLatencyParams = MapsKt__MapsKt.mapOf(TuplesKt.to("bt", new Pair(Integer.valueOf(OnePuttTransitionHandler.ANIM_SECOND_DURATION), 434)), TuplesKt.to("wifi", new Pair(331, 432)), TuplesKt.to(OplusQsMediaDialogController.TAG, new Pair(335, 436)));

    public final void onDialogAnimationEnd(Context context, String str) {
        Pair<String, Integer> pair = dialogTraceParams.get(str);
        if (pair == null) {
            return;
        }
        Trace.asyncTraceEnd(8L, OpaqueKey$$ExternalSyntheticOutline0.m(pair.getFirst(), "showDetail_"), pair.getSecond().intValue());
        JankUtils.gfxSceneEnd(context, pair.getSecond().intValue());
        Pair<Integer, Integer> pair2 = dialogLatencyParams.get(str);
        if (pair2 == null) {
            return;
        }
        JankUtils.latencySceneEnd(context, pair2.getSecond().intValue());
    }

    public final void onDialogAnimationStart(Context context, String str) {
        Pair<String, Integer> pair = dialogTraceParams.get(str);
        if (pair == null) {
            return;
        }
        JankUtils.gfxSceneBegin(context, pair.getSecond().intValue(), pair.getFirst(), 0L, 4L, false);
        Pair<Integer, Integer> pair2 = dialogLatencyParams.get(str);
        if (pair2 == null) {
            return;
        }
        JankUtils.latencySceneEnd(context, pair2.getFirst().intValue());
    }

    public final void onDialogStartShow(String str) {
        Pair<String, Integer> pair = dialogTraceParams.get(str);
        if (pair == null) {
            return;
        }
        Trace.asyncTraceBegin(8L, OpaqueKey$$ExternalSyntheticOutline0.m(pair.getFirst(), "showDetail_"), pair.getSecond().intValue());
    }
}
