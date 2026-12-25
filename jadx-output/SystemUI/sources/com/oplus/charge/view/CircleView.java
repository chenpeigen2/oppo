package com.oplus.charge.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CircleView extends View {
    public boolean mIsTouchInsideCircle;

    public CircleView(Context context) {
        super(context);
        this.mIsTouchInsideCircle = false;
    }

    public float getCircleRadius() {
        return Math.min(getWidth() / 2.0f, getHeight() / 2.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        canvas.drawCircle(width, height, Math.min(width, height), new Paint());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        this.mIsTouchInsideCircle = ((float) Math.sqrt(Math.pow((double) (motionEvent.getY() - height), 2.0d) + Math.pow((double) (x - width), 2.0d))) <= Math.min(width, height);
        return super.onTouchEvent(motionEvent);
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mIsTouchInsideCircle = false;
    }

    public CircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mIsTouchInsideCircle = false;
    }

    public CircleView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mIsTouchInsideCircle = false;
    }
}
