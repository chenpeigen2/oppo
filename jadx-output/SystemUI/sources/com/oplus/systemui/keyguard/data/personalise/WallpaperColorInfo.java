package com.oplus.systemui.keyguard.data.personalise;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.keyguard.config.Config;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperColorInfo extends Config {
    public final int colorSeed;
    public final int darkWallpaperColor;
    public final int lightWallpaperColor;
    public final int wallpaperColor;

    public WallpaperColorInfo(int i, int i2, int i3, int i4) {
        this.wallpaperColor = i;
        this.darkWallpaperColor = i2;
        this.lightWallpaperColor = i3;
        this.colorSeed = i4;
    }

    public final WallpaperColorInfo copy(int i, int i2, int i3, int i4) {
        return new WallpaperColorInfo(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WallpaperColorInfo)) {
            return false;
        }
        WallpaperColorInfo wallpaperColorInfo = (WallpaperColorInfo) obj;
        return this.wallpaperColor == wallpaperColorInfo.wallpaperColor && this.darkWallpaperColor == wallpaperColorInfo.darkWallpaperColor && this.lightWallpaperColor == wallpaperColorInfo.lightWallpaperColor && this.colorSeed == wallpaperColorInfo.colorSeed;
    }

    public final int getColorSeed() {
        return this.colorSeed;
    }

    public final int getDarkWallpaperColor() {
        return this.darkWallpaperColor;
    }

    public final int getLightWallpaperColor() {
        return this.lightWallpaperColor;
    }

    public final int getWallpaperColor() {
        return this.wallpaperColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.colorSeed) + MonoSpline$$ExternalSyntheticOutline0.m(this.lightWallpaperColor, MonoSpline$$ExternalSyntheticOutline0.m(this.darkWallpaperColor, Integer.hashCode(this.wallpaperColor) * 31, 31), 31);
    }

    public String toString() {
        return TimerSpan$$ExternalSyntheticOutline0.m(this.lightWallpaperColor, this.colorSeed, ", colorSeed=", ")", FloatList$$ExternalSyntheticOutline0.m("WallpaperColorInfo(wallpaperColor=", this.wallpaperColor, this.darkWallpaperColor, ", darkWallpaperColor=", ", lightWallpaperColor="));
    }
}
