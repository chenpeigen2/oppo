package com.oplus.systemui.aod.aodclock.off.battery;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class BatteryView extends View {
    public float mBatteryLevel;
    public final Paint mDrawIconPaint;
    public final float mHeadRadius;
    public final RectF mHeadRectF;
    public final float mHeadWidth;
    public final Paint mInlinePaint;
    public final float mInlineRadius;
    public final RectF mInlineRectF;
    public final float mOutAndInDistance;
    public final float mOutlineHeight;
    public final Paint mOutlinePaint;
    public final float mOutlineRadius;
    public final RectF mOutlineRectF;
    public final float mOutlineStrokeWidth;
    public final float mOutlineWidth;
    public int mPaintColor;

    public BatteryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AodClockHelper aodClockHelper = AodClockHelper.getInstance();
        Context context2 = getContext();
        aodClockHelper.getClass();
        this.mPaintColor = AodClockHelper.getTextColorForLockScreen(context2);
        RectF rectF = new RectF();
        this.mOutlineRectF = rectF;
        RectF rectF2 = new RectF();
        this.mInlineRectF = rectF2;
        RectF rectF3 = new RectF();
        this.mHeadRectF = rectF3;
        float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.aod_battery_outline_stroke_width);
        this.mOutlineStrokeWidth = dimensionPixelSize;
        float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.aod_battery_outline_height);
        this.mOutlineHeight = dimensionPixelSize2;
        float dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.aod_battery_outline_width);
        this.mOutlineWidth = dimensionPixelSize3;
        this.mOutlineRadius = getResources().getDimensionPixelSize(R.dimen.aod_battery_outline_radius);
        this.mInlineRadius = getResources().getDimensionPixelSize(R.dimen.aod_battery_inline_radius);
        this.mHeadRadius = getResources().getDimensionPixelSize(R.dimen.aod_battery_head_radius);
        float dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.aod_battery_inline_outline_distance);
        this.mOutAndInDistance = dimensionPixelSize4;
        float dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.aod_battery_head_width);
        this.mHeadWidth = dimensionPixelSize5;
        float dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.aod_battery_head_height);
        Paint paint = new Paint();
        this.mOutlinePaint = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.mPaintColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimensionPixelSize);
        Paint paint2 = new Paint();
        this.mInlinePaint = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(this.mPaintColor);
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.mDrawIconPaint = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(this.mPaintColor);
        float f = dimensionPixelSize / 2.0f;
        rectF.left = f;
        rectF.top = f;
        float f2 = dimensionPixelSize3 - f;
        rectF.right = f2;
        rectF.bottom = dimensionPixelSize2 - f;
        float f3 = dimensionPixelSize + dimensionPixelSize4;
        rectF2.left = f3;
        rectF2.top = f3;
        rectF2.bottom = (dimensionPixelSize2 - dimensionPixelSize) - dimensionPixelSize4;
        rectF3.left = f2;
        float f4 = dimensionPixelSize2 / 2.0f;
        float f5 = dimensionPixelSize6 / 2.0f;
        rectF3.top = f4 - f5;
        rectF3.right = (dimensionPixelSize3 + dimensionPixelSize5) - f;
        rectF3.bottom = f5 + f4;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.mOutlineRectF;
        float f = this.mOutlineRadius;
        canvas.drawRoundRect(rectF, f, f, this.mOutlinePaint);
        RectF rectF2 = this.mInlineRectF;
        float f2 = this.mOutlineStrokeWidth;
        float f3 = this.mOutAndInDistance;
        rectF2.right = ((this.mBatteryLevel / 100.0f) * (this.mOutlineWidth - ((f2 + f3) * 2.0f))) + f2 + f3;
        float f4 = this.mInlineRadius;
        canvas.drawRoundRect(rectF2, f4, f4, this.mInlinePaint);
        RectF rectF3 = this.mHeadRectF;
        float f5 = this.mHeadRadius;
        canvas.drawRoundRect(rectF3, f5, f5, this.mInlinePaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension((int) (this.mOutlineWidth + this.mHeadWidth), (int) this.mOutlineHeight);
    }

    public void setBatteryColor(int i) {
        this.mPaintColor = i;
        this.mOutlinePaint.setColor(i);
        this.mInlinePaint.setColor(i);
        this.mDrawIconPaint.setColor(i);
        invalidate();
    }

    public void setBatteryLevel(int i) {
        this.mBatteryLevel = i;
        invalidate();
    }

    public BatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BatteryView(Context context) {
        this(context, null);
    }
}
