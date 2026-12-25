package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.notifications.ui.viewmodel.NotificationsShadeOverlayContentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationsShadeOverlay$Content$lambda$9$lambda$8$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ NotificationsShadeOverlayContentViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$viewModel$inlined.onShadeOverlayBoundsChanged(null);
    }
}
