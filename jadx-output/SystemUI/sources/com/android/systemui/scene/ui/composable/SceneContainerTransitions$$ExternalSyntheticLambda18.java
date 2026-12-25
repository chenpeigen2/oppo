package com.android.systemui.scene.ui.composable;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.qs.panels.ui.viewmodel.AnimateQsTilesViewModel;
import com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda18 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnimateQsTilesViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AnimateQsTilesViewModel animateQsTilesViewModel = this.f$0;
        TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
        switch (i) {
            case 0:
                SceneContainerTransitions$$ExternalSyntheticLambda82 sceneContainerTransitions$$ExternalSyntheticLambda82 = new SceneContainerTransitions$$ExternalSyntheticLambda82(0);
                sceneContainerTransitions$$ExternalSyntheticLambda82.f$0 = animateQsTilesViewModel;
                VarHandle.storeStoreFence();
                FromShadeToQuickSettingsTransitionKt.quickSettingsToShadeTransition(transitionBuilder, 1.0d, sceneContainerTransitions$$ExternalSyntheticLambda82);
                break;
            default:
                SceneContainerTransitions$$ExternalSyntheticLambda82 sceneContainerTransitions$$ExternalSyntheticLambda822 = new SceneContainerTransitions$$ExternalSyntheticLambda82(1);
                sceneContainerTransitions$$ExternalSyntheticLambda822.f$0 = animateQsTilesViewModel;
                VarHandle.storeStoreFence();
                FromShadeToQuickSettingsTransitionKt.shadeToQuickSettingsTransition(transitionBuilder, 1.0d, sceneContainerTransitions$$ExternalSyntheticLambda822);
                break;
        }
        return Unit.INSTANCE;
    }
}
