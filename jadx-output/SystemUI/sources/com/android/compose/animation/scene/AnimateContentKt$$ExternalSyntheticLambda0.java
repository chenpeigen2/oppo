package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimateContentKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TransitionState.Transition f$0;
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Float f;
        TransitionState.Transition transition = this.f$0;
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = this.f$1;
        AnimationSpec progressSpec = transition.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getProgressSpec();
        if (progressSpec == null) {
            progressSpec = mutableSceneTransitionLayoutStateImpl.getMotionScheme().defaultSpatialSpec();
        }
        SpringSpec springSpec = progressSpec instanceof SpringSpec ? (SpringSpec) progressSpec : null;
        float fFloatValue = (springSpec == null || (f = (Float) springSpec.getVisibilityThreshold()) == null) ? 0.001f : f.floatValue();
        TransitionState.Transition replacedTransition = transition.getReplacedTransition();
        return AnimatableKt.Animatable(replacedTransition != null ? replacedTransition.getProgress() : 0.0f, fFloatValue);
    }
}
