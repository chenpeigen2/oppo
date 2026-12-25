package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.SnapshotStateKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TextFieldDecoratorModifierNode$applySemantics$2$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$applySemantics$2$2(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFieldDecoratorModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFieldDecoratorModifierNode$applySemantics$2$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldDecoratorModifierNode$applySemantics$2$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.this$0;
            this.label = 1;
            textFieldDecoratorModifierNode.getClass();
            TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 textFieldDecoratorModifierNode$$ExternalSyntheticLambda1 = new TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(9);
            textFieldDecoratorModifierNode$$ExternalSyntheticLambda1.f$0 = textFieldDecoratorModifierNode;
            VarHandle.storeStoreFence();
            Flow flowTake = FlowKt.take(FlowKt.drop(SnapshotStateKt.snapshotFlow(textFieldDecoratorModifierNode$$ExternalSyntheticLambda1), 1), 1);
            TextFieldDecoratorModifierNode$observeUntransformedTextChanges$3 textFieldDecoratorModifierNode$observeUntransformedTextChanges$3 = new TextFieldDecoratorModifierNode$observeUntransformedTextChanges$3();
            textFieldDecoratorModifierNode$observeUntransformedTextChanges$3.this$0 = textFieldDecoratorModifierNode;
            VarHandle.storeStoreFence();
            Object objCollect = flowTake.collect(textFieldDecoratorModifierNode$observeUntransformedTextChanges$3, this);
            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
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
