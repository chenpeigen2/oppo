package com.android.systemui.surfaceeffects.view.loadingeffect;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LoadingEffectView extends View {
    private BlendMode blendMode;
    private Paint paint;

    public LoadingEffectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.blendMode = BlendMode.SRC_OVER;
    }

    public final void draw(Paint paint) {
        this.paint = paint;
        paint.getClass();
        paint.setBlendMode(this.blendMode);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint;
        if (canvas.isHardwareAccelerated() && (paint = this.paint) != null) {
            canvas.drawPaint(paint);
        }
    }

    public final void setBlendMode(BlendMode blendMode) {
        this.blendMode = blendMode;
    }
}
