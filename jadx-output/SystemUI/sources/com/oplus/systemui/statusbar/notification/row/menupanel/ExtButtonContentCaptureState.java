package com.oplus.systemui.statusbar.notification.row.menupanel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonContentCaptureState {
    public final float pivotX;
    public final float pivotY;
    public final float scaleX;
    public final float scaleY;
    public final float translationX;
    public final float translationY;

    public ExtButtonContentCaptureState(float f, float f2, float f3, float f4, float f5, float f6) {
        this.translationX = f;
        this.translationY = f2;
        this.scaleX = f3;
        this.scaleY = f4;
        this.pivotX = f5;
        this.pivotY = f6;
    }

    public final ExtButtonContentCaptureState copy(float f, float f2, float f3, float f4, float f5, float f6) {
        return new ExtButtonContentCaptureState(f, f2, f3, f4, f5, f6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtButtonContentCaptureState)) {
            return false;
        }
        ExtButtonContentCaptureState extButtonContentCaptureState = (ExtButtonContentCaptureState) obj;
        return Float.compare(this.translationX, extButtonContentCaptureState.translationX) == 0 && Float.compare(this.translationY, extButtonContentCaptureState.translationY) == 0 && Float.compare(this.scaleX, extButtonContentCaptureState.scaleX) == 0 && Float.compare(this.scaleY, extButtonContentCaptureState.scaleY) == 0 && Float.compare(this.pivotX, extButtonContentCaptureState.pivotX) == 0 && Float.compare(this.pivotY, extButtonContentCaptureState.pivotY) == 0;
    }

    public final float getPivotX() {
        return this.pivotX;
    }

    public final float getPivotY() {
        return this.pivotY;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final float getTranslationX() {
        return this.translationX;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    public final int hashCode() {
        return Float.hashCode(this.pivotY) + ChangeSize$$ExternalSyntheticOutline0.m(this.pivotX, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.translationY, Float.hashCode(this.translationX) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("ExtButtonContentCaptureState(translationX=", this.translationX, ", translationY=", this.translationY, ", scaleX=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.scaleX, ", scaleY=", this.scaleY, ", pivotX=");
        return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sbM, this.pivotX, ", pivotY=", this.pivotY, ")");
    }
}
