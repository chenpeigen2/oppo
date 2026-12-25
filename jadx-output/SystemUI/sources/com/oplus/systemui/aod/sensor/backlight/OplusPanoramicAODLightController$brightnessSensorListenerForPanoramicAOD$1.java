package com.oplus.systemui.aod.sensor.backlight;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.OplusDozeServiceExImpl;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1 implements SensorEventListener {
    public /* synthetic */ Context $context;
    public /* synthetic */ OplusPanoramicAODLightController this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 5 && AodData.getInstance(this.$context).isPanoramicAod()) {
            float f = sensorEvent.values[0];
            boolean z = SmoothTransitionController.Companion.getInstance(this.$context).isSupportPanoramicAllDay && !AodData.getInstance(this.$context).mAodOptionsMgr.isCurrentEnergySavingOpen();
            OplusDozeServiceExImpl.Companion companion = OplusDozeServiceExImpl.Companion;
            boolean applyCurrentScreenBrightness = companion.getApplyCurrentScreenBrightness();
            OplusPanoramicAODLightController oplusPanoramicAODLightController = this.this$0;
            if (oplusPanoramicAODLightController.isFirstDozeBrightness) {
                oplusPanoramicAODLightController.lightSensorUpdateValue = 4;
                oplusPanoramicAODLightController.isFirstDozeBrightness = false;
            } else {
                oplusPanoramicAODLightController.lightSensorUpdateValue++;
            }
            if (oplusPanoramicAODLightController.lightSensorUpdateValue % 4 == 0) {
                OplusPanoramicAODLightController.access$calculateBrightness(oplusPanoramicAODLightController, f, z);
                int i = this.this$0.dozeBrightnessLuxRank;
                OplusPanoramicAODLightController.Companion companion2 = OplusPanoramicAODLightController.Companion;
                int curBrightnessLevel = companion2.getCurBrightnessLevel();
                float curBrightnessNit = companion2.getCurBrightnessNit();
                StringBuilder sb = new StringBuilder("brightnessSensorListenerForPanoramicAOD::Info: sensor lightValue=");
                sb.append(f);
                sb.append(", appliedScreenBrightness= ");
                sb.append(applyCurrentScreenBrightness);
                sb.append(", dozeBrightnessLuxRank=");
                RectList$$ExternalSyntheticOutline0.m(i, curBrightnessLevel, ", curBrightnessLevel=", ", (Nit=", sb);
                LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, DpCornerSize$$ExternalSyntheticOutline0.m(curBrightnessNit, ")", sb), null, 8);
                if (applyCurrentScreenBrightness) {
                    this.this$0.setDozeAndHoldWakeLockForPanoramicAodBacklightAnim(200);
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().setBrightnessForFallbackStrategy(companion2.getCurBrightnessLevel() / 255.0f);
                    companion.setApplyCurrentScreenBrightness(false);
                }
                OplusPanoramicAODLightController oplusPanoramicAODLightController2 = this.this$0;
                if (oplusPanoramicAODLightController2.isLuxAodUpdated) {
                    oplusPanoramicAODLightController2.setDozeAndHoldWakeLockForPanoramicAodBacklightAnim(200);
                    OplusPanoramicAODLightController.access$setScreenBrightness(this.this$0);
                    this.this$0.isLuxAodUpdated = false;
                }
                this.this$0.lightSensorUpdateValue = 0;
                OplusAODLightController.Companion.setLightSensorUpdated(true);
                this.this$0.unregisterLightSensor("LightSensor");
            }
        }
    }
}
