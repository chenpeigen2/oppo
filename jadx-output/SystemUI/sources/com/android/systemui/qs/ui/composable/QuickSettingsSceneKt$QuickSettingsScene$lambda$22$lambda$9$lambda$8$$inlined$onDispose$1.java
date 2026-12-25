package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.ui.composable.QuickSettingsScene;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableSceneTransitionLayoutState $sceneState$inlined;
    public /* synthetic */ QuickSettingsSceneContentViewModel $viewModel$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$viewModel$inlined.getQsContainerViewModel().getEditModeViewModel().stopEditing();
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$sceneState$inlined;
        mutableSceneTransitionLayoutState.snapTo(QuickSettingsScene.Companion.InternalScenes.INSTANCE.getQS(), mutableSceneTransitionLayoutState.getTransitionState().getCurrentOverlays());
    }
}
