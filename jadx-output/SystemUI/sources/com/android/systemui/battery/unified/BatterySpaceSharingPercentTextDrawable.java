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
public final class BatterySpaceSharingPercentTextDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    public int numberOfCharacters;
    private String percentText;
    private final Paint textPaint;
    public float verticalNudge;
    public float hScale = 1.0f;
    public float vScale = 1.0f;
    public int batteryLevel = 88;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatterySpaceSharingPercentTextDrawable(Typeface typeface) {
        String strValueOf = String.valueOf(88);
        this.percentText = strValueOf;
        this.numberOfCharacters = strValueOf.length();
        Paint paint = new Paint();
        paint.setTextSize(10.0f);
        paint.setTypeface(typeface);
        this.textPaint = paint;
    }

    private final void setNumberOfCharacters(int i) {
        if (this.numberOfCharacters != i) {
            this.numberOfCharacters = i;
            updateFontSize();
        }
    }

    private final void setPercentText(String str) {
        this.percentText = str;
        setNumberOfCharacters(str.length());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z = getLayoutDirection() == 1;
        float textSize = ((this.textPaint.getTextSize() + (this.vScale * 10.0f)) / 2.0f) - (this.verticalNudge * this.vScale);
        canvas.drawText(this.percentText, ((z ? 2.0f : 4.0f) * this.hScale) + (((this.hScale * 12.0f) - this.textPaint.measureText(this.percentText)) / 2.0f), (this.vScale * 2.0f) + textSize, this.textPaint);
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
        float f = rect.right;
        BatteryLayersDrawable.Companion companion = BatteryLayersDrawable.Companion;
        this.hScale = f / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportWidth();
        this.vScale = rect.bottom / ((BatteryLayersDrawable$Companion$Metrics$1) companion.getMetrics()).getViewportHeight();
        updateFontSize();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public final void setBatteryLevel(int i) {
        this.batteryLevel = i;
        setPercentText(String.valueOf(i));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.textPaint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        this.textPaint.setColor(i);
        super.setTint(i);
    }

    public final void updateFontSize() {
        if (this.numberOfCharacters == 3) {
            this.verticalNudge = 1.0f;
            this.textPaint.setTextSize(this.hScale * 6.0f);
        } else {
            this.verticalNudge = 1.25f;
            this.textPaint.setTextSize(this.hScale * 9.0f);
        }
    }
}
