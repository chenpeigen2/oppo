package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsShadeOverlay$Content$lambda$14$lambda$13$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ QuickSettingsShadeOverlayContentViewModel $contentViewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.$contentViewModel$inlined;
        quickSettingsShadeOverlayContentViewModel.onPanelShapeInWindowChanged(null);
        quickSettingsShadeOverlayContentViewModel.onShadeOverlayBoundsChanged(null);
    }
}
