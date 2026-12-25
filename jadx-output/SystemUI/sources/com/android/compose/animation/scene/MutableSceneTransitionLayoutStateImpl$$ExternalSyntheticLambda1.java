package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.compose.animation.scene.transformation.TransformationMatcher;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MutableSceneTransitionLayoutStateImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MutableSceneTransitionLayoutStateImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List<TransitionState> transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.f$0.getTransitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.size();
        for (int i = 0; i < size; i++) {
            TransitionState transitionState = transitionStates$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.get(i);
            if (transitionState instanceof TransitionState.Transition) {
                List<TransformationMatcher> transformationMatchers = ((TransitionState.Transition) transitionState).getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getTransformationMatchers();
                int size2 = transformationMatchers.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Transformation.Factory factory = transformationMatchers.get(i2).getFactory();
                    if ((factory instanceof SharedElementTransformation.Factory) && ((SharedElementTransformation.Factory) factory).getElevateInContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() != null) {
                        listCreateListBuilder.add(factory);
                    }
                }
            }
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }
}
