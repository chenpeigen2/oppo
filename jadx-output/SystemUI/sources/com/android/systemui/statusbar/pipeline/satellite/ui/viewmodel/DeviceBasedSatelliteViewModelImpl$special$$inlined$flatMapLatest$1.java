package com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel;

import com.android.systemui.log.LogBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ LogBuffer $logBuffer$inlined;
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1(LogBuffer logBuffer, Continuation continuation) {
        super(3, continuation);
        this.$logBuffer$inlined = logBuffer;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1 deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1 = new DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1(this.$logBuffer$inlined, (Continuation) obj3);
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00aa, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r3, r13, r12) != r2) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r12.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r12.label
            r4 = 2
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L2c
            if (r3 == r6) goto L20
            if (r3 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lad
        L1a:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r5
        L20:
            java.lang.Object r3 = r12.L$3
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r3 = r12.L$2
            kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
            kotlin.ResultKt.throwOnFailure(r13)
            goto L82
        L2c:
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r1
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r3 = 0
            if (r13 == 0) goto L8b
            com.android.systemui.log.LogBuffer r7 = r12.$logBuffer$inlined
            com.android.systemui.log.core.LogLevel r8 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2 r9 = com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl$shouldShowIconForOosAfterHysteresis$1$2.INSTANCE
            com.android.systemui.log.LogBuffer$Companion r10 = com.android.systemui.log.LogBuffer.Companion
            r10.getClass()
            boolean r10 = com.android.systemui.log.LogBuffer.isLogBufferDisabled
            if (r10 != 0) goto L5e
            java.lang.String r10 = "DeviceBasedSatelliteViewModel"
            com.android.systemui.log.core.LogMessage r8 = r7.obtain(r10, r8, r9, r5)
            long r9 = com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl.DELAY_DURATION
            kotlin.time.Duration$Companion r11 = kotlin.time.Duration.Companion
            kotlin.time.DurationUnit r11 = kotlin.time.DurationUnit.SECONDS
            long r9 = kotlin.time.Duration.m11104toLongimpl(r9, r11)
            r8.setLong1(r9)
            r7.commit(r8)
        L5e:
            long r7 = com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl.DELAY_DURATION
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r12.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r12.L$1 = r9
            r12.L$2 = r0
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r12.L$3 = r9
            r12.Z$0 = r13
            r12.I$0 = r3
            r12.label = r6
            java.lang.Object r13 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r7, r12)
            if (r13 != r2) goto L81
            goto Lac
        L81:
            r3 = r0
        L82:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            kotlinx.coroutines.flow.Flow r13 = kotlinx.coroutines.flow.FlowKt.flowOf(r13)
            goto L94
        L8b:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            kotlinx.coroutines.flow.Flow r13 = kotlinx.coroutines.flow.FlowKt.flowOf(r13)
            r3 = r0
        L94:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r12.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r12.L$1 = r0
            r12.L$2 = r5
            r12.L$3 = r5
            r12.label = r4
            java.lang.Object r12 = kotlinx.coroutines.flow.FlowKt.emitAll(r3, r13, r12)
            if (r12 != r2) goto Lad
        Lac:
            return r2
        Lad:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl$special$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
