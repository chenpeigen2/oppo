package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.HotspotController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HotspotControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HotspotControllerImpl f$0;
    public /* synthetic */ HotspotController.Callback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        HotspotControllerImpl hotspotControllerImpl = this.f$0;
        HotspotController.Callback callback = this.f$1;
        boolean z = HotspotControllerImpl.DEBUG;
        callback.onHotspotChanged(hotspotControllerImpl.mNumConnectedDevices, hotspotControllerImpl.isHotspotEnabled());
    }
}
