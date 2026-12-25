package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TransformableStateKt$zoomBy$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $centroid;
    final /* synthetic */ float $zoomFactor;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransformableStateKt$zoomBy$3(long j, float f, Continuation continuation) {
        super(2, continuation);
        this.$centroid = j;
        this.$zoomFactor = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransformableStateKt$zoomBy$3 transformableStateKt$zoomBy$3 = new TransformableStateKt$zoomBy$3(this.$centroid, this.$zoomFactor, continuation);
        transformableStateKt$zoomBy$3.L$0 = obj;
        return transformableStateKt$zoomBy$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransformableStateKt$zoomBy$3) create((TransformScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ((DefaultTransformableState$transformScope$1) ((TransformScope) this.L$0)).m258transformByWithCentroidIEwrmTk(this.$centroid, this.$zoomFactor, Offset.Companion.m2843getZeroF1C5BW0(), 0.0f);
        return Unit.INSTANCE;
    }
}
