package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.OplusTransitionAnimatorExImpl;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function8;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusTransitionAnimatorEx {
    TransitionAnimator.Animation createCouiSpringAnimation(TransitionAnimator.Controller controller, TransitionAnimator.State state, Function0 function0, GradientDrawable gradientDrawable, View view, ViewGroupOverlay viewGroupOverlay, View view2, ViewOverlay viewOverlay, Function0 function02, boolean z, boolean z2, Function1 function1, TransitionAnimator.Interpolators interpolators, TransitionAnimator.Timings timings, Function6 function6, Function3 function3, Function8 function8, Function8 function82, Function5 function5);

    Object getBase();

    float getZoomFraction(ValueAnimator valueAnimator, OplusTransitionAnimatorExImpl.ZoomTimings zoomTimings);

    void setBase(Object obj);

    void setZoomProgressValue(ValueAnimator valueAnimator, TransitionAnimator.State state, float f, OplusTransitionAnimatorExImpl.ZoomTimings zoomTimings, TransitionAnimator.Interpolators interpolators);
}
