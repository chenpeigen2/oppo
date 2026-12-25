package com.android.systemui.doze;

import android.hardware.Sensor;
import android.hardware.TriggerEvent;
import com.android.systemui.doze.DozeSensors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeSensors$TriggerSensor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DozeSensors.TriggerSensor f$0;
    public /* synthetic */ Sensor f$1;
    public /* synthetic */ TriggerEvent f$2;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            com.android.systemui.doze.DozeSensors$TriggerSensor r0 = r5.f$0
            android.hardware.Sensor r1 = r5.f$1
            android.hardware.TriggerEvent r5 = r5.f$2
            if (r1 == 0) goto L1b
            int r2 = com.android.systemui.doze.DozeSensors.TriggerSensor.$r8$clinit
            int r1 = r1.getType()
            r2 = 25
            if (r1 != r2) goto L1b
            com.android.internal.logging.UiEventLogger r1 = com.android.systemui.doze.DozeSensors.UI_EVENT_LOGGER
            com.android.systemui.doze.DozeSensors$DozeSensorsUiEvent r2 = com.android.systemui.doze.DozeSensors.DozeSensorsUiEvent.ACTION_AMBIENT_GESTURE_PICKUP
            com.android.internal.logging.UiEventLoggerImpl r1 = (com.android.internal.logging.UiEventLoggerImpl) r1
            r1.log(r2)
        L1b:
            r1 = 0
            r0.mRegistered = r1
            boolean r2 = r0.mReportsTouchCoordinates
            if (r2 == 0) goto L2e
            float[] r2 = r5.values
            int r3 = r2.length
            r4 = 2
            if (r3 < r4) goto L2e
            r1 = r2[r1]
            r3 = 1
            r2 = r2[r3]
            goto L31
        L2e:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = r1
        L31:
            com.android.systemui.doze.DozeSensors r3 = com.android.systemui.doze.DozeSensors.this
            com.android.systemui.doze.DozeTriggers$$ExternalSyntheticLambda1 r3 = r3.mSensorCallback
            int r4 = r0.mPulseReason
            float[] r5 = r5.values
            com.android.systemui.doze.DozeTriggers r3 = r3.f$0
            r3.onSensor(r4, r1, r2, r5)
            boolean r5 = r0.mRegistered
            if (r5 != 0) goto L49
            boolean r5 = r0.mImmediatelyReRegister
            if (r5 == 0) goto L49
            r0.updateListening()
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeSensors$TriggerSensor$$ExternalSyntheticLambda0.run():void");
    }
}
