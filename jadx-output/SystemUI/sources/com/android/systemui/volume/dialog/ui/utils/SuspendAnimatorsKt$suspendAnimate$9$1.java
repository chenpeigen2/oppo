package com.android.systemui.volume.dialog.ui.utils;

import com.airbnb.lottie.LottieDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$9$1 implements Function1 {
    public /* synthetic */ SuspendAnimatorsKt$suspendAnimate$4$listener$1 $listener;
    public /* synthetic */ LottieDrawable $this_suspendAnimate;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LottieDrawable lottieDrawable = this.$this_suspendAnimate;
        lottieDrawable.removeAnimatorListener(this.$listener);
        lottieDrawable.stop();
        return Unit.INSTANCE;
    }
}
