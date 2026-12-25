package com.android.systemui.qs.ui.composable;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsSceneContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsSceneKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ QuickSettingsSceneContentViewModel f$0;
    public /* synthetic */ MutableSceneTransitionLayoutState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QuickSettingsSceneContentViewModel quickSettingsSceneContentViewModel = this.f$0;
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.f$1;
        QuickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1 quickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1 = new QuickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1();
        quickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1.$viewModel$inlined = quickSettingsSceneContentViewModel;
        quickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1.$sceneState$inlined = mutableSceneTransitionLayoutState;
        VarHandle.storeStoreFence();
        return quickSettingsSceneKt$QuickSettingsScene$lambda$22$lambda$9$lambda$8$$inlined$onDispose$1;
    }
}
