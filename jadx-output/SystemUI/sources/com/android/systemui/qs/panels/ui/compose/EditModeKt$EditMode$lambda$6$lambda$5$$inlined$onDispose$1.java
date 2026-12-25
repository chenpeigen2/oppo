package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeKt$EditMode$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ EditModeViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$viewModel$inlined.stopEditing();
    }
}
