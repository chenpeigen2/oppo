package com.coui.appcompat.toolbar;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.iola.SpringData;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ToolbarTextTransitionController extends BaseTransitionController {
    private COUISpringAnimation mEnterTextAlphaAnim;
    private Runnable mEnterTextAlphaChannelDone;
    private View mEnterTextAlphaDriver;
    private COUISpringAnimation mExitTextAlphaAnim;
    private Runnable mExitTextAlphaChannelDone;
    private View mExitTextAlphaDriver;
    private ToolbarGroupTransitionParams mParams;

    private void animateFade(View view, boolean z, boolean z2, Runnable runnable) {
        this.mAnimatedViews.add(view);
        float f = z ? 1.0f : 0.0f;
        view.setVisibility(0);
        if (!z2) {
            view.setAlpha(z ? 0.0f : 1.0f);
        }
        ToolbarTextTransitionController$$ExternalSyntheticLambda3 toolbarTextTransitionController$$ExternalSyntheticLambda3 = new ToolbarTextTransitionController$$ExternalSyntheticLambda3();
        toolbarTextTransitionController$$ExternalSyntheticLambda3.f$0 = this;
        toolbarTextTransitionController$$ExternalSyntheticLambda3.f$1 = view;
        toolbarTextTransitionController$$ExternalSyntheticLambda3.f$2 = f;
        toolbarTextTransitionController$$ExternalSyntheticLambda3.f$3 = z;
        toolbarTextTransitionController$$ExternalSyntheticLambda3.f$4 = runnable;
        VarHandle.storeStoreFence();
        COUISpringAnimation cOUISpringAnimationObtainTextAlphaSpring = obtainTextAlphaSpring(view, z);
        if (z) {
            this.mEnterTextAlphaChannelDone = toolbarTextTransitionController$$ExternalSyntheticLambda3;
        } else {
            this.mExitTextAlphaChannelDone = toolbarTextTransitionController$$ExternalSyntheticLambda3;
        }
        if (!this.mRunningAnimations.contains(cOUISpringAnimationObtainTextAlphaSpring)) {
            this.mRunningAnimations.add(cOUISpringAnimationObtainTextAlphaSpring);
        }
        cOUISpringAnimationObtainTextAlphaSpring.animateToFinalPosition(f);
    }

    private void configureTextAlphaSpring(COUISpringAnimation cOUISpringAnimation, boolean z) {
        ToolbarGroupTransitionParams toolbarGroupTransitionParamsParams = params();
        SpringData textEnterAlphaSpring = z ? toolbarGroupTransitionParamsParams.getTextEnterAlphaSpring() : toolbarGroupTransitionParamsParams.getTextExitAlphaSpring();
        COUISpringForce cOUISpringForce = new COUISpringForce(z ? 1.0f : 0.0f);
        cOUISpringForce.setBounce(textEnterAlphaSpring.getBounce()).setResponse(textEnterAlphaSpring.getResponse());
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(z ? 0.00390625f : toolbarGroupTransitionParamsParams.getTextExitAlphaMinimumVisibleChange());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateFade$1(View view, float f, boolean z, Runnable runnable) {
        view.setAlpha(f);
        if (!z) {
            view.setVisibility(8);
        }
        this.mAnimatedViews.remove(view);
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainTextAlphaSpring$2(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mEnterTextAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$obtainTextAlphaSpring$3(COUISpringAnimation cOUISpringAnimation, COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        Runnable runnable;
        this.mRunningAnimations.remove(cOUISpringAnimation);
        if (z || (runnable = this.mExitTextAlphaChannelDone) == null) {
            return;
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startCrossFade$0(int[] iArr, Runnable runnable) {
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i > 0 || runnable == null) {
            return;
        }
        runnable.run();
    }

    private COUISpringAnimation obtainTextAlphaSpring(View view, boolean z) {
        COUISpringAnimation cOUISpringAnimation = z ? this.mEnterTextAlphaAnim : this.mExitTextAlphaAnim;
        View view2 = z ? this.mEnterTextAlphaDriver : this.mExitTextAlphaDriver;
        if (cOUISpringAnimation != null && view2 == view) {
            return cOUISpringAnimation;
        }
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA, 1.0f);
        configureTextAlphaSpring(cOUISpringAnimation2, z);
        if (z) {
            this.mEnterTextAlphaAnim = cOUISpringAnimation2;
            this.mEnterTextAlphaDriver = view;
            ToolbarTextTransitionController$$ExternalSyntheticLambda1 toolbarTextTransitionController$$ExternalSyntheticLambda1 = new ToolbarTextTransitionController$$ExternalSyntheticLambda1(0);
            toolbarTextTransitionController$$ExternalSyntheticLambda1.f$0 = this;
            toolbarTextTransitionController$$ExternalSyntheticLambda1.f$1 = cOUISpringAnimation2;
            VarHandle.storeStoreFence();
            cOUISpringAnimation2.addEndListener(toolbarTextTransitionController$$ExternalSyntheticLambda1);
            return cOUISpringAnimation2;
        }
        this.mExitTextAlphaAnim = cOUISpringAnimation2;
        this.mExitTextAlphaDriver = view;
        ToolbarTextTransitionController$$ExternalSyntheticLambda1 toolbarTextTransitionController$$ExternalSyntheticLambda12 = new ToolbarTextTransitionController$$ExternalSyntheticLambda1(1);
        toolbarTextTransitionController$$ExternalSyntheticLambda12.f$0 = this;
        toolbarTextTransitionController$$ExternalSyntheticLambda12.f$1 = cOUISpringAnimation2;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addEndListener(toolbarTextTransitionController$$ExternalSyntheticLambda12);
        return cOUISpringAnimation2;
    }

    private ToolbarGroupTransitionParams params() {
        if (this.mParams == null) {
            this.mParams = ToolbarGroupTransitionParamsExtKt.get(ToolbarGroupTransitionParams.Companion);
        }
        return this.mParams;
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public boolean isAtRestingState(View view) {
        return view.getAlpha() >= 0.99f;
    }

    public void release() {
        cancelAll();
        this.mAnimatedViews.clear();
        this.mExitTextAlphaAnim = null;
        this.mEnterTextAlphaAnim = null;
        this.mExitTextAlphaDriver = null;
        this.mEnterTextAlphaDriver = null;
        this.mExitTextAlphaChannelDone = null;
        this.mEnterTextAlphaChannelDone = null;
        this.mParams = null;
    }

    @Override // com.coui.appcompat.toolbar.BaseTransitionController
    public void resetView(View view) {
        view.setAlpha(1.0f);
    }

    public void startCrossFade(View view, View view2, Runnable runnable) {
        HashSet hashSet = new HashSet(this.mAnimatedViews);
        this.mAnimatedViews.clear();
        HashSet hashSet2 = new HashSet();
        if (view != null) {
            hashSet2.add(view);
        }
        if (view2 != null) {
            hashSet2.add(view2);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            View view3 = (View) it.next();
            if (view3 != null && !hashSet2.contains(view3)) {
                view3.setAlpha(1.0f);
            }
        }
        boolean z = false;
        int i = (view != null ? 1 : 0) + (view2 != null ? 1 : 0);
        if (i == 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ToolbarTextTransitionController$$ExternalSyntheticLambda0 toolbarTextTransitionController$$ExternalSyntheticLambda0 = new ToolbarTextTransitionController$$ExternalSyntheticLambda0();
        toolbarTextTransitionController$$ExternalSyntheticLambda0.f$0 = new int[]{i};
        toolbarTextTransitionController$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        if (view != null) {
            animateFade(view, false, hashSet.contains(view) && !isAtRestingState(view), toolbarTextTransitionController$$ExternalSyntheticLambda0);
        }
        if (view2 != null) {
            if (hashSet.contains(view2) && !isAtRestingState(view2)) {
                z = true;
            }
            animateFade(view2, true, z, toolbarTextTransitionController$$ExternalSyntheticLambda0);
        }
    }
}
