package com.coui.appcompat.panel;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIPanelPressHelper {
    private static final String BG_ALPHA = "bgAlpha";
    private static final PathInterpolator COUI_EASE_INTERPOLATOR = new COUIEaseInterpolator();
    private static final int LOAD_BG_DURATION = 200;
    private Float bgAlpha = Float.valueOf(0.0f);
    private ValueAnimator pressAnim;
    private ValueAnimator releaseAnim;

    private void cancelAnim(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$endAnim$1(View view, ValueAnimator valueAnimator) {
        Float f = (Float) valueAnimator.getAnimatedValue(BG_ALPHA);
        this.bgAlpha = f;
        view.setAlpha(f.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnim$0(View view, ValueAnimator valueAnimator) {
        Float f = (Float) valueAnimator.getAnimatedValue(BG_ALPHA);
        this.bgAlpha = f;
        view.setAlpha(f.floatValue());
    }

    public void endAnim(View view) {
        cancelAnim(this.pressAnim);
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(BG_ALPHA, this.bgAlpha.floatValue(), 0.0f));
        this.releaseAnim = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setInterpolator(COUI_EASE_INTERPOLATOR);
        this.releaseAnim.setDuration(200L);
        ValueAnimator valueAnimator = this.releaseAnim;
        COUIPanelPressHelper$$ExternalSyntheticLambda0 cOUIPanelPressHelper$$ExternalSyntheticLambda0 = new COUIPanelPressHelper$$ExternalSyntheticLambda0(1);
        cOUIPanelPressHelper$$ExternalSyntheticLambda0.f$0 = this;
        cOUIPanelPressHelper$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(cOUIPanelPressHelper$$ExternalSyntheticLambda0);
        this.releaseAnim.start();
    }

    public void startAnim(View view) {
        cancelAnim(this.releaseAnim);
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat(BG_ALPHA, 0.0f, 1.0f));
        this.pressAnim = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setInterpolator(COUI_EASE_INTERPOLATOR);
        this.pressAnim.setDuration(200L);
        ValueAnimator valueAnimator = this.pressAnim;
        COUIPanelPressHelper$$ExternalSyntheticLambda0 cOUIPanelPressHelper$$ExternalSyntheticLambda0 = new COUIPanelPressHelper$$ExternalSyntheticLambda0(0);
        cOUIPanelPressHelper$$ExternalSyntheticLambda0.f$0 = this;
        cOUIPanelPressHelper$$ExternalSyntheticLambda0.f$1 = view;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(cOUIPanelPressHelper$$ExternalSyntheticLambda0);
        this.pressAnim.start();
    }
}
