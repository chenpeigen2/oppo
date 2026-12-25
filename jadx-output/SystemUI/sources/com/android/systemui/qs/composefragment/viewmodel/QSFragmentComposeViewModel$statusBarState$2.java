package com.android.systemui.qs.composefragment.viewmodel;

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
/* loaded from: classes6.dex */
final class QSFragmentComposeViewModel$statusBarState$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ QSFragmentComposeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentComposeViewModel$statusBarState$2(QSFragmentComposeViewModel qSFragmentComposeViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSFragmentComposeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSFragmentComposeViewModel$statusBarState$2 qSFragmentComposeViewModel$statusBarState$2 = new QSFragmentComposeViewModel$statusBarState$2(this.this$0, continuation);
        qSFragmentComposeViewModel$statusBarState$2.L$0 = obj;
        return qSFragmentComposeViewModel$statusBarState$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentComposeViewModel$statusBarState$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QSFragmentComposeViewModel$statusBarState$2$callback$1 qSFragmentComposeViewModel$statusBarState$2$callback$1 = new QSFragmentComposeViewModel$statusBarState$2$callback$1();
            qSFragmentComposeViewModel$statusBarState$2$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.sysuiStatusBarStateController.addCallback(qSFragmentComposeViewModel$statusBarState$2$callback$1);
            QSFragmentComposeViewModel qSFragmentComposeViewModel = this.this$0;
            QSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0 qSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0();
            qSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0.f$0 = qSFragmentComposeViewModel;
            qSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0.f$1 = qSFragmentComposeViewModel$statusBarState$2$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(qSFragmentComposeViewModel$statusBarState$2$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, qSFragmentComposeViewModel$statusBarState$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
