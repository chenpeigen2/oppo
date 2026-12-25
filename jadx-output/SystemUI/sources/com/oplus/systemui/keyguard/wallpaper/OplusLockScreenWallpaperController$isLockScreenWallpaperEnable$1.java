package com.oplus.systemui.keyguard.wallpaper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockScreenWallpaperController$isLockScreenWallpaperEnable$1 implements Runnable {
    public /* synthetic */ boolean $value;
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.getSharedPrefs().edit().putBoolean("enable_lockscreen_wallpaper_component", this.$value).commit();
    }
}
