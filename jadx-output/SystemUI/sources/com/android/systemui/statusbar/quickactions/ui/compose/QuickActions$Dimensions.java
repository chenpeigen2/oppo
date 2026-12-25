package com.android.systemui.statusbar.quickactions.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class QuickActions$Dimensions {
    public static final QuickActions$Dimensions INSTANCE = new QuickActions$Dimensions();

    public final float getEdgePadding(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-64138778, i, -1, "com.android.systemui.statusbar.quickactions.ui.compose.QuickActions.Dimensions.<get-EdgePadding> (QuickActionsOverlay.kt:192)");
        }
        float fM4514constructorimpl = Dp.m4514constructorimpl(12.0f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fM4514constructorimpl;
    }
}
