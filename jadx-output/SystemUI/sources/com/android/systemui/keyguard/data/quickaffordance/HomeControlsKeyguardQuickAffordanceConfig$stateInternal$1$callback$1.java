package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.management.ControlsListingController;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ HomeControlsKeyguardQuickAffordanceConfig this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        boolean z;
        HomeControlsKeyguardQuickAffordanceConfig homeControlsKeyguardQuickAffordanceConfig = this.this$0;
        ControlsController controlsControllerOrElse = homeControlsKeyguardQuickAffordanceConfig.component.getControlsController().orElse(null);
        List<StructureInfo> favorites = controlsControllerOrElse != null ? controlsControllerOrElse.getFavorites() : null;
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z2 = homeControlsKeyguardQuickAffordanceConfig.component.featureEnabled;
        boolean z3 = favorites != null && (favorites.isEmpty() ^ true);
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z = false;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((ControlsServiceInfo) it.next()).getPanelActivity() != null) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        channelExt.trySendWithFailureLogging(producerScope, HomeControlsKeyguardQuickAffordanceConfig.access$state(this.this$0, z2, z3, z, !list.isEmpty(), homeControlsKeyguardQuickAffordanceConfig.component.getVisibility(), Integer.valueOf(homeControlsKeyguardQuickAffordanceConfig.component.getTileImageId())), "HomeControlsKeyguardQuickAffordanceConfig", "updated state");
    }
}
