package com.oplus.physicsengine.common;

import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Vector {
    public float mX;
    public float mY;

    public Vector(float f, float f2) {
        this.mX = f;
        this.mY = f2;
    }

    public final void addLocal(Vector vector) {
        this.mX += vector.mX;
        this.mY += vector.mY;
    }

    public final void mulLocal(float f) {
        this.mX *= f;
        this.mY *= f;
    }

    public final Vector set(Vector vector) {
        this.mX = vector.mX;
        this.mY = vector.mY;
        return this;
    }

    public final void setZero() {
        this.mX = 0.0f;
        this.mY = 0.0f;
    }

    public final void subLocal(Vector vector) {
        this.mX -= vector.mX;
        this.mY -= vector.mY;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.mX);
        sb.append(",");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.mY, ")", sb);
    }

    public Vector() {
        this(0.0f, 0.0f);
    }

    public final Vector set(float f) {
        this.mX = f;
        this.mY = f;
        return this;
    }
}
