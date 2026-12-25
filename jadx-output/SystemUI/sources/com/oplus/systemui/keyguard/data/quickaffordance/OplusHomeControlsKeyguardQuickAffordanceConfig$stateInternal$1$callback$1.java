package com.oplus.systemui.keyguard.data.quickaffordance;

import com.android.systemui.R;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.controller.ControlsController;
import com.android.systemui.controls.controller.StructureInfo;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusHomeControlsKeyguardQuickAffordanceConfig$stateInternal$1$callback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ OplusHomeControlsKeyguardQuickAffordanceConfig this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        OplusHomeControlsKeyguardQuickAffordanceConfig oplusHomeControlsKeyguardQuickAffordanceConfig = this.this$0;
        ControlsController controlsControllerOrElse = ((ControlsComponent) oplusHomeControlsKeyguardQuickAffordanceConfig.component.get()).getControlsController().orElse(null);
        List<StructureInfo> favorites = controlsControllerOrElse != null ? controlsControllerOrElse.getFavorites() : null;
        ChannelExt channelExt = ChannelExt.INSTANCE;
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        boolean z = ((ControlsComponent) oplusHomeControlsKeyguardQuickAffordanceConfig.component.get()).featureEnabled;
        boolean z2 = false;
        boolean z3 = favorites != null && (favorites.isEmpty() ^ true);
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ControlsServiceInfo) it.next()).getPanelActivity() != null) {
                    z2 = true;
                    break;
                }
            }
        }
        boolean zIsEmpty = list.isEmpty();
        ((ControlsComponent) oplusHomeControlsKeyguardQuickAffordanceConfig.component.get()).getTileImageId();
        channelExt.trySendWithFailureLogging(producerScope, (!z || !(z3 || z2) || zIsEmpty || ((ControlsComponent) oplusHomeControlsKeyguardQuickAffordanceConfig.component.get()).getVisibility() == ControlsComponent.Visibility.UNAVAILABLE) ? KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE : new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_homecontrol_new, new ContentDescription.Resource(R.string.affordance_settings_homecontrol))), "OplusHomeControlsKeyguardQuickAffordanceConfig", "updated state");
    }
}
