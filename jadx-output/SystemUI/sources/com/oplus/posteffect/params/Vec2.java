package com.oplus.posteffect.params;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Vec2 {
    public final float x;
    public final float y;

    public Vec2(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public final Vec2 copy(float f, float f2) {
        return new Vec2(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vec2)) {
            return false;
        }
        Vec2 vec2 = (Vec2) obj;
        return Float.compare(this.x, vec2.x) == 0 && Float.compare(this.y, vec2.y) == 0;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
    }

    public final Vec2 minus(Vec2 vec2) {
        return new Vec2(this.x - vec2.x, this.y - vec2.y);
    }

    public final Vec2 normalize() {
        float f = this.x;
        float f2 = this.y;
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        return fSqrt > 1.0E-4f ? new Vec2(f / fSqrt, f2 / fSqrt) : new Vec2(0.0f, 0.0f);
    }

    public final Vec2 plus(Vec2 vec2) {
        return new Vec2(this.x + vec2.x, this.y + vec2.y);
    }

    public final Vec2 times(float f) {
        return new Vec2(this.x * f, this.y * f);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Vec2(x=");
        sb.append(this.x);
        sb.append(", y=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.y, ')');
    }
}
