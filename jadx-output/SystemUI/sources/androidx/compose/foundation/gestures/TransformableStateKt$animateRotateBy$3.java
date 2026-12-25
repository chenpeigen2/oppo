package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TransformableStateKt$animateRotateBy$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ AnimationSpec $animationSpec;
    final /* synthetic */ long $centroid;
    final /* synthetic */ float $degrees;
    final /* synthetic */ Ref$FloatRef $previous;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$animateRotateBy$3(Ref$FloatRef ref$FloatRef, float f, AnimationSpec animationSpec, long j, Continuation continuation) {
        super(2, continuation);
        this.$previous = ref$FloatRef;
        this.$degrees = f;
        this.$animationSpec = animationSpec;
        this.$centroid = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableStateKt$animateRotateBy$3 transformableStateKt$animateRotateBy$3 = new TransformableStateKt$animateRotateBy$3(this.$previous, this.$degrees, this.$animationSpec, this.$centroid, continuation);
        transformableStateKt$animateRotateBy$3.L$0 = obj;
        return transformableStateKt$animateRotateBy$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransformableStateKt$animateRotateBy$3) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TransformScope transformScope = (TransformScope) this.L$0;
            AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(this.$previous.element, 0.0f, 30);
            Float fBoxFloat = Boxing.boxFloat(this.$degrees);
            AnimationSpec animationSpec = this.$animationSpec;
            Ref$FloatRef ref$FloatRef = this.$previous;
            long j = this.$centroid;
            TransformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0 transformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0 = new TransformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0(1);
            transformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
            transformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0.f$1 = transformScope;
            transformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0.f$2 = j;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (SuspendAnimationKt.animateTo$default(animationStateAnimationState$default, fBoxFloat, animationSpec, false, transformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0, this, 4) == coroutine_suspended) {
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
