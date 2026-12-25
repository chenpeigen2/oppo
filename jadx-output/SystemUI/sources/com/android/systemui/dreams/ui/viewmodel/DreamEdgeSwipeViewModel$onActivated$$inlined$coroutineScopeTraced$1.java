package com.android.systemui.dreams.ui.viewmodel;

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
/* loaded from: classes6.dex */
public final class DreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $traceName$inlined;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ DreamEdgeSwipeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1(Continuation continuation, String str, DreamEdgeSwipeViewModel dreamEdgeSwipeViewModel) {
        super(2, continuation);
        this.$traceName$inlined = str;
        this.this$0 = dreamEdgeSwipeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1 dreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1 = new DreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1(continuation, this.$traceName$inlined, this.this$0);
        dreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1.L$0 = obj;
        return dreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamEdgeSwipeViewModel$onActivated$$inlined$coroutineScopeTraced$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt.launch$default(coroutineScope, null, null, new DreamEdgeSwipeViewModel$onActivated$2$1(this.this$0, null), 3);
        return BuildersKt.launch$default(coroutineScope, null, null, new DreamEdgeSwipeViewModel$onActivated$2$2(this.this$0, null), 3);
    }
}
