package com.android.systemui.animation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTransitionCornerRadii {
    public static final Companion Companion = new Companion();
    public final float containerCornerWeight;
    public final float containerVisual;
    public final float coverBottomVisual;
    public final float coverTopVisual;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaTransitionCornerRadii(float f, float f2, float f3, float f4) {
        this.containerVisual = f;
        this.coverTopVisual = f2;
        this.coverBottomVisual = f3;
        this.containerCornerWeight = f4;
    }

    public final MediaTransitionCornerRadii copy(float f, float f2, float f3, float f4) {
        return new MediaTransitionCornerRadii(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaTransitionCornerRadii)) {
            return false;
        }
        MediaTransitionCornerRadii mediaTransitionCornerRadii = (MediaTransitionCornerRadii) obj;
        return Float.compare(this.containerVisual, mediaTransitionCornerRadii.containerVisual) == 0 && Float.compare(this.coverTopVisual, mediaTransitionCornerRadii.coverTopVisual) == 0 && Float.compare(this.coverBottomVisual, mediaTransitionCornerRadii.coverBottomVisual) == 0 && Float.compare(this.containerCornerWeight, mediaTransitionCornerRadii.containerCornerWeight) == 0;
    }

    public final float getContainerCornerWeight() {
        return this.containerCornerWeight;
    }

    public final float getContainerVisual() {
        return this.containerVisual;
    }

    public final float getCoverBottomVisual() {
        return this.coverBottomVisual;
    }

    public final float getCoverTopVisual() {
        return this.coverTopVisual;
    }

    public final int hashCode() {
        return Float.hashCode(this.containerCornerWeight) + ChangeSize$$ExternalSyntheticOutline0.m(this.coverBottomVisual, ChangeSize$$ExternalSyntheticOutline0.m(this.coverTopVisual, Float.hashCode(this.containerVisual) * 31, 31), 31);
    }

    public String toString() {
        return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("MediaTransitionCornerRadii(containerVisual=", this.containerVisual, ", coverTopVisual=", this.coverTopVisual, ", coverBottomVisual="), this.coverBottomVisual, ", containerCornerWeight=", this.containerCornerWeight, ")");
    }
}
