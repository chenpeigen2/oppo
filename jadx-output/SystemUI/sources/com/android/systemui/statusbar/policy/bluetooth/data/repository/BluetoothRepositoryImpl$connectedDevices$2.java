package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class BluetoothRepositoryImpl$connectedDevices$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$connectedDevices$2(BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothRepositoryImpl$connectedDevices$2 bluetoothRepositoryImpl$connectedDevices$2 = new BluetoothRepositoryImpl$connectedDevices$2(this.this$0, continuation);
        bluetoothRepositoryImpl$connectedDevices$2.L$0 = obj;
        return bluetoothRepositoryImpl$connectedDevices$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothRepositoryImpl$connectedDevices$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (r2.emit(r6, r5) == r1) goto L16;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L16
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4e
        L16:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L1d:
            java.lang.Object r2 = r5.L$1
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3c
        L25:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl r6 = r5.this$0
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r2
            r5.L$1 = r0
            r5.label = r4
            java.lang.Object r6 = com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl.access$getCurrentConnectedDevices(r6, r5)
            if (r6 != r1) goto L3b
            goto L4d
        L3b:
            r2 = r0
        L3c:
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r0
            r0 = 0
            r5.L$1 = r0
            r5.label = r3
            java.lang.Object r5 = r2.emit(r6, r5)
            if (r5 != r1) goto L4e
        L4d:
            return r1
        L4e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.bluetooth.data.repository.BluetoothRepositoryImpl$connectedDevices$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
