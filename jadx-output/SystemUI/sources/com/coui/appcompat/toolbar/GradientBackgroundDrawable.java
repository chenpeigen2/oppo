package com.coui.appcompat.toolbar;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GradientBackgroundDrawable extends Drawable {
    private final float[] alphas;
    private final int baseColor;
    private LinearGradient mGradient;
    private final Paint mPaint = new Paint(1);
    private final float[] positions;

    public GradientBackgroundDrawable(int i, float[] fArr, float[] fArr2) {
        this.baseColor = i;
        this.positions = fArr;
        this.alphas = fArr2;
    }

    private final int applyAlphaToColor(int i, float f) {
        return (RangesKt___RangesKt.coerceIn((int) (f * 255.0f), 0, 255) << 24) | (i & 16777215);
    }

    private final void updateGradient(float f, float f2) {
        int length = this.positions.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = applyAlphaToColor(this.baseColor, this.alphas[i]);
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, f2, 0.0f, 0.0f, iArr, this.positions, Shader.TileMode.CLAMP);
        this.mGradient = linearGradient;
        this.mPaint.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        if (this.mGradient == null) {
            updateGradient(bounds.width(), bounds.height());
        }
        canvas.drawRect(bounds, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (rect.isEmpty()) {
            return;
        }
        updateGradient(rect.width(), rect.height());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i, 0, 255);
        if (this.mPaint.getAlpha() == iCoerceIn) {
            return;
        }
        this.mPaint.setAlpha(iCoerceIn);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }
}
