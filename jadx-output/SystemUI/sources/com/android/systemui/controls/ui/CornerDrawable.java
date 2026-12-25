package com.android.systemui.controls.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CornerDrawable extends DrawableWrapper {
    public final float cornerRadius;
    private final Path path;
    private final Drawable wrapped;

    public CornerDrawable(Drawable drawable, float f) {
        super(drawable);
        this.wrapped = drawable;
        this.cornerRadius = f;
        Path path = new Path();
        this.path = path;
        RectF rectF = new RectF(getBounds());
        path.reset();
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.clipPath(this.path);
        super.draw(canvas);
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final Path getPath() {
        return this.path;
    }

    public final Drawable getWrapped() {
        return this.wrapped;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        RectF rectF = new RectF(i, i2, i3, i4);
        this.path.reset();
        Path path = this.path;
        float f = this.cornerRadius;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        super.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        RectF rectF = new RectF(rect);
        this.path.reset();
        Path path = this.path;
        float f = this.cornerRadius;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        super.setBounds(rect);
    }
}
