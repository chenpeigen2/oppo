package com.android.wm.shell.shared.bubbles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import com.android.internal.R$color;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DropTargetView extends View {
    private float cornerRadius;
    private final RectF rect;
    private final Paint rectPaint;
    private final Paint strokePaint;

    public DropTargetView(Context context) {
        super(context);
        Paint paint = new Paint(1);
        int i = R$color.materialColorPrimaryFixed;
        paint.setColor(context.getColor(i));
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(89);
        this.rectPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(context.getColor(i));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dpToPx(2));
        this.strokePaint = paint2;
        this.rect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    private final float dpToPx(int i) {
        return TypedValue.applyDimension(1, i, getContext().getResources().getDisplayMetrics());
    }

    public final RectF getRect() {
        return new RectF(this.rect);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        RectF rectF = this.rect;
        float f = this.cornerRadius;
        canvas.drawRoundRect(rectF, f, f, this.rectPaint);
        RectF rectF2 = this.rect;
        float f2 = this.cornerRadius;
        canvas.drawRoundRect(rectF2, f2, f2, this.strokePaint);
        canvas.restore();
    }

    public final void update(RectF rectF, float f) {
        this.cornerRadius = f;
        this.rect.set(rectF);
        invalidate();
    }
}
