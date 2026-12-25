package com.android.compose.animation.scene;

import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.Density;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.mechanics.UserActionGestureFlag;
import com.android.mechanics.MutableDragOffsetGestureContext;
import com.android.mechanics.spec.MotionSpec;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SwipeAnimationKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.SwipeAnimationKt$createSwipeAnimation$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        final /* synthetic */ MutableDragOffsetGestureContext $gestureContext;
        final /* synthetic */ Ref$ObjectRef<MotionSpec> $gestureSpec;
        final /* synthetic */ boolean $isUpOrLeft;
        final /* synthetic */ Ref$FloatRef $lastDistance;
        final /* synthetic */ SceneTransitionLayoutImpl $layoutImpl;
        final /* synthetic */ Orientation $orientation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$FloatRef ref$FloatRef, boolean z, MutableDragOffsetGestureContext mutableDragOffsetGestureContext, Ref$ObjectRef ref$ObjectRef, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Orientation orientation) {
            super(1, Intrinsics.Kotlin.class, "distance", "createSwipeAnimation$distance(Lkotlin/jvm/internal/Ref$FloatRef;ZLcom/android/mechanics/MutableDragOffsetGestureContext;Lkotlin/jvm/internal/Ref$ObjectRef;Lcom/android/compose/animation/scene/SceneTransitionLayoutImpl;Landroidx/compose/foundation/gestures/Orientation;Lcom/android/compose/animation/scene/SwipeAnimation;)F", 0);
            this.$lastDistance = ref$FloatRef;
            this.$isUpOrLeft = z;
            this.$gestureContext = mutableDragOffsetGestureContext;
            this.$gestureSpec = ref$ObjectRef;
            this.$layoutImpl = sceneTransitionLayoutImpl;
            this.$orientation = orientation;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            SwipeAnimation swipeAnimation = (SwipeAnimation) obj;
            Ref$FloatRef ref$FloatRef = this.$lastDistance;
            boolean z = this.$isUpOrLeft;
            MutableDragOffsetGestureContext mutableDragOffsetGestureContext = this.$gestureContext;
            SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.$layoutImpl;
            Orientation orientation = this.$orientation;
            float f = ref$FloatRef.element;
            if (f == 0.0f) {
                UserActionDistance distance = swipeAnimation.getContentTransition().getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getDistance();
                if (distance == null) {
                    distance = DefaultSwipeDistance.INSTANCE;
                }
                float fAbsoluteDistance = distance.absoluteDistance(sceneTransitionLayoutImpl.getUserActionGestureScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), swipeAnimation.getFromContent(), swipeAnimation.getToContent(), orientation);
                if (fAbsoluteDistance <= 0.0f) {
                    f = 0.0f;
                } else {
                    if (z) {
                        float dragOffset = mutableDragOffsetGestureContext.getDragOffset();
                        fAbsoluteDistance = -fAbsoluteDistance;
                        if (dragOffset < fAbsoluteDistance) {
                            dragOffset = fAbsoluteDistance;
                        }
                        mutableDragOffsetGestureContext.setDragOffset(dragOffset <= 0.0f ? dragOffset : 0.0f);
                    } else {
                        float dragOffset2 = mutableDragOffsetGestureContext.getDragOffset();
                        float f2 = dragOffset2 >= 0.0f ? dragOffset2 : 0.0f;
                        if (f2 > fAbsoluteDistance) {
                            f2 = fAbsoluteDistance;
                        }
                        mutableDragOffsetGestureContext.setDragOffset(f2);
                    }
                    f = fAbsoluteDistance;
                    ref$FloatRef.element = f;
                    UserActionGestureFlag.INSTANCE.getClass();
                }
            }
            return Float.valueOf(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final SwipeAnimation createSwipeAnimation(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, UserActionResult userActionResult, boolean z, Orientation orientation, MutableDragOffsetGestureContext mutableDragOffsetGestureContext, DecayAnimationSpec decayAnimationSpec, float f) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = f;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = f == 0.0f ? MotionSpec.Companion.getInitiallyUndefined() : MotionSpec.Companion.getIdentity();
        MutableSceneTransitionLayoutStateImpl state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(ref$FloatRef, z, mutableDragOffsetGestureContext, ref$ObjectRef, sceneTransitionLayoutImpl, orientation);
        Density density$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = sceneTransitionLayoutImpl.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        float fMo4898getVelocityThresholdD9Ej5fM = sceneTransitionLayoutImpl.getSwipeDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().mo4898getVelocityThresholdD9Ej5fM();
        if (userActionResult instanceof UserActionResult.ChangeScene) {
            UserActionResult.ChangeScene changeScene = (UserActionResult.ChangeScene) userActionResult;
            return new ChangeSceneSwipeTransition(new SwipeAnimation(state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.getCurrentScene(), changeScene.getToScene(), z, userActionResult.getRequiresFullDistanceSwipe(), anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpec, density$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, fMo4898getVelocityThresholdD9Ej5fM), changeScene.getTransitionKey(), null).getSwipeAnimation();
        }
        if (userActionResult instanceof UserActionResult.ShowOverlay) {
            SceneKey currentScene = state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.getCurrentScene();
            UserActionResult.ShowOverlay showOverlay = (UserActionResult.ShowOverlay) userActionResult;
            OverlayKey overlay = showOverlay.getOverlay();
            return new ShowOrHideOverlaySwipeTransition(new SwipeAnimation(state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, currentScene, overlay, z, userActionResult.getRequiresFullDistanceSwipe(), anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpec, density$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, fMo4898getVelocityThresholdD9Ej5fM), overlay, currentScene, showOverlay.getTransitionKey(), null).getSwipeAnimation();
        }
        if (userActionResult instanceof UserActionResult.HideOverlay) {
            SceneKey currentScene2 = state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.getCurrentScene();
            UserActionResult.HideOverlay hideOverlay = (UserActionResult.HideOverlay) userActionResult;
            OverlayKey overlay2 = hideOverlay.getOverlay();
            return new ShowOrHideOverlaySwipeTransition(new SwipeAnimation(state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, overlay2, currentScene2, z, userActionResult.getRequiresFullDistanceSwipe(), anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpec, density$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, fMo4898getVelocityThresholdD9Ej5fM), overlay2, currentScene2, hideOverlay.getTransitionKey(), null).getSwipeAnimation();
        }
        if (!(userActionResult instanceof UserActionResult.ReplaceByOverlay)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        ContentKey key = sceneTransitionLayoutImpl.contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getKey();
        if (key instanceof SceneKey) {
            Path$$ExternalSyntheticBUOutline0.m$1("ReplaceByOverlay can only be called when an overlay is shown");
            return null;
        }
        if (!(key instanceof OverlayKey)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        OverlayKey overlayKey = (OverlayKey) key;
        UserActionResult.ReplaceByOverlay replaceByOverlay = (UserActionResult.ReplaceByOverlay) userActionResult;
        return new ReplaceOverlaySwipeTransition(new SwipeAnimation(state$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, overlayKey, replaceByOverlay.getOverlay(), z, userActionResult.getRequiresFullDistanceSwipe(), anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpec, density$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout, fMo4898getVelocityThresholdD9Ej5fM), replaceByOverlay.getTransitionKey(), null).getSwipeAnimation();
    }
}
