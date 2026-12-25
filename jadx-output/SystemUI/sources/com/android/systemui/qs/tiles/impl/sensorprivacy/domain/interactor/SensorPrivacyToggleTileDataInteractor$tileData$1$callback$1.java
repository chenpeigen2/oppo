package com.android.systemui.qs.tiles.impl.sensorprivacy.domain.interactor;

import com.android.systemui.qs.tiles.impl.sensorprivacy.domain.model.SensorPrivacyToggleTileModel;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SensorPrivacyToggleTileDataInteractor$tileData$1$callback$1 implements IndividualSensorPrivacyController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SensorPrivacyToggleTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        if (i == this.this$0.sensorId) {
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            SensorPrivacyToggleTileModel sensorPrivacyToggleTileModel = new SensorPrivacyToggleTileModel();
            sensorPrivacyToggleTileModel.isBlocked = z;
            VarHandle.storeStoreFence();
            producerScope.mo11133trySendJP2dKIU(sensorPrivacyToggleTileModel);
        }
    }
}
