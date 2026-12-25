package com.oplus.posteffect.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CornerParams {
    public float radius;
    private CornerType type;
    public float weight;

    public /* synthetic */ CornerParams(int i) {
        this((i & 1) != 0 ? CornerType.NONE : CornerType.CONIC, 0.0f, 1.0f);
    }

    public final CornerType component1() {
        return this.type;
    }

    public final CornerParams copy(CornerType cornerType, float f, float f2) {
        return new CornerParams(cornerType, f, f2);
    }

    public final void copyFrom(CornerParams cornerParams) {
        CornerType cornerType;
        if (cornerParams == null || (cornerType = cornerParams.type) == null) {
            cornerType = CornerType.NONE;
        }
        this.type = cornerType;
        this.radius = cornerParams != null ? cornerParams.radius : 0.0f;
        this.weight = cornerParams != null ? cornerParams.weight : 0.0f;
    }

    public boolean equals(Object obj) {
        CornerParams cornerParams = obj instanceof CornerParams ? (CornerParams) obj : null;
        return cornerParams != null && this.type == cornerParams.type && this.radius == cornerParams.radius && this.weight == cornerParams.weight;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final CornerType getType() {
        return this.type;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final int hashCode() {
        return Float.hashCode(this.weight) + ChangeSize$$ExternalSyntheticOutline0.m(this.radius, this.type.hashCode() * 31, 31);
    }

    public final void setRadius(float f) {
        this.radius = f;
    }

    public final void setType(CornerType cornerType) {
        this.type = cornerType;
    }

    public final void setWeight(float f) {
        this.weight = f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CornerParams(type=");
        sb.append(this.type);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(", weight=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.weight, ')');
    }

    public CornerParams(CornerType cornerType, float f, float f2) {
        this.type = cornerType;
        this.radius = f;
        this.weight = f2;
    }
}
