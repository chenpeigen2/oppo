package com.oplus.systemui.statusbar.notification.stack;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import android.view.animation.AnimationUtils;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationStackScrollLayoutExtImpl$getValueAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $animator;
    public /* synthetic */ long $startTime;
    public /* synthetic */ float $startValue;
    public /* synthetic */ Function1 $update;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float interpolation = NotificationStackScrollLayoutExtImpl.REBOUND_INTERPOLATOR.getInterpolation((AnimationUtils.currentAnimationTimeMillis() - this.$startTime) / 850.0f);
        if (this.$animator.getAnimatedValue() != null) {
            ((NotificationStackScrollLayoutExtImpl.AnonymousClass2) this.$update).invoke(Float.valueOf(MathUtils.lerp(this.$startValue, 0.0f, interpolation)));
        }
    }
}
