package com.google.android.setupdesign;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.graphics.shapes.CornerRounding;
import androidx.graphics.shapes.RoundedPolygon;
import androidx.graphics.shapes.ShapesKt;
import androidx.graphics.shapes.Shapes_androidKt;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToolTipBlobDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    public double alignmentAngleDeg;
    private final Path basePath;
    public float blobScale;
    public float cutoutCx;
    public float cutoutCy;
    public float cutoutRadius;
    private final Path drawPath;
    private final Lazy paint$delegate;
    private final RoundedPolygon shape;
    private final RectF shapeBounds;
    private final Matrix transformMatrix;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ToolTipBlobDrawable() {
        RoundedPolygon roundedPolygonStar$default = ShapesKt.star$default(RoundedPolygon.Companion, 12, 1.0f, 0.8f, new CornerRounding(0.5f, 0.0f), null, null, 0.0f, 240);
        Matrix matrix = new Matrix();
        matrix.setRotate(-90.0f);
        RoundedPolygon roundedPolygonTransformed = Shapes_androidKt.transformed(roundedPolygonStar$default, matrix);
        this.shape = roundedPolygonTransformed;
        Path path = Shapes_androidKt.toPath(roundedPolygonTransformed, new Path());
        this.basePath = path;
        this.drawPath = new Path();
        RectF rectF = new RectF();
        this.shapeBounds = rectF;
        this.transformMatrix = new Matrix();
        this.paint$delegate = LazyKt__LazyJVMKt.lazy(new ToolTipBlobDrawable$$ExternalSyntheticLambda0());
        path.computeBounds(rectF, true);
    }

    private final Paint getPaint() {
        return (Paint) this.paint$delegate.getValue();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.drawPath.isEmpty()) {
            return;
        }
        canvas.drawPath(this.drawPath, getPaint());
    }

    public final double getAlignmentAngleDeg() {
        return this.alignmentAngleDeg;
    }

    public final float getBlobScale() {
        return this.blobScale;
    }

    public final float getCutoutCx() {
        return this.cutoutCx;
    }

    public final float getCutoutCy() {
        return this.cutoutCy;
    }

    public final float getCutoutRadius() {
        return this.cutoutRadius;
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        updatePathTransform(rect);
    }

    public final void setAlignmentAngleDeg(double d) {
        this.alignmentAngleDeg = d;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        getPaint().setAlpha(i);
        invalidateSelf();
    }

    public final void setBlobScale(float f) {
        this.blobScale = f;
        updatePathTransform(getBounds());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        getPaint().setColorFilter(colorFilter);
        invalidateSelf();
    }

    public final void setCutoutCx(float f) {
        this.cutoutCx = f;
    }

    public final void setCutoutCy(float f) {
        this.cutoutCy = f;
    }

    public final void setCutoutRadius(float f) {
        this.cutoutRadius = f;
        updatePathTransform(getBounds());
        invalidateSelf();
    }

    public final void updatePathTransform(Rect rect) {
        if (rect.isEmpty() || this.shapeBounds.isEmpty()) {
            this.drawPath.reset();
            return;
        }
        RectF rectF = new RectF(rect);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        if (fWidth < fHeight) {
            fWidth = fHeight;
        }
        float fWidth2 = this.shapeBounds.width();
        float fHeight2 = this.shapeBounds.height();
        if (fWidth2 < fHeight2) {
            fWidth2 = fHeight2;
        }
        float f = fWidth / fWidth2;
        this.transformMatrix.reset();
        this.transformMatrix.postTranslate(-this.shapeBounds.centerX(), -this.shapeBounds.centerY());
        this.transformMatrix.postScale(f, f);
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        this.transformMatrix.postTranslate(fCenterX, fCenterY);
        double radians = Math.toRadians(this.alignmentAngleDeg);
        double d = fWidth / 2.0f;
        float fSin = fCenterX + ((float) (Math.sin(radians) * d));
        float fCos = fCenterY - ((float) (Math.cos(radians) * d));
        Matrix matrix = this.transformMatrix;
        float f2 = this.blobScale;
        matrix.postScale(f2, f2, fSin, fCos);
        this.basePath.transform(this.transformMatrix, this.drawPath);
        if (this.cutoutRadius > 0.0f) {
            Path path = new Path();
            path.addCircle(this.cutoutCx, this.cutoutCy, this.cutoutRadius, Path.Direction.CW);
            this.drawPath.op(path, Path.Op.DIFFERENCE);
        }
    }
}
