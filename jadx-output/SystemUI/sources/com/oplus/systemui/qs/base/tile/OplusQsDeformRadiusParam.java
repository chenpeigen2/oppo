package com.oplus.systemui.qs.base.tile;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDeformRadiusParam {
    public float radius;
    public float smoothRadius;
    public float weight;

    public OplusQsDeformRadiusParam(float f, float f2, float f3) {
        this.radius = f;
        this.smoothRadius = f2;
        this.weight = f3;
    }

    public final OplusQsDeformRadiusParam copy(float f, float f2, float f3) {
        return new OplusQsDeformRadiusParam(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusQsDeformRadiusParam)) {
            return false;
        }
        OplusQsDeformRadiusParam oplusQsDeformRadiusParam = (OplusQsDeformRadiusParam) obj;
        return Float.compare(this.radius, oplusQsDeformRadiusParam.radius) == 0 && Float.compare(this.smoothRadius, oplusQsDeformRadiusParam.smoothRadius) == 0 && Float.compare(this.weight, oplusQsDeformRadiusParam.weight) == 0;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getSmoothRadius() {
        return this.smoothRadius;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final int hashCode() {
        return Float.hashCode(this.weight) + ChangeSize$$ExternalSyntheticOutline0.m(this.smoothRadius, Float.hashCode(this.radius) * 31, 31);
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setSmoothRadius(float f) {
        this.smoothRadius = f;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.weight, ")", MonoSpline$$ExternalSyntheticOutline0.m("OplusQsDeformRadiusParam(radius=", this.radius, ", smoothRadius=", this.smoothRadius, ", weight="));
    }

    public /* synthetic */ OplusQsDeformRadiusParam(int i) {
        this(0.0f, 0.0f, 0.0f);
    }
}
