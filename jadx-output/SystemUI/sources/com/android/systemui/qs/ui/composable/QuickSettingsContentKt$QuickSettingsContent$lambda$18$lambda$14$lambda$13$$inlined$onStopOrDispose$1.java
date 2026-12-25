package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsContentKt$QuickSettingsContent$lambda$18$lambda$14$lambda$13$$inlined$onStopOrDispose$1 implements LifecycleStopOrDisposeEffectResult {
    public /* synthetic */ MutableState $listening$delegate$inlined;

    @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
    public final void runStopOrDisposeEffect() {
        this.$listening$delegate$inlined.setValue(Boolean.FALSE);
    }
}
