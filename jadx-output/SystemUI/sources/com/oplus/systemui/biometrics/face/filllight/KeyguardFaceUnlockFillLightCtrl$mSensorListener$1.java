package com.oplus.systemui.biometrics.face.filllight;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.oplus.systemui.biometrics.face.FaceThreadUtil;
import com.oplus.systemui.biometrics.face.filllight.KeyguardFaceUnlockFillLightCtrl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardFaceUnlockFillLightCtrl$mSensorListener$1 implements SensorEventListener {
    public boolean mLightCheckOk;
    public long mLightTimeStamp;
    public boolean mProximityCheckOk;
    public long mProximityTimeStamp;
    public /* synthetic */ KeyguardFaceUnlockFillLightCtrl this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            String str = type == 8 ? "PROXIMITY" : "LIGHT";
            Log.d("SystemUi--Keyguard", "KeyguardFaceUnlockFillLightCtrl-->".concat("onSensorChanged " + str + " value=" + sensorEvent.values[0]));
        }
        if (type == 5) {
            KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl = this.this$0;
            float f = sensorEvent.values[0];
            KeyguardFaceUnlockFillLightCtrl.Companion companion = KeyguardFaceUnlockFillLightCtrl.Companion;
            if (FaceThreadUtil.getWorkerHandler() != null) {
                Handler workerHandler = FaceThreadUtil.getWorkerHandler();
                KeyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1 keyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1 = new KeyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1();
                keyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1.this$0 = keyguardFaceUnlockFillLightCtrl;
                keyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1.$value = f;
                VarHandle.storeStoreFence();
                workerHandler.post(keyguardFaceUnlockFillLightCtrl$sendSensorValueToFaceBsp$1);
            }
            this.mLightCheckOk = sensorEvent.values[0] <= 3.0f;
            this.mLightTimeStamp = SystemClock.elapsedRealtime();
        } else if (type == 8) {
            this.mProximityTimeStamp = 0L;
            this.mLightTimeStamp = 0L;
            this.mProximityCheckOk = false;
            this.mLightCheckOk = false;
            this.mProximityCheckOk = sensorEvent.values[0] > 0.0f;
            this.mProximityTimeStamp = SystemClock.elapsedRealtime();
        }
        if (this.mProximityCheckOk && this.mLightCheckOk && Math.abs(this.mProximityTimeStamp - this.mLightTimeStamp) < 350) {
            this.mProximityTimeStamp = 0L;
            this.mLightTimeStamp = 0L;
            this.mProximityCheckOk = false;
            this.mLightCheckOk = false;
            KeyguardFaceUnlockFillLightCtrl.access$startFillLightControl(this.this$0);
            return;
        }
        KeyguardFaceUnlockFillLightCtrl keyguardFaceUnlockFillLightCtrl2 = this.this$0;
        if (keyguardFaceUnlockFillLightCtrl2.mHasProximitySensor || !this.mLightCheckOk) {
            return;
        }
        this.mLightCheckOk = false;
        KeyguardFaceUnlockFillLightCtrl.access$startFillLightControl(keyguardFaceUnlockFillLightCtrl2);
    }
}
