package com.oplus.systemui.media.output.data;

import android.graphics.drawable.Drawable;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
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
final class OutputBluetoothDeviceIconController$oplusObserver$1$onChange$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OutputBluetoothDeviceIconController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutputBluetoothDeviceIconController$oplusObserver$1$onChange$1(OutputBluetoothDeviceIconController outputBluetoothDeviceIconController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = outputBluetoothDeviceIconController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OutputBluetoothDeviceIconController$oplusObserver$1$onChange$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OutputBluetoothDeviceIconController$oplusObserver$1$onChange$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap concurrentHashMap = this.this$0.pendingOplusDevice;
        OutputBluetoothDeviceIconController outputBluetoothDeviceIconController = this.this$0;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            BluetoothWrapper bluetoothWrapper = (BluetoothWrapper) entry.getValue();
            Drawable deviceIconInternal = outputBluetoothDeviceIconController.getDeviceIconInternal(1, bluetoothWrapper);
            if (deviceIconInternal != null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                    Log.d("SystemUi--QuickSettings", "OutputBluetoothDeviceIconController-->".concat("onChange: device = " + bluetoothWrapper.getDevice()));
                }
                linkedHashMap.put(str, deviceIconInternal);
            }
        }
        OutputBluetoothDeviceIconController outputBluetoothDeviceIconController2 = this.this$0;
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str2 = (String) entry2.getKey();
            Drawable drawable = (Drawable) entry2.getValue();
            BluetoothWrapper bluetoothWrapper2 = (BluetoothWrapper) outputBluetoothDeviceIconController2.pendingOplusDevice.get(str2);
            if (bluetoothWrapper2 != null) {
                outputBluetoothDeviceIconController2.onDeviceIconGet(drawable, bluetoothWrapper2);
            }
        }
        return Unit.INSTANCE;
    }
}
