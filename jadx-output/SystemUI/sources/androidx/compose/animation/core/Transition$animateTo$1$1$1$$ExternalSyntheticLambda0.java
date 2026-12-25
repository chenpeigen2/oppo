package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Transition$animateTo$1$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Transition f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Transition transition = this.f$0;
        float f = this.f$1;
        long jLongValue = ((Long) obj).longValue();
        if (!transition.isSeeking()) {
            if (transition.getStartTimeNanos$animation_core() == Long.MIN_VALUE) {
                transition.onTransitionStart$animation_core(jLongValue);
            }
            long startTimeNanos$animation_core = jLongValue - transition.getStartTimeNanos$animation_core();
            if (f != 0.0f) {
                startTimeNanos$animation_core = MathKt.roundToLong(startTimeNanos$animation_core / f);
            }
            transition.setPlayTimeNanos(startTimeNanos$animation_core);
            transition.onFrame$animation_core(startTimeNanos$animation_core, f == 0.0f);
        }
        return Unit.INSTANCE;
    }
}
