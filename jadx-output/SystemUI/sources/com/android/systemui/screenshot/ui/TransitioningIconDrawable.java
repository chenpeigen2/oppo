package com.android.systemui.screenshot.ui;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransitioningIconDrawable extends Drawable {
    public int alpha;
    private ColorFilter colorFilter;
    private Drawable drawable;
    private Drawable enteringDrawable;
    private ColorStateList tint;
    public ValueAnimator transitionAnimator;

    public static final void access$onTransitionComplete(TransitioningIconDrawable transitioningIconDrawable) {
        transitioningIconDrawable.drawable = transitioningIconDrawable.enteringDrawable;
        transitioningIconDrawable.enteringDrawable = null;
        transitioningIconDrawable.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawScaledDrawable(drawable, canvas, this.transitionAnimator.isRunning() ? 1.0f - this.transitionAnimator.getAnimatedFraction() : 1.0f);
        }
        Drawable drawable2 = this.enteringDrawable;
        if (drawable2 != null) {
            drawScaledDrawable(drawable2, canvas, this.transitionAnimator.getAnimatedFraction());
        }
        if (this.transitionAnimator.isRunning()) {
            invalidateSelf();
        }
    }

    public final void drawScaledDrawable(Drawable drawable, Canvas canvas, float f) {
        drawable.setBounds(getBounds());
        canvas.save();
        canvas.scale(f, f, drawable.getIntrinsicWidth() / 2, drawable.getIntrinsicHeight() / 2);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.alpha;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        Drawable drawable2 = this.enteringDrawable;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        }
    }

    public final void setIcon(Drawable drawable) {
        if (!Objects.equals(this.drawable, drawable) || this.transitionAnimator.isRunning()) {
            if (drawable != null) {
                drawable.setColorFilter(this.colorFilter);
            }
            if (drawable != null) {
                drawable.setTintList(this.tint);
            }
            if (this.drawable == null) {
                this.drawable = drawable;
                invalidateSelf();
            } else {
                if (this.enteringDrawable != null) {
                    this.enteringDrawable = drawable;
                    return;
                }
                this.enteringDrawable = drawable;
                this.transitionAnimator.setCurrentFraction(0.0f);
                this.transitionAnimator.start();
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        }
        Drawable drawable2 = this.enteringDrawable;
        if (drawable2 != null) {
            drawable2.setTintList(colorStateList);
        }
        this.tint = colorStateList;
    }
}
