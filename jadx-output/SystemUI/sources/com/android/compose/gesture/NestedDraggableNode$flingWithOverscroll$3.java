package com.android.compose.gesture;

import androidx.compose.ui.unit.Velocity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class NestedDraggableNode$flingWithOverscroll$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $performFling;
    /* synthetic */ long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedDraggableNode$flingWithOverscroll$3(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$performFling = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NestedDraggableNode$flingWithOverscroll$3 nestedDraggableNode$flingWithOverscroll$3 = new NestedDraggableNode$flingWithOverscroll$3(this.$performFling, continuation);
        nestedDraggableNode$flingWithOverscroll$3.J$0 = ((Velocity) obj).packedValue;
        return nestedDraggableNode$flingWithOverscroll$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NestedDraggableNode$flingWithOverscroll$3) create(Velocity.m4600boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j = this.J$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Function2 function2 = this.$performFling;
        Velocity velocityM4600boximpl = Velocity.m4600boximpl(j);
        this.J$0 = j;
        this.label = 1;
        Object objInvoke = function2.invoke(velocityM4600boximpl, this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }
}
