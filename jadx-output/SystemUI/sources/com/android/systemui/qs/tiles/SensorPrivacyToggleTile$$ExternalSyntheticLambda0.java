package com.android.systemui.qs.tiles;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SensorPrivacyToggleTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SensorPrivacyToggleTile f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SensorPrivacyToggleTile sensorPrivacyToggleTile = this.f$0;
                ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTile.mSensorPrivacyController).setSensorBlocked(1, sensorPrivacyToggleTile.getSensorId(), !this.f$1);
                break;
            default:
                SensorPrivacyToggleTile sensorPrivacyToggleTile2 = this.f$0;
                ((IndividualSensorPrivacyControllerImpl) sensorPrivacyToggleTile2.mSensorPrivacyController).setSensorBlocked(1, sensorPrivacyToggleTile2.getSensorId(), !this.f$1);
                break;
        }
    }
}
