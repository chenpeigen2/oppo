package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import com.android.systemui.controls.management.ControlsListingController;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HomeControlsComponentInteractor$allAvailableServices$1$listener$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(list);
    }
}
