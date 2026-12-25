package com.oplus.systemui.wallpaperblur;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.notification.blur.ViewBlurManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WallpaperBlurManager$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ WallpaperBlurManager this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onOrientationChanged(int i) {
        WallpaperBlurManager wallpaperBlurManager = this.this$0;
        int i2 = wallpaperBlurManager.lastOrientation;
        if (i2 == i) {
            return;
        }
        wallpaperBlurManager.logI("onOrientationChanged orientation=" + i2 + " -> " + i);
        wallpaperBlurManager.lastOrientation = i;
        if (i == 1) {
            ((ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class)).setWallpaperBlurBitmap(wallpaperBlurManager.currentWallpaperBitmap);
            WallpaperBlurManager.access$updateDrawable(wallpaperBlurManager, wallpaperBlurManager.currentWallpaperBlurDrawable);
            return;
        }
        if (wallpaperBlurManager.landPanelBitmap == null) {
            wallpaperBlurManager.landPanelBitmap = WallpaperBlurManager.access$cropWallpaperBitmapForNotificationPanel(wallpaperBlurManager, wallpaperBlurManager.currentWallpaperBitmap, i);
        }
        Bitmap bitmap = wallpaperBlurManager.landPanelBitmap;
        Integer numValueOf = bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null;
        Bitmap bitmap2 = wallpaperBlurManager.landPanelBitmap;
        Integer numValueOf2 = bitmap2 != null ? Integer.valueOf(bitmap2.getHeight()) : null;
        Bitmap bitmap3 = wallpaperBlurManager.landPanelBitmap;
        wallpaperBlurManager.logI("width:" + numValueOf + ",height:" + numValueOf2 + ",format:" + (bitmap3 != null ? bitmap3.getConfig() : null));
        ((ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class)).setWallpaperBlurBitmap(wallpaperBlurManager.landPanelBitmap);
        Bitmap bitmap4 = wallpaperBlurManager.landPanelBitmap;
        WallpaperBlurManager.access$updateDrawable(wallpaperBlurManager, bitmap4 != null ? new BitmapDrawable(wallpaperBlurManager.context.getResources(), bitmap4) : null);
    }
}
