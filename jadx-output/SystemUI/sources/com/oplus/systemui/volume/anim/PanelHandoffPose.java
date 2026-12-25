package com.oplus.systemui.volume.anim;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanelHandoffPose {
    public final float collapseStartTranslationX;
    public final float collapseStartTranslationY;
    public final float collapseTargetTranslationX;

    public PanelHandoffPose(float f, float f2, float f3) {
        this.collapseTargetTranslationX = f;
        this.collapseStartTranslationX = f2;
        this.collapseStartTranslationY = f3;
    }

    public final PanelHandoffPose copy(float f, float f2, float f3) {
        return new PanelHandoffPose(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelHandoffPose)) {
            return false;
        }
        PanelHandoffPose panelHandoffPose = (PanelHandoffPose) obj;
        return Float.compare(this.collapseTargetTranslationX, panelHandoffPose.collapseTargetTranslationX) == 0 && Float.compare(this.collapseStartTranslationX, panelHandoffPose.collapseStartTranslationX) == 0 && Float.compare(this.collapseStartTranslationY, panelHandoffPose.collapseStartTranslationY) == 0;
    }

    public final float getCollapseStartTranslationX() {
        return this.collapseStartTranslationX;
    }

    public final float getCollapseStartTranslationY() {
        return this.collapseStartTranslationY;
    }

    public final float getCollapseTargetTranslationX() {
        return this.collapseTargetTranslationX;
    }

    public final int hashCode() {
        return Float.hashCode(this.collapseStartTranslationY) + ChangeSize$$ExternalSyntheticOutline0.m(this.collapseStartTranslationX, Float.hashCode(this.collapseTargetTranslationX) * 31, 31);
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.collapseStartTranslationY, ")", MonoSpline$$ExternalSyntheticOutline0.m("PanelHandoffPose(collapseTargetTranslationX=", this.collapseTargetTranslationX, ", collapseStartTranslationX=", this.collapseStartTranslationX, ", collapseStartTranslationY="));
    }
}
