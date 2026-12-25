package com.oplus.systemui.qs.slider;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PortraitHeightInfo {
    public final int sliderHeight;
    public final int spaceBHeight;
    public final int spaceDHeight;
    public final int spaceFHeight;
    public final int temporarilyContainerHeight;

    public PortraitHeightInfo(int i, int i2, int i3, int i4, int i5) {
        this.temporarilyContainerHeight = i;
        this.sliderHeight = i2;
        this.spaceBHeight = i3;
        this.spaceDHeight = i4;
        this.spaceFHeight = i5;
    }

    public final PortraitHeightInfo copy(int i, int i2, int i3, int i4, int i5) {
        return new PortraitHeightInfo(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortraitHeightInfo)) {
            return false;
        }
        PortraitHeightInfo portraitHeightInfo = (PortraitHeightInfo) obj;
        return this.temporarilyContainerHeight == portraitHeightInfo.temporarilyContainerHeight && this.sliderHeight == portraitHeightInfo.sliderHeight && this.spaceBHeight == portraitHeightInfo.spaceBHeight && this.spaceDHeight == portraitHeightInfo.spaceDHeight && this.spaceFHeight == portraitHeightInfo.spaceFHeight;
    }

    public final int getSliderHeight() {
        return this.sliderHeight;
    }

    public final int getSpaceBHeight() {
        return this.spaceBHeight;
    }

    public final int getSpaceDHeight() {
        return this.spaceDHeight;
    }

    public final int getSpaceFHeight() {
        return this.spaceFHeight;
    }

    public final int getTemporarilyContainerHeight() {
        return this.temporarilyContainerHeight;
    }

    public final int hashCode() {
        return Integer.hashCode(this.spaceFHeight) + MonoSpline$$ExternalSyntheticOutline0.m(this.spaceDHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.spaceBHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.sliderHeight, Integer.hashCode(this.temporarilyContainerHeight) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("PortraitHeightInfo(temporarilyContainerHeight=", this.temporarilyContainerHeight, this.sliderHeight, ", sliderHeight=", ", spaceBHeight=");
        RectList$$ExternalSyntheticOutline0.m(this.spaceBHeight, this.spaceDHeight, ", spaceDHeight=", ", spaceFHeight=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.spaceFHeight, ")", sbM);
    }
}
