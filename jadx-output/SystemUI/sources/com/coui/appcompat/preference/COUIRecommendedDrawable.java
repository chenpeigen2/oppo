package com.coui.appcompat.preference;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.coui.appcompat.roundRect.COUIRoundRectUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.google.android.material.shape.MaterialShapeDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIRecommendedDrawable extends MaterialShapeDrawable {
    public Paint mPaint;
    public Path mPath;
    public float mRadius;

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.mPath.reset();
        COUIRoundRectUtil cOUIRoundRectUtil = COUIRoundRectUtil.getInstance();
        Rect bounds = getBounds();
        float f = this.mRadius;
        cOUIRoundRectUtil.getClass();
        RectF rectF = new RectF(bounds);
        Path path = cOUIRoundRectUtil.mPath;
        COUIShapePath.getRoundRectPath(path, rectF, f);
        this.mPath = path;
        canvas.drawPath(path, this.mPaint);
    }
}
