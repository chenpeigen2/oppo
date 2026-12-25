package com.oplus.systemui.keyguard.gesture;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Message;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.keyguard.gesture.OplusBlackScreenGestureControllExImpl;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBlackScreenGestureControllExImpl$sensorListener$1 implements SensorEventListener {
    public /* synthetic */ OplusBlackScreenGestureControllExImpl this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        Float fValueOf = fArr != null ? Float.valueOf(fArr[0]) : null;
        float[] fArr2 = sensorEvent.values;
        Float fValueOf2 = fArr2.length > 1 ? Float.valueOf(fArr2[1]) : Float.valueOf(1.0f);
        boolean zAreEqual = Intrinsics.areEqual(fValueOf, 0.0f);
        FeatureOption.INSTANCE.getClass();
        boolean zAreEqual2 = FeatureOption.isFoldRemapDisabled() ? false : Intrinsics.areEqual(fValueOf2, 0.0f);
        int i = (zAreEqual || !zAreEqual2) ? (zAreEqual || zAreEqual2) ? 0 : -1 : 1;
        int i2 = this.this$0.lastNodeDisableState;
        OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl = this.this$0;
        if (i2 == i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(oplusBlackScreenGestureControllExImpl.lastNodeDisableState, "onSensorChanged: same state, lastNodeDisableState=", ", return.", "OplusBlackScreenGestureControllExImpl-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        oplusBlackScreenGestureControllExImpl.lastNodeDisableState = i;
        if (8 == sensorEvent.sensor.getType() || 33171066 == sensorEvent.sensor.getType()) {
            this.this$0.getHandlerWrapper().removeMessages(10010);
            this.this$0.getHandlerWrapper().removeMessages(10009);
            StringBuilder sb = new StringBuilder("onSensorChanged: near = ");
            sb.append(zAreEqual);
            sb.append(", downward = ");
            OplusChargeAnimController$$ExternalSyntheticOutline0.m("OplusBlackScreenGestureControllExImpl", sb, zAreEqual2);
            OplusBlackScreenGestureControllExImpl.HandlerWrapper handlerWrapper = this.this$0.getHandlerWrapper();
            OplusBlackScreenGestureControllExImpl oplusBlackScreenGestureControllExImpl2 = this.this$0;
            Message messageObtainMessage = zAreEqual ? handlerWrapper.obtainMessage(10009) : handlerWrapper.obtainMessage(10010);
            messageObtainMessage.obj = new OplusBlackScreenGestureControllExImpl.MessageData(-1, 1, 1, i != 1);
            handlerWrapper.sendMessageDelayed(messageObtainMessage, 220L);
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isLcdScreenAodModeSupport()) {
                Context context = oplusBlackScreenGestureControllExImpl2.context;
                AodManager.getInstance(context != null ? context : null).acquireWakeLock(500L);
            }
        }
    }
}
