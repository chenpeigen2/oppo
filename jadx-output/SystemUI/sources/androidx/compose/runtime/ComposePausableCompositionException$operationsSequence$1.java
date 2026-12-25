package androidx.compose.runtime;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequenceScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ComposePausableCompositionException$operationsSequence$1 extends RestrictedSuspendLambda implements Function2 {
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ComposePausableCompositionException this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposePausableCompositionException$operationsSequence$1(ComposePausableCompositionException composePausableCompositionException, Continuation continuation) {
        super(2, continuation);
        this.this$0 = composePausableCompositionException;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ComposePausableCompositionException$operationsSequence$1 composePausableCompositionException$operationsSequence$1 = new ComposePausableCompositionException$operationsSequence$1(this.this$0, continuation);
        composePausableCompositionException$operationsSequence$1.L$0 = obj;
        return composePausableCompositionException$operationsSequence$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ComposePausableCompositionException$operationsSequence$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        SequenceScope sequenceScope;
        int i2;
        int i3;
        String strM;
        int i4;
        int i5;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            sequenceScope = (SequenceScope) this.L$0;
            i2 = 0;
            i3 = 0;
        } else {
            if (i6 != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i7 = this.I$2;
            int i8 = this.I$1;
            int i9 = this.I$0;
            sequenceScope = (SequenceScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i8;
            i3 = i7;
            i = i9;
        }
        while (i < Math.min(this.this$0.lastOperation + 10, this.this$0.operations._size)) {
            int i10 = i + 1;
            int i11 = this.this$0.operations.get(i);
            switch (i11) {
                case 0:
                    strM = "up";
                    break;
                case 1:
                    strM = OpaqueKey$$ExternalSyntheticOutline0.m(this.this$0.instances.get(i2), "down ");
                    i2++;
                    break;
                case 2:
                    strM = "remove " + this.this$0.operations.get(i10) + ' ' + this.this$0.operations.get(i + 2);
                    i10 = i + 3;
                    break;
                case 3:
                    strM = "move " + this.this$0.operations.get(i10) + ' ' + this.this$0.operations.get(i + 2) + ' ' + this.this$0.operations.get(i + 3);
                    i10 = i + 4;
                    break;
                case 4:
                    strM = "clear";
                    break;
                case 5:
                    i4 = i + 2;
                    i5 = i2 + 1;
                    strM = "insertBottomUp " + this.this$0.operations.get(i10) + ' ' + this.this$0.instances.get(i2);
                    i10 = i4;
                    i2 = i5;
                    break;
                case 6:
                    i4 = i + 2;
                    i5 = i2 + 1;
                    strM = "insertTopDown " + this.this$0.operations.get(i10) + ' ' + this.this$0.instances.get(i2);
                    i10 = i4;
                    i2 = i5;
                    break;
                case 7:
                    Object obj2 = this.this$0.instances.get(i2);
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(2, obj2);
                    i2 += 2;
                    strM = "apply " + ((Function2) obj2);
                    break;
                case 8:
                    strM = "reuse " + this.this$0.reused.get(i3);
                    i3++;
                    break;
                case 9:
                    strM = "recompose pending";
                    break;
                default:
                    strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i11, "unknown op: ");
                    break;
            }
            String str = i + IssueRecordingState.TAG_TITLE_DELIMITER + strM;
            this.L$0 = sequenceScope;
            this.I$0 = i10;
            this.I$1 = i2;
            this.I$2 = i3;
            this.label = 1;
            if (sequenceScope.yield(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i10;
        }
        return Unit.INSTANCE;
    }
}
