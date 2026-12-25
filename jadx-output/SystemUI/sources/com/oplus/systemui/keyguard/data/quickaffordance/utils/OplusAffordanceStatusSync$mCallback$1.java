package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingController;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAffordanceStatusSync$mCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ OplusAffordanceStatusSync this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        OplusAffordanceStatusSync oplusAffordanceStatusSync = this.this$0;
        List list2 = list;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((ControlsServiceInfo) it.next()).getPanelActivity() != null) {
                    z = true;
                    break;
                }
            }
        }
        oplusAffordanceStatusSync.hasPanels = z;
        OplusAffordanceStatusSync.access$updateHomeControl(oplusAffordanceStatusSync);
    }
}
