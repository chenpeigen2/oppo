package com.android.systemui.scene.ui.composable;

import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.scene.ui.composable.transitions.FromBouncerTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromCommunalToQuickSettingsTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromDreamToQuickSettingsTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromGoneToQuickSettingsTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromGoneToSplitShadeTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToOccludedTransitionKt;
import com.android.systemui.scene.ui.composable.transitions.FromLockscreenToQuickSettingsSceneTransitionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                FromLockscreenToOccludedTransitionKt.lockscreenToOccludedTransition(transitionBuilder, 1.0d);
                break;
            case 1:
                FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
                break;
            case 2:
                FromGoneToSplitShadeTransitionKt.goneToSplitShadeTransition(transitionBuilder, 1.0d);
                break;
            case 3:
                FromGoneToQuickSettingsTransitionKt.goneToQuickSettingsTransition(transitionBuilder, 1.0d);
                break;
            case 4:
                FromGoneToQuickSettingsTransitionKt.goneToQuickSettingsTransition(transitionBuilder, 0.9d);
                break;
            case 5:
                FromCommunalToQuickSettingsTransitionKt.communalToQuickSettingsTransition(transitionBuilder, 1.0d);
                break;
            case 6:
                FromLockscreenToQuickSettingsSceneTransitionKt.lockscreenToQuickSettingsSceneTransition(transitionBuilder, 1.0d);
                break;
            case 7:
                FromDreamToQuickSettingsTransitionKt.dreamToQuickSettingsTransition(transitionBuilder, 1.0d);
                break;
            case 8:
                FromGoneToQuickSettingsTransitionKt.goneToQuickSettingsTransition(transitionBuilder, 1.0d);
                break;
            case 9:
                FromGoneToSplitShadeTransitionKt.goneToSplitShadeTransition(transitionBuilder, 1.0d);
                break;
            default:
                FromLockscreenToQuickSettingsSceneTransitionKt.lockscreenToQuickSettingsSceneTransition(transitionBuilder, 1.0d);
                break;
        }
        return Unit.INSTANCE;
    }
}
