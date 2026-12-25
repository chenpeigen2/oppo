package com.android.keyguard.wallpaper;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.android.systemui.ExpandHelper;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusLockScreenWallpaper {
    public boolean isLiveWallpaper;
    public boolean isWallpaperBrightColor;

    @Deprecated
    public static /* synthetic */ void getCurrentWallpaperInfo$annotations() {
    }

    public Bitmap copyWallpaperBitmap() {
        return null;
    }

    public KeyguardWallpaperInfo getCurrentWallpaperInfo() {
        return null;
    }

    public Drawable getDrawable() {
        return null;
    }

    public int getWallpaperType() {
        return -1;
    }

    public boolean isDefaultStaticWallpaper() {
        return false;
    }

    public final boolean isEngineWallpaper(OplusLockScreenWallpaper oplusLockScreenWallpaper) {
        return oplusLockScreenWallpaper.getWallpaperType() == 2;
    }

    public boolean isLiveWallpaper() {
        return this.isLiveWallpaper;
    }

    public boolean isLivingWallpaper() {
        return false;
    }

    public boolean isNeedIgnoreDragDownInterceptForEngineView(MotionEvent motionEvent, ExpandHelper.Callback callback) {
        return false;
    }

    public final boolean isPictorialDynamicWallpaper(OplusLockScreenWallpaper oplusLockScreenWallpaper) {
        return oplusLockScreenWallpaper.getWallpaperType() == 11;
    }

    public final boolean isPictorialWallpaper(OplusLockScreenWallpaper oplusLockScreenWallpaper) {
        return oplusLockScreenWallpaper.getWallpaperType() == 1;
    }

    public boolean isWallpaperBrightColor() {
        return this.isWallpaperBrightColor;
    }

    public void setLiveWallpaper(boolean z) {
        this.isLiveWallpaper = z;
    }

    public void setWallpaperBrightColor(boolean z) {
        this.isWallpaperBrightColor = z;
    }
}
