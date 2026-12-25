package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModelImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationRuleEditKt$NotificationRuleEdit$lambda$2$lambda$1$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ NotificationRuleEditViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ((NotificationRuleEditViewModelImpl) this.$viewModel$inlined).cleanUp();
    }
}
