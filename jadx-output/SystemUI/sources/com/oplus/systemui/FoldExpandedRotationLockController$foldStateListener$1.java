package com.oplus.systemui;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldExpandedRotationLockController$foldStateListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ FoldExpandedRotationLockController this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "fold state changed: ", "FoldExpandedRotationLock-->", "SystemUi--Keyguard");
        }
        this.this$0.updateFoldExpandedState(true);
    }
}
