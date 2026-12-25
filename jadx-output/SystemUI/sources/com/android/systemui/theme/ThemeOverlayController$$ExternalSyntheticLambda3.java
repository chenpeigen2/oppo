package com.android.systemui.theme;

import android.app.WallpaperColors;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ThemeOverlayController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ThemeOverlayController f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WallpaperColors wallpaperColors;
        int i;
        switch (this.$r8$classId) {
            case 0:
                ThemeOverlayController themeOverlayController = this.f$0;
                int i2 = this.f$1;
                ExifInterface$$ExternalSyntheticOutline1.m(i2, "ThemeHomeDelay: ThemeOverlayController ready with user ", "ThemeOverlayController");
                themeOverlayController.mActivityManager.setThemeOverlayReady(i2);
                return;
            default:
                ThemeOverlayController themeOverlayController2 = this.f$0;
                int i3 = this.f$1;
                synchronized (themeOverlayController2.mLock) {
                    try {
                        wallpaperColors = (WallpaperColors) themeOverlayController2.mDeferredWallpaperColors.get(i3);
                        i = 0;
                        if (wallpaperColors != null) {
                            int i4 = themeOverlayController2.mDeferredWallpaperColorsFlags.get(i3);
                            themeOverlayController2.mDeferredWallpaperColors.put(i3, null);
                            themeOverlayController2.mDeferredWallpaperColorsFlags.put(i3, 0);
                            i = i4;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (wallpaperColors != null) {
                    themeOverlayController2.handleWallpaperColors(wallpaperColors, i, i3);
                    return;
                }
                return;
        }
    }
}
