package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class BluetoothRepositoryImpl$connectedDevices$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$connectedDevices$1(BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothRepositoryImpl$connectedDevices$1 bluetoothRepositoryImpl$connectedDevices$1 = new BluetoothRepositoryImpl$connectedDevices$1(this.this$0, continuation);
        bluetoothRepositoryImpl$connectedDevices$1.L$0 = obj;
        return bluetoothRepositoryImpl$connectedDevices$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothRepositoryImpl$connectedDevices$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BluetoothEventManager eventManager;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
            BluetoothRepositoryImpl$connectedDevices$1$callback$1 bluetoothRepositoryImpl$connectedDevices$1$callback$1 = new BluetoothRepositoryImpl$connectedDevices$1$callback$1();
            bluetoothRepositoryImpl$connectedDevices$1$callback$1.this$0 = bluetoothRepositoryImpl;
            bluetoothRepositoryImpl$connectedDevices$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            LocalBluetoothManager localBluetoothManager = bluetoothRepositoryImpl.localBluetoothManager;
            if (localBluetoothManager != null && (eventManager = localBluetoothManager.getEventManager()) != null) {
                eventManager.registerCallback(bluetoothRepositoryImpl$connectedDevices$1$callback$1);
            }
            BluetoothRepositoryImpl bluetoothRepositoryImpl2 = this.this$0;
            BluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0 bluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0 = new BluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0();
            bluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0.f$0 = bluetoothRepositoryImpl2;
            bluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0.f$1 = bluetoothRepositoryImpl$connectedDevices$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothRepositoryImpl$connectedDevices$1$callback$1);
            this.label = 1;
            if (BuildScopeKt.awaitClose(bluetoothRepositoryImpl$connectedDevices$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
