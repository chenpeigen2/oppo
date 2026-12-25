package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.BiometricUnlockInteractor;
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
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ BiometricUnlockInteractor $biometricUnlockInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, DeviceUnlockedInteractor deviceUnlockedInteractor, BiometricUnlockInteractor biometricUnlockInteractor) {
        super(3, continuation);
        this.this$0 = deviceUnlockedInteractor;
        this.$biometricUnlockInteractor$inlined = biometricUnlockInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2 deviceUnlockedInteractor$special$$inlined$flatMapLatest$2 = new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0, this.$biometricUnlockInteractor$inlined);
        deviceUnlockedInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        deviceUnlockedInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return deviceUnlockedInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowMerge;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                Flow flow = this.this$0.isFullyUnlockedAndReadyToDismissInSecureLockDevice;
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(1);
                deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
                VarHandle.storeStoreFence();
                DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1 deviceUnlockedInteractor$handleLockEvents$$inlined$map$1 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1(1);
                deviceUnlockedInteractor$handleLockEvents$$inlined$map$1.$this_unsafeTransform$inlined = deviceUnlockedInteractor$special$$inlined$filter$1;
                VarHandle.storeStoreFence();
                flowMerge = deviceUnlockedInteractor$handleLockEvents$$inlined$map$1;
            } else {
                StateFlow unlockState = this.$biometricUnlockInteractor$inlined.getUnlockState();
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2(0);
                deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2.$this_unsafeTransform$inlined = unlockState;
                VarHandle.storeStoreFence();
                Flow flowFilterNotNull = FlowKt.filterNotNull(deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2);
                StateFlow stateFlowIsTrusted = this.this$0.trustInteractor.isTrusted();
                DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$22 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2(2);
                deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowIsTrusted;
                VarHandle.storeStoreFence();
                DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1 deviceUnlockedInteractor$handleLockEvents$$inlined$map$12 = new DeviceUnlockedInteractor$handleLockEvents$$inlined$map$1(2);
                deviceUnlockedInteractor$handleLockEvents$$inlined$map$12.$this_unsafeTransform$inlined = deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$22;
                VarHandle.storeStoreFence();
                Flow flow2 = this.this$0.onUnlockFromBouncer;
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$12 = new DeviceUnlockedInteractor$special$$inlined$filter$1(2);
                deviceUnlockedInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flow2;
                VarHandle.storeStoreFence();
                Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(this.this$0.unlockForPowerButtonGestureRequests);
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$13 = new DeviceUnlockedInteractor$special$$inlined$filter$1(3);
                deviceUnlockedInteractor$special$$inlined$filter$13.$this_unsafeTransform$inlined = flowReceiveAsFlow;
                VarHandle.storeStoreFence();
                flowMerge = FlowKt.merge(flowFilterNotNull, deviceUnlockedInteractor$handleLockEvents$$inlined$map$12, deviceUnlockedInteractor$special$$inlined$filter$12, deviceUnlockedInteractor$special$$inlined$filter$13);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowMerge, this) == coroutine_suspended) {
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
