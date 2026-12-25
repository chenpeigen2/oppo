package com.oplus.systemui.aod.aodclock.off.clock;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class DialClockView extends View {
    public int mClockPosition;
    public final Context mContext;
    public final PaintFlagsDrawFilter mDrawFilter;
    public Drawable mDrawableCenter;
    public Drawable mDrawableHourHand;
    public Drawable mDrawableMinuteHand;
    public int mWidth;

    public DialClockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mClockPosition = -1;
        this.mContext = context;
        this.mDrawFilter = new PaintFlagsDrawFilter(0, 3);
        this.mWidth = Math.min(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels);
        setBackground(context.getDrawable(R.drawable.aod_clock_dial_bg_1));
    }

    public final void drawHourHand(Canvas canvas, float f) {
        canvas.save();
        float f2 = this.mWidth >> 1;
        canvas.rotate(f, f2, f2);
        if (this.mDrawableHourHand == null) {
            this.mDrawableHourHand = this.mContext.getDrawable(R.drawable.aod_clock_dial_hour_1);
        }
        int intrinsicWidth = this.mDrawableHourHand.getIntrinsicWidth();
        int intrinsicHeight = this.mDrawableHourHand.getIntrinsicHeight();
        Drawable drawable = this.mDrawableHourHand;
        int i = this.mWidth / 2;
        int i2 = intrinsicWidth / 2;
        int i3 = intrinsicHeight / 2;
        drawable.setBounds(i - i2, i - i3, i2 + i, i + i3);
        this.mDrawableHourHand.draw(canvas);
        canvas.restore();
    }

    public final void drawMinuteHand(Canvas canvas, float f) {
        canvas.save();
        float f2 = this.mWidth >> 1;
        canvas.rotate(f, f2, f2);
        if (this.mDrawableMinuteHand == null) {
            this.mDrawableMinuteHand = this.mContext.getDrawable(R.drawable.aod_clock_dial_minute_1);
        }
        int intrinsicWidth = this.mDrawableMinuteHand.getIntrinsicWidth();
        int intrinsicHeight = this.mDrawableMinuteHand.getIntrinsicHeight();
        Drawable drawable = this.mDrawableMinuteHand;
        int i = this.mWidth / 2;
        int i2 = intrinsicWidth / 2;
        int i3 = intrinsicHeight / 2;
        drawable.setBounds(i - i2, i - i3, i2 + i, i + i3);
        this.mDrawableMinuteHand.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.setDrawFilter(this.mDrawFilter);
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(10);
        int i2 = calendar.get(12);
        float f = (((i2 / 60.0f) + i) * 360.0f) / 12.0f;
        float f2 = i2 * 6;
        int i3 = this.mClockPosition;
        if (i3 == 0 || i3 == 4) {
            drawMinuteHand(canvas, f2);
            drawHourHand(canvas, f);
        } else {
            drawHourHand(canvas, f);
            drawMinuteHand(canvas, f2);
        }
        canvas.save();
        if (this.mDrawableCenter == null) {
            this.mDrawableCenter = this.mContext.getDrawable(R.drawable.aod_clock_dial_radius_1);
        }
        int intrinsicWidth = this.mDrawableCenter.getIntrinsicWidth();
        int intrinsicHeight = this.mDrawableCenter.getIntrinsicHeight();
        Drawable drawable = this.mDrawableCenter;
        int i4 = this.mWidth / 2;
        int i5 = intrinsicWidth / 2;
        int i6 = intrinsicHeight / 2;
        drawable.setBounds(i4 - i5, i4 - i6, i5 + i4, i4 + i6);
        this.mDrawableCenter.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(this.mWidth, View.MeasureSpec.getSize(i));
        this.mWidth = iMin;
        int iMin2 = Math.min(this.mWidth, View.MeasureSpec.getSize(i2));
        this.mWidth = iMin2;
        setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public DialClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DialClockView(Context context) {
        this(context, null);
    }
}
