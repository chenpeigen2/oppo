package com.android.systemui.util.animation;

import android.graphics.PointF;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisappearParameters {
    public float disappearStart;
    private PointF gonePivot = new PointF(0.0f, 1.0f);
    private PointF disappearSize = new PointF(1.0f, 0.0f);
    private PointF contentTranslationFraction = new PointF(0.0f, 0.8f);
    public float disappearEnd = 1.0f;
    public float fadeStartPosition = 0.9f;

    public final DisappearParameters deepCopy() {
        DisappearParameters disappearParameters = new DisappearParameters();
        disappearParameters.disappearSize.set(this.disappearSize);
        disappearParameters.gonePivot.set(this.gonePivot);
        disappearParameters.contentTranslationFraction.set(this.contentTranslationFraction);
        disappearParameters.disappearStart = this.disappearStart;
        disappearParameters.disappearEnd = this.disappearEnd;
        disappearParameters.fadeStartPosition = this.fadeStartPosition;
        return disappearParameters;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DisappearParameters)) {
            return false;
        }
        DisappearParameters disappearParameters = (DisappearParameters) obj;
        return this.disappearSize.equals(disappearParameters.disappearSize) && this.gonePivot.equals(disappearParameters.gonePivot) && this.contentTranslationFraction.equals(disappearParameters.contentTranslationFraction) && this.disappearStart == disappearParameters.disappearStart && this.disappearEnd == disappearParameters.disappearEnd && this.fadeStartPosition == disappearParameters.fadeStartPosition;
    }

    public final PointF getContentTranslationFraction() {
        return this.contentTranslationFraction;
    }

    public final float getDisappearEnd() {
        return this.disappearEnd;
    }

    public final PointF getDisappearSize() {
        return this.disappearSize;
    }

    public final float getDisappearStart() {
        return this.disappearStart;
    }

    public final float getFadeStartPosition() {
        return this.fadeStartPosition;
    }

    public final PointF getGonePivot() {
        return this.gonePivot;
    }

    public final int hashCode() {
        return Float.hashCode(this.fadeStartPosition) + ChangeSize$$ExternalSyntheticOutline0.m(this.disappearEnd, ChangeSize$$ExternalSyntheticOutline0.m(this.disappearStart, (this.contentTranslationFraction.hashCode() + ((this.gonePivot.hashCode() + (this.disappearSize.hashCode() * 31)) * 31)) * 31, 31), 31);
    }

    public final void setContentTranslationFraction(PointF pointF) {
        this.contentTranslationFraction = pointF;
    }

    public final void setDisappearEnd(float f) {
        this.disappearEnd = f;
    }

    public final void setDisappearSize(PointF pointF) {
        this.disappearSize = pointF;
    }

    public final void setDisappearStart(float f) {
        this.disappearStart = f;
    }

    public final void setFadeStartPosition(float f) {
        this.fadeStartPosition = f;
    }

    public final void setGonePivot(PointF pointF) {
        this.gonePivot = pointF;
    }

    public String toString() {
        PointF pointF = this.gonePivot;
        PointF pointF2 = this.disappearSize;
        PointF pointF3 = this.contentTranslationFraction;
        float f = this.disappearStart;
        float f2 = this.disappearEnd;
        float f3 = this.fadeStartPosition;
        StringBuilder sb = new StringBuilder("DisappearParams(gonePivot=");
        sb.append(pointF);
        sb.append(", disappearSize=");
        sb.append(pointF2);
        sb.append(", contentTranslationFraction=");
        sb.append(pointF3);
        sb.append(", disappearStart=");
        sb.append(f);
        sb.append(", disappearEnd=");
        return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(sb, f2, ", fadeStartPosition=", f3, ")");
    }
}
