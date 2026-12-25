package androidx.compose.material3;

import androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.foundation.gestures.FlingBehavior;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$FloatRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SheetState$anchoredDrag$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ Ref$FloatRef $consumedVelocity;
    final /* synthetic */ FlingBehavior $flingBehavior;
    final /* synthetic */ float $initialVelocity;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SheetState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetState$anchoredDrag$2(Ref$FloatRef ref$FloatRef, FlingBehavior flingBehavior, SheetState sheetState, float f, Continuation continuation) {
        super(3, continuation);
        this.$consumedVelocity = ref$FloatRef;
        this.$flingBehavior = flingBehavior;
        this.this$0 = sheetState;
        this.$initialVelocity = f;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SheetState$anchoredDrag$2 sheetState$anchoredDrag$2 = new SheetState$anchoredDrag$2(this.$consumedVelocity, this.$flingBehavior, this.this$0, this.$initialVelocity, (Continuation) obj3);
        sheetState$anchoredDrag$2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
        return sheetState$anchoredDrag$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$FloatRef ref$FloatRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
            SheetState sheetState = this.this$0;
            SheetState$anchoredDrag$2$scrollScope$1 sheetState$anchoredDrag$2$scrollScope$1 = new SheetState$anchoredDrag$2$scrollScope$1();
            sheetState$anchoredDrag$2$scrollScope$1.this$0 = sheetState;
            sheetState$anchoredDrag$2$scrollScope$1.$$this$anchoredDrag = anchoredDraggableState$anchoredDragScope$1;
            VarHandle.storeStoreFence();
            Ref$FloatRef ref$FloatRef2 = this.$consumedVelocity;
            FlingBehavior flingBehavior = this.$flingBehavior;
            float f = this.$initialVelocity;
            this.L$0 = ref$FloatRef2;
            this.label = 1;
            Object objPerformFling = flingBehavior.performFling(sheetState$anchoredDrag$2$scrollScope$1, f, this);
            if (objPerformFling == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objPerformFling;
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$FloatRef = (Ref$FloatRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ref$FloatRef.element = ((Number) obj).floatValue();
        return Unit.INSTANCE;
    }
}
