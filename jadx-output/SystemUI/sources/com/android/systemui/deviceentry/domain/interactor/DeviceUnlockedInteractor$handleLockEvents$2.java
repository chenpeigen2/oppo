package com.android.systemui.deviceentry.domain.interactor;

import android.util.Log;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.keyguard.shared.model.LockAfterDelayTimerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceUnlockedInteractor$handleLockEvents$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockEvents$2$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DeviceUnlockedInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = deviceUnlockedInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple = (Triple) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
            WakeSleepReason wakeSleepReason = (WakeSleepReason) triple.component2();
            return zBooleanValue ? wakeSleepReason == WakeSleepReason.POWER_BUTTON ? (((Boolean) triple.component3()).booleanValue() || !this.this$0.authenticationInteractor.getPowerButtonInstantlyLocks()) ? FlowKt.flowOf(new DeviceUnlockedInteractor.ExpectLockWithDelay("lock with delay from power button")) : FlowKt.flowOf(new DeviceUnlockedInteractor.LockImmediately("locked instantly from power button")) : wakeSleepReason == WakeSleepReason.SLEEP_BUTTON ? FlowKt.flowOf(new DeviceUnlockedInteractor.LockImmediately("locked instantly from sleep button")) : wakeSleepReason == WakeSleepReason.FOLD ? FlowKt.flowOf(new DeviceUnlockedInteractor.LockImmediately("locked instantly from fold")) : wakeSleepReason == WakeSleepReason.LID_CLOSE ? FlowKt.flowOf(new DeviceUnlockedInteractor.LockImmediately("locked instantly from lid close")) : wakeSleepReason == WakeSleepReason.TIMEOUT ? FlowKt.flowOf(new DeviceUnlockedInteractor.ExpectLockWithDelay("screen timeout with delay")) : FlowKt.flowOf(new DeviceUnlockedInteractor.ExpectLockWithDelay("unknown sleep reason")) : FlowKt.emptyFlow();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockEvents$2$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(2, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((LockAfterDelayTimerState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LockAfterDelayTimerState lockAfterDelayTimerState = (LockAfterDelayTimerState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return lockAfterDelayTimerState == LockAfterDelayTimerState.ELAPSED ? FlowKt.flowOf(new DeviceUnlockedInteractor.LockImmediately("lock screen timeout elapsed")) : FlowKt.emptyFlow();
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$handleLockEvents$2(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceUnlockedInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceUnlockedInteractor$handleLockEvents$2 deviceUnlockedInteractor$handleLockEvents$2 = new DeviceUnlockedInteractor$handleLockEvents$2(this.this$0, continuation);
        deviceUnlockedInteractor$handleLockEvents$2.Z$0 = ((Boolean) obj).booleanValue();
        return deviceUnlockedInteractor$handleLockEvents$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((DeviceUnlockedInteractor$handleLockEvents$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            Log.d(DeviceUnlockedInteractor.TAG, "In trusted environment, ignoring power-related lock events");
            return FlowKt.emptyFlow();
        }
        Log.d(DeviceUnlockedInteractor.TAG, "Not in trusted environment, power-related lock events treated as normal");
        StateFlow detailedWakefulness = this.this$0.powerInteractor.getDetailedWakefulness();
        DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2 = new DeviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2(3);
        deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2.$this_unsafeTransform$inlined = detailedWakefulness;
        VarHandle.storeStoreFence();
        return FlowKt.merge(LatestConflatedKt.flatMapLatestConflated(FlowKt.distinctUntilChangedBy(deviceUnlockedInteractor$deviceUnlockSource$lambda$12$$inlined$map$2, new DeviceUnlockedInteractor$handleLockEvents$2$$ExternalSyntheticLambda0()), new AnonymousClass3(this.this$0, null)), LatestConflatedKt.flatMapLatestConflated(this.this$0.lockAfterDelayInteractor.getLockAfterDelayState(), new AnonymousClass4(2, null)));
    }
}
