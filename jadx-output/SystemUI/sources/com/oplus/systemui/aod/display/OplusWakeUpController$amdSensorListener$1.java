package com.oplus.systemui.aod.display;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import android.util.Log;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWakeUpController$amdSensorListener$1 implements SensorEventListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusWakeUpController this$0;

    public /* synthetic */ OplusWakeUpController$amdSensorListener$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAccuracyChanged$com$oplus$systemui$aod$display$OplusWakeUpController$amdSensorListener$1(Sensor sensor, int i) {
    }

    private final void onAccuracyChanged$com$oplus$systemui$aod$display$OplusWakeUpController$proxSensorListener$1(Sensor sensor, int i) {
    }

    private final void onAccuracyChanged$com$oplus$systemui$aod$display$OplusWakeUpController$tiltSensorListener$1(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        int i2 = this.$r8$classId;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Handler handler;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        Float fValueOf = null;
        switch (this.$r8$classId) {
            case 0:
                Log.d("OplusWakeUpController", "onSensorChanged AMD-val=" + sensorEvent.values[0]);
                boolean z = sensorEvent.values[0] == 2.0f;
                OplusWakeUpController oplusWakeUpController = this.this$0;
                oplusWakeUpController.amdMovingChanged = oplusWakeUpController.motionMoving != z;
                oplusWakeUpController.motionMoving = z;
                oplusWakeUpController.notifyAMDCallback();
                break;
            case 1:
                Log.d("OplusWakeUpController", "onSensorChanged prox-val=" + ((sensorEvent == null || (fArr2 = sensorEvent.values) == null) ? null : Float.valueOf(fArr2[0])));
                if (sensorEvent != null && (fArr = sensorEvent.values) != null) {
                    fValueOf = Float.valueOf(fArr[0]);
                }
                boolean zAreEqual = Intrinsics.areEqual(fValueOf, 0.0f);
                OplusWakeUpController oplusWakeUpController2 = this.this$0;
                oplusWakeUpController2.proximityNearEvent = zAreEqual;
                if (oplusWakeUpController2.proximityChangeTask.getNear() == zAreEqual) {
                    AODDisplayUtil.getInstance(this.this$0.getContext()).releaseWakeLock(2);
                    break;
                } else {
                    Log.d("OplusWakeUpController", "onSensorChanged prox changed");
                    Handler handler2 = this.this$0.handler;
                    if (handler2 != null && handler2.hasCallbacks(this.this$0.proximityChangeTask) && (handler = this.this$0.handler) != null) {
                        handler.removeCallbacks(this.this$0.proximityChangeTask);
                    }
                    this.this$0.proximityChangeTask.setNear(zAreEqual);
                    if (!zAreEqual) {
                        AODDisplayUtil.getInstance(this.this$0.getContext()).acquireWakeLockInWorkThread(2, 1500L);
                        this.this$0.proximityChangeTask.run();
                        break;
                    } else {
                        AodFeatureOption.INSTANCE.getClass();
                        long j = AodFeatureOption.isLcdScreenAodModeSupport() ? 1000L : 1500L;
                        AODDisplayUtil.getInstance(this.this$0.getContext()).acquireWakeLockInWorkThread(2, 1500 + j);
                        Handler handler3 = this.this$0.handler;
                        if (handler3 != null) {
                            handler3.postDelayed(this.this$0.proximityChangeTask, j);
                            break;
                        }
                    }
                }
                break;
            default:
                if (sensorEvent != null && (fArr3 = sensorEvent.values) != null) {
                    fValueOf = Float.valueOf(fArr3[0]);
                }
                if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                    this.this$0.notifyWakeUpCallback(1);
                    break;
                }
                break;
        }
    }
}
