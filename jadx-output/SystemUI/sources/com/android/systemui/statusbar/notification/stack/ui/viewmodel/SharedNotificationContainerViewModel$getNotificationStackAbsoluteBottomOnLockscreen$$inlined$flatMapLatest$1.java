package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function1 $calculateHeight$inlined;
    final /* synthetic */ Function2 $calculateMaxNotifications$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SharedNotificationContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1(Continuation continuation, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, Function2 function2, Function1 function1) {
        super(3, continuation);
        this.this$0 = sharedNotificationContainerViewModel;
        this.$calculateMaxNotifications$inlined = function2;
        this.$calculateHeight$inlined = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1 sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1 = new SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$calculateMaxNotifications$inlined, this.$calculateHeight$inlined);
        sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1.L$1 = obj2;
        return sharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFilterNotNull;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Triple triple = (Triple) obj2;
            boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) triple.component3()).booleanValue();
            if ((zBooleanValue || zBooleanValue3) && zBooleanValue2) {
                Flow maxNotifications = this.this$0.getMaxNotifications(this.$calculateMaxNotifications$inlined);
                StateFlow bounds = this.this$0.getBounds();
                SharedNotificationContainerViewModel$special$$inlined$map$1 sharedNotificationContainerViewModel$special$$inlined$map$1 = new SharedNotificationContainerViewModel$special$$inlined$map$1(1);
                sharedNotificationContainerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = bounds;
                VarHandle.storeStoreFence();
                flowFilterNotNull = FlowKt.filterNotNull(FlowKt.combine(maxNotifications, sharedNotificationContainerViewModel$special$$inlined$map$1, this.this$0.isOnLockscreenWithoutShade(), this.this$0.interactor.getNotificationStackChanged(), new SharedNotificationContainerViewModel$getNotificationStackAbsoluteBottomOnLockscreen$4$2(this.$calculateHeight$inlined, null)));
            } else {
                flowFilterNotNull = FlowKt.flowOf(Boxing.boxFloat(0.0f));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFilterNotNull, this) == coroutine_suspended) {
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
