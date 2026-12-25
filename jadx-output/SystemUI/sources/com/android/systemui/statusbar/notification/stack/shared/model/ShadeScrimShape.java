package com.android.systemui.statusbar.notification.stack.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadeScrimShape {
    public final int bottomRadius;
    private final ShadeScrimBounds bounds;
    public final int topRadius;

    public ShadeScrimShape(ShadeScrimBounds shadeScrimBounds, int i, int i2) {
        this.bounds = shadeScrimBounds;
        this.topRadius = i;
        this.bottomRadius = i2;
    }

    public final ShadeScrimBounds component1() {
        return this.bounds;
    }

    public final ShadeScrimShape copy(ShadeScrimBounds shadeScrimBounds, int i, int i2) {
        return new ShadeScrimShape(shadeScrimBounds, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShadeScrimShape)) {
            return false;
        }
        ShadeScrimShape shadeScrimShape = (ShadeScrimShape) obj;
        return Intrinsics.areEqual(this.bounds, shadeScrimShape.bounds) && this.topRadius == shadeScrimShape.topRadius && this.bottomRadius == shadeScrimShape.bottomRadius;
    }

    public final int getBottomRadius() {
        return this.bottomRadius;
    }

    public final ShadeScrimBounds getBounds() {
        return this.bounds;
    }

    public final int getTopRadius() {
        return this.topRadius;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottomRadius) + MonoSpline$$ExternalSyntheticOutline0.m(this.topRadius, this.bounds.hashCode() * 31, 31);
    }

    public String toString() {
        ShadeScrimBounds shadeScrimBounds = this.bounds;
        StringBuilder sb = new StringBuilder("ShadeScrimShape(bounds=");
        sb.append(shadeScrimBounds);
        sb.append(", topRadius=");
        sb.append(this.topRadius);
        sb.append(", bottomRadius=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.bottomRadius, ")", sb);
    }
}
