package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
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
final class BluetoothStateInteractor$bluetoothStateUpdate$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothStateInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothStateInteractor$bluetoothStateUpdate$1(BluetoothStateInteractor bluetoothStateInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothStateInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BluetoothStateInteractor$bluetoothStateUpdate$1 bluetoothStateInteractor$bluetoothStateUpdate$1 = new BluetoothStateInteractor$bluetoothStateUpdate$1(this.this$0, continuation);
        bluetoothStateInteractor$bluetoothStateUpdate$1.L$0 = obj;
        return bluetoothStateInteractor$bluetoothStateUpdate$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothStateInteractor$bluetoothStateUpdate$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BluetoothEventManager eventManager;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BluetoothStateInteractor bluetoothStateInteractor = this.this$0;
            BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1 = new BluetoothStateInteractor$bluetoothStateUpdate$1$listener$1();
            bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1.this$0 = bluetoothStateInteractor;
            bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            LocalBluetoothManager localBluetoothManager = bluetoothStateInteractor.localBluetoothManager;
            if (localBluetoothManager != null && (eventManager = localBluetoothManager.getEventManager()) != null) {
                eventManager.registerCallback(bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1);
            }
            BluetoothStateInteractor bluetoothStateInteractor2 = this.this$0;
            BluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0 bluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0 = new BluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0();
            bluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0.f$0 = bluetoothStateInteractor2;
            bluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0.f$1 = bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothStateInteractor$bluetoothStateUpdate$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, bluetoothStateInteractor$bluetoothStateUpdate$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
