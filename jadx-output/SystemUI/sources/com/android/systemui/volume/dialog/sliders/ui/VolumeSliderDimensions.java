package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeSliderDimensions {
    public final float iconSize;
    public final float thumbHeight;
    public final float thumbWidth;
    public final float trackSize;
    public static final Companion Companion = new Companion();
    private static final VolumeSliderDimensions Vertical = new VolumeSliderDimensions(Dp.m4514constructorimpl(20.0f), Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(52.0f), Dp.m4514constructorimpl(40.0f));
    private static final VolumeSliderDimensions Horizontal = new VolumeSliderDimensions(Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(40.0f), Dp.m4514constructorimpl(3.0f), Dp.m4514constructorimpl(32.0f));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final VolumeSliderDimensions getHorizontal() {
            return VolumeSliderDimensions.Horizontal;
        }

        public final VolumeSliderDimensions getVertical() {
            return VolumeSliderDimensions.Vertical;
        }
    }

    public VolumeSliderDimensions(float f, float f2, float f3, float f4) {
        this.iconSize = f;
        this.thumbHeight = f2;
        this.thumbWidth = f3;
        this.trackSize = f4;
    }

    /* renamed from: copy-a9UjIt4, reason: not valid java name */
    public final VolumeSliderDimensions m6921copya9UjIt4(float f, float f2, float f3, float f4) {
        return new VolumeSliderDimensions(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeSliderDimensions)) {
            return false;
        }
        VolumeSliderDimensions volumeSliderDimensions = (VolumeSliderDimensions) obj;
        return Dp.m4515equalsimpl0(this.iconSize, volumeSliderDimensions.iconSize) && Dp.m4515equalsimpl0(this.thumbHeight, volumeSliderDimensions.thumbHeight) && Dp.m4515equalsimpl0(this.thumbWidth, volumeSliderDimensions.thumbWidth) && Dp.m4515equalsimpl0(this.trackSize, volumeSliderDimensions.trackSize);
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6922getIconSizeD9Ej5fM() {
        return this.iconSize;
    }

    /* renamed from: getThumbHeight-D9Ej5fM, reason: not valid java name */
    public final float m6923getThumbHeightD9Ej5fM() {
        return this.thumbHeight;
    }

    /* renamed from: getThumbWidth-D9Ej5fM, reason: not valid java name */
    public final float m6924getThumbWidthD9Ej5fM() {
        return this.thumbWidth;
    }

    /* renamed from: getTrackSize-D9Ej5fM, reason: not valid java name */
    public final float m6925getTrackSizeD9Ej5fM() {
        return this.trackSize;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.trackSize) + ChangeSize$$ExternalSyntheticOutline0.m(this.thumbWidth, ChangeSize$$ExternalSyntheticOutline0.m(this.thumbHeight, Float.hashCode(this.iconSize) * 31, 31), 31);
    }

    public String toString() {
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.iconSize);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.thumbHeight);
        return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("VolumeSliderDimensions(iconSize=", strM4516toStringimpl, ", thumbHeight=", strM4516toStringimpl2, ", thumbWidth="), Dp.m4516toStringimpl(this.thumbWidth), ", trackSize=", Dp.m4516toStringimpl(this.trackSize), ")");
    }
}
