package com.android.systemui.communal.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $traceName$inlined;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ CommunalAppWidgetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1(Continuation continuation, String str, CommunalAppWidgetViewModel communalAppWidgetViewModel) {
        super(2, continuation);
        this.$traceName$inlined = str;
        this.this$0 = communalAppWidgetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 communalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1 = new CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1(continuation, this.$traceName$inlined, this.this$0);
        communalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1.L$0 = obj;
        return communalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalAppWidgetViewModel$onActivated$$inlined$coroutineScopeTraced$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(this.this$0.requests);
            CommunalAppWidgetViewModel communalAppWidgetViewModel = this.this$0;
            CommunalAppWidgetViewModel$onActivated$2$1 communalAppWidgetViewModel$onActivated$2$1 = new CommunalAppWidgetViewModel$onActivated$2$1();
            communalAppWidgetViewModel$onActivated$2$1.this$0 = communalAppWidgetViewModel;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$3 = SpillingKt.nullOutSpilledVariable(this);
            this.L$4 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.label = 1;
            if (flowReceiveAsFlow.collect(communalAppWidgetViewModel$onActivated$2$1, this) == coroutine_suspended) {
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
