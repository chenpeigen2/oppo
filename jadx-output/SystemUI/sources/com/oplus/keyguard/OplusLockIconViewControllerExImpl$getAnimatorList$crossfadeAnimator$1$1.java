package com.oplus.keyguard;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.SystemClock;
import com.oplus.anim.EffectiveAnimationView;
import kotlin.jvm.internal.Ref$LongRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusLockIconViewControllerExImpl$getAnimatorList$crossfadeAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Ref$LongRef $crossfadeLastUpdateTime;
    public /* synthetic */ Drawable $hideDrawable;
    public /* synthetic */ Drawable $showDrawable;
    public /* synthetic */ EffectiveAnimationView $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Ref$LongRef ref$LongRef = this.$crossfadeLastUpdateTime;
        if (jUptimeMillis - ref$LongRef.element >= 33) {
            ref$LongRef.element = jUptimeMillis;
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.$hideDrawable.setAlpha((int) ((1.0f - fFloatValue) * 255.0f));
            this.$showDrawable.setAlpha((int) (fFloatValue * 255.0f));
            this.$view.setImageDrawable(new LayerDrawable(new Drawable[]{this.$hideDrawable, this.$showDrawable}));
        }
    }
}
