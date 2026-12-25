package com.android.systemui.animation.back;

import android.util.DisplayMetrics;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.util.DimensionKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BackAnimationSpecKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.back.BackAnimationSpecKt$createFloatingSurfaceAnimationSpec$1, reason: invalid class name */
    public final class AnonymousClass1 implements BackAnimationSpec {
        public /* synthetic */ Function0 $displayMetricsProvider;
        public /* synthetic */ float $maxMarginXdp;
        public /* synthetic */ float $maxMarginYdp;
        public /* synthetic */ float $minScale;
        public /* synthetic */ Interpolator $scaleEasing;
        public /* synthetic */ Interpolator $translateXEasing;
        public /* synthetic */ Interpolator $translateYEasing;

        @Override // com.android.systemui.animation.back.BackAnimationSpec
        public final void getBackTransformation(BackEvent backEvent, float f, BackTransformation backTransformation) {
            DisplayMetrics displayMetrics = (DisplayMetrics) this.$displayMetricsProvider.invoke();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            float fDpToPx = DimensionKt.dpToPx(Float.valueOf(this.$maxMarginXdp), displayMetrics);
            float fDpToPx2 = DimensionKt.dpToPx(Float.valueOf(this.$maxMarginYdp), displayMetrics);
            float f2 = i;
            float f3 = this.$minScale;
            float f4 = ((f2 - (f2 * f3)) / 2.0f) - fDpToPx;
            float f5 = i2;
            float f6 = ((f5 - (f5 * f3)) / 2.0f) - fDpToPx2;
            float f7 = 1.0f - f3;
            int swipeEdge = backEvent.getSwipeEdge();
            int i3 = swipeEdge != 0 ? swipeEdge != 1 ? 0 : -1 : 1;
            float progress = backEvent.getProgress();
            float interpolation = this.$translateXEasing.getInterpolation(progress);
            float interpolation2 = this.$translateYEasing.getInterpolation(f);
            float interpolation3 = this.$scaleEasing.getInterpolation(progress);
            backTransformation.setTranslateX(interpolation * i3 * f4);
            backTransformation.setTranslateY(interpolation2 * f6);
            backTransformation.setScale(1.0f - (interpolation3 * f7));
        }
    }

    public static final BackAnimationSpec createFloatingSurfaceAnimationSpec(BackAnimationSpec.Companion companion, Function0 function0, float f, float f2, float f3, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$displayMetricsProvider = function0;
        anonymousClass1.$maxMarginXdp = f;
        anonymousClass1.$maxMarginYdp = f2;
        anonymousClass1.$minScale = f3;
        anonymousClass1.$translateXEasing = interpolator;
        anonymousClass1.$translateYEasing = interpolator2;
        anonymousClass1.$scaleEasing = interpolator3;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static /* synthetic */ BackAnimationSpec createFloatingSurfaceAnimationSpec$default(BackAnimationSpec.Companion companion, Function0 function0, float f, float f2, float f3) {
        Interpolator interpolator = Interpolators.BACK_GESTURE;
        return createFloatingSurfaceAnimationSpec(companion, function0, f, f2, f3, interpolator, Interpolators.LINEAR, interpolator);
    }
}
