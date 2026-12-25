package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AvControlsChipInteractorImpl$_sensorsState$1$callback$1 implements IndividualSensorPrivacyController.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        AvControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0 avControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0 = new AvControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0();
        avControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
        avControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(avControlsChipInteractorImpl$_sensorsState$1$callback$1$$ExternalSyntheticLambda0);
    }
}
