package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DotRenderer {
    public static Bitmap sCachedShadowBitmap;
    public Paint mCirclePaint;
    public float mCircleRadius;
    public float mDrawnRadius;
    public Bitmap mShadowBitmap;
    public RectF mShadowDrawRect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DrawParams {
        public Rect iconBounds;
        public boolean leftAlign;
        public int mDotColor;
        public float scale;
        public IconShapeInfo shapeInfo;

        public PointF getDotPosition() {
            boolean z = this.leftAlign;
            IconShapeInfo iconShapeInfo = this.shapeInfo;
            return z ? iconShapeInfo.leftCornerPosition : iconShapeInfo.rightCornerPosition;
        }

        public void setDotColor(int i) {
            this.mDotColor = i;
            if (Color.luminance(i) < 0.7f) {
                double[] dArr = new double[3];
                ColorUtils.colorToLAB(dArr, i);
                this.mDotColor = ColorUtils.LABToColor(dArr[1], dArr[2]);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconShapeInfo extends Record {
        public static final IconShapeInfo DEFAULT;
        public static final IconShapeInfo DEFAULT_NORMALIZED;
        public final PointF leftCornerPosition;
        public final PointF rightCornerPosition;

        static {
            IconShape iconShape = IconShape.EMPTY;
            Path path = iconShape.path;
            float f = iconShape.pathSize;
            PointF pointFM5141$$Nest$smgetPathPoint = DotRenderer.m5141$$Nest$smgetPathPoint(path, f, -1.0f);
            PointF pointFM5141$$Nest$smgetPathPoint2 = DotRenderer.m5141$$Nest$smgetPathPoint(path, f, 1.0f);
            DEFAULT = new IconShapeInfo(pointFM5141$$Nest$smgetPathPoint, pointFM5141$$Nest$smgetPathPoint2);
            float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
            DEFAULT_NORMALIZED = new IconShapeInfo(new PointF(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(pointFM5141$$Nest$smgetPathPoint.x, 0.5f, f2, 0.5f), DrawerArrowDrawable$$ExternalSyntheticOutline0.m(pointFM5141$$Nest$smgetPathPoint.y, 0.5f, f2, 0.5f)), new PointF(DrawerArrowDrawable$$ExternalSyntheticOutline0.m(pointFM5141$$Nest$smgetPathPoint2.x, 0.5f, f2, 0.5f), DrawerArrowDrawable$$ExternalSyntheticOutline0.m(pointFM5141$$Nest$smgetPathPoint2.y, 0.5f, f2, 0.5f)));
        }

        public IconShapeInfo(PointF pointF, PointF pointF2) {
            this.leftCornerPosition = pointF;
            this.rightCornerPosition = pointF2;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            if (!(obj instanceof IconShapeInfo)) {
                return false;
            }
            IconShapeInfo iconShapeInfo = (IconShapeInfo) obj;
            return this.leftCornerPosition.equals(iconShapeInfo.leftCornerPosition) && this.rightCornerPosition.equals(iconShapeInfo.rightCornerPosition);
        }

        @Override // java.lang.Record
        public final int hashCode() {
            PointF pointF = this.leftCornerPosition;
            PointF pointF2 = this.rightCornerPosition;
            return pointF2.hashCode() + (pointF.hashCode() * 31);
        }

        @Override // java.lang.Record
        public final String toString() {
            Object[] objArr = {this.leftCornerPosition, this.rightCornerPosition};
            String[] strArrSplit = "leftCornerPosition;rightCornerPosition".length() == 0 ? new String[0] : "leftCornerPosition;rightCornerPosition".split(";");
            StringBuilder sb = new StringBuilder();
            sb.append(IconShapeInfo.class.getSimpleName());
            sb.append("[");
            for (int i = 0; i < strArrSplit.length; i++) {
                sb.append(strArrSplit[i]);
                sb.append("=");
                sb.append(objArr[i]);
                if (i != strArrSplit.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    /* renamed from: -$$Nest$smgetPathPoint, reason: not valid java name */
    public static PointF m5141$$Nest$smgetPathPoint(Path path, float f, float f2) {
        float f3 = f / 2.0f;
        float f4 = (f2 * f3) + f3;
        Path path2 = new Path();
        path2.moveTo(f3, f3);
        path2.lineTo((f2 * 1.0f) + f4, 0.0f);
        path2.lineTo(f4, -1.0f);
        path2.close();
        path2.op(path, Path.Op.INTERSECT);
        float[] fArr = new float[2];
        new PathMeasure(path2, false).getPosTan(0.0f, fArr, null);
        return new PointF(fArr[0] / f, fArr[1] / f);
    }
}
