package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MonochromeIconFactory extends Drawable {
    public Bitmap mAlphaBitmap;
    public int mBitmapSize;
    public Paint mDrawPaint;
    public Canvas mFlatCanvas;
    public double mLuminanceDiff;
    public byte[] mPixels;
    public Rect mSrcRect;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawBitmap(this.mAlphaBitmap, this.mSrcRect, getBounds(), this.mDrawPaint);
    }

    public final void drawDrawable(Drawable drawable) {
        if (drawable != null) {
            int i = this.mBitmapSize;
            drawable.setBounds(0, 0, i, i);
            drawable.draw(this.mFlatCanvas);
        }
    }

    public double getLuminanceDiff() {
        return this.mLuminanceDiff;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mDrawPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mDrawPaint.setColorFilter(colorFilter);
    }
}
