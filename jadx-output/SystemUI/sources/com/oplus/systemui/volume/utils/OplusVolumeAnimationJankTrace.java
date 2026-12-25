package com.oplus.systemui.volume.utils;

import android.content.Context;
import com.android.systemui.util.JankUtils;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeAnimationJankTrace {
    public static final OplusVolumeAnimationJankTrace INSTANCE = new OplusVolumeAnimationJankTrace();
    private static final Map<Integer, String> sceneDesMap = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(HierarchySnapshot.CHANGED_INSETS), JankUtils.VOLUME_BAR_SHOWING_DESC), TuplesKt.to(302, JankUtils.VOLUME_PANEL_SHOWING_DESC));

    public static final void beginScene(Context context, int i) {
        String str = sceneDesMap.get(Integer.valueOf(i));
        if (str == null) {
            return;
        }
        JankUtils.gfxSceneBegin(context, i, str, 0L, 4L, false);
    }

    public static final void endScene(Context context, int i) {
        JankUtils.gfxSceneEnd(context, i);
    }
}
