package com.google.android.material.shape;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.invoke.VarHandle;
import java.util.BitSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShapeAppearancePathProvider {
    public final ShapePath[] cornerPaths = new ShapePath[4];
    public final Matrix[] cornerTransforms = new Matrix[4];
    public final Matrix[] edgeTransforms = new Matrix[4];
    public final PointF pointF = new PointF();
    public final Path overlappedEdgePath = new Path();
    public final Path boundsPath = new Path();
    public final ShapePath shapePath = new ShapePath();
    public final float[] scratch = new float[2];
    public final float[] scratch2 = new float[2];
    public final Path edgePath = new Path();
    public final Path cornerPath = new Path();
    public boolean edgeIntersectionCheckEnabled = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Lazy {
        public static final ShapeAppearancePathProvider INSTANCE = new ShapeAppearancePathProvider();
    }

    public ShapeAppearancePathProvider() {
        for (int i = 0; i < 4; i++) {
            this.cornerPaths[i] = new ShapePath();
            this.cornerTransforms[i] = new Matrix();
            this.edgeTransforms[i] = new Matrix();
        }
    }

    public static ShapeAppearancePathProvider getInstance() {
        return Lazy.INSTANCE;
    }

    private void setEdgePathAndTransform(int i) {
        ShapePath[] shapePathArr = this.cornerPaths;
        float endX = shapePathArr[i].getEndX();
        float[] fArr = this.scratch;
        fArr[0] = endX;
        fArr[1] = shapePathArr[i].getEndY();
        this.cornerTransforms[i].mapPoints(fArr);
        this.edgeTransforms[i].reset();
        this.edgeTransforms[i].setTranslate(fArr[0], fArr[1]);
        this.edgeTransforms[i].preRotate(((i + 1) % 4) * 90);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public final void calculatePath(ShapeAppearanceModel shapeAppearanceModel, float[] fArr, float f, RectF rectF, MaterialShapeDrawable.AnonymousClass1 anonymousClass1, Path path) {
        ShapePath[] shapePathArr;
        int i;
        char c;
        EdgeTreatment bottomEdge;
        boolean z;
        CornerSize topRightCornerSize;
        path.rewind();
        this.overlappedEdgePath.rewind();
        this.boundsPath.rewind();
        this.boundsPath.addRect(rectF, Path.Direction.CW);
        ?? r5 = 0;
        int i2 = 0;
        while (true) {
            shapePathArr = this.cornerPaths;
            if (i2 >= 4) {
                break;
            }
            if (fArr == null) {
                topRightCornerSize = i2 != 1 ? i2 != 2 ? i2 != 3 ? shapeAppearanceModel.getTopRightCornerSize() : shapeAppearanceModel.getTopLeftCornerSize() : shapeAppearanceModel.getBottomLeftCornerSize() : shapeAppearanceModel.getBottomRightCornerSize();
            } else {
                float f2 = fArr[i2];
                ClampedCornerSize clampedCornerSize = new ClampedCornerSize();
                clampedCornerSize.target = f2;
                VarHandle.storeStoreFence();
                topRightCornerSize = clampedCornerSize;
            }
            CornerTreatment topRightCorner = i2 != 1 ? i2 != 2 ? i2 != 3 ? shapeAppearanceModel.getTopRightCorner() : shapeAppearanceModel.getTopLeftCorner() : shapeAppearanceModel.getBottomLeftCorner() : shapeAppearanceModel.getBottomRightCorner();
            ShapePath shapePath = shapePathArr[i2];
            topRightCorner.getClass();
            topRightCorner.getCornerPath(shapePath, f, topRightCornerSize.getCornerSize(rectF));
            int i3 = i2 + 1;
            float f3 = (i3 % 4) * 90;
            this.cornerTransforms[i2].reset();
            PointF pointF = this.pointF;
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            Matrix matrix = this.cornerTransforms[i2];
            PointF pointF2 = this.pointF;
            matrix.setTranslate(pointF2.x, pointF2.y);
            this.cornerTransforms[i2].preRotate(f3);
            setEdgePathAndTransform(i2);
            i2 = i3;
        }
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            float startX = shapePathArr[i4].getStartX();
            float[] fArr2 = this.scratch;
            fArr2[r5] = startX;
            fArr2[1] = shapePathArr[i4].getStartY();
            this.cornerTransforms[i4].mapPoints(fArr2);
            if (i4 == 0) {
                path.moveTo(fArr2[r5], fArr2[1]);
            } else {
                path.lineTo(fArr2[r5], fArr2[1]);
            }
            shapePathArr[i4].applyToPath(this.cornerTransforms[i4], path);
            if (anonymousClass1 != null) {
                ShapePath shapePath2 = shapePathArr[i4];
                Matrix matrix2 = this.cornerTransforms[i4];
                MaterialShapeDrawable materialShapeDrawable = anonymousClass1.this$0;
                BitSet bitSet = materialShapeDrawable.containsIncompatibleShadowOp;
                shapePath2.getClass();
                bitSet.set(i4, (boolean) r5);
                materialShapeDrawable.cornerShadowOperation[i4] = shapePath2.createShadowCompatOperation(matrix2);
            }
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            fArr2[r5] = shapePathArr[i4].getEndX();
            fArr2[1] = shapePathArr[i4].getEndY();
            this.cornerTransforms[i4].mapPoints(fArr2);
            float startX2 = shapePathArr[i6].getStartX();
            float[] fArr3 = this.scratch2;
            fArr3[r5] = startX2;
            fArr3[1] = shapePathArr[i6].getStartY();
            this.cornerTransforms[i6].mapPoints(fArr3);
            float fMax = Math.max(((float) Math.hypot(fArr2[r5] - fArr3[r5], fArr2[1] - fArr3[1])) - 0.001f, 0.0f);
            ShapePath shapePath3 = shapePathArr[i4];
            fArr2[r5] = shapePath3.endX;
            fArr2[1] = shapePath3.endY;
            this.cornerTransforms[i4].mapPoints(fArr2);
            float fAbs = (i4 == 1 || i4 == 3) ? Math.abs(rectF.centerX() - fArr2[r5]) : Math.abs(rectF.centerY() - fArr2[1]);
            boolean z2 = r5;
            ShapePath shapePath4 = this.shapePath;
            shapePath4.reset(0.0f, 0.0f, 270.0f, 0.0f);
            if (i4 == 1) {
                c = 3;
                bottomEdge = shapeAppearanceModel.getBottomEdge();
            } else if (i4 != 2) {
                c = 3;
                bottomEdge = i4 != 3 ? shapeAppearanceModel.getRightEdge() : shapeAppearanceModel.getTopEdge();
            } else {
                c = 3;
                bottomEdge = shapeAppearanceModel.getLeftEdge();
            }
            EdgeTreatment edgeTreatment = bottomEdge;
            edgeTreatment.getEdgePath(fMax, fAbs, f, shapePath4);
            this.edgePath.reset();
            shapePath4.applyToPath(this.edgeTransforms[i4], this.edgePath);
            if (this.edgeIntersectionCheckEnabled && (edgeTreatment.forceIntersection() || pathOverlapsCorner(this.edgePath, i4) || pathOverlapsCorner(this.edgePath, i6))) {
                Path path2 = this.edgePath;
                path2.op(path2, this.boundsPath, Path.Op.DIFFERENCE);
                fArr2[z2 ? 1 : 0] = shapePath4.getStartX();
                fArr2[1] = shapePath4.getStartY();
                this.edgeTransforms[i4].mapPoints(fArr2);
                this.overlappedEdgePath.moveTo(fArr2[z2 ? 1 : 0], fArr2[1]);
                shapePath4.applyToPath(this.edgeTransforms[i4], this.overlappedEdgePath);
            } else {
                shapePath4.applyToPath(this.edgeTransforms[i4], path);
            }
            if (anonymousClass1 != null) {
                Matrix matrix3 = this.edgeTransforms[i4];
                MaterialShapeDrawable materialShapeDrawable2 = anonymousClass1.this$0;
                z = z2 ? 1 : 0;
                materialShapeDrawable2.containsIncompatibleShadowOp.set(i4 + 4, z);
                materialShapeDrawable2.edgeShadowOperation[i4] = shapePath4.createShadowCompatOperation(matrix3);
            } else {
                z = z2 ? 1 : 0;
            }
            i4 = i5;
            r5 = z;
        }
        path.close();
        this.overlappedEdgePath.close();
        if (this.overlappedEdgePath.isEmpty()) {
            return;
        }
        path.op(this.overlappedEdgePath, Path.Op.UNION);
    }

    public final boolean pathOverlapsCorner(Path path, int i) {
        this.cornerPath.reset();
        this.cornerPaths[i].applyToPath(this.cornerTransforms[i], this.cornerPath);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.cornerPath.computeBounds(rectF, true);
        path.op(this.cornerPath, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public void setEdgeIntersectionCheckEnable(boolean z) {
        this.edgeIntersectionCheckEnabled = z;
    }
}
