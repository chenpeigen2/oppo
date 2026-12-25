package androidx.compose.animation.core;

import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SuspendAnimationKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;

    public /* synthetic */ SuspendAnimationKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function function = this.f$0;
        switch (i) {
            case 0:
                AnimationScope animationScope = (AnimationScope) obj;
                ((Function2) function).invoke(animationScope.getValue(), Float.valueOf(((AnimationVector1D) animationScope.getVelocityVector()).getValue()));
                return Unit.INSTANCE;
            default:
                Long l = (Long) obj;
                l.getClass();
                return ((Function1) function).invoke(l);
        }
    }
}
