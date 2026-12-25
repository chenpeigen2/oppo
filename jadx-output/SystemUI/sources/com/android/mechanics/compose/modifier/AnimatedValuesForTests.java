package com.android.mechanics.compose.modifier;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatedValuesForTests {
    public float height;
    public float offsetY;
    public float radius;

    public AnimatedValuesForTests(float f, float f2, float f3) {
        this.offsetY = f;
        this.height = f2;
        this.radius = f3;
    }

    public final AnimatedValuesForTests copy(float f, float f2, float f3) {
        return new AnimatedValuesForTests(f, f2, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatedValuesForTests)) {
            return false;
        }
        AnimatedValuesForTests animatedValuesForTests = (AnimatedValuesForTests) obj;
        return Float.compare(this.offsetY, animatedValuesForTests.offsetY) == 0 && Float.compare(this.height, animatedValuesForTests.height) == 0 && Float.compare(this.radius, animatedValuesForTests.radius) == 0;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final int hashCode() {
        return Float.hashCode(this.radius) + ChangeSize$$ExternalSyntheticOutline0.m(this.height, Float.hashCode(this.offsetY) * 31, 31);
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    public final void setOffsetY(float f) {
        this.offsetY = f;
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public String toString() {
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.radius, ")", MonoSpline$$ExternalSyntheticOutline0.m("AnimatedValuesForTests(offsetY=", this.offsetY, ", height=", this.height, ", radius="));
    }

    public AnimatedValuesForTests() {
        this(Float.NaN, Float.NaN, Float.NaN);
    }
}
