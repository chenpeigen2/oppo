package com.android.systemui.volume.panel.component.volume.ui.composable;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeSliderDimensions {
    public static final Companion Companion = new Companion();
    private static final VolumeSliderDimensions Defaults = new VolumeSliderDimensions(Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(52.0f), Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(40.0f), Dp.m4514constructorimpl(4.0f));
    public final float iconSize;
    public final float thumbHeight;
    public final float thumbWidth;
    public final float trackHeight;
    public final float verticalPadding;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final VolumeSliderDimensions getDefaults() {
            return VolumeSliderDimensions.Defaults;
        }
    }

    public VolumeSliderDimensions(float f, float f2, float f3, float f4, float f5) {
        this.iconSize = f;
        this.thumbHeight = f2;
        this.thumbWidth = f3;
        this.trackHeight = f4;
        this.verticalPadding = f5;
    }

    /* renamed from: copy-RyVG9vg, reason: not valid java name */
    public final VolumeSliderDimensions m6954copyRyVG9vg(float f, float f2, float f3, float f4, float f5) {
        return new VolumeSliderDimensions(f, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeSliderDimensions)) {
            return false;
        }
        VolumeSliderDimensions volumeSliderDimensions = (VolumeSliderDimensions) obj;
        return Dp.m4515equalsimpl0(this.iconSize, volumeSliderDimensions.iconSize) && Dp.m4515equalsimpl0(this.thumbHeight, volumeSliderDimensions.thumbHeight) && Dp.m4515equalsimpl0(this.thumbWidth, volumeSliderDimensions.thumbWidth) && Dp.m4515equalsimpl0(this.trackHeight, volumeSliderDimensions.trackHeight) && Dp.m4515equalsimpl0(this.verticalPadding, volumeSliderDimensions.verticalPadding);
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6955getIconSizeD9Ej5fM() {
        return this.iconSize;
    }

    /* renamed from: getThumbHeight-D9Ej5fM, reason: not valid java name */
    public final float m6956getThumbHeightD9Ej5fM() {
        return this.thumbHeight;
    }

    /* renamed from: getThumbWidth-D9Ej5fM, reason: not valid java name */
    public final float m6957getThumbWidthD9Ej5fM() {
        return this.thumbWidth;
    }

    /* renamed from: getTrackHeight-D9Ej5fM, reason: not valid java name */
    public final float m6958getTrackHeightD9Ej5fM() {
        return this.trackHeight;
    }

    /* renamed from: getVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m6959getVerticalPaddingD9Ej5fM() {
        return this.verticalPadding;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.verticalPadding) + ChangeSize$$ExternalSyntheticOutline0.m(this.trackHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.thumbWidth, ChangeSize$$ExternalSyntheticOutline0.m(this.thumbHeight, Float.hashCode(this.iconSize) * 31, 31), 31), 31);
    }

    public String toString() {
        String strM4516toStringimpl = Dp.m4516toStringimpl(this.iconSize);
        String strM4516toStringimpl2 = Dp.m4516toStringimpl(this.thumbHeight);
        String strM4516toStringimpl3 = Dp.m4516toStringimpl(this.thumbWidth);
        String strM4516toStringimpl4 = Dp.m4516toStringimpl(this.trackHeight);
        String strM4516toStringimpl5 = Dp.m4516toStringimpl(this.verticalPadding);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("VolumeSliderDimensions(iconSize=", strM4516toStringimpl, ", thumbHeight=", strM4516toStringimpl2, ", thumbWidth=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl3, ", trackHeight=", strM4516toStringimpl4, ", verticalPadding=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, strM4516toStringimpl5, ")");
    }
}
