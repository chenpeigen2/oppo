package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PasswordBouncerKt$PasswordBouncer$lambda$11$lambda$10$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ PasswordBouncerViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$viewModel$inlined.resetTextFieldFocus();
    }
}
