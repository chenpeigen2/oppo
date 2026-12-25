package com.oplus.keyguard.config;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class WallpaperBitmapOption extends Config {
    private final int darkWallpaperColor;
    private final int lightWallpaperColor;
    private final int wallpaperColor;
    private final int wallpaperScene;

    public /* synthetic */ WallpaperBitmapOption(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }

    public static /* synthetic */ WallpaperBitmapOption copy$default(WallpaperBitmapOption wallpaperBitmapOption, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: copy");
            return null;
        }
        if ((i5 & 1) != 0) {
            i = wallpaperBitmapOption.wallpaperColor;
        }
        if ((i5 & 2) != 0) {
            i2 = wallpaperBitmapOption.darkWallpaperColor;
        }
        if ((i5 & 4) != 0) {
            i3 = wallpaperBitmapOption.lightWallpaperColor;
        }
        if ((i5 & 8) != 0) {
            i4 = wallpaperBitmapOption.wallpaperScene;
        }
        return wallpaperBitmapOption.copy(i, i2, i3, i4);
    }

    public final WallpaperBitmapOption copy(int i, int i2, int i3, int i4) {
        return new WallpaperBitmapOption(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WallpaperBitmapOption)) {
            return false;
        }
        WallpaperBitmapOption wallpaperBitmapOption = (WallpaperBitmapOption) obj;
        return this.wallpaperColor == wallpaperBitmapOption.wallpaperColor && this.darkWallpaperColor == wallpaperBitmapOption.darkWallpaperColor && this.lightWallpaperColor == wallpaperBitmapOption.lightWallpaperColor && this.wallpaperScene == wallpaperBitmapOption.wallpaperScene;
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

    public final int getWallpaperScene() {
        return this.wallpaperScene;
    }

    public int hashCode() {
        return Integer.hashCode(this.wallpaperScene) + MonoSpline$$ExternalSyntheticOutline0.m(this.lightWallpaperColor, MonoSpline$$ExternalSyntheticOutline0.m(this.darkWallpaperColor, Integer.hashCode(this.wallpaperColor) * 31, 31), 31);
    }

    public String toString() {
        int i = this.wallpaperColor;
        int i2 = this.darkWallpaperColor;
        int i3 = this.lightWallpaperColor;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("wallpaperColor=", i, i2, ", darkWallpaperColor=", ", lightWallpaperColor=");
        sbM.append(i3);
        return sbM.toString();
    }

    public WallpaperBitmapOption() {
        this(0, 0, 0, 0, 15, null);
    }

    public WallpaperBitmapOption(int i, int i2, int i3, int i4) {
        this.wallpaperColor = i;
        this.darkWallpaperColor = i2;
        this.lightWallpaperColor = i3;
        this.wallpaperScene = i4;
    }
}
