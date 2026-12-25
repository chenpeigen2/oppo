package com.oplus.glcomponent.math;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Vector2 {
    public static final Companion Companion = new Companion(null);
    private static final Vector2 X = new Vector2(1.0f, 0.0f);
    private static final Vector2 Y = new Vector2(0.0f, 1.0f);
    private static final Vector2 Zero = new Vector2(0.0f, 0.0f);
    public float x;
    public float y;

    public Vector2(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    private final Vector2 rotateRad(float f) {
        double d = f;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f2 = this.x;
        float f3 = this.y;
        this.x = (f2 * fCos) - (f3 * fSin);
        this.y = (f3 * fCos) + (f2 * fSin);
        return this;
    }

    public final Vector2 add(Vector2 vector2) {
        this.x += vector2.x;
        this.y += vector2.y;
        return this;
    }

    public final Vector2 cpy() {
        return new Vector2(this);
    }

    public final float len() {
        float f = this.x;
        float f2 = this.y;
        return (float) Math.sqrt((f2 * f2) + (f * f));
    }

    public final float len2() {
        float f = this.x;
        float f2 = this.y;
        return (f2 * f2) + (f * f);
    }

    public final Vector2 lerp(Vector2 vector2, float f) {
        float f2 = 1.0f - f;
        this.x = (vector2.x * f) + (this.x * f2);
        this.y = (vector2.y * f) + (this.y * f2);
        return this;
    }

    public final Vector2 nor() {
        float fLen = len();
        if (fLen == 0.0f) {
            return this;
        }
        this.x /= fLen;
        this.y /= fLen;
        return this;
    }

    public final Vector2 rotate(float f) {
        return rotateRad(f * 0.017453292f);
    }

    public final Vector2 scl(float f) {
        this.x *= f;
        this.y *= f;
        return this;
    }

    public final Vector2 set(Vector2 vector2) {
        this.x = vector2.x;
        this.y = vector2.y;
        return this;
    }

    public final Vector2 setAngle(float f) {
        return setAngleRad(f * 0.017453292f);
    }

    public final Vector2 setAngleRad(float f) {
        set(len(), 0.0f);
        rotateRad(f);
        return this;
    }

    public final Vector2 sub(Vector2 vector2) {
        this.x -= vector2.x;
        this.y -= vector2.y;
        return this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Vector2 getX() {
            return Vector2.X;
        }

        public final Vector2 getY() {
            return Vector2.Y;
        }

        public final Vector2 getZero() {
            return Vector2.Zero;
        }

        private Companion() {
        }
    }

    public Vector2() {
    }

    public Vector2(Vector2 vector2) {
        set(vector2);
    }

    public final Vector2 set(float f, float f2) {
        this.x = f;
        this.y = f2;
        return this;
    }

    public final Vector2 add(float f, float f2) {
        this.x += f;
        this.y += f2;
        return this;
    }
}
