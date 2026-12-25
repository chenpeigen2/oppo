package com.android.systemui.keyboard.docking.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyboardDockingIndicationView extends View {
    private Paint paint;

    public KeyboardDockingIndicationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void draw(Paint paint) {
        this.paint = paint;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        if (canvas.isHardwareAccelerated() && (paint = this.paint) != null) {
            canvas.drawPaint(paint);
        }
    }
}
