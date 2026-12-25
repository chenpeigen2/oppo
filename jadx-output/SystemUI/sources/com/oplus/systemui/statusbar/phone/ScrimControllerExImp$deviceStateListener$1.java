package com.oplus.systemui.statusbar.phone;

import com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScrimControllerExImp$deviceStateListener$1 implements DeviceStateController.StateChangedListener {
    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        OplusScreenshotHelper.INSTANCE.needCheckPureBlack(2000L);
    }
}
