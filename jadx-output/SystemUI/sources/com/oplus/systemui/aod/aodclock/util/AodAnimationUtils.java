package com.oplus.systemui.aod.aodclock.util;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AodAnimationUtils {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.util.AodAnimationUtils$10, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass10 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ View val$view;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.val$view.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0, 0, 0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class PositionUpdateAnimate {
        public static final PathInterpolator FADE_OUT_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
        public static final PathInterpolator FADE_IN_INTERPOLATOR = new PathInterpolator(0.41f, 0.0f, 0.82f, 1.0f);
        public static final PathInterpolator ZOOM_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f);
    }

    public static long getPositionUpdateAnimateDuration() {
        return 1667L;
    }

    public static ValueAnimator startRootBgColorBgAnimation(BaseRootLayout baseRootLayout, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        valueAnimatorOfInt.setDuration(i3);
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.val$view = baseRootLayout;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(anonymousClass10);
        return valueAnimatorOfInt;
    }
}
