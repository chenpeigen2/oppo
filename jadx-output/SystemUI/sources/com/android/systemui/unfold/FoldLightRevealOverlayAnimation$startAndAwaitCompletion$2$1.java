package com.android.systemui.unfold;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1 implements Function1 {
    public /* synthetic */ FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$listener$1 $listener;
    public /* synthetic */ ValueAnimator $this_startAndAwaitCompletion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$this_startAndAwaitCompletion.removeListener(this.$listener);
        return Unit.INSTANCE;
    }
}
