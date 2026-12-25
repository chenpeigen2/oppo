package com.android.systemui.battery.unified;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.android.systemui.battery.unified.BatteryLayersDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BatteryPercentTextOnlyDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    private final Paint textPaint;
    public float hScale = 1.0f;
    public float vScale = 1.0f;
    public int batteryLevel = 100;
    private String percentText = String.valueOf(100);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatteryPercentTextOnlyDrawable(Typeface typeface) {
        Paint paint = new Paint();
        paint.setTextSize(10.0f);
        paint.setTypeface(typeface);
        this.textPaint = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawText(this.percentText, ((getLayoutDirection() == 1 ? 2.0f : 4.0f) * this.hScale) + (((this.hScale * 18.0f) - this.textPaint.measureText(this.percentText)) / 2.0f), (this.vScale * 2.0f) + (((this.textPaint.getTextSize() + (this.vScale * 10.0f)) / 2.0f) - (this.vScale * 1.5f)), this.textPaint);
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f = rect.bottom;
        BatteryLayersDrawable.Companion companion = BatteryLayersDrawable.Companion;
        this.vScale = f / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportHeight();
        this.hScale = rect.right / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportWidth();
        this.textPaint.setTextSize(this.vScale * 10.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public final void setBatteryLevel(int i) {
        this.batteryLevel = i;
        this.percentText = String.valueOf(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        this.textPaint.setColor(i);
        super.setTint(i);
    }
}
