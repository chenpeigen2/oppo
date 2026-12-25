package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SuspendAnimationKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ TwoWayConverter f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnimationScope animationScope = (AnimationScope) obj;
        this.f$0.invoke(animationScope.getValue(), this.f$1.getConvertFromVector().invoke(animationScope.getVelocityVector()));
        return Unit.INSTANCE;
    }
}
