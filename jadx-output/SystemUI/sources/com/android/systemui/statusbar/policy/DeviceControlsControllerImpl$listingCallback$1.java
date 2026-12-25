package com.android.systemui.statusbar.policy;

import android.content.res.Resources;
import com.android.systemui.controls.management.ControlsListingController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceControlsControllerImpl$listingCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ DeviceControlsControllerImpl this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) throws Resources.NotFoundException {
        if (list.isEmpty()) {
            return;
        }
        DeviceControlsControllerImpl.access$seedFavorites(this.this$0, list);
    }
}
