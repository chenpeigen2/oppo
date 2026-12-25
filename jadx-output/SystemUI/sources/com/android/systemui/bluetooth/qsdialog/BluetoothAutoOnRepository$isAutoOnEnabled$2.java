package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BluetoothAutoOnRepository$isAutoOnEnabled$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ BluetoothAutoOnRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothAutoOnRepository$isAutoOnEnabled$2(BluetoothAutoOnRepository bluetoothAutoOnRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bluetoothAutoOnRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothAutoOnRepository$isAutoOnEnabled$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothAutoOnRepository$isAutoOnEnabled$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        boolean zIsAutoOnEnabled = false;
        try {
            BluetoothAdapter bluetoothAdapter = this.this$0.bluetoothAdapter;
            if (bluetoothAdapter != null) {
                zIsAutoOnEnabled = bluetoothAdapter.isAutoOnEnabled();
            }
        } catch (Exception e) {
            Log.e(BluetoothAutoOnRepository.TAG, "Error calling isAutoOnEnabled", e);
        } catch (NoSuchMethodError e2) {
            Log.e(BluetoothAutoOnRepository.TAG, "Non-existed api isAutoOnEnabled", e2);
        }
        return Boxing.boxBoolean(zIsAutoOnEnabled);
    }
}
