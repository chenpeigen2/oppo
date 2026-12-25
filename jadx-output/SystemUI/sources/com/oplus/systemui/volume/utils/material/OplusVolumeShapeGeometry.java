package com.oplus.systemui.volume.utils.material;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusVolumeShapeGeometry {
    public static final Companion Companion = new Companion();
    public static final OplusVolumeShapeGeometry EMPTY = new OplusVolumeShapeGeometry(new Rect(), 0.0f, 0.0f, false);
    public final float cornerRadius;
    public final float cornerWeight;
    private final Rect shapeRectInternal;
    public final boolean smoothCorner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final OplusVolumeShapeGeometry create(Rect rect, float f, float f2, boolean z) {
            return rect.isEmpty() ? OplusVolumeShapeGeometry.EMPTY : new OplusVolumeShapeGeometry(new Rect(rect), f, f2, z);
        }
    }

    public OplusVolumeShapeGeometry(Rect rect, float f, float f2, boolean z) {
        this.shapeRectInternal = rect;
        this.cornerRadius = f;
        this.cornerWeight = f2;
        this.smoothCorner = z;
    }

    public static final OplusVolumeShapeGeometry create(Rect rect, float f, float f2, boolean z) {
        return Companion.create(rect, f, f2, z);
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final float getCornerWeight() {
        return this.cornerWeight;
    }

    public final boolean getSmoothCorner() {
        return this.smoothCorner;
    }

    public final boolean hasSameMaterialBounds(OplusVolumeShapeGeometry oplusVolumeShapeGeometry) {
        return Intrinsics.areEqual(this.shapeRectInternal, oplusVolumeShapeGeometry.shapeRectInternal) && this.cornerRadius == oplusVolumeShapeGeometry.cornerRadius && this.cornerWeight == oplusVolumeShapeGeometry.cornerWeight && this.smoothCorner == oplusVolumeShapeGeometry.smoothCorner;
    }

    public final boolean isEmpty() {
        return this.shapeRectInternal.isEmpty();
    }

    public final void shapeRect(Rect rect) {
        rect.set(this.shapeRectInternal);
    }
}
