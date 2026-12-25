package com.oplus.systemui.media.output.data;

import android.bluetooth.BluetoothAdapter;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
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
/* loaded from: classes8.dex */
final class OutputBluetoothScanner$stopScan$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OutputBluetoothScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutputBluetoothScanner$stopScan$2(OutputBluetoothScanner outputBluetoothScanner, Continuation continuation) {
        super(2, continuation);
        this.this$0 = outputBluetoothScanner;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OutputBluetoothScanner$stopScan$2 outputBluetoothScanner$stopScan$2 = new OutputBluetoothScanner$stopScan$2(this.this$0, continuation);
        outputBluetoothScanner$stopScan$2.L$0 = obj;
        return outputBluetoothScanner$stopScan$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OutputBluetoothScanner$stopScan$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            BluetoothAdapter bluetoothAdapter = this.this$0.bluetoothAdapter;
            objM10817constructorimpl = Result.m10817constructorimpl(bluetoothAdapter != null ? Boxing.boxBoolean(bluetoothAdapter.cancelDiscovery()) : null);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OutputBluetoothScanner-->".concat("stopScan: error " + thM10818exceptionOrNullimpl));
        }
        return Unit.INSTANCE;
    }
}
