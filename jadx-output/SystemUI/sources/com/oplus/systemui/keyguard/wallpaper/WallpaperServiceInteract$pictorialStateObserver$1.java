package com.oplus.systemui.keyguard.wallpaper;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperServiceInteract$pictorialStateObserver$1 implements PictorialStateWatcher.Observer {
    public BaseWallpaperHelper lastWallpaperHelper;
    public /* synthetic */ WallpaperServiceInteract this$0;

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialFestivalWallpaperUsageChange(boolean z) {
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, WallpaperServiceInteract.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("Festival in use: ", z), null, 8);
        if (z) {
            return;
        }
        WallpaperServiceInteract wallpaperServiceInteract = this.this$0;
        WallpaperServiceInteract$handlePictorialWppHelperSwitch$1 wallpaperServiceInteract$handlePictorialWppHelperSwitch$1 = new WallpaperServiceInteract$handlePictorialWppHelperSwitch$1();
        wallpaperServiceInteract$handlePictorialWppHelperSwitch$1.this$0 = wallpaperServiceInteract;
        wallpaperServiceInteract$handlePictorialWppHelperSwitch$1.$enabled = false;
        wallpaperServiceInteract$handlePictorialWppHelperSwitch$1.$isFestivalWallpapr = true;
        VarHandle.storeStoreFence();
        PictorialUtils.runOnWorkThread(wallpaperServiceInteract$handlePictorialWppHelperSwitch$1);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onWallpaperHelperChanged(BaseWallpaperHelper baseWallpaperHelper) {
        WallpaperServiceInteract wallpaperServiceInteract = this.this$0;
        KgdLogUtil.i(WallpaperServiceInteract.TAG, "onPictorialWppHelperEnable: " + baseWallpaperHelper + ", lastWallpaperHelper: " + this.lastWallpaperHelper);
        boolean z = baseWallpaperHelper instanceof PictorialWallpaperHelper;
        if (z && !(this.lastWallpaperHelper instanceof PictorialWallpaperHelper)) {
            WallpaperServiceInteract$handlePictorialWppHelperSwitch$1 wallpaperServiceInteract$handlePictorialWppHelperSwitch$1 = new WallpaperServiceInteract$handlePictorialWppHelperSwitch$1();
            wallpaperServiceInteract$handlePictorialWppHelperSwitch$1.this$0 = wallpaperServiceInteract;
            wallpaperServiceInteract$handlePictorialWppHelperSwitch$1.$enabled = true;
            wallpaperServiceInteract$handlePictorialWppHelperSwitch$1.$isFestivalWallpapr = false;
            VarHandle.storeStoreFence();
            PictorialUtils.runOnWorkThread(wallpaperServiceInteract$handlePictorialWppHelperSwitch$1);
        } else if (!z && (this.lastWallpaperHelper instanceof PictorialWallpaperHelper)) {
            WallpaperServiceInteract$handlePictorialWppHelperSwitch$1 wallpaperServiceInteract$handlePictorialWppHelperSwitch$12 = new WallpaperServiceInteract$handlePictorialWppHelperSwitch$1();
            wallpaperServiceInteract$handlePictorialWppHelperSwitch$12.this$0 = wallpaperServiceInteract;
            wallpaperServiceInteract$handlePictorialWppHelperSwitch$12.$enabled = false;
            wallpaperServiceInteract$handlePictorialWppHelperSwitch$12.$isFestivalWallpapr = false;
            VarHandle.storeStoreFence();
            PictorialUtils.runOnWorkThread(wallpaperServiceInteract$handlePictorialWppHelperSwitch$12);
        }
        this.lastWallpaperHelper = baseWallpaperHelper;
    }
}
