package com.coui.appcompat.button;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class COUIButton$$ExternalSyntheticLambda0 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public /* synthetic */ COUIButton f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        COUIButton cOUIButton = this.f$0;
        int i = COUIButton.$r8$clinit;
        COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
        cOUIButton.setTranslationX(touchMotionCollector.getTranslateX());
        cOUIButton.setTranslationY(touchMotionCollector.getTranslateY());
        cOUIButton.setScaleX(touchMotionCollector.getScaleX());
        cOUIButton.setScaleY(touchMotionCollector.getScaleY());
    }
}
