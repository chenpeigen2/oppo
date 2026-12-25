package com.oplus.systemui.keyguard.wallpaper;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockScreenWallpaperController$pictorialStateObserver$1 implements PictorialStateWatcher.Observer {
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialAutoSwitchChange(boolean z) {
        LocalWallpaperHelper localWallpaperHelper;
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPictorialAutoSwitchChange,on = ", "OplusLockScreenWallpaper", z);
        if (!z) {
            if (oplusLockScreenWallpaperController.mRestoreUiEngineAfterPictorial && (oplusLockScreenWallpaperController.mWallpaperHelper instanceof PictorialWallpaperHelper) && oplusLockScreenWallpaperController.isDefaultKeyguard() && OplusLockScreenWallpaperController.access$hasEngineLockRes(oplusLockScreenWallpaperController)) {
                KeyguardUtils.Companion.getKeyguardUtils(oplusLockScreenWallpaperController.context).recoverToCustomKeyguardSettings(oplusLockScreenWallpaperController.context);
            }
            oplusLockScreenWallpaperController.mRestoreUiEngineAfterPictorial = false;
        }
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
        if (!(oplusLockScreenWallpaperController.mWallpaperHelper instanceof LocalWallpaperHelper) || (localWallpaperHelper = oplusLockScreenWallpaperController.mLocalWallpaperHelper) == null) {
            return;
        }
        localWallpaperHelper.updateAndSetWallpaper();
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialEnableSwitchChange(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPictorialEnableSwitchChange,on = ", "OplusLockScreenWallpaper", z);
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialFestivalWallpaperChange(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPictorialFestivalWallpaperChange,on = ", "OplusLockScreenWallpaper", z);
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialFestivalWallpaperUsageChange(boolean z) {
        LocalWallpaperHelper localWallpaperHelper;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPictorialFestivalWallpaperUsageChange,use = ", "OplusLockScreenWallpaper", z);
        if (z || (localWallpaperHelper = this.this$0.mLocalWallpaperHelper) == null) {
            return;
        }
        localWallpaperHelper.setIsSetWallpaper(true);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void onPictorialMainSwitchChange(boolean z) {
        LocalWallpaperHelper localWallpaperHelper;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPictorialMainSwitchChange,on = ", "OplusLockScreenWallpaper", z);
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
        if (z || (localWallpaperHelper = oplusLockScreenWallpaperController.mLocalWallpaperHelper) == null) {
            return;
        }
        localWallpaperHelper.setIsSetWallpaper(true);
    }

    @Override // com.oplus.systemui.keyguard.watcher.PictorialStateWatcher.Observer
    public final void startClearWallpaper() {
        if (this.this$0.mPictorialWallpaperHelper == null || SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState || !this.this$0.isPictorialEnable()) {
            return;
        }
        BaseWallpaperHelper baseWallpaperHelper = this.this$0.mWallpaperHelper;
        if (baseWallpaperHelper != null) {
            baseWallpaperHelper.clearWallpapers();
        }
        BaseWallpaperHelper baseWallpaperHelper2 = this.this$0.mWallpaperHelper;
        if (baseWallpaperHelper2 != null) {
            baseWallpaperHelper2.disable(this.this$0.mWallpaperHelper);
        }
        BaseWallpaperHelper baseWallpaperHelper3 = this.this$0.mWallpaperHelper;
        if (baseWallpaperHelper3 != null) {
            baseWallpaperHelper3.enable(this.this$0.mWallpaperHelper);
        }
    }
}
