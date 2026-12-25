package com.oplus.systemui.aod.sensor.backlight;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAODLightController$aodLuxSensorEventListener$1 implements SensorEventListener {
    public /* synthetic */ OplusAODLightController this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        KeyguardFeatureOption.INSTANCE.getClass();
        boolean z = (KeyguardFeatureOption.isLocalHBM() || KeyguardFeatureOption.isSupportUltrasonicFps()) && FingerSwitchHelper.Companion.isFingerprintSwitchOn(this.this$0.getContext());
        OplusAODLightController oplusAODLightController = this.this$0;
        if (oplusAODLightController.isRegistered) {
            if (!AodData.getInstance(oplusAODLightController.getContext()).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                AodStealthModeManager.INSTANCE.getClass();
                if (!AodStealthModeManager.isStealthSecurityModeEnable() && !z) {
                    return;
                }
            }
            float[] fArr = sensorEvent.values;
            if (fArr == null || fArr.length == 0) {
                return;
            }
            LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, Protection$$ExternalSyntheticOutline0.m(fArr[0], "onSensorChanged, event="), null, 8);
            this.this$0.setLatestBrightnessEvent(sensorEvent);
            this.this$0.onAodLightSensorChanged(sensorEvent);
        }
    }
}
