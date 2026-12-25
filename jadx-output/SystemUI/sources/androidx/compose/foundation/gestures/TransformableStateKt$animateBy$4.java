package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TransformableStateKt$animateBy$4 extends SuspendLambda implements Function2 {
    final /* synthetic */ DelegatingAnimationSpec $animationSpec;
    final /* synthetic */ long $centroid;
    final /* synthetic */ Ref$ObjectRef<AnimationData> $previousState;
    final /* synthetic */ AnimationData $targetState;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$animateBy$4(Ref$ObjectRef ref$ObjectRef, AnimationData animationData, DelegatingAnimationSpec delegatingAnimationSpec, long j, Continuation continuation) {
        super(2, continuation);
        this.$previousState = ref$ObjectRef;
        this.$targetState = animationData;
        this.$animationSpec = delegatingAnimationSpec;
        this.$centroid = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableStateKt$animateBy$4 transformableStateKt$animateBy$4 = new TransformableStateKt$animateBy$4(this.$previousState, this.$targetState, this.$animationSpec, this.$centroid, continuation);
        transformableStateKt$animateBy$4.L$0 = obj;
        return transformableStateKt$animateBy$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransformableStateKt$animateBy$4) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TransformScope transformScope = (TransformScope) this.L$0;
            AnimationState AnimationState = AnimationStateKt.AnimationState(AnimationDataConverter.INSTANCE, this.$previousState.element, TransformableStateKt.ZeroAnimationVelocity, Long.MIN_VALUE, Long.MIN_VALUE, false);
            AnimationData animationData = this.$targetState;
            DelegatingAnimationSpec delegatingAnimationSpec = this.$animationSpec;
            Ref$ObjectRef<AnimationData> ref$ObjectRef = this.$previousState;
            long j = this.$centroid;
            TransformableStateKt$animateBy$4$$ExternalSyntheticLambda0 transformableStateKt$animateBy$4$$ExternalSyntheticLambda0 = new TransformableStateKt$animateBy$4$$ExternalSyntheticLambda0(0);
            transformableStateKt$animateBy$4$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            transformableStateKt$animateBy$4$$ExternalSyntheticLambda0.f$1 = transformScope;
            transformableStateKt$animateBy$4$$ExternalSyntheticLambda0.f$2 = j;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (SuspendAnimationKt.animateTo$default(AnimationState, animationData, delegatingAnimationSpec, false, transformableStateKt$animateBy$4$$ExternalSyntheticLambda0, this, 4) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
