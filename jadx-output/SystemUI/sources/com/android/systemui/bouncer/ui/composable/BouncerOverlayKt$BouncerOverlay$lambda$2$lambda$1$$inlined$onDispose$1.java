package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerOverlayKt$BouncerOverlay$lambda$2$lambda$1$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ BouncerOverlayContentViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$viewModel$inlined.onUiDestroyed();
    }
}
