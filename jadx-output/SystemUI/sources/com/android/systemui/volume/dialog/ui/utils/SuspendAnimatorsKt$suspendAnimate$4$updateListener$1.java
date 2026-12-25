package com.android.systemui.volume.dialog.ui.utils;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$4$updateListener$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Function1 $onValueChanged;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$onValueChanged.invoke(valueAnimator.getAnimatedValue());
    }
}
