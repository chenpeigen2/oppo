package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.text.input.KeyboardActionHandler;
import com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel;
import com.android.systemui.bouncer.ui.viewmodel.PasswordBouncerViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PasswordBouncerKt$PasswordBouncer$4$1$1$1$1 implements KeyboardActionHandler {
    public /* synthetic */ PasswordBouncerViewModel $viewModel;

    @Override // androidx.compose.foundation.text.input.KeyboardActionHandler
    public final void onKeyboardAction(Function0 function0) {
        PasswordBouncerViewModel passwordBouncerViewModel = this.$viewModel;
        if (passwordBouncerViewModel.determineIsReadyToAuthenticate()) {
            AuthMethodBouncerViewModel.tryAuthenticate$default(passwordBouncerViewModel, null, false, 3);
        }
    }
}
