package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.oplus.systemui.R$styleable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusFlashlightDashedArcView extends View {
    public static final Companion Companion = new Companion();
    public int arcColor;
    public float arcDotSpacing;
    private ArcGeometry arcGeometry;
    public float arcStrokeWidth;
    private final Paint paint;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusFlashlightDashedArcView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setDither(true);
        this.paint = paint;
        this.arcStrokeWidth = TypedValue.applyDimension(1, 1.5f, getResources().getDisplayMetrics());
        this.arcColor = -1;
        this.arcDotSpacing = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.OplusFlashlightDashedArcView);
            try {
                this.arcStrokeWidth = typedArrayObtainStyledAttributes.getDimension(2, this.arcStrokeWidth);
                this.arcColor = typedArrayObtainStyledAttributes.getColor(0, this.arcColor);
                this.arcDotSpacing = typedArrayObtainStyledAttributes.getDimension(1, this.arcDotSpacing);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        paint.setColor(this.arcColor);
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public boolean isArcGeometryValid(ArcGeometry arcGeometry) {
        return Math.abs(arcGeometry.getCenterX()) <= Float.MAX_VALUE && Math.abs(arcGeometry.getCenterY()) <= Float.MAX_VALUE && arcGeometry.getRadius() > 0.0f && arcGeometry.getSweepRadians() > 0.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArcGeometry arcGeometry = this.arcGeometry;
        if (arcGeometry != null && isArcGeometryValid(arcGeometry)) {
            float sweepRadians = arcGeometry.getSweepRadians() - ((this.arcStrokeWidth / arcGeometry.getRadius()) * 2.0f);
            if (sweepRadians <= 0.0f) {
                return;
            }
            float radius = (arcGeometry.getRadius() * sweepRadians) - (this.arcStrokeWidth * 2.0f);
            if (radius <= 0.0f) {
                return;
            }
            float f = this.arcDotSpacing;
            int iMax = 2;
            if (radius > 0.0f) {
                if (f < 1.0f) {
                    f = 1.0f;
                }
                iMax = Math.max(2, ((int) (radius / f)) + 1);
            }
            float radius2 = radius / arcGeometry.getRadius();
            float f2 = 4.712389f - (radius2 * 0.5f);
            float f3 = this.arcStrokeWidth * 0.5f;
            for (int i = 0; i < iMax; i++) {
                double d = ((iMax == 1 ? 0.5f : i / (iMax - 1)) * radius2) + f2;
                canvas.drawCircle((arcGeometry.getRadius() * ((float) Math.cos(d))) + arcGeometry.getCenterX(), (arcGeometry.getRadius() * ((float) Math.sin(d))) + arcGeometry.getCenterY(), f3, this.paint);
            }
        }
    }

    public final void setArcColor(int i) {
        this.arcColor = i;
        this.paint.setColor(i);
        invalidate();
    }

    public final void setArcDotSpacing(float f) {
        this.arcDotSpacing = f;
        invalidate();
    }

    public final void setArcGeometry(ArcGeometry arcGeometry) {
        this.arcGeometry = arcGeometry;
        invalidate();
    }

    public final void setArcStrokeWidth(float f) {
        this.arcStrokeWidth = f;
        this.paint.setColor(this.arcColor);
        invalidate();
    }

    public OplusFlashlightDashedArcView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusFlashlightDashedArcView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusFlashlightDashedArcView(Context context) {
        this(context, null, 0, 6, null);
    }
}
