package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SuspendAnimationKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Animation f$2;
    public /* synthetic */ AnimationState f$3;
    public /* synthetic */ Function1 f$4;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        float f = this.f$1;
        Animation animation = this.f$2;
        AnimationState animationState = this.f$3;
        Function1 function1 = this.f$4;
        long jLongValue = ((Long) obj).longValue();
        T t = ref$ObjectRef.element;
        t.getClass();
        SuspendAnimationKt.doAnimationFrameWithScale((AnimationScope) t, jLongValue, f, animation, animationState, function1);
        return Unit.INSTANCE;
    }
}
