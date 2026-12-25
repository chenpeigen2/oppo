package com.oplus.systemui.notification.row.material;

import com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationMaterialColorModeController$wallpaperDimmingSnapshotListener$1 implements OplusLockscreenWallpaperDimmingHelper.WallpaperDimmingSnapshotListener {
    public /* synthetic */ NotificationMaterialColorModeController this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusLockscreenWallpaperDimmingHelper.WallpaperDimmingSnapshotListener
    public final void onSnapshotUpdated(OplusLockscreenWallpaperDimmingHelper.WallpaperDimmingSnapshot wallpaperDimmingSnapshot, String str) {
        NotificationMaterialColorModeController.access$updateReverseColorState(this.this$0, wallpaperDimmingSnapshot.getWallpaperHsbRegion(), str);
    }
}
