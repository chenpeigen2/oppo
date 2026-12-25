package com.android.systemui.statusbar.layout.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class StatusBarBoundsViewModel$_startSideContainerBounds$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StatusBarBoundsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarBoundsViewModel$_startSideContainerBounds$1(StatusBarBoundsViewModel statusBarBoundsViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarBoundsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarBoundsViewModel$_startSideContainerBounds$1 statusBarBoundsViewModel$_startSideContainerBounds$1 = new StatusBarBoundsViewModel$_startSideContainerBounds$1(this.this$0, continuation);
        statusBarBoundsViewModel$_startSideContainerBounds$1.L$0 = obj;
        return statusBarBoundsViewModel$_startSideContainerBounds$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StatusBarBoundsViewModel$_startSideContainerBounds$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StatusBarBoundsViewModel statusBarBoundsViewModel = this.this$0;
            StatusBarBoundsViewModel$_clockBounds$1$layoutListener$1 statusBarBoundsViewModel$_clockBounds$1$layoutListener$1 = new StatusBarBoundsViewModel$_clockBounds$1$layoutListener$1(1);
            statusBarBoundsViewModel$_clockBounds$1$layoutListener$1.$$this$conflatedCallbackFlow = producerScope;
            statusBarBoundsViewModel$_clockBounds$1$layoutListener$1.this$0 = statusBarBoundsViewModel;
            VarHandle.storeStoreFence();
            statusBarBoundsViewModel.startSideContainerView.addOnLayoutChangeListener(statusBarBoundsViewModel$_clockBounds$1$layoutListener$1);
            StatusBarBoundsViewModel statusBarBoundsViewModel2 = this.this$0;
            StatusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0 statusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0 = new StatusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0(1);
            statusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0.f$0 = statusBarBoundsViewModel2;
            statusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0.f$1 = statusBarBoundsViewModel$_clockBounds$1$layoutListener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(statusBarBoundsViewModel$_clockBounds$1$layoutListener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, statusBarBoundsViewModel$_clockBounds$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
