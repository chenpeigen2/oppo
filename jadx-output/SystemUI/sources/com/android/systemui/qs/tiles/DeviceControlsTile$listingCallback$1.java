package com.android.systemui.qs.tiles;

import com.android.systemui.controls.management.ControlsListingController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceControlsTile$listingCallback$1 implements ControlsListingController.ControlsListingCallback {
    public /* synthetic */ DeviceControlsTile this$0;

    @Override // com.android.systemui.controls.management.ControlsListingController.ControlsListingCallback
    public final void onServicesUpdated(List list) {
        DeviceControlsTile deviceControlsTile = this.this$0;
        if (deviceControlsTile.getHasControlsApps().compareAndSet(list.isEmpty(), !list.isEmpty())) {
            deviceControlsTile.refreshState(null);
        }
    }
}
