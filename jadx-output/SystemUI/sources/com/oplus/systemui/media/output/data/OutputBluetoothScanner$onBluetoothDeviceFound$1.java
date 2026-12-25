package com.oplus.systemui.media.output.data;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OutputBluetoothScanner$onBluetoothDeviceFound$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BluetoothDevice $device;
    final /* synthetic */ String $oplusModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OutputBluetoothScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutputBluetoothScanner$onBluetoothDeviceFound$1(OutputBluetoothScanner outputBluetoothScanner, BluetoothDevice bluetoothDevice, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = outputBluetoothScanner;
        this.$device = bluetoothDevice;
        this.$oplusModel = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OutputBluetoothScanner$onBluetoothDeviceFound$1 outputBluetoothScanner$onBluetoothDeviceFound$1 = new OutputBluetoothScanner$onBluetoothDeviceFound$1(this.this$0, this.$device, this.$oplusModel, continuation);
        outputBluetoothScanner$onBluetoothDeviceFound$1.L$0 = obj;
        return outputBluetoothScanner$onBluetoothDeviceFound$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OutputBluetoothScanner$onBluetoothDeviceFound$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            objM10817constructorimpl = Result.m10817constructorimpl(OutputBluetoothScanner.access$filterDevice(this.this$0, this.$device, this.$oplusModel));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onBluetoothDeviceFound: error ", Log.getStackTraceString(thM10818exceptionOrNullimpl), "OutputBluetoothScanner-->", "SystemUi--QuickSettings");
        }
        BluetoothWrapper bluetoothWrapper = (BluetoothWrapper) (objM10817constructorimpl instanceof Result.Failure ? null : objM10817constructorimpl);
        if (bluetoothWrapper == null) {
            return Unit.INSTANCE;
        }
        OutputBluetoothScanner.access$addDevice(this.this$0, bluetoothWrapper);
        return Unit.INSTANCE;
    }
}
