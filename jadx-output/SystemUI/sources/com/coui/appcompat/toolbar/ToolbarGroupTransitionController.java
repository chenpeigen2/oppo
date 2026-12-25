package com.coui.appcompat.toolbar;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.iola.SpringData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ToolbarGroupTransitionController extends BaseTransitionController {
    private Runnable mAlphaChannelDone;
    private COUISpringAnimation mAlphaEnterAnim;
    private COUISpringAnimation mAlphaExitAnim;
    private Runnable mBlurChannelDone;
    private COUISpringAnimation mBlurEnterAnim;
    private COUISpringAnimation mBlurExitAnim;
    private View mChannelPrimary;
    private ToolbarGroupTransitionParams mParams;
    private Runnable mScaleChannelDone;
    private COUISpringAnimation mScaleEnterAnim;
    private COUISpringAnimation mScaleExitAnim;
    private final FloatValueHolder mBlurEnterFloatHolder = new FloatValueHolder();
    private final FloatValueHolder mBlurExitFloatHolder = new FloatValueHolder();
    private final ArrayList<View> mChannelChildren = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class TransitionState {
        float mEndAlpha;
        float mEndBlur;
        float mEndScale;
        float mStartAlpha;
        float mStartBlur;
        float mStartScale;

        private TransitionState() {
        }
    }

    private void applyInitialAlphaScale(List<View> list, float f, float f2) {
        for (View view : list) {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            this.mAnimatedViews.add(view);
        }
    }

    private void applyInitialBlur(List<View> list, float f) {
        for (View view : list) {
            applyBlur(view, f);
            this.mCurrentBlur.put(view, Float.valueOf(f));
        }
    }

    private void cancelAllGroupSprings() {
        cancelAnimIfRunning(this.mAlphaEnterAnim);
        cancelAnimIfRunning(this.mAlphaExitAnim);
        cancelAnimIfRunning(this.mScaleEnterAnim);
        cancelAnimIfRunning(this.mScaleExitAnim);
        cancelAnimIfRunning(this.mBlurEnterAnim);
        cancelAnimIfRunning(this.mBlurExitAnim);
    }

    private static void cancelAnimIfRunning(COUISpringAnimation cOUISpringAnimation) {
        if (cOUISpringAnimation == null || !cOUISpringAnimation.mRunning) {
            return;
        }
        cOUISpringAnimation.cancel();
    }

    private TransitionState computeTransitionState(List<View> list, ToolbarGroupTransitionParams toolbarGroupTransitionParams, boolean z, Set<View> set) {
        TransitionState transitionState = new TransitionState();
        transitionState.mEndAlpha = z ? 1.0f : 0.0f;
        transitionState.mEndScale = z ? 1.0f : toolbarGroupTransitionParams.getButtonExitScaleTo();
        transitionState.mEndBlur = z ? 0.0f : toolbarGroupTransitionParams.getButtonExitMaxBlurRadius();
        boolean z2 = false;
        View view = list.get(0);
        if (set.contains(view) && !isAtRestingState(view)) {
            z2 = true;
        }
        if (z) {
            if (z2) {
                transitionState.mStartAlpha = view.getAlpha();
                transitionState.mStartScale = view.getScaleX();
            } else {
                transitionState.mStartAlpha = 0.0f;
                transitionState.mStartScale = toolbarGroupTransitionParams.getButtonEnterScaleFrom();
            }
        } else if (z2) {
            transitionState.mStartAlpha = view.getAlpha();
            transitionState.mStartScale = view.getScaleX();
        } else {
            transitionState.mStartAlpha = 1.0f;
            transitionState.mStartScale = 1.0f;
        }
        Float f = this.mCurrentBlur.get(view);
        if (z) {
            transitionState.mStartBlur = f != null ? f.floatValue() : toolbarGroupTransitionParams.getButtonEnterMaxBlurRadius();
            return transitionState;
        }
        if (z2) {
            transitionState.mStartBlur = f != null ? f.floatValue() : 0.0f;
            return transitionState;
        }
        transitionState.mStartBlur = 0.0f;
        return transitionState;
    }

    private Runnable createCompletionRunnable(List<View> list, Runnable runnable, int i) {
        ToolbarGroupTransitionController$$ExternalSyntheticLambda10 toolbarGroupTransitionController$$ExternalSyntheticLambda10 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda10();
        toolbarGroupTransitionController$$ExternalSyntheticLambda10.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda10.f$1 = new int[]{i};
        toolbarGroupTransitionController$$ExternalSyntheticLambda10.f$2 = list;
        toolbarGroupTransitionController$$ExternalSyntheticLambda10.f$3 = runnable;
        VarHandle.storeStoreFence();
        return toolbarGroupTransitionController$$ExternalSyntheticLambda10;
    }

    private void ensureAlphaEnterAnim(View view) {
        if (this.mAlphaEnterAnim != null) {
            return;
        }
        SpringData buttonEnterAlphaSpring = params().getButtonEnterAlphaSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA, 1.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce(1.0f);
        cOUISpringForce.setBounce(buttonEnterAlphaSpring.getBounce()).setResponse(buttonEnterAlphaSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        int i = 2;
        ToolbarGroupTransitionController$$ExternalSyntheticLambda0 toolbarGroupTransitionController$$ExternalSyntheticLambda0 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda0(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(toolbarGroupTransitionController$$ExternalSyntheticLambda0);
        ToolbarGroupTransitionController$$ExternalSyntheticLambda1 toolbarGroupTransitionController$$ExternalSyntheticLambda1 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda1(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(toolbarGroupTransitionController$$ExternalSyntheticLambda1);
        this.mAlphaEnterAnim = cOUISpringAnimation;
    }

    private void ensureAlphaExitAnim(View view) {
        if (this.mAlphaExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        SpringData buttonExitAlphaSpring = toolbarGroupTransitionParamsParams.getButtonExitAlphaSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA, 1.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce(0.0f);
        cOUISpringForce.setBounce(buttonExitAlphaSpring.getBounce()).setResponse(buttonExitAlphaSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(toolbarGroupTransitionParamsParams.getButtonGroupExitAlphaMinimumVisibleChange());
        int i = 4;
        ToolbarGroupTransitionController$$ExternalSyntheticLambda0 toolbarGroupTransitionController$$ExternalSyntheticLambda0 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda0(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(toolbarGroupTransitionController$$ExternalSyntheticLambda0);
        ToolbarGroupTransitionController$$ExternalSyntheticLambda1 toolbarGroupTransitionController$$ExternalSyntheticLambda1 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda1(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(toolbarGroupTransitionController$$ExternalSyntheticLambda1);
        this.mAlphaExitAnim = cOUISpringAnimation;
    }

    private void ensureBlurEnterAnim() {
        if (this.mBlurEnterAnim != null) {
            return;
        }
        SpringData buttonEnterBlurSpring = params().getButtonEnterBlurSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.mBlurEnterFloatHolder);
        COUISpringForce cOUISpringForce = new COUISpringForce(0.0f);
        cOUISpringForce.setBounce(buttonEnterBlurSpring.getBounce()).setResponse(buttonEnterBlurSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(1.0f);
        int i = 5;
        ToolbarGroupTransitionController$$ExternalSyntheticLambda0 toolbarGroupTransitionController$$ExternalSyntheticLambda0 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda0(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(toolbarGroupTransitionController$$ExternalSyntheticLambda0);
        ToolbarGroupTransitionController$$ExternalSyntheticLambda1 toolbarGroupTransitionController$$ExternalSyntheticLambda1 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda1(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(toolbarGroupTransitionController$$ExternalSyntheticLambda1);
        this.mBlurEnterAnim = cOUISpringAnimation;
    }

    private void ensureBlurExitAnim() {
        if (this.mBlurExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        SpringData buttonExitBlurSpring = toolbarGroupTransitionParamsParams.getButtonExitBlurSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(this.mBlurExitFloatHolder);
        COUISpringForce cOUISpringForce = new COUISpringForce(0.0f);
        cOUISpringForce.setBounce(buttonExitBlurSpring.getBounce()).setResponse(buttonExitBlurSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(toolbarGroupTransitionParamsParams.getButtonGroupExitBlurMinimumVisibleChange());
        int i = 0;
        ToolbarGroupTransitionController$$ExternalSyntheticLambda0 toolbarGroupTransitionController$$ExternalSyntheticLambda0 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda0(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(toolbarGroupTransitionController$$ExternalSyntheticLambda0);
        ToolbarGroupTransitionController$$ExternalSyntheticLambda1 toolbarGroupTransitionController$$ExternalSyntheticLambda1 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda1(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(toolbarGroupTransitionController$$ExternalSyntheticLambda1);
        this.mBlurExitAnim = cOUISpringAnimation;
    }

    private void ensurePrimaryForChannels(View view) {
        View view2 = this.mChannelPrimary;
        if (view2 != null && view2 != view) {
            cancelAllGroupSprings();
            resetAllAnim();
        }
        this.mChannelPrimary = view;
    }

    private void ensureScaleEnterAnim(View view) {
        if (this.mScaleEnterAnim != null) {
            return;
        }
        SpringData buttonEnterScaleSpring = params().getButtonEnterScaleSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.SCALE_X, 1.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce(1.0f);
        cOUISpringForce.setBounce(buttonEnterScaleSpring.getBounce()).setResponse(buttonEnterScaleSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.001f);
        int i = 3;
        ToolbarGroupTransitionController$$ExternalSyntheticLambda0 toolbarGroupTransitionController$$ExternalSyntheticLambda0 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda0(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(toolbarGroupTransitionController$$ExternalSyntheticLambda0);
        ToolbarGroupTransitionController$$ExternalSyntheticLambda1 toolbarGroupTransitionController$$ExternalSyntheticLambda1 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda1(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(toolbarGroupTransitionController$$ExternalSyntheticLambda1);
        this.mScaleEnterAnim = cOUISpringAnimation;
    }

    private void ensureScaleExitAnim(View view) {
        if (this.mScaleExitAnim != null) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        SpringData buttonExitScaleSpring = toolbarGroupTransitionParamsParams.getButtonExitScaleSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(view, COUIDynamicAnimation.SCALE_X, 1.0f);
        COUISpringForce cOUISpringForce = new COUISpringForce(1.0f);
        cOUISpringForce.setBounce(buttonExitScaleSpring.getBounce()).setResponse(buttonExitScaleSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(toolbarGroupTransitionParamsParams.getButtonGroupExitScaleMinimumVisibleChange());
        int i = 1;
        ToolbarGroupTransitionController$$ExternalSyntheticLambda0 toolbarGroupTransitionController$$ExternalSyntheticLambda0 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda0(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(toolbarGroupTransitionController$$ExternalSyntheticLambda0);
        ToolbarGroupTransitionController$$ExternalSyntheticLambda1 toolbarGroupTransitionController$$ExternalSyntheticLambda1 = new ToolbarGroupTransitionController$$ExternalSyntheticLambda1(i);
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$0 = this;
        toolbarGroupTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(toolbarGroupTransitionController$$ExternalSyntheticLambda1);
        this.mScaleExitAnim = cOUISpringAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createCompletionRunnable$0(int[] iArr, List list, Runnable runnable) {
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i <= 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                this.mAnimatedViews.remove(view);
                this.mCurrentBlur.remove(view);
                this.mAppliedBlurRadius.remove(view);
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaEnterAnim$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view = this.mChannelPrimary;
        for (int i = 0; i < this.mChannelChildren.size(); i++) {
            View view2 = this.mChannelChildren.get(i);
            if (view2 != null && view2 != view) {
                view2.setAlpha(f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaEnterAnim$2(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaExitAnim$3(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view = this.mChannelPrimary;
        for (int i = 0; i < this.mChannelChildren.size(); i++) {
            View view2 = this.mChannelChildren.get(i);
            if (view2 != null && view2 != view) {
                view2.setAlpha(f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureAlphaExitAnim$4(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurEnterAnim$10(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mBlurChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurEnterAnim$9(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        for (int i = 0; i < this.mChannelChildren.size(); i++) {
            View view = this.mChannelChildren.get(i);
            if (view != null) {
                this.mCurrentBlur.put(view, Float.valueOf(f));
                applyBlur(view, f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurExitAnim$11(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        for (int i = 0; i < this.mChannelChildren.size(); i++) {
            View view = this.mChannelChildren.get(i);
            if (view != null) {
                this.mCurrentBlur.put(view, Float.valueOf(f));
                applyBlur(view, f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureBlurExitAnim$12(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mBlurChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleEnterAnim$5(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view = this.mChannelPrimary;
        for (int i = 0; i < this.mChannelChildren.size(); i++) {
            View view2 = this.mChannelChildren.get(i);
            if (view2 != null) {
                if (view2 == view) {
                    view2.setScaleY(f);
                } else {
                    view2.setScaleX(f);
                    view2.setScaleY(f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleEnterAnim$6(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mScaleChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleExitAnim$7(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view = this.mChannelPrimary;
        for (int i = 0; i < this.mChannelChildren.size(); i++) {
            View view2 = this.mChannelChildren.get(i);
            if (view2 != null) {
                if (view2 == view) {
                    view2.setScaleY(f);
                } else {
                    view2.setScaleX(f);
                    view2.setScaleY(f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureScaleExitAnim$8(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mScaleChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    private ToolbarGroupTransitionParams params() {
        if (this.mParams == null) {
            this.mParams = ToolbarGroupTransitionParamsExtKt.get(ToolbarGroupTransitionParams.Companion);
        }
        return this.mParams;
    }

    private void resetAllAnim() {
        this.mAlphaEnterAnim = null;
        this.mAlphaExitAnim = null;
        this.mScaleEnterAnim = null;
        this.mScaleExitAnim = null;
        this.mBlurEnterAnim = null;
        this.mBlurExitAnim = null;
    }

    private void resetStaleAnimatedViews(Set<View> set, Set<View> set2) {
        for (View view : set) {
            if (view != null && !set2.contains(view)) {
                resetView(view);
                this.mCurrentBlur.remove(view);
                this.mAppliedBlurRadius.remove(view);
            }
        }
    }

    private boolean runIfEmptyAndComplete(List<View> list, Runnable runnable) {
        if (!list.isEmpty()) {
            return false;
        }
        this.mCurrentBlur.clear();
        this.mAppliedBlurRadius.clear();
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    private void startAlphaSpring(List<View> list, boolean z, float f, Runnable runnable) {
        View view = list.get(0);
        if (z) {
            ensureAlphaEnterAnim(view);
        } else {
            ensureAlphaExitAnim(view);
        }
        COUISpringAnimation cOUISpringAnimation = z ? this.mAlphaEnterAnim : this.mAlphaExitAnim;
        this.mAlphaChannelDone = runnable;
        if (!this.mRunningAnimations.contains(cOUISpringAnimation)) {
            this.mRunningAnimations.add(cOUISpringAnimation);
        }
        cOUISpringAnimation.animateToFinalPosition(f);
    }

    private void startBlurSpring(List<View> list, boolean z, float f, float f2, Runnable runnable) {
        if (z) {
            ensureBlurEnterAnim();
        } else {
            ensureBlurExitAnim();
        }
        COUISpringAnimation cOUISpringAnimation = z ? this.mBlurEnterAnim : this.mBlurExitAnim;
        FloatValueHolder floatValueHolder = z ? this.mBlurEnterFloatHolder : this.mBlurExitFloatHolder;
        this.mBlurChannelDone = runnable;
        if (!cOUISpringAnimation.mRunning) {
            floatValueHolder.setValue(f);
        }
        if (!this.mRunningAnimations.contains(cOUISpringAnimation)) {
            this.mRunningAnimations.add(cOUISpringAnimation);
        }
        cOUISpringAnimation.animateToFinalPosition(f2);
    }

    private void startScaleSpring(List<View> list, boolean z, float f, Runnable runnable) {
        View view = list.get(0);
        if (z) {
            ensureScaleEnterAnim(view);
        } else {
            ensureScaleExitAnim(view);
        }
        COUISpringAnimation cOUISpringAnimation = z ? this.mScaleEnterAnim : this.mScaleExitAnim;
        this.mScaleChannelDone = runnable;
        if (!this.mRunningAnimations.contains(cOUISpringAnimation)) {
            this.mRunningAnimations.add(cOUISpringAnimation);
        }
        cOUISpringAnimation.animateToFinalPosition(f);
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public boolean isAtRestingState(View view) {
        return view.getAlpha() >= 0.99f && view.getScaleX() >= 0.99f && view.getScaleY() >= 0.99f;
    }

    public void release() {
        cancelAll();
        this.mAnimatedViews.clear();
        this.mCurrentBlur.clear();
        this.mAppliedBlurRadius.clear();
        this.mChannelPrimary = null;
        this.mChannelChildren.clear();
        resetAllAnim();
        this.mAlphaChannelDone = null;
        this.mScaleChannelDone = null;
        this.mBlurChannelDone = null;
        this.mParams = null;
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public void resetView(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        BaseTransitionController.clearBlurEffect(view);
    }

    public void startTransition(List<View> list, boolean z, Runnable runnable) {
        HashSet hashSet = new HashSet(this.mAnimatedViews);
        this.mAnimatedViews.clear();
        resetStaleAnimatedViews(hashSet, new HashSet(list));
        if (runIfEmptyAndComplete(list, runnable)) {
            return;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        ensurePrimaryForChannels(list.get(0));
        cancelAllGroupSprings();
        TransitionState transitionStateComputeTransitionState = computeTransitionState(list, toolbarGroupTransitionParamsParams, z, hashSet);
        applyInitialAlphaScale(list, transitionStateComputeTransitionState.mStartAlpha, transitionStateComputeTransitionState.mStartScale);
        applyInitialBlur(list, transitionStateComputeTransitionState.mStartBlur);
        this.mChannelChildren.clear();
        this.mChannelChildren.addAll(list);
        Runnable runnableCreateCompletionRunnable = createCompletionRunnable(list, runnable, this.mBlurEnabled ? 3 : 2);
        startAlphaSpring(list, z, transitionStateComputeTransitionState.mEndAlpha, runnableCreateCompletionRunnable);
        startScaleSpring(list, z, transitionStateComputeTransitionState.mEndScale, runnableCreateCompletionRunnable);
        if (this.mBlurEnabled) {
            startBlurSpring(list, z, transitionStateComputeTransitionState.mStartBlur, transitionStateComputeTransitionState.mEndBlur, runnableCreateCompletionRunnable);
        }
    }
}
