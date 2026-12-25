package com.oplus.systemui.keyguard.wallpaper.uiengine;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EngineWallpaperHelper$userSwitchingCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ EngineWallpaperHelper this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        this.this$0.isUserSwtitching = false;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        this.this$0.isUserSwtitching = true;
    }
}
