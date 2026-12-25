package com.oplus.posteffect.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MetaBallRect {
    private final Vec2 center;
    public final float corner;
    private final Vec2 halfSize;

    public MetaBallRect(Vec2 vec2, Vec2 vec22, float f) {
        this.center = vec2;
        this.halfSize = vec22;
        this.corner = f;
    }

    public final Vec2 component1() {
        return this.center;
    }

    public final Vec2 component2() {
        return this.halfSize;
    }

    public final MetaBallRect copy(Vec2 vec2, Vec2 vec22, float f) {
        return new MetaBallRect(vec2, vec22, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaBallRect)) {
            return false;
        }
        MetaBallRect metaBallRect = (MetaBallRect) obj;
        return Intrinsics.areEqual(this.center, metaBallRect.center) && Intrinsics.areEqual(this.halfSize, metaBallRect.halfSize) && Float.compare(this.corner, metaBallRect.corner) == 0;
    }

    public final Vec2 getCenter() {
        return this.center;
    }

    public final float getCorner() {
        return this.corner;
    }

    public final Vec2 getHalfSize() {
        return this.halfSize;
    }

    public final int hashCode() {
        return Float.hashCode(this.corner) + ((this.halfSize.hashCode() + (this.center.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MetaBallRect(center=");
        sb.append(this.center);
        sb.append(", halfSize=");
        sb.append(this.halfSize);
        sb.append(", corner=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.corner, ')');
    }
}
