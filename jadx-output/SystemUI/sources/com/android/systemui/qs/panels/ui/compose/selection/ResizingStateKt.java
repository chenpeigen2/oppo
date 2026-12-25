package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.qs.pipeline.shared.TileSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ResizingStateKt {
    public static final ResizingState rememberResizingState(TileSpec tileSpec, boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1708041680, i, -1, "com.android.systemui.qs.panels.ui.compose.selection.rememberResizingState (ResizingState.kt:32)");
        }
        boolean z2 = (((i & 14) ^ 6) > 4 && composer.changed(tileSpec)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ResizingState(tileSpec, z);
            composer.updateRememberedValue(objRememberedValue);
        }
        ResizingState resizingState = (ResizingState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return resizingState;
    }
}
