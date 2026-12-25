package com.android.systemui;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HardwareBgDrawable extends LayerDrawable {
    public Drawable[] mLayers;
    public Paint mPaint;
    public int mPoint;
    public boolean mRotatedBackground;
    public boolean mRoundTop;

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.mPoint < 0 || this.mRotatedBackground) {
            this.mLayers[0].draw(canvas);
            return;
        }
        Rect bounds = getBounds();
        int i = bounds.top;
        int i2 = this.mPoint + i;
        int i3 = bounds.bottom;
        if (i2 > i3) {
            i2 = i3;
        }
        boolean z = this.mRoundTop;
        Drawable[] drawableArr = this.mLayers;
        if (z) {
            drawableArr[0].setBounds(bounds.left, i, bounds.right, i2);
        } else {
            drawableArr[1].setBounds(bounds.left, i2, bounds.right, i3);
        }
        boolean z2 = this.mRoundTop;
        Drawable[] drawableArr2 = this.mLayers;
        if (z2) {
            drawableArr2[1].draw(canvas);
            this.mLayers[0].draw(canvas);
        } else {
            drawableArr2[0].draw(canvas);
            this.mLayers[1].draw(canvas);
        }
    }

    public int getCutPoint() {
        return this.mPoint;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public void setCutPoint(int i) {
        this.mPoint = i;
        invalidateSelf();
    }

    public void setRotatedBackground(boolean z) {
        this.mRotatedBackground = z;
    }
}
