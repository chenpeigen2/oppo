package com.android.systemui.assist.ui;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EdgeLight {
    public int mColor;
    public float mLength;
    public float mStart;

    public float getCenter() {
        return (this.mLength / 2.0f) + this.mStart;
    }

    public int getColor() {
        return this.mColor;
    }

    public float getEnd() {
        return this.mStart + this.mLength;
    }

    public float getLength() {
        return this.mLength;
    }

    public float getStart() {
        return this.mStart;
    }

    public boolean setColor(int i) {
        boolean z = this.mColor != i;
        this.mColor = i;
        return z;
    }

    public final void setEndpoints(float f, float f2) {
        if (f > f2) {
            Log.e("EdgeLight", String.format("Endpoint must be >= start (add 1 if necessary). Got [%f, %f]", Float.valueOf(f), Float.valueOf(f2)));
        } else {
            this.mStart = f;
            this.mLength = f2 - f;
        }
    }

    public void setLength(float f) {
        this.mLength = f;
    }

    public void setStart(float f) {
        this.mStart = f;
    }
}
