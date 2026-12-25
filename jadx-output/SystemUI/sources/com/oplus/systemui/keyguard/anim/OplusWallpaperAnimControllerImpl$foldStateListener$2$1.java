package com.oplus.systemui.keyguard.anim;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWallpaperAnimControllerImpl$foldStateListener$2$1 implements DeviceStateController.StateChangedListener {
    public int lastFoldState;
    public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        if ((i == 0 || i == 3) && this.lastFoldState != i) {
            this.this$0.foldStateChange = true;
            this.lastFoldState = i;
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "foldStateChange=true state=", "OplusWallpaperAnimControllerImpl");
        }
    }
}
