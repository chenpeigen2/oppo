package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DrawingDelegate {
    public final PathMeasure activePathMeasure;
    public final Path cachedActivePath;
    public final Path displayedActivePath;
    public final BaseProgressIndicatorSpec spec;
    public final Matrix transform;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActiveIndicator {
        public float amplitudeFraction = 1.0f;
        public int color;
        public float endFraction;
        public int gapSize;
        public boolean isDeterminate;
        public float phaseFraction;
        public float rotationDegree;
        public float startFraction;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PathPoint {
        public float[] posVec = new float[2];
        public float[] tanVec = {1.0f, 0.0f};
        public Matrix transform = new Matrix();

        public final void moveAcross(float f) {
            float[] fArr = this.tanVec;
            float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
            float[] fArr2 = this.posVec;
            double d = f;
            double d2 = fAtan2;
            fArr2[0] = (float) ((Math.cos(d2) * d) + fArr2[0]);
            fArr2[1] = (float) ((Math.sin(d2) * d) + fArr2[1]);
        }

        public final void reset() {
            Arrays.fill(this.posVec, 0.0f);
            float[] fArr = this.tanVec;
            Arrays.fill(fArr, 0.0f);
            fArr[0] = 1.0f;
            this.transform.reset();
        }

        public final void rotate(float f) {
            this.transform.reset();
            this.transform.setRotate(f);
            this.transform.mapPoints(this.posVec);
            this.transform.mapPoints(this.tanVec);
        }

        public final void scale(float f) {
            float[] fArr = this.posVec;
            fArr[0] = fArr[0] * 1.0f;
            fArr[1] = fArr[1] * f;
            float[] fArr2 = this.tanVec;
            fArr2[0] = fArr2[0] * 1.0f;
            fArr2[1] = fArr2[1] * f;
        }

        public final void translate(float f) {
            float[] fArr = this.posVec;
            fArr[0] = fArr[0] + f;
            fArr[1] = fArr[1] + 0.0f;
        }
    }

    public DrawingDelegate(BaseProgressIndicatorSpec baseProgressIndicatorSpec) {
        Path path = new Path();
        this.cachedActivePath = path;
        this.displayedActivePath = new Path();
        this.activePathMeasure = new PathMeasure(path, false);
        this.spec = baseProgressIndicatorSpec;
        this.transform = new Matrix();
    }

    public static float vectorToCanvasRotation(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    public abstract void adjustCanvas(Canvas canvas, Rect rect, float f, boolean z, boolean z2);

    public abstract void drawStopIndicator(int i, int i2, Canvas canvas, Paint paint);

    public abstract void fillIndicator(Canvas canvas, Paint paint, ActiveIndicator activeIndicator, int i);

    public abstract void fillTrack(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3);

    public abstract int getPreferredHeight();

    public abstract int getPreferredWidth();

    public abstract void invalidateCachedPaths();
}
