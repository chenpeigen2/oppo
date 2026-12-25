package com.android.launcher3.icons;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ShadowGenerator {
    public final BlurMaskFilter mDefaultBlurMaskFilter;
    public final int mIconSize;
    public final Paint mBlurPaint = new Paint(3);
    public final Paint mDrawPaint = new Paint(3);

    public ShadowGenerator(int i) {
        this.mIconSize = i;
        this.mDefaultBlurMaskFilter = new BlurMaskFilter(i * 0.035f, BlurMaskFilter.Blur.NORMAL);
    }

    public final void addPathShadow(Canvas canvas, Path path) {
        this.mDrawPaint.setMaskFilter(this.mDefaultBlurMaskFilter);
        this.mDrawPaint.setAlpha(25);
        canvas.drawPath(path, this.mDrawPaint);
        int iSave = canvas.save();
        this.mDrawPaint.setAlpha(7);
        canvas.translate(0.0f, this.mIconSize * 0.020833334f);
        canvas.drawPath(path, this.mDrawPaint);
        canvas.restoreToCount(iSave);
        this.mDrawPaint.setMaskFilter(null);
    }
}
