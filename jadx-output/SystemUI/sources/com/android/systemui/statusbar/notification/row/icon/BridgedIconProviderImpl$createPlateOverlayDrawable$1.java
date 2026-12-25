package com.android.systemui.statusbar.notification.row.icon;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BridgedIconProviderImpl$createPlateOverlayDrawable$1 extends Drawable {
    public Paint paint;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = new RectF(bounds);
        Path path = new Path();
        float fWidth = bounds.width() / 2.0f;
        float fCenterX = bounds.centerX();
        float f = fWidth / 3.0f;
        float fCenterY = bounds.centerY() + f;
        float fSqrt = (float) Math.sqrt((fWidth * fWidth) - (f * f));
        float degrees = (float) Math.toDegrees(Math.acos(f / fWidth));
        path.reset();
        path.moveTo(fCenterX - fSqrt, fCenterY);
        path.lineTo(fCenterX + fSqrt, fCenterY);
        path.arcTo(rectF, 90.0f - degrees, 2.0f * degrees, false);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.paint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
    }
}
