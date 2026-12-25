package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.shade.ui.composable.ShadeScene;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ QuickSettingsContainerViewModel $qsContainerViewModel$inlined;
    public /* synthetic */ MutableSceneTransitionLayoutState $sceneState$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$qsContainerViewModel$inlined.getEditModeViewModel().stopEditing();
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.$sceneState$inlined;
        mutableSceneTransitionLayoutState.snapTo(ShadeScene.Companion.SplitShadeInternalScenes.INSTANCE.getQS(), mutableSceneTransitionLayoutState.getTransitionState().getCurrentOverlays());
    }
}
