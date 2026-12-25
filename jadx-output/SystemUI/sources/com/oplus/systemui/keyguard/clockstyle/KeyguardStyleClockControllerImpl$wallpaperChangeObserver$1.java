package com.oplus.systemui.keyguard.clockstyle;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardStyleClockControllerImpl$wallpaperChangeObserver$1 implements WallpaperChangeWatcher.Observer {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher.Observer
    public final void onWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        if (keyguardWallpaperInfo != null) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
            int i = keyguardStyleClockControllerImpl.wallpaperType;
            keyguardStyleClockControllerImpl.wallpaperType = keyguardWallpaperInfo.getMType();
            if (keyguardWallpaperInfo.getMType() != i) {
                KeyguardStyleClockControllerImpl.AnonymousClass5 anonymousClass5 = new KeyguardStyleClockControllerImpl.AnonymousClass5(19);
                anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThread(anonymousClass5);
            }
        }
    }
}
