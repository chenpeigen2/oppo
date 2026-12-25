package com.oplus.systemui.keyguard.wallpaper;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockScreenWallpaperController$lockScreenWallpaperColorListener$1 implements IObserverListener {
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        boolean z2 = oplusLockScreenWallpaperController.lockScreenWallpaperColorObserver.getData() == 1;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("lockScreenWallpaperColorListener: onChange needRefresh=", "OplusLockScreenWallpaper", z2);
        if (z2) {
            oplusLockScreenWallpaperController.refreshLockScreenWallpaperColor("personality_data_change");
        }
    }
}
