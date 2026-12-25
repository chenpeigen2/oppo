package com.oplus.systemui.volume.utils.material;

import android.graphics.Rect;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.window.embedding.EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeShapePressDrawOverride {
    public final int blurBoundsOutsetPx;
    public final float cornerRadius;
    public final float cornerWeight;
    private final Rect drawBounds;
    private final Rect shapeClipRect;
    public final boolean smoothCorner;

    public OplusVolumeShapePressDrawOverride(Rect rect, Rect rect2, float f, float f2, boolean z, int i) {
        this.drawBounds = rect;
        this.shapeClipRect = rect2;
        this.cornerRadius = f;
        this.cornerWeight = f2;
        this.smoothCorner = z;
        this.blurBoundsOutsetPx = i;
    }

    public final Rect component1() {
        return this.drawBounds;
    }

    public final Rect component2() {
        return this.shapeClipRect;
    }

    public final OplusVolumeShapePressDrawOverride copy(Rect rect, Rect rect2, float f, float f2, boolean z, int i) {
        return new OplusVolumeShapePressDrawOverride(rect, rect2, f, f2, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusVolumeShapePressDrawOverride)) {
            return false;
        }
        OplusVolumeShapePressDrawOverride oplusVolumeShapePressDrawOverride = (OplusVolumeShapePressDrawOverride) obj;
        return Intrinsics.areEqual(this.drawBounds, oplusVolumeShapePressDrawOverride.drawBounds) && Intrinsics.areEqual(this.shapeClipRect, oplusVolumeShapePressDrawOverride.shapeClipRect) && Float.compare(this.cornerRadius, oplusVolumeShapePressDrawOverride.cornerRadius) == 0 && Float.compare(this.cornerWeight, oplusVolumeShapePressDrawOverride.cornerWeight) == 0 && this.smoothCorner == oplusVolumeShapePressDrawOverride.smoothCorner && this.blurBoundsOutsetPx == oplusVolumeShapePressDrawOverride.blurBoundsOutsetPx;
    }

    public final int getBlurBoundsOutsetPx() {
        return this.blurBoundsOutsetPx;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getCornerWeight() {
        return this.cornerWeight;
    }

    public final Rect getDrawBounds() {
        return this.drawBounds;
    }

    public final Rect getShapeClipRect() {
        return this.shapeClipRect;
    }

    public final boolean getSmoothCorner() {
        return this.smoothCorner;
    }

    public final int hashCode() {
        return Integer.hashCode(this.blurBoundsOutsetPx) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.cornerWeight, ChangeSize$$ExternalSyntheticOutline0.m(this.cornerRadius, EmbeddedActivityWindowInfo$$ExternalSyntheticOutline0.m(this.shapeClipRect, this.drawBounds.hashCode() * 31, 31), 31), 31), 31, this.smoothCorner);
    }

    public String toString() {
        Rect rect = this.drawBounds;
        Rect rect2 = this.shapeClipRect;
        StringBuilder sb = new StringBuilder("OplusVolumeShapePressDrawOverride(drawBounds=");
        sb.append(rect);
        sb.append(", shapeClipRect=");
        sb.append(rect2);
        sb.append(", cornerRadius=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.cornerRadius, ", cornerWeight=", this.cornerWeight, ", smoothCorner=");
        sb.append(this.smoothCorner);
        sb.append(", blurBoundsOutsetPx=");
        sb.append(this.blurBoundsOutsetPx);
        sb.append(")");
        return sb.toString();
    }
}
