package com.android.systemui.media.controls.ui.drawable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RippleData {
    public float alpha;
    public float highlight;
    public float maxSize;
    public float minSize;
    public float progress;
    public float x;
    public float y;

    public RippleData(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.x = f;
        this.y = f2;
        this.alpha = f3;
        this.progress = f4;
        this.minSize = f5;
        this.maxSize = f6;
        this.highlight = f7;
    }

    public final RippleData copy(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        return new RippleData(f, f2, f3, f4, f5, f6, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleData)) {
            return false;
        }
        RippleData rippleData = (RippleData) obj;
        return Float.compare(this.x, rippleData.x) == 0 && Float.compare(this.y, rippleData.y) == 0 && Float.compare(this.alpha, rippleData.alpha) == 0 && Float.compare(this.progress, rippleData.progress) == 0 && Float.compare(this.minSize, rippleData.minSize) == 0 && Float.compare(this.maxSize, rippleData.maxSize) == 0 && Float.compare(this.highlight, rippleData.highlight) == 0;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getHighlight() {
        return this.highlight;
    }

    public final float getMaxSize() {
        return this.maxSize;
    }

    public final float getMinSize() {
        return this.minSize;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.highlight) + ChangeSize$$ExternalSyntheticOutline0.m(this.maxSize, ChangeSize$$ExternalSyntheticOutline0.m(this.minSize, ChangeSize$$ExternalSyntheticOutline0.m(this.progress, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m(this.y, Float.hashCode(this.x) * 31, 31), 31), 31), 31), 31);
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setHighlight(float f) {
        this.highlight = f;
    }

    public final void setMaxSize(float f) {
        this.maxSize = f;
    }

    public final void setMinSize(float f) {
        this.minSize = f;
    }

    public final void setProgress(float f) {
        this.progress = f;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public String toString() {
        float f = this.x;
        float f2 = this.y;
        float f3 = this.alpha;
        float f4 = this.progress;
        float f5 = this.minSize;
        float f6 = this.maxSize;
        float f7 = this.highlight;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("RippleData(x=", f, ", y=", f2, ", alpha=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ", progress=", f4, ", minSize=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f5, ", maxSize=", f6, ", highlight=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(f7, ")", sbM);
    }
}
