package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.DrawModifierNode;
import com.android.compose.animation.TransitionDelegate;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExpandableControllerImpl$mMutableTransitionState$1 implements TransitionDelegate.MutableTransitionState {
    public /* synthetic */ ExpandableControllerImpl this$0;

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public ActivityTransitionAnimator.Controller getActivityControllerForDisposal() {
        return this.this$0.activityControllerForDisposal;
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public TransitionAnimator.State getAnimatorState() {
        return this.this$0.getAnimatorState();
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public Rect getBoundsInComposeViewRoot() {
        return this.this$0.getBoundsInComposeViewRoot();
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public View getCurrentComposeViewInOverlay() {
        return this.this$0.getCurrentComposeViewInOverlay();
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public DrawModifierNode getCurrentNodeInOverlay() {
        return this.this$0.getCurrentNodeInOverlay();
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public ViewGroupOverlay getOverlay() {
        return this.this$0.getOverlay();
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setActivityControllerForDisposal(ActivityTransitionAnimator.Controller controller) {
        this.this$0.activityControllerForDisposal = controller;
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setAnimatorState(TransitionAnimator.State state) {
        this.this$0.setAnimatorState(state);
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setBoundsInComposeViewRoot(Rect rect) {
        this.this$0.setBoundsInComposeViewRoot(rect);
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setCurrentComposeViewInOverlay(View view) {
        this.this$0.setCurrentComposeViewInOverlay(view);
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setCurrentNodeInOverlay(DrawModifierNode drawModifierNode) {
        this.this$0.setCurrentNodeInOverlay(drawModifierNode);
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setDialogShowing(boolean z) {
        this.this$0.setDialogShowing(z);
    }

    @Override // com.android.compose.animation.TransitionDelegate.MutableTransitionState
    public void setOverlay(ViewGroupOverlay viewGroupOverlay) {
        this.this$0.setOverlay(viewGroupOverlay);
    }
}
