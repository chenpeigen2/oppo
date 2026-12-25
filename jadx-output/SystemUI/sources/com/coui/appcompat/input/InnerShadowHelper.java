package com.coui.appcompat.input;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InnerShadowHelper {
    public final List mShadowLayerPaints = new ArrayList();
    public final List mShadowLayerPaths = new ArrayList();
    public final int mViewHeight;
    public final int mViewWidth;

    public InnerShadowHelper(int i, int i2) {
        this.mViewWidth = i;
        this.mViewHeight = i2;
    }

    public final void addInnerShadowLayer(float f, float f2, int i, float f3, Path path) {
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f3);
        paint.setShadowLayer(f, 0.0f, f2, i);
        this.mShadowLayerPaints.add(paint);
        this.mShadowLayerPaths.add(path);
    }

    public final Bitmap createInnerShadowBitmap() {
        int i;
        int i2 = this.mViewWidth;
        if (i2 <= 0 || (i = this.mViewHeight) <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        for (int i3 = 0; i3 < ((ArrayList) this.mShadowLayerPaths).size(); i3++) {
            if (((ArrayList) this.mShadowLayerPaths).get(i3) != null && ((ArrayList) this.mShadowLayerPaints).get(i3) != null) {
                canvas.clipPath((Path) ((ArrayList) this.mShadowLayerPaths).get(i3));
                canvas.drawPath((Path) ((ArrayList) this.mShadowLayerPaths).get(i3), (Paint) ((ArrayList) this.mShadowLayerPaints).get(i3));
            }
        }
        canvas.restoreToCount(iSaveLayer);
        return bitmapCreateBitmap;
    }
}
