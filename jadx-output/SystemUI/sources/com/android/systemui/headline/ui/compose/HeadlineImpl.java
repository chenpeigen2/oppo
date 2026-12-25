package com.android.systemui.headline.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HeadlineImpl implements Headline {
    @Override // com.android.systemui.headline.ui.compose.Headline
    public void Content(HeadlineViewModel headlineViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1652874087);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(headlineViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1652874087, i2, -1, "com.android.systemui.headline.ui.compose.HeadlineImpl.Content (HeadlineImpl.kt:91)");
            }
            HeadlineImplKt.Headline(headlineViewModel, SizeKt.m491height3ABfNKs(modifier, HeadlineImplKt.HeadlineHeight), composerStartRestartGroup, i2 & 14, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HeadlineImpl$$ExternalSyntheticLambda0 headlineImpl$$ExternalSyntheticLambda0 = new HeadlineImpl$$ExternalSyntheticLambda0();
            headlineImpl$$ExternalSyntheticLambda0.f$0 = this;
            headlineImpl$$ExternalSyntheticLambda0.f$1 = headlineViewModel;
            headlineImpl$$ExternalSyntheticLambda0.f$2 = modifier;
            headlineImpl$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(headlineImpl$$ExternalSyntheticLambda0);
        }
    }
}
