package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.geometry.Offset;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TransformableStateKt$animatePanBy$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ AnimationSpec $animationSpec;
    final /* synthetic */ long $centroid;
    final /* synthetic */ long $offset;
    final /* synthetic */ Ref$LongRef $previous;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$animatePanBy$3(Ref$LongRef ref$LongRef, long j, AnimationSpec animationSpec, long j2, Continuation continuation) {
        super(2, continuation);
        this.$previous = ref$LongRef;
        this.$offset = j;
        this.$animationSpec = animationSpec;
        this.$centroid = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableStateKt$animatePanBy$3 transformableStateKt$animatePanBy$3 = new TransformableStateKt$animatePanBy$3(this.$previous, this.$offset, this.$animationSpec, this.$centroid, continuation);
        transformableStateKt$animatePanBy$3.L$0 = obj;
        return transformableStateKt$animatePanBy$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransformableStateKt$animatePanBy$3) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TransformScope transformScope = (TransformScope) this.L$0;
            AnimationState animationState = new AnimationState(VectorConvertersKt.getVectorConverter(Offset.Companion), Offset.m2828boximpl(this.$previous.element), null, 60);
            Offset offsetM2828boximpl = Offset.m2828boximpl(this.$offset);
            AnimationSpec animationSpec = this.$animationSpec;
            Ref$LongRef ref$LongRef = this.$previous;
            long j = this.$centroid;
            TransformableStateKt$animateBy$4$$ExternalSyntheticLambda0 transformableStateKt$animateBy$4$$ExternalSyntheticLambda0 = new TransformableStateKt$animateBy$4$$ExternalSyntheticLambda0(1);
            transformableStateKt$animateBy$4$$ExternalSyntheticLambda0.f$0 = ref$LongRef;
            transformableStateKt$animateBy$4$$ExternalSyntheticLambda0.f$1 = transformScope;
            transformableStateKt$animateBy$4$$ExternalSyntheticLambda0.f$2 = j;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (SuspendAnimationKt.animateTo$default(animationState, offsetM2828boximpl, animationSpec, false, transformableStateKt$animateBy$4$$ExternalSyntheticLambda0, this, 4) == coroutine_suspended) {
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
