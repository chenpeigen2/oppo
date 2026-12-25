package com.oplus.systemui.qs.widget;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CircleDrawable extends BitmapDrawable {
    private final Paint drawPaint;

    public CircleDrawable(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
        Paint paint = new Paint();
        this.drawPaint = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmap, tileMode, tileMode));
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int width = getBitmap().getWidth();
        int height = getBitmap().getHeight();
        int i = width / 2;
        int i2 = height / 2;
        int iMin = Math.min(i, i2);
        int i3 = iMin + iMin;
        if (width <= i3) {
            i = iMin;
        }
        if (height <= i3) {
            i2 = iMin;
        }
        canvas.drawCircle(i, i2, iMin, this.drawPaint);
    }
}
