package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import android.util.ArraySet;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.transition.ITransitionAnimation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TransitionWindowAnimation implements ITransitionAnimation {
    private final ShellExecutor mAnimExecutor;
    private final ShellExecutor mMainExecutor;
    private float mScale = 1.0f;
    private final List<WindowAnimation> mAnimations = new ArrayList();
    private final Set<WindowAnimation> mFinished = new ArraySet();

    public TransitionWindowAnimation(ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(ITransitionAnimation.IFinishedCallback iFinishedCallback, WindowAnimation windowAnimation) {
        if (this.mFinished.add(windowAnimation) && this.mFinished.size() == this.mAnimations.size()) {
            iFinishedCallback.onFinished(null);
        }
    }

    private void updateAnimScale() {
        for (int i = 0; i < this.mAnimations.size(); i++) {
            WindowAnimation windowAnimation = this.mAnimations.get(i);
            Animation animation = windowAnimation.getAnimation();
            ValueAnimator animator = windowAnimation.getAnimator();
            if (animation != null) {
                animation.scaleCurrentDuration(this.mScale);
            }
            animator.setDuration(animation != null ? animation.computeDurationHint() : (long) (animator.getDuration() * this.mScale));
        }
    }

    public void addWindowAnimation(WindowAnimation windowAnimation) {
        this.mAnimations.add(windowAnimation);
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    public DetachResult detach(List<WindowContainerToken> list, SurfaceControl.Transaction transaction) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mAnimations.size(); i++) {
            WindowAnimation windowAnimation = this.mAnimations.get(i);
            if (list.contains(windowAnimation.mChange.getContainer())) {
                windowAnimation.cancelRemoveListeners();
                arrayList.add(windowAnimation.getWindowAnimationState());
            }
        }
        return new DetachResult(arrayList);
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    public String getDebugName() {
        return "TransitionWindowAnimation";
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    public void setAnimScaleSetting(float f) {
        this.mScale = f;
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    @ShellAnimationThread
    public void start(TransitionInfo transitionInfo, List<WindowAnimationState> list, ITransitionAnimation.IFinishedCallback iFinishedCallback) {
        if (this.mAnimations.isEmpty()) {
            iFinishedCallback.onFinished(null);
            return;
        }
        TransitionWindowAnimation$$ExternalSyntheticLambda0 transitionWindowAnimation$$ExternalSyntheticLambda0 = new TransitionWindowAnimation$$ExternalSyntheticLambda0();
        transitionWindowAnimation$$ExternalSyntheticLambda0.f$0 = this;
        transitionWindowAnimation$$ExternalSyntheticLambda0.f$1 = iFinishedCallback;
        VarHandle.storeStoreFence();
        updateAnimScale();
        for (int i = 0; i < this.mAnimations.size(); i++) {
            WindowAnimation windowAnimation = this.mAnimations.get(i);
            windowAnimation.addFinishCallback(transitionWindowAnimation$$ExternalSyntheticLambda0, this.mMainExecutor);
            ShellExecutor shellExecutor = this.mAnimExecutor;
            TransitionWindowAnimation$$ExternalSyntheticLambda1 transitionWindowAnimation$$ExternalSyntheticLambda1 = new TransitionWindowAnimation$$ExternalSyntheticLambda1();
            transitionWindowAnimation$$ExternalSyntheticLambda1.f$0 = windowAnimation;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitionWindowAnimation$$ExternalSyntheticLambda1);
        }
        if (this.mFinished.size() == this.mAnimations.size()) {
            iFinishedCallback.onFinished(null);
        }
    }
}
