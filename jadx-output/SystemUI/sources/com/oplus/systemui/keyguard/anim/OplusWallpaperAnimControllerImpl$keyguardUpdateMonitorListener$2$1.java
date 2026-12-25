package com.oplus.systemui.keyguard.anim;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperAnimControllerImpl$keyguardUpdateMonitorListener$2$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusWallpaperAnimControllerImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        this.this$0.isWallpaperUserSwitching = false;
        OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusWallpaperAnimControllerImpl-->onUserSwitchComplete");
        }
        oplusWallpaperAnimControllerImpl.onSystemWallpaperChange(2, true);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        this.this$0.isWallpaperUserSwitching = true;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "onUserSwitching userId=", "OplusWallpaperAnimControllerImpl-->", "SystemUi--Keyguard");
        }
    }
}
