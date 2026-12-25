package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import android.content.SharedPreferences;
import com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLockscreenWallpaperDimmingHelper$schedulePersistDimmingSnapshotOnIoThread$1 implements Runnable {
    public /* synthetic */ Context $app;
    public /* synthetic */ OplusLockscreenWallpaperDimmingHelper.WallpaperDimmingSnapshot $snapshot;

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences.Editor editorEdit = this.$app.getSharedPreferences("lockscreen_wallpaper_dimming", 0).edit();
        OplusLockscreenWallpaperDimmingHelper.WallpaperDimmingSnapshot wallpaperDimmingSnapshot = this.$snapshot;
        if (wallpaperDimmingSnapshot.isSecondaryDisplay) {
            editorEdit.putFloat("saturation_percent_secondary", wallpaperDimmingSnapshot.getSaturationPercent()).putFloat("brightness_percent_secondary", this.$snapshot.getBrightnessPercent());
        } else {
            editorEdit.putFloat("saturation_percent_primary", wallpaperDimmingSnapshot.getSaturationPercent()).putFloat("brightness_percent_primary", this.$snapshot.getBrightnessPercent());
        }
        editorEdit.apply();
    }
}
