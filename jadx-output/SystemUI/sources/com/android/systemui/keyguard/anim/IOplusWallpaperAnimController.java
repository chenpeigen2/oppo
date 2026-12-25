package com.android.systemui.keyguard.anim;

import com.android.systemui.shade.NotificationPanelViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IOplusWallpaperAnimController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface WallpaperScaleListener {
    }

    void init(NotificationPanelViewController notificationPanelViewController);

    void registerLockScreenWallpaperScaleListener(WallpaperScaleListener wallpaperScaleListener);

    void removeLockScreenWallpaperScaleListener(WallpaperScaleListener wallpaperScaleListener);
}
