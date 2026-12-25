package com.android.systemui.statusbar.notification.promoted.domain.interactor;

import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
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
/* loaded from: classes4.dex */
public final class PromotedNotificationsInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ PromotedNotificationsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotedNotificationsInteractor$special$$inlined$flatMapLatest$1(PromotedNotificationsInteractor promotedNotificationsInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = promotedNotificationsInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PromotedNotificationsInteractor$special$$inlined$flatMapLatest$1 promotedNotificationsInteractor$special$$inlined$flatMapLatest$1 = new PromotedNotificationsInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        promotedNotificationsInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        promotedNotificationsInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return promotedNotificationsInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowAccess$createRecordingNotificationFlow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenRecordChipModel screenRecordChipModel = (ScreenRecordChipModel) obj2;
            if ((screenRecordChipModel instanceof ScreenRecordChipModel.DoingNothing) || (screenRecordChipModel instanceof ScreenRecordChipModel.Starting)) {
                flowAccess$createRecordingNotificationFlow = FlowKt.flowOf((Object) null);
            } else {
                if (!(screenRecordChipModel instanceof ScreenRecordChipModel.Recording)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                flowAccess$createRecordingNotificationFlow = PromotedNotificationsInteractor.access$createRecordingNotificationFlow(this.this$0, ((ScreenRecordChipModel.Recording) screenRecordChipModel).getHostPackage());
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowAccess$createRecordingNotificationFlow, this) == coroutine_suspended) {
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
