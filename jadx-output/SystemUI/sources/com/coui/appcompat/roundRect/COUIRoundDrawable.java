package com.coui.appcompat.roundRect;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIRoundDrawable extends Drawable {
    public COUIRoundDrawableState drawableState;
    public final Paint fillPaint;
    public Path fillPath;
    public boolean pathDirty;
    public final RectF rectF;
    public final Paint strokePaint;
    public Path strokePath;
    public PorterDuffColorFilter strokeTintFilter;
    public PorterDuffColorFilter tintFilter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class COUIRoundDrawableState extends Drawable.ConstantState {
        public int alpha;
        public ColorFilter colorFilter;
        public ColorStateList fillColor;
        public float radius;
        public ColorStateList tintList;
        public PorterDuff.Mode tintMode;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            COUIRoundDrawable cOUIRoundDrawable = new COUIRoundDrawable(this);
            cOUIRoundDrawable.pathDirty = true;
            return cOUIRoundDrawable;
        }
    }

    public COUIRoundDrawable(COUIRoundDrawableState cOUIRoundDrawableState) {
        Paint paint = new Paint(1);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        this.strokePaint = paint2;
        this.rectF = new RectF();
        this.fillPath = new Path();
        this.strokePath = new Path();
        this.drawableState = cOUIRoundDrawableState;
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.fillPaint.setColorFilter(this.tintFilter);
        int alpha = this.fillPaint.getAlpha();
        Paint paint = this.fillPaint;
        int i = this.drawableState.alpha;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.strokePaint;
        this.drawableState.getClass();
        paint2.setStrokeWidth(0.0f);
        this.strokePaint.setColorFilter(this.strokeTintFilter);
        int alpha2 = this.strokePaint.getAlpha();
        Paint paint3 = this.strokePaint;
        int i2 = this.drawableState.alpha;
        paint3.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        if (this.pathDirty) {
            Path path = this.strokePath;
            COUIShapePath.getRoundRectPath(path, getBoundsAsRectF(), this.drawableState.radius);
            this.strokePath = path;
            Path path2 = this.fillPath;
            COUIShapePath.getRoundRectPath(path2, getBoundsAsRectF(), this.drawableState.radius);
            this.fillPath = path2;
            this.pathDirty = false;
        }
        Paint paint4 = this.fillPaint;
        if ((paint4 != null && paint4.getColor() != 0) || this.tintFilter != null) {
            canvas.drawPath(this.fillPath, this.fillPaint);
        }
        Paint paint5 = this.strokePaint;
        if ((paint5 != null && paint5.getStrokeWidth() > 0.0f && this.strokePaint.getColor() != 0) || this.strokeTintFilter != null) {
            canvas.drawPath(this.strokePath, this.strokePaint);
        }
        this.fillPaint.setAlpha(alpha);
        this.strokePaint.setAlpha(alpha2);
    }

    public RectF getBoundsAsRectF() {
        this.rectF.set(getBounds());
        return this.rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    public ColorStateList getFillColor() {
        return this.drawableState.fillColor;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.pathDirty = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.drawableState.tintList;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.drawableState.getClass();
        this.drawableState.getClass();
        ColorStateList colorStateList2 = this.drawableState.fillColor;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        COUIRoundDrawableState cOUIRoundDrawableState = this.drawableState;
        COUIRoundDrawableState cOUIRoundDrawableState2 = new COUIRoundDrawableState();
        cOUIRoundDrawableState2.colorFilter = null;
        cOUIRoundDrawableState2.fillColor = null;
        cOUIRoundDrawableState2.tintList = null;
        cOUIRoundDrawableState2.tintMode = PorterDuff.Mode.SRC_IN;
        cOUIRoundDrawableState2.alpha = 255;
        cOUIRoundDrawableState2.colorFilter = cOUIRoundDrawableState.colorFilter;
        cOUIRoundDrawableState2.fillColor = cOUIRoundDrawableState.fillColor;
        cOUIRoundDrawableState2.tintList = cOUIRoundDrawableState.tintList;
        cOUIRoundDrawableState2.radius = cOUIRoundDrawableState.radius;
        this.drawableState = cOUIRoundDrawableState2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.pathDirty = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        if (this.drawableState.fillColor == null || color == (colorForState = this.drawableState.fillColor.getColorForState(iArr, (color = this.fillPaint.getColor())))) {
            z = false;
        } else {
            this.fillPaint.setColor(colorForState);
            z = true;
        }
        this.drawableState.getClass();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        COUIRoundDrawableState cOUIRoundDrawableState = this.drawableState;
        if (cOUIRoundDrawableState.alpha != i) {
            cOUIRoundDrawableState.alpha = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        COUIRoundDrawableState cOUIRoundDrawableState = this.drawableState;
        if (cOUIRoundDrawableState.colorFilter != colorFilter) {
            cOUIRoundDrawableState.colorFilter = colorFilter;
            invalidateSelf();
        }
    }

    public void setFillColor(ColorStateList colorStateList) {
        COUIRoundDrawableState cOUIRoundDrawableState = this.drawableState;
        if (cOUIRoundDrawableState.fillColor != colorStateList) {
            cOUIRoundDrawableState.fillColor = colorStateList;
            onStateChange(getState());
        }
    }

    public void setRadius(float f) {
        this.drawableState.radius = f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        COUIRoundDrawableState cOUIRoundDrawableState = this.drawableState;
        cOUIRoundDrawableState.tintList = colorStateList;
        PorterDuff.Mode mode = cOUIRoundDrawableState.tintMode;
        PorterDuffColorFilter porterDuffColorFilter = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        this.strokeTintFilter = porterDuffColorFilter;
        this.tintFilter = porterDuffColorFilter;
        this.pathDirty = false;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        COUIRoundDrawableState cOUIRoundDrawableState = this.drawableState;
        cOUIRoundDrawableState.tintMode = mode;
        ColorStateList colorStateList = cOUIRoundDrawableState.tintList;
        PorterDuffColorFilter porterDuffColorFilter = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        this.strokeTintFilter = porterDuffColorFilter;
        this.tintFilter = porterDuffColorFilter;
        this.pathDirty = false;
        super.invalidateSelf();
    }

    public void setFillColor(int i) {
        setFillColor(ColorStateList.valueOf(i));
    }

    public COUIRoundDrawable() {
        COUIRoundDrawableState cOUIRoundDrawableState = new COUIRoundDrawableState();
        cOUIRoundDrawableState.colorFilter = null;
        cOUIRoundDrawableState.fillColor = null;
        cOUIRoundDrawableState.tintList = null;
        cOUIRoundDrawableState.tintMode = PorterDuff.Mode.SRC_IN;
        cOUIRoundDrawableState.alpha = 255;
        this(cOUIRoundDrawableState);
    }
}
