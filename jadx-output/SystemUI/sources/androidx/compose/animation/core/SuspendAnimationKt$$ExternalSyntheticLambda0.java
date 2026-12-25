package androidx.compose.animation.core;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SuspendAnimationKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Animation f$2;
    public /* synthetic */ AnimationVector f$3;
    public /* synthetic */ AnimationState f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Function1 f$6;

    /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.compose.animation.core.AnimationScope] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        Object obj2 = this.f$1;
        Animation animation = this.f$2;
        AnimationVector animationVector = this.f$3;
        AnimationState animationState = this.f$4;
        float f = this.f$5;
        Function1 function1 = this.f$6;
        long jLongValue = ((Long) obj).longValue();
        TwoWayConverter typeConverter = animation.getTypeConverter();
        Object targetValue = animation.getTargetValue();
        SuspendAnimationKt$$ExternalSyntheticLambda1 suspendAnimationKt$$ExternalSyntheticLambda1 = new SuspendAnimationKt$$ExternalSyntheticLambda1(1);
        suspendAnimationKt$$ExternalSyntheticLambda1.f$0 = animationState;
        VarHandle.storeStoreFence();
        ?? animationScope = new AnimationScope(obj2, typeConverter, animationVector, jLongValue, targetValue, jLongValue, true, suspendAnimationKt$$ExternalSyntheticLambda1);
        SuspendAnimationKt.doAnimationFrameWithScale(animationScope, jLongValue, f, animation, animationState, function1);
        ref$ObjectRef.element = animationScope;
        return Unit.INSTANCE;
    }
}
