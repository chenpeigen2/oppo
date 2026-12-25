package com.android.compose.animation.scene;

import com.android.compose.animation.scene.mechanics.UserActionGestureFlag;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.ui.util.SpaceVectorConverter;
import com.android.compose.ui.util.SpaceVectorConverterKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DragControllerImpl implements NestedDraggable.Controller, SpaceVectorConverter {
    public final /* synthetic */ SpaceVectorConverter $$delegate_0;
    private final DraggableHandler draggableHandler;
    private final MutableSceneTransitionLayoutStateImpl layoutState;
    private SwipeAnimation swipeAnimation;
    private final Swipes swipes;

    public DragControllerImpl(DraggableHandler draggableHandler, Swipes swipes, SwipeAnimation swipeAnimation) {
        this.$$delegate_0 = SpaceVectorConverterKt.SpaceVectorConverter(draggableHandler.getOrientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        this.draggableHandler = draggableHandler;
        this.swipes = swipes;
        this.swipeAnimation = swipeAnimation;
        this.layoutState = draggableHandler.getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getState$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        if (isDrivingTransition()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Multiple controllers with the same SwipeTransition");
            throw null;
        }
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public /* bridge */ /* synthetic */ boolean getAutoStopNestedDrags() {
        return super.getAutoStopNestedDrags();
    }

    public final MutableSceneTransitionLayoutStateImpl getLayoutState() {
        return this.layoutState;
    }

    public final SwipeAnimation getSwipeAnimation() {
        return this.swipeAnimation;
    }

    public final Swipes getSwipes() {
        return this.swipes;
    }

    public final boolean isDrivingTransition() {
        return Intrinsics.areEqual(this.layoutState.getTransitionState(), this.swipeAnimation.getContentTransition());
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final boolean isReadyToDrag() {
        if (!this.layoutState.getDeferTransitionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) {
            return true;
        }
        ElementStateScopeImpl elementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout = this.draggableHandler.getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getElementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout();
        return (elementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.mo4861targetSizeGG5KONw(this.swipeAnimation.getFromContent()) == null || elementStateScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout.mo4861targetSizeGG5KONw(this.swipeAnimation.getToContent()) == null) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036 A[PHI: r5
  0x0036: PHI (r5v7 float) = (r5v5 float), (r5v3 float) binds: [B:28:0x0042, B:20:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038 A[PHI: r1
  0x0038: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:28:0x0042, B:20:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.compose.gesture.NestedDraggable.Controller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float onDrag(float r6) {
        /*
            r5 = this;
            com.android.compose.animation.scene.SwipeAnimation r0 = r5.swipeAnimation
            r1 = 0
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 != 0) goto L8
            goto L4e
        L8:
            boolean r5 = r5.isDrivingTransition()
            if (r5 == 0) goto L4e
            boolean r5 = r0.isAnimatingOffset()
            if (r5 == 0) goto L15
            goto L4e
        L15:
            float r5 = r0.distance()
            com.android.mechanics.MutableDragOffsetGestureContext r2 = r0.getGestureContext()
            float r2 = r2.getDragOffset()
            float r3 = r2 + r6
            int r4 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r4 != 0) goto L28
            goto L45
        L28:
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 <= 0) goto L3a
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 >= 0) goto L31
            goto L32
        L31:
            r1 = r3
        L32:
            int r6 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r6 <= 0) goto L38
        L36:
            r6 = r5
            goto L45
        L38:
            r6 = r1
            goto L45
        L3a:
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 >= 0) goto L3f
            goto L40
        L3f:
            r5 = r3
        L40:
            int r6 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r6 <= 0) goto L36
            goto L38
        L45:
            com.android.mechanics.MutableDragOffsetGestureContext r5 = r0.getGestureContext()
            r5.setDragOffset(r6)
            float r6 = r6 - r2
            return r6
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.DragControllerImpl.onDrag(float):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    @Override // com.android.compose.gesture.NestedDraggable.Controller
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onDragStopped(float r8, kotlin.jvm.functions.Function1 r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            com.android.compose.animation.scene.SwipeAnimation r0 = r7.swipeAnimation
            boolean r1 = r7.isDrivingTransition()
            r2 = 0
            if (r1 == 0) goto La9
            boolean r1 = r0.isAnimatingOffset()
            if (r1 == 0) goto L11
            goto La9
        L11:
            com.android.compose.animation.scene.ContentKey r1 = r0.getToContent()
            float r3 = r0.getEffectiveDragOffset()
            float r4 = r0.distance()
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L23
            goto L9a
        L23:
            com.android.compose.animation.scene.mechanics.UserActionGestureFlag r6 = com.android.compose.animation.scene.mechanics.UserActionGestureFlag.INSTANCE
            r6.getClass()
            com.android.compose.animation.scene.ContentKey r6 = r0.getCurrentContent()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            boolean r6 = r0.getRequiresFullDistanceSwipe()
            if (r6 == 0) goto L40
            if (r1 != 0) goto L40
            float r3 = r3 / r4
            r7 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 < 0) goto L9a
            goto L94
        L40:
            com.android.compose.animation.scene.DraggableHandler r6 = r7.draggableHandler
            float r6 = r6.getVelocityThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            com.android.compose.animation.scene.DraggableHandler r7 = r7.draggableHandler
            float r7 = r7.getPositionalThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            if (r5 >= 0) goto L72
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 > 0) goto L9a
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 < 0) goto L57
            goto L9a
        L57:
            float r2 = -r6
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 <= 0) goto L94
            float r7 = -r7
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 > 0) goto L63
            if (r1 == 0) goto L94
        L63:
            float r7 = r3 - r4
            float r7 = java.lang.Math.abs(r7)
            float r1 = java.lang.Math.abs(r3)
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 >= 0) goto L9a
            goto L94
        L72:
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 < 0) goto L9a
            float r2 = -r6
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 > 0) goto L7c
            goto L9a
        L7c:
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 >= 0) goto L94
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 < 0) goto L86
            if (r1 == 0) goto L94
        L86:
            float r7 = r3 - r4
            float r7 = java.lang.Math.abs(r7)
            float r1 = java.lang.Math.abs(r3)
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 >= 0) goto L9a
        L94:
            com.android.compose.animation.scene.ContentKey r7 = r0.getToContent()
        L98:
            r2 = r7
            goto L9f
        L9a:
            com.android.compose.animation.scene.ContentKey r7 = r0.getFromContent()
            goto L98
        L9f:
            r3 = 0
            r6 = 4
            r1 = r8
            r4 = r9
            r5 = r10
            java.lang.Object r7 = com.android.compose.animation.scene.SwipeAnimation.animateOffset$default(r0, r1, r2, r3, r4, r5, r6)
            return r7
        La9:
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.DragControllerImpl.onDragStopped(float, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setSwipeAnimation(SwipeAnimation swipeAnimation) {
        this.swipeAnimation = swipeAnimation;
    }

    public final boolean shouldCommitSwipeWithUserActionGesture(float f, float f2, float f3, boolean z, boolean z2, Boolean bool) {
        UserActionGestureFlag.INSTANCE.getClass();
        throw new IllegalStateException("New code path not supported when com.android.systemui.stl_user_action_gesture is disabled.");
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toFloat-TH1AsA0$1, reason: not valid java name */
    public final float mo4866toFloatTH1AsA0$1(long j) {
        return this.$$delegate_0.mo4866toFloatTH1AsA0$1(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toFloat-k-4lQ0M$1, reason: not valid java name */
    public final float mo4867toFloatk4lQ0M$1(long j) {
        return this.$$delegate_0.mo4867toFloatk4lQ0M$1(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toIntOffset-Bjo55l4, reason: not valid java name */
    public final long mo4868toIntOffsetBjo55l4(int i) {
        return this.$$delegate_0.mo4868toIntOffsetBjo55l4(i);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toOffset-tuRUvjQ$1, reason: not valid java name */
    public final long mo4869toOffsettuRUvjQ$1(float f) {
        return this.$$delegate_0.mo4869toOffsettuRUvjQ$1(f);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* renamed from: toVelocity-adjELrA$1, reason: not valid java name */
    public final long mo4870toVelocityadjELrA$1(float f) {
        return this.$$delegate_0.mo4870toVelocityadjELrA$1(f);
    }

    public final void updateTransition(SwipeAnimation swipeAnimation, boolean z) {
        if (z || isDrivingTransition()) {
            this.layoutState.startTransitionImmediately(this.draggableHandler.getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getAnimationScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), swipeAnimation.getContentTransition(), true);
        }
        this.swipeAnimation = swipeAnimation;
    }
}
