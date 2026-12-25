package com.oplus.keyguard.settings;

import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.oplus.keyguard.settings.AffordanceActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceActivity$SettingsFragment$mCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ AffordanceActivity.SettingsFragment this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        AffordanceActivity.SettingsFragment settingsFragment = this.this$0;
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
        settingsFragment.hasPanels = z;
        settingsFragment.updatePreference(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN);
    }
}
