package com.android.systemui.screencapture.sharescreen.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import java.lang.invoke.VarHandle;
import kotlin.NotImplementedError;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmallScreenCaptureShareScreenContent implements ScreenCaptureContent {
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    public void Content(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-659251610);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-659251610, i, -1, "com.android.systemui.screencapture.sharescreen.smallscreen.ui.compose.SmallScreenCaptureShareScreenContent.Content (SmallScreenCaptureShareScreenContent.kt:25)");
            }
            throw new NotImplementedError("An operation is not implemented: NOT_IMPLEMENTED");
        }
        composerStartRestartGroup.skipToGroupEnd();
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0 smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0 = new SmallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0();
            smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0.f$0 = this;
            smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenCaptureShareScreenContent$$ExternalSyntheticLambda0);
        }
    }
}
