package com.oplus.wallpaper.sdk.dao;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class LiveWallpaper {
    private boolean isPairWallpaper;
    private Drawable smallScreenThumbnail;
    private Drawable thumbnail;
    private ComponentName wallpaperComponentName;

    public LiveWallpaper(Drawable drawable, Drawable drawable2, ComponentName componentName, boolean z) {
        this.smallScreenThumbnail = drawable;
        this.thumbnail = drawable2;
        this.wallpaperComponentName = componentName;
        this.isPairWallpaper = z;
    }

    public Drawable getSmallScreenThumbnail() {
        return this.smallScreenThumbnail;
    }

    public Drawable getThumbnail() {
        return this.thumbnail;
    }

    public ComponentName getWallpaperComponentName() {
        return this.wallpaperComponentName;
    }

    public boolean isPairWallpaper() {
        return this.isPairWallpaper;
    }

    public void setPairWallpaper(boolean z) {
        this.isPairWallpaper = z;
    }

    public void setSmallScreenThumbnail(Drawable drawable) {
        this.smallScreenThumbnail = drawable;
    }

    public void setThumbnail(Drawable drawable) {
        this.thumbnail = drawable;
    }

    public void setWallpaperComponentName(ComponentName componentName) {
        this.wallpaperComponentName = componentName;
    }
}
