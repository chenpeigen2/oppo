package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CircleProgressView extends View {
    public static final Companion Companion = new Companion();
    public final int mCircleBgColor;
    public final int mCircleColor;
    public final float mCircleStrokeWidth;
    private Context mContext;
    private final Paint mPaint;
    public float mProgress;
    private final RectF mRectF;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CircleProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mRectF = new RectF();
        this.mContext = context;
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleProgressView);
            this.mCircleBgColor = typedArrayObtainStyledAttributes.getColor(0, context.getColor(R.color.aod_focus_circle_bg));
            this.mCircleColor = typedArrayObtainStyledAttributes.getColor(1, -1);
            this.mCircleStrokeWidth = typedArrayObtainStyledAttributes.getDimension(2, ZenAodUtils.dip2pixel(context, 2.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        paint.setDither(true);
        paint.setFlags(1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.mCircleStrokeWidth);
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int i = width < height ? width : height;
        float f = this.mCircleStrokeWidth / 2.0f;
        RectF rectF = this.mRectF;
        rectF.top = (height - i) + f;
        rectF.bottom = (height + i) - f;
        rectF.left = (width - i) + f;
        rectF.right = (width + i) - f;
        this.mPaint.setColor(this.mCircleBgColor);
        canvas.drawCircle(width, height, i - f, this.mPaint);
        this.mPaint.setColor(this.mCircleColor);
        canvas.drawArc(this.mRectF, -90.0f, this.mProgress * 360.0f, false, this.mPaint);
    }

    public final void setProgress(float f) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.mProgress = f;
        invalidate();
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ CircleProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public CircleProgressView(Context context) {
        this(context, null, 0, 6, null);
    }
}
