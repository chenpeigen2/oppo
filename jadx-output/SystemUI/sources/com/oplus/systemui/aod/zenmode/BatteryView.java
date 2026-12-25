package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryView extends View {
    public static final Companion Companion = new Companion();
    public float mBatteryLevel;
    public final float mHeadRadius;
    private RectF mHeadRectF;
    public final float mHeadWidth;
    private Paint mInlinePaint;
    public final float mInlineRadius;
    private RectF mInlineRectF;
    public final float mOutAndHeaderDistance;
    public final float mOutAndInDistance;
    public final float mOutlineHeight;
    private Paint mOutlinePaint;
    public final float mOutlineRadius;
    private RectF mOutlineRectF;
    public final float mOutlineStrokeWidth;
    public final float mOutlineWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public BatteryView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.mOutlineRectF = new RectF();
        this.mInlineRectF = new RectF();
        this.mHeadRectF = new RectF();
        this.mOutlinePaint = new Paint();
        this.mInlinePaint = new Paint();
        if (getResources() != null) {
            int color = getResources().getColor(R.color.zen_aod_battery_color);
            this.mOutlineRectF = new RectF();
            this.mInlineRectF = new RectF();
            this.mHeadRectF = new RectF();
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_outline_stroke_width);
            this.mOutlineStrokeWidth = dimensionPixelSize;
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_outline_height);
            this.mOutlineHeight = dimensionPixelSize2;
            float dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_outline_width);
            this.mOutlineWidth = dimensionPixelSize3;
            this.mOutlineRadius = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_outline_radius);
            this.mInlineRadius = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_inline_radius);
            this.mHeadRadius = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_head_radius);
            float dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_inline_outline_distance);
            this.mOutAndInDistance = dimensionPixelSize4;
            float dimensionPixelSize5 = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_outline_header_distance);
            this.mOutAndHeaderDistance = dimensionPixelSize5;
            float dimensionPixelSize6 = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_head_width);
            this.mHeadWidth = dimensionPixelSize6;
            float dimensionPixelSize7 = getResources().getDimensionPixelSize(R.dimen.zen_aod_battery_head_height);
            Paint paint = new Paint();
            this.mOutlinePaint = paint;
            paint.setAntiAlias(true);
            this.mOutlinePaint.setColor(color);
            this.mOutlinePaint.setStyle(Paint.Style.STROKE);
            this.mOutlinePaint.setStrokeWidth(dimensionPixelSize);
            Paint paint2 = new Paint();
            this.mInlinePaint = paint2;
            paint2.setAntiAlias(true);
            this.mInlinePaint.setColor(color);
            this.mInlinePaint.setStyle(Paint.Style.FILL);
            RectF rectF = this.mOutlineRectF;
            float f = dimensionPixelSize / 2.0f;
            rectF.left = f;
            rectF.top = f;
            rectF.right = dimensionPixelSize3 - f;
            rectF.bottom = dimensionPixelSize2 - f;
            RectF rectF2 = this.mInlineRectF;
            float f2 = dimensionPixelSize + dimensionPixelSize4;
            rectF2.left = f2;
            rectF2.top = f2;
            rectF2.bottom = (dimensionPixelSize2 - dimensionPixelSize) - dimensionPixelSize4;
            RectF rectF3 = this.mHeadRectF;
            float f3 = dimensionPixelSize3 + dimensionPixelSize5;
            rectF3.left = f3;
            float f4 = dimensionPixelSize2 / 2.0f;
            float f5 = dimensionPixelSize7 / 2.0f;
            rectF3.top = f4 - f5;
            rectF3.right = f3 + dimensionPixelSize6;
            rectF3.bottom = f5 + f4;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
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
        setMeasuredDimension((int) (this.mOutlineWidth + this.mOutAndHeaderDistance + this.mHeadWidth), (int) this.mOutlineHeight);
    }

    public final void setBatteryLevel(Integer num) {
        if (num != null) {
            this.mBatteryLevel = num.intValue();
            invalidate();
        }
    }

    public BatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ BatteryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public BatteryView(Context context) {
        this(context, null, 0, 6, null);
    }
}
