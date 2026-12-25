package com.android.systemui.screenrecord.data.repository;

import com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingServiceRepository$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScreenRecordingServiceRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingServiceRepository$special$$inlined$flatMapLatest$2(ScreenRecordingServiceRepository screenRecordingServiceRepository, Continuation continuation) {
        super(3, continuation);
        this.this$0 = screenRecordingServiceRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordingServiceRepository$special$$inlined$flatMapLatest$2 screenRecordingServiceRepository$special$$inlined$flatMapLatest$2 = new ScreenRecordingServiceRepository$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        screenRecordingServiceRepository$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        screenRecordingServiceRepository$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return screenRecordingServiceRepository$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenRecordingStatus screenRecordingStatus = (ScreenRecordingStatus) obj2;
            if (screenRecordingStatus instanceof ScreenRecordingStatus.Starting) {
                ScreenRecordingStatus.Starting starting = (ScreenRecordingStatus.Starting) screenRecordingStatus;
                this.this$0.logger.m6604startingScreenRecordingHG0u8IE(starting.getParameters(), starting.m6632getUntilStartedUwyO8pc());
                long jM6632getUntilStartedUwyO8pc = starting.m6632getUntilStartedUwyO8pc();
                ScreenRecordingServiceRepository$status$1$1 screenRecordingServiceRepository$status$1$1 = new ScreenRecordingServiceRepository$status$1$1();
                screenRecordingServiceRepository$status$1$1.$status = screenRecordingStatus;
                VarHandle.storeStoreFence();
                ScreenRecordingServiceRepository screenRecordingServiceRepository = this.this$0;
                ScreenRecordingServiceRepository$status$1$2 screenRecordingServiceRepository$status$1$2 = new ScreenRecordingServiceRepository$status$1$2();
                screenRecordingServiceRepository$status$1$2.this$0 = screenRecordingServiceRepository;
                screenRecordingServiceRepository$status$1$2.$status = screenRecordingStatus;
                VarHandle.storeStoreFence();
                flowFlowOf = FlowKt.flow(new ScreenRecordingServiceRepositoryKt$countDownFlow$1(ScreenRecordingServiceRepositoryKt.startingStatusUpdateInterval, jM6632getUntilStartedUwyO8pc, screenRecordingServiceRepository$status$1$1, screenRecordingServiceRepository$status$1$2, null));
            } else {
                flowFlowOf = FlowKt.flowOf(screenRecordingStatus);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
