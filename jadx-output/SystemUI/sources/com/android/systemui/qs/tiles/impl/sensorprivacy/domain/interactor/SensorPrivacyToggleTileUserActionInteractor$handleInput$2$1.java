package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorPrivacyToggleTileUserActionInteractor$handleInput$2$1 implements Runnable {
    public /* synthetic */ boolean $blocked;
    public /* synthetic */ SensorPrivacyToggleTileUserActionInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((IndividualSensorPrivacyControllerImpl) this.this$0.sensorPrivacyController).setSensorBlocked(1, this.this$0.sensorId, !this.$blocked);
    }
}
