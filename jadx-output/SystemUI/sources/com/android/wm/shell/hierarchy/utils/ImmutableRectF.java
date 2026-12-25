package com.android.wm.shell.hierarchy.utils;

import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ImmutableRectF extends RectF {
    public ImmutableRectF() {
    }

    @Override // android.graphics.RectF
    public void inset(float f, float f2) {
        throw new IllegalStateException("Not supported");
    }

    @Override // android.graphics.RectF
    public void offset(float f, float f2) {
        throw new IllegalStateException("Not supported");
    }

    @Override // android.graphics.RectF
    public void offsetTo(float f, float f2) {
        throw new IllegalStateException("Not supported");
    }

    @Override // android.graphics.RectF
    public void set(float f, float f2, float f3, float f4) {
        throw new IllegalStateException("Not supported");
    }

    @Override // android.graphics.RectF
    public void setEmpty() {
        throw new IllegalStateException("Not supported");
    }

    public ImmutableRectF(Rect rect) {
        super(rect);
    }

    public ImmutableRectF(RectF rectF) {
        super(rectF);
    }

    public ImmutableRectF(float f, float f2, float f3, float f4) {
        super(f, f2, f3, f4);
    }

    @Override // android.graphics.RectF
    public void set(RectF rectF) {
        throw new IllegalStateException("Not supported");
    }

    @Override // android.graphics.RectF
    public void set(Rect rect) {
        throw new IllegalStateException("Not supported");
    }
}
