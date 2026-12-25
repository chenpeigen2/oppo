package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.platform.InfiniteAnimationPolicy;
import androidx.graphics.shapes.Morph;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class LoadingIndicatorKt$LoadingIndicatorImpl$6$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableIntState $currentMorphIndex$delegate;
    final /* synthetic */ Animatable $globalRotation;
    final /* synthetic */ Animatable $morphProgress;
    final /* synthetic */ MutableFloatState $morphRotationTargetAngle$delegate;
    final /* synthetic */ List<Morph> $morphSequence;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingIndicatorKt$LoadingIndicatorImpl$6$1(Animatable animatable, List list, MutableIntState mutableIntState, MutableFloatState mutableFloatState, Animatable animatable2, Continuation continuation) {
        super(2, continuation);
        this.$morphProgress = animatable;
        this.$morphSequence = list;
        this.$currentMorphIndex$delegate = mutableIntState;
        this.$morphRotationTargetAngle$delegate = mutableFloatState;
        this.$globalRotation = animatable2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LoadingIndicatorKt$LoadingIndicatorImpl$6$1 loadingIndicatorKt$LoadingIndicatorImpl$6$1 = new LoadingIndicatorKt$LoadingIndicatorImpl$6$1(this.$morphProgress, this.$morphSequence, this.$currentMorphIndex$delegate, this.$morphRotationTargetAngle$delegate, this.$globalRotation, continuation);
        loadingIndicatorKt$LoadingIndicatorImpl$6$1.L$0 = obj;
        return loadingIndicatorKt$LoadingIndicatorImpl$6$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoadingIndicatorKt$LoadingIndicatorImpl$6$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Animatable animatable = this.$morphProgress;
            List<Morph> list = this.$morphSequence;
            MutableIntState mutableIntState = this.$currentMorphIndex$delegate;
            MutableFloatState mutableFloatState = this.$morphRotationTargetAngle$delegate;
            Animatable animatable2 = this.$globalRotation;
            if (coroutineScope.getCoroutineContext().get(InfiniteAnimationPolicy.Key) != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            BuildersKt.launch$default(coroutineScope, null, null, new LoadingIndicatorKt$LoadingIndicatorImpl$6$1$morphAnimationBlock$1$1(animatable, list, mutableIntState, mutableFloatState, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new LoadingIndicatorKt$LoadingIndicatorImpl$6$1$rotationAnimationBlock$1$1(animatable2, null), 3);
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
