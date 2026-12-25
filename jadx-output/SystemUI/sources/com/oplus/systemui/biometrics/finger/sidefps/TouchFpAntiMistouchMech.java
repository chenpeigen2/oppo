package com.oplus.systemui.biometrics.finger.sidefps;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TouchFpAntiMistouchMech {
    public Context mContext;
    public boolean mDeviceApproached;
    public OtherFpControl mFpControl;
    public AnonymousClass2 mHandler;
    public long mLastReportTime;
    public AnonymousClass1 mTouchFpPSensorListener;
    public boolean mTouchFpPSensorListenerEnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.sidefps.TouchFpAntiMistouchMech$1, reason: invalid class name */
    public final class AnonymousClass1 implements SensorEventListener {
        public /* synthetic */ TouchFpAntiMistouchMech this$0;

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            KgdLogUtil.i("TouchFpAntiMistouchMech", "TouchFpPSensorListener.onSensorChanged " + sensorEvent.values[0]);
            synchronized (this.this$0.mTouchFpPSensorListener) {
                try {
                    TouchFpAntiMistouchMech touchFpAntiMistouchMech = this.this$0;
                    if (touchFpAntiMistouchMech.mTouchFpPSensorListenerEnable) {
                        boolean z = sensorEvent.values[0] == 0.0f;
                        touchFpAntiMistouchMech.mHandler.removeMessages(1000);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        TouchFpAntiMistouchMech touchFpAntiMistouchMech2 = this.this$0;
                        long j = jCurrentTimeMillis - touchFpAntiMistouchMech2.mLastReportTime;
                        if (j < 100) {
                            KgdLogUtil.i("TouchFpAntiMistouchMech", "TouchFpPSensorListener.onSensorChanged  the reportGapTime =" + j + ",deviceApproached =" + z);
                            sendMessageDelayed(obtainMessage(1000, Boolean.valueOf(z)), 100 - j);
                        } else {
                            TouchFpAntiMistouchMech.m10163$$Nest$mnotifyUpdateFingerprintListeningState(touchFpAntiMistouchMech2, z);
                        }
                        this.this$0.mLastReportTime = jCurrentTimeMillis;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: -$$Nest$mnotifyUpdateFingerprintListeningState, reason: not valid java name */
    public static void m10163$$Nest$mnotifyUpdateFingerprintListeningState(TouchFpAntiMistouchMech touchFpAntiMistouchMech, boolean z) {
        synchronized (touchFpAntiMistouchMech.mTouchFpPSensorListener) {
            try {
                if (!touchFpAntiMistouchMech.mTouchFpPSensorListenerEnable) {
                    KgdLogUtil.i("TouchFpAntiMistouchMech", "TouchFpPSensorListenerEnable is false,not notify update fingerprint listening state");
                    return;
                }
                touchFpAntiMistouchMech.mDeviceApproached = z;
                KgdLogUtil.i("TouchFpAntiMistouchMech", "notifyUpdateFingerprintListeningState mDeviceApproached =" + touchFpAntiMistouchMech.mDeviceApproached);
                touchFpAntiMistouchMech.mFpControl.notifyUpdateFingerprintListeningState();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void updateTouchFpPSensorListenerState(boolean z) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSideFpNear()) {
            TouchFpAntiMistouchMech$$ExternalSyntheticLambda0 touchFpAntiMistouchMech$$ExternalSyntheticLambda0 = new TouchFpAntiMistouchMech$$ExternalSyntheticLambda0();
            touchFpAntiMistouchMech$$ExternalSyntheticLambda0.f$0 = this;
            touchFpAntiMistouchMech$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(touchFpAntiMistouchMech$$ExternalSyntheticLambda0);
        }
    }
}
