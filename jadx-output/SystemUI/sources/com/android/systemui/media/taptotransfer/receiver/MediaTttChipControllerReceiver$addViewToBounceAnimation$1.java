package com.android.systemui.media.taptotransfer.receiver;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttChipControllerReceiver$addViewToBounceAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $prevTranslationY;
    public /* synthetic */ float $translationYBy;
    public /* synthetic */ View $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.$view.setTranslationY((this.$translationYBy * fFloatValue) + this.$prevTranslationY);
    }
}
