package com.coui.appcompat.seekbar.effect;

import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class TouchMotionEffectRenderer$$ExternalSyntheticLambda0 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public /* synthetic */ TouchMotionEffectRenderer f$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        this.f$0.hostView.setTranslationX(((COUITouchMotionAnimator.TouchMotionCollector) contributeSink).getTranslateX());
    }
}
