package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.Transformation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TransitionBuilder extends BaseTransitionBuilder {
    static /* synthetic */ void getCuj$annotations() {
    }

    static /* synthetic */ void sharedElement$default(TransitionBuilder transitionBuilder, ElementMatcher elementMatcher, boolean z, SceneKey sceneKey, int i) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            sceneKey = null;
        }
        transitionBuilder.sharedElement(elementMatcher, z, sceneKey);
    }

    static /* synthetic */ void timestampRange$default(TransitionBuilder transitionBuilder, Integer num, Integer num2, Easing easing, Function1 function1, int i) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            easing = EasingKt.getLinearEasing();
        }
        transitionBuilder.timestampRange(num, num2, easing, function1);
    }

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void anchoredSize(ElementMatcher elementMatcher, ElementKey elementKey, boolean z, boolean z2);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void anchoredTranslate(ElementMatcher elementMatcher, ElementKey elementKey);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void fade(ElementMatcher elementMatcher);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder
    /* synthetic */ void fractionRange(Float f, Float f2, Easing easing, Function1 function1);

    Integer getCuj();

    String getCujTag();

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder
    /* synthetic */ UserActionDistance getDistance();

    SwipeDirection getIntrinsicDirection();

    AnimationSpec getSpec();

    TransitionState.Transition getTransition();

    void reversed(Function1 function1);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* renamed from: scaleDraw-moWRBKg */
    /* synthetic */ void mo4863scaleDrawmoWRBKg(ElementMatcher elementMatcher, float f, float f2, long j);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void scaleSize(ElementMatcher elementMatcher, float f, float f2);

    void setCuj(Integer num);

    void setCujTag(String str);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder
    /* synthetic */ void setDistance(UserActionDistance userActionDistance);

    void setIntrinsicDirection(SwipeDirection swipeDirection);

    void setSpec(AnimationSpec animationSpec);

    void sharedElement(ElementMatcher elementMatcher, boolean z, ContentKey contentKey);

    void timestampRange(Integer num, Integer num2, Easing easing, Function1 function1);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void transformation(ElementMatcher elementMatcher, Transformation.Factory factory);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* synthetic */ void translate(ElementMatcher elementMatcher, Edge edge, boolean z);

    @Override // com.android.compose.animation.scene.BaseTransitionBuilder, com.android.compose.animation.scene.PropertyTransformationBuilder
    /* renamed from: translate-VpY3zN4 */
    /* synthetic */ void mo4864translateVpY3zN4(ElementMatcher elementMatcher, float f, float f2);
}
