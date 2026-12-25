package com.android.systemui.sensorprivacy;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorUseStartedActivity$onCreate$callback$1 implements IndividualSensorPrivacyController.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SensorUseStartedActivity this$0;

    public /* synthetic */ SensorUseStartedActivity$onCreate$callback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                SensorUseStartedActivity sensorUseStartedActivity = this.this$0;
                if (!((IndividualSensorPrivacyControllerImpl) sensorUseStartedActivity.sensorPrivacyController).isSensorBlocked(1)) {
                    String str = sensorUseStartedActivity.sensorUsePackageName;
                    if (!sensorUseStartedActivity.isCameraBlocked(str != null ? str : null)) {
                        sensorUseStartedActivity.finish();
                        break;
                    }
                }
                break;
            default:
                SensorUseStartedActivity sensorUseStartedActivity2 = this.this$0;
                if (i == sensorUseStartedActivity2.sensor) {
                    if (i == 2) {
                        String str2 = sensorUseStartedActivity2.sensorUsePackageName;
                        if (!sensorUseStartedActivity2.isCameraBlocked(str2 != null ? str2 : null)) {
                            sensorUseStartedActivity2.finish();
                            break;
                        }
                    }
                    if (i == 1 && !z) {
                        sensorUseStartedActivity2.finish();
                        break;
                    }
                }
                break;
        }
    }
}
