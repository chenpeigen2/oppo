package com.android.systemui.battery.unified;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.android.systemui.battery.unified.BatteryLayersDrawable;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryFillDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    public int batteryLevel;
    private final Paint clearPaint;
    public int fillColor;
    public float fillInsetAmount;
    private final Paint fillPaint;
    private final RectF fillRectNotScaled;
    private final Path framePath;
    public float hScale = 1.0f;
    public float leftInsetNotScaled;
    public float rightInsetNotScaled;
    private final Matrix scaleMatrix;
    private final RectF scaledFillRect;
    public float scaledLeftOffset;
    private final Path scaledPath;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatteryFillDrawable(Path path) {
        this.framePath = path;
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, 1.0f);
        this.scaleMatrix = matrix;
        this.scaledPath = new Path();
        this.scaledFillRect = new RectF();
        this.fillRectNotScaled = new RectF();
        this.fillInsetAmount = -1.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setBlendMode(BlendMode.CLEAR);
        this.clearPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(this.fillColor);
        this.fillPaint = paint2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iRoundToInt;
        if (this.batteryLevel == 0) {
            return;
        }
        canvas.saveLayer(null, null);
        if (getLayoutDirection() == 1) {
            canvas.scale(-1.0f, 1.0f, getBounds().width() / 2.0f, getBounds().height() / 2.0f);
        }
        if (this.batteryLevel == 100) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = MathKt.roundToInt((float) Math.floor((1.0f - (r0 / 100.0f)) * this.scaledFillRect.width()));
        }
        canvas.clipOutRect(this.scaledLeftOffset, getBounds().top, this.scaledLeftOffset + iRoundToInt, getBounds().height());
        canvas.clipPath(this.scaledPath);
        canvas.drawRect(this.scaledFillRect, this.fillPaint);
        canvas.drawPath(this.scaledPath, this.clearPaint);
        canvas.restore();
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final float getFillInsetAmount() {
        return this.fillInsetAmount;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f = rect.right;
        BatteryLayersDrawable.Companion companion = BatteryLayersDrawable.Companion;
        this.hScale = f / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportWidth();
        boolean zIsEmpty = rect.isEmpty();
        Matrix matrix = this.scaleMatrix;
        if (zIsEmpty) {
            matrix.setScale(1.0f, 1.0f);
        } else {
            matrix.setScale(rect.right / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportWidth(), rect.bottom / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportHeight());
        }
        updateScale();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public final void setBatteryLevel(int i) {
        this.batteryLevel = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.clearPaint.setColorFilter(colorFilter);
        this.fillPaint.setColorFilter(colorFilter);
    }

    public final void setFillColor(int i) {
        this.fillColor = i;
        this.fillPaint.setColor(i);
        invalidateSelf();
    }

    public final void setFillInsetAmount(float f) {
        if (this.fillInsetAmount == f) {
            return;
        }
        this.fillInsetAmount = f;
        float f2 = 3.5f + f;
        this.leftInsetNotScaled = f2;
        this.rightInsetNotScaled = f + 1.5f;
        RectF rectF = this.fillRectNotScaled;
        BatteryLayersDrawable.Companion companion = BatteryLayersDrawable.Companion;
        rectF.set(f2, 0.0f, ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportWidth() - this.rightInsetNotScaled, ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportHeight());
        updateScale();
        invalidateSelf();
    }

    public final void updateScale() {
        this.framePath.transform(this.scaleMatrix, this.scaledPath);
        this.scaleMatrix.mapRect(this.scaledFillRect, this.fillRectNotScaled);
        float f = this.leftInsetNotScaled;
        float f2 = this.hScale;
        this.scaledLeftOffset = f * f2;
        this.clearPaint.setStrokeWidth(((2.0f * this.fillInsetAmount) + 1.5f) * f2);
    }
}
