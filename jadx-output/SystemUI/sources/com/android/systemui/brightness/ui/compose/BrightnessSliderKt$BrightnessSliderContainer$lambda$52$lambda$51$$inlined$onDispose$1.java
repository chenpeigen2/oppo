package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BrightnessSliderKt$BrightnessSliderContainer$lambda$52$lambda$51$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableState $dragging$delegate$inlined;
    public /* synthetic */ MutableState $enabled$delegate$inlined;
    public /* synthetic */ BrightnessSliderViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        MutableState mutableState = this.$dragging$delegate$inlined;
        Boolean bool = Boolean.FALSE;
        mutableState.setValue(bool);
        this.$viewModel$inlined.setIsDragging(false);
        this.$enabled$delegate$inlined.setValue(bool);
    }
}
