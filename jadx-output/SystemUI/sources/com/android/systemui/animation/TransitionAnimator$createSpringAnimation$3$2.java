package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionAnimator$createSpringAnimation$3$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ TransitionAnimator.Controller $controller;
    public /* synthetic */ boolean $isExpandingFullyAbove;
    public /* synthetic */ boolean $moveBackgroundLayerWhenAppVisibilityChanges;
    public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionAnimator.SpringState $springState;
    public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
    public /* synthetic */ GradientDrawable $windowBackgroundLayer;
    public /* synthetic */ TransitionAnimator this$0;

    public /* synthetic */ TransitionAnimator$createSpringAnimation$3$2(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.$springState.setXDone(true);
                TransitionAnimator.SpringState springState = this.$springState;
                TransitionAnimator transitionAnimator = this.this$0;
                TransitionAnimator.Controller controller = this.$controller;
                boolean z2 = this.$isExpandingFullyAbove;
                GradientDrawable gradientDrawable = this.$windowBackgroundLayer;
                ViewGroupOverlay viewGroupOverlay = this.$transitionContainerOverlay;
                ViewOverlay viewOverlay = this.$openingWindowSyncViewOverlay;
                boolean z3 = this.$moveBackgroundLayerWhenAppVisibilityChanges;
                TransitionAnimator.Companion companion = TransitionAnimator.Companion;
                if (springState.isXDone && springState.isYDone && springState.isScaleDone) {
                    transitionAnimator.onAnimationEnd(controller, z2, gradientDrawable, viewGroupOverlay, viewOverlay, z3);
                    break;
                }
                break;
            case 1:
                this.$springState.setYDone(true);
                TransitionAnimator.SpringState springState2 = this.$springState;
                TransitionAnimator transitionAnimator2 = this.this$0;
                TransitionAnimator.Controller controller2 = this.$controller;
                boolean z4 = this.$isExpandingFullyAbove;
                GradientDrawable gradientDrawable2 = this.$windowBackgroundLayer;
                ViewGroupOverlay viewGroupOverlay2 = this.$transitionContainerOverlay;
                ViewOverlay viewOverlay2 = this.$openingWindowSyncViewOverlay;
                boolean z5 = this.$moveBackgroundLayerWhenAppVisibilityChanges;
                TransitionAnimator.Companion companion2 = TransitionAnimator.Companion;
                if (springState2.isXDone && springState2.isYDone && springState2.isScaleDone) {
                    transitionAnimator2.onAnimationEnd(controller2, z4, gradientDrawable2, viewGroupOverlay2, viewOverlay2, z5);
                    break;
                }
                break;
            default:
                this.$springState.setScaleDone(true);
                TransitionAnimator.SpringState springState3 = this.$springState;
                TransitionAnimator transitionAnimator3 = this.this$0;
                TransitionAnimator.Controller controller3 = this.$controller;
                boolean z6 = this.$isExpandingFullyAbove;
                GradientDrawable gradientDrawable3 = this.$windowBackgroundLayer;
                ViewGroupOverlay viewGroupOverlay3 = this.$transitionContainerOverlay;
                ViewOverlay viewOverlay3 = this.$openingWindowSyncViewOverlay;
                boolean z7 = this.$moveBackgroundLayerWhenAppVisibilityChanges;
                TransitionAnimator.Companion companion3 = TransitionAnimator.Companion;
                if (springState3.isXDone && springState3.isYDone && springState3.isScaleDone) {
                    transitionAnimator3.onAnimationEnd(controller3, z6, gradientDrawable3, viewGroupOverlay3, viewOverlay3, z7);
                    break;
                }
                break;
        }
    }
}
