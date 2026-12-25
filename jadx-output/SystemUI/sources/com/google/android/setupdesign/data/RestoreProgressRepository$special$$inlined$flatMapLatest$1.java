package com.google.android.setupdesign.data;

import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressService;
import com.google.android.setupdesign.data.RestoreProgressRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RestoreProgressRepository$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ RestoreProgressRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestoreProgressRepository$special$$inlined$flatMapLatest$1(RestoreProgressRepository restoreProgressRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = restoreProgressRepository;
    }

    public final Object invoke(FlowCollector flowCollector, IRestoreProgressService iRestoreProgressService, Continuation continuation) {
        RestoreProgressRepository$special$$inlined$flatMapLatest$1 restoreProgressRepository$special$$inlined$flatMapLatest$1 = new RestoreProgressRepository$special$$inlined$flatMapLatest$1(this.this$0, continuation);
        restoreProgressRepository$special$$inlined$flatMapLatest$1.L$0 = flowCollector;
        restoreProgressRepository$special$$inlined$flatMapLatest$1.L$1 = iRestoreProgressService;
        return restoreProgressRepository$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            IRestoreProgressService iRestoreProgressService = (IRestoreProgressService) this.L$1;
            RestoreProgressRepository restoreProgressRepository = this.this$0;
            RestoreProgressRepository.Companion companion = RestoreProgressRepository.Companion;
            restoreProgressRepository.getClass();
            Flow flowCallbackFlow = FlowKt.callbackFlow(new RestoreProgressRepository$createRestoreProgressFlow$1(iRestoreProgressService, null));
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCallbackFlow, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((FlowCollector) obj, (IRestoreProgressService) obj2, (Continuation) obj3);
    }
}
