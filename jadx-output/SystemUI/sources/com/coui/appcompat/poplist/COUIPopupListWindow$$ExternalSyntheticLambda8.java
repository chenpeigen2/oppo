package com.coui.appcompat.poplist;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.coui.appcompat.state.StateEffectAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIPopupListWindow$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ COUITouchRecyclerView f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        COUITouchRecyclerView cOUITouchRecyclerView = this.f$0;
        float f = this.f$1;
        boolean z = COUIPopupListWindow.COUI_DEBUG;
        if (cOUITouchRecyclerView.mSharedMaskDrawable == null) {
            return;
        }
        cOUITouchRecyclerView.maskPressed();
        float f2 = f * 10000.0f;
        StateEffectAnimator stateEffectAnimator = cOUITouchRecyclerView.mSharedMaskDrawable.mPressAnimator;
        stateEffectAnimator.ensureSpringAnimation();
        stateEffectAnimator.mSpringAnimation.removeEndListener(stateEffectAnimator.mResetEndListener);
        stateEffectAnimator.mCurrentAnimatedValue = f2;
        stateEffectAnimator.mCurrentMaskColor = ((Integer) StateEffectAnimator.EVALUATOR.evaluate(f2 / 10000.0f, Integer.valueOf(stateEffectAnimator.mStartMaskColor), Integer.valueOf(stateEffectAnimator.mEndMaskColor))).intValue();
        Drawable drawable = stateEffectAnimator.mHostDrawable;
        if (drawable != null) {
            drawable.invalidateSelf();
        }
        View view = stateEffectAnimator.mHostView;
        if (view != null) {
            view.invalidate();
        }
        stateEffectAnimator.mSpringAnimation.setStartValue(f2);
        stateEffectAnimator.mSpringAnimation.animateToFinalPosition(0.0f);
        stateEffectAnimator.mPendingThresholdValue = Float.MAX_VALUE;
        cOUITouchRecyclerView.mClearMaskOnDown = true;
    }
}
