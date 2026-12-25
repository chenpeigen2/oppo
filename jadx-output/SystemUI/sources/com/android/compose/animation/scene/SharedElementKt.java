package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.debug.StlDebugConfig;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SharedElementKt {
    public static final boolean isSharedElementEnabled(ElementKey elementKey, TransitionState.Transition transition) {
        SharedElementTransformation sharedElementTransformation = sharedElementTransformation(elementKey, transition);
        if (sharedElementTransformation != null) {
            return sharedElementTransformation.getEnabled$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        }
        return true;
    }

    public static final SharedElementTransformation sharedElementTransformation(ElementKey elementKey, TransitionState.Transition transition) {
        TransformationSpecImpl transformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = transition.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        ElementTransformations elementTransformationsTransformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = transformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.transformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, transition.getFromContent());
        SharedElementTransformation shared = elementTransformationsTransformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout != null ? elementTransformationsTransformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.getShared() : null;
        ElementTransformations elementTransformationsTransformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout2 = transformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.transformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(elementKey, transition.getToContent());
        SharedElementTransformation shared2 = elementTransformationsTransformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout2 != null ? elementTransformationsTransformations$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout2.getShared() : null;
        if (Intrinsics.areEqual(shared, shared2)) {
            return shared;
        }
        ElementKt$$ExternalSyntheticBUOutline0.m("Different sharedElement() transformations matched ", elementKey, " (from=", shared, " to=", shared2, ")");
        return null;
    }

    public static final boolean shouldPlaceSharedElement(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition) {
        ContentKey contentKeyContentDuringTransition = elementKey.getContentPicker().contentDuringTransition(elementKey, transition, sceneTransitionLayoutImpl.content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(transition.getFromContent()).getGlobalZIndex(), sceneTransitionLayoutImpl.content$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(transition.getToContent()).getGlobalZIndex());
        StlDebugConfig stlDebugConfig = StlDebugConfig.INSTANCE;
        return Intrinsics.areEqual(contentKeyContentDuringTransition, contentKey) || sceneTransitionLayoutImpl.isAncestorContent$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKeyContentDuringTransition);
    }
}
