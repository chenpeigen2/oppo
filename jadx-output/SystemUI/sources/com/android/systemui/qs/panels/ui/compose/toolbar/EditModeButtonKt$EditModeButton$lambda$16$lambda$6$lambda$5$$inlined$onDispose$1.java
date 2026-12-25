package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeButtonKt$EditModeButton$lambda$16$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ EditModeButtonViewModel $receiver$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$receiver$inlined.onTooltipDisposed();
    }
}
