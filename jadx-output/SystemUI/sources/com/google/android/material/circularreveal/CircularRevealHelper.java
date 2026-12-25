package com.google.android.material.circularreveal;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.math.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CircularRevealHelper {
    public final CircularRevealWidget delegate;
    public Drawable overlayDrawable;
    public CircularRevealWidget.RevealInfo revealInfo;
    public final Paint scrimPaint;
    public final View view;

    /* JADX WARN: Multi-variable type inference failed */
    public CircularRevealHelper(CircularRevealWidget circularRevealWidget) {
        this.delegate = circularRevealWidget;
        View view = (View) circularRevealWidget;
        this.view = view;
        view.setWillNotDraw(false);
        new Path();
        new Paint(7);
        Paint paint = new Paint(1);
        this.scrimPaint = paint;
        paint.setColor(0);
    }

    public final void draw(Canvas canvas) {
        Canvas canvas2;
        CircularRevealWidget.RevealInfo revealInfo = this.revealInfo;
        boolean z = revealInfo == null || revealInfo.radius == Float.MAX_VALUE;
        CircularRevealWidget circularRevealWidget = this.delegate;
        if (z) {
            canvas2 = canvas;
            circularRevealWidget.actualDraw(canvas2);
            if (Color.alpha(this.scrimPaint.getColor()) != 0) {
                canvas2.drawRect(0.0f, 0.0f, this.view.getWidth(), this.view.getHeight(), this.scrimPaint);
            }
        } else {
            circularRevealWidget.actualDraw(canvas);
            if (Color.alpha(this.scrimPaint.getColor()) != 0) {
                canvas.drawRect(0.0f, 0.0f, this.view.getWidth(), this.view.getHeight(), this.scrimPaint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
        }
        Drawable drawable = this.overlayDrawable;
        if (drawable == null || this.revealInfo == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = this.revealInfo.centerX - (bounds.width() / 2.0f);
        float fHeight = this.revealInfo.centerY - (bounds.height() / 2.0f);
        canvas2.translate(fWidth, fHeight);
        this.overlayDrawable.draw(canvas2);
        canvas2.translate(-fWidth, -fHeight);
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.overlayDrawable;
    }

    public int getCircularRevealScrimColor() {
        return this.scrimPaint.getColor();
    }

    public CircularRevealWidget.RevealInfo getRevealInfo() {
        CircularRevealWidget.RevealInfo revealInfo = this.revealInfo;
        if (revealInfo == null) {
            return null;
        }
        CircularRevealWidget.RevealInfo revealInfo2 = new CircularRevealWidget.RevealInfo(revealInfo);
        if (revealInfo2.radius == Float.MAX_VALUE) {
            revealInfo2.radius = MathUtils.distanceToFurthestCorner(revealInfo2.centerX, revealInfo2.centerY, this.view.getWidth(), this.view.getHeight());
        }
        return revealInfo2;
    }

    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.overlayDrawable = drawable;
        this.view.invalidate();
    }

    public void setCircularRevealScrimColor(int i) {
        this.scrimPaint.setColor(i);
        this.view.invalidate();
    }

    public void setRevealInfo(CircularRevealWidget.RevealInfo revealInfo) {
        if (revealInfo == null) {
            this.revealInfo = null;
        } else {
            CircularRevealWidget.RevealInfo revealInfo2 = this.revealInfo;
            if (revealInfo2 == null) {
                this.revealInfo = new CircularRevealWidget.RevealInfo(revealInfo);
            } else {
                revealInfo2.set(revealInfo);
            }
            if (revealInfo.radius + 1.0E-4f >= MathUtils.distanceToFurthestCorner(revealInfo.centerX, revealInfo.centerY, this.view.getWidth(), this.view.getHeight())) {
                this.revealInfo.radius = Float.MAX_VALUE;
            }
        }
        this.view.invalidate();
    }
}
