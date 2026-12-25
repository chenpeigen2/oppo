package com.android.systemui.keyguard.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSurfaceBehindModel {
    public final float alpha;
    public final float animateFromAlpha;
    public final float animateFromTranslationY;
    public final float startVelocity;
    public final float translationY;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyguardSurfaceBehindModel(float f, int i) {
        float f2 = (i & 1) != 0 ? 1.0f : f;
        this(f2, f2, 0.0f, 0.0f, 0.0f);
    }

    public final KeyguardSurfaceBehindModel copy(float f, float f2, float f3, float f4, float f5) {
        return new KeyguardSurfaceBehindModel(f, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardSurfaceBehindModel)) {
            return false;
        }
        KeyguardSurfaceBehindModel keyguardSurfaceBehindModel = (KeyguardSurfaceBehindModel) obj;
        return Float.compare(this.alpha, keyguardSurfaceBehindModel.alpha) == 0 && Float.compare(this.animateFromAlpha, keyguardSurfaceBehindModel.animateFromAlpha) == 0 && Float.compare(this.translationY, keyguardSurfaceBehindModel.translationY) == 0 && Float.compare(this.animateFromTranslationY, keyguardSurfaceBehindModel.animateFromTranslationY) == 0 && Float.compare(this.startVelocity, keyguardSurfaceBehindModel.startVelocity) == 0;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getAnimateFromAlpha() {
        return this.animateFromAlpha;
    }

    public final float getAnimateFromTranslationY() {
        return this.animateFromTranslationY;
    }

    public final float getStartVelocity() {
        return this.startVelocity;
    }

    public final float getTranslationY() {
        return this.translationY;
    }

    public final int hashCode() {
        return Float.hashCode(this.startVelocity) + ChangeSize$$ExternalSyntheticOutline0.m(this.animateFromTranslationY, ChangeSize$$ExternalSyntheticOutline0.m(this.translationY, ChangeSize$$ExternalSyntheticOutline0.m(this.animateFromAlpha, Float.hashCode(this.alpha) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("KeyguardSurfaceBehindModel(alpha=", this.alpha, ", animateFromAlpha=", this.animateFromAlpha, ", translationY=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.translationY, ", animateFromTranslationY=", this.animateFromTranslationY, ", startVelocity=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.startVelocity, ")", sbM);
    }

    public KeyguardSurfaceBehindModel(float f, float f2, float f3, float f4, float f5) {
        this.alpha = f;
        this.animateFromAlpha = f2;
        this.translationY = f3;
        this.animateFromTranslationY = f4;
        this.startVelocity = f5;
    }
}
