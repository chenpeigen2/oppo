package com.android.systemui.screencapture.cast.ui.compose;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureCastContent implements ScreenCaptureContent {
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    public void Content(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(614032293);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(614032293, i, -1, "com.android.systemui.screencapture.cast.ui.compose.ScreenCaptureCastContent.Content (ScreenCaptureCastContent.kt:26)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk("Not yet implemented", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureCastContent$$ExternalSyntheticLambda0 screenCaptureCastContent$$ExternalSyntheticLambda0 = new ScreenCaptureCastContent$$ExternalSyntheticLambda0();
            screenCaptureCastContent$$ExternalSyntheticLambda0.f$0 = this;
            screenCaptureCastContent$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureCastContent$$ExternalSyntheticLambda0);
        }
    }
}
