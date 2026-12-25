package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ QuickSettingsContainerViewModel f$0;
    public /* synthetic */ MutableSceneTransitionLayoutState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$0;
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.f$1;
        ShadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1 shadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1 = new ShadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1();
        shadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1.$qsContainerViewModel$inlined = quickSettingsContainerViewModel;
        shadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1.$sceneState$inlined = mutableSceneTransitionLayoutState;
        VarHandle.storeStoreFence();
        return shadeSceneKt$SplitShade$lambda$86$lambda$85$lambda$84$lambda$81$lambda$66$lambda$65$$inlined$onDispose$1;
    }
}
