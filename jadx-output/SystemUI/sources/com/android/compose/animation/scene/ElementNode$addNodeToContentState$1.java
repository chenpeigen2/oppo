package com.android.compose.animation.scene;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class ElementNode$addNodeToContentState$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ElementNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementNode$addNodeToContentState$1(ElementNode elementNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = elementNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ElementNode$addNodeToContentState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ElementNode$addNodeToContentState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int size = this.this$0.getStateInContent().getNodes().size();
        if (size == 1 && this.this$0.getStateInContent().getNodes().contains(this.this$0)) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException((this.this$0.key + " was composed " + size + " times in " + this.this$0.getStateInContent().getContents()).toString());
    }
}
