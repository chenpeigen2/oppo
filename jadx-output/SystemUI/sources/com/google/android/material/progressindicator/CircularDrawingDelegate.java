package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.math.MathUtils;
import com.google.android.material.progressindicator.DrawingDelegate;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CircularDrawingDelegate extends DrawingDelegate {
    public float adjustedRadius;
    public float adjustedWavelength;
    public RectF arcBounds;
    public float cachedAmplitude;
    public float cachedRadius;
    public int cachedWavelength;
    public float displayedAmplitude;
    public float displayedCornerRadius;
    public float displayedTrackThickness;
    public boolean drawingDeterminateIndicator;
    public Pair endPoints;
    public float totalTrackLengthFraction;

    private int getSize() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.spec;
        return (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorInset * 2) + ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).indicatorSize;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void adjustCanvas(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        float fWidth = rect.width() / getPreferredWidth();
        float fHeight = rect.height() / getPreferredHeight();
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        float f2 = (circularProgressIndicatorSpec.indicatorSize / 2.0f) + circularProgressIndicatorSpec.indicatorInset;
        canvas.translate((f2 * fWidth) + rect.left, (f2 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (circularProgressIndicatorSpec.indicatorDirection != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        this.displayedTrackThickness = circularProgressIndicatorSpec.trackThickness * f;
        this.displayedCornerRadius = Math.min(r9 / 2, circularProgressIndicatorSpec.getTrackCornerRadiusInPx()) * f;
        this.displayedAmplitude = circularProgressIndicatorSpec.waveAmplitude * f;
        int i = circularProgressIndicatorSpec.indicatorSize;
        int i2 = circularProgressIndicatorSpec.trackThickness;
        float f4 = (i - i2) / 2.0f;
        this.adjustedRadius = f4;
        if (z || z2) {
            float f5 = ((1.0f - f) * i2) / 2.0f;
            if ((z && circularProgressIndicatorSpec.showAnimationBehavior == 2) || (z2 && circularProgressIndicatorSpec.hideAnimationBehavior == 1)) {
                this.adjustedRadius = f4 + f5;
            } else if ((z && circularProgressIndicatorSpec.showAnimationBehavior == 1) || (z2 && circularProgressIndicatorSpec.hideAnimationBehavior == 2)) {
                this.adjustedRadius = f4 - f5;
            }
        }
        if (z2 && circularProgressIndicatorSpec.hideAnimationBehavior == 3) {
            this.totalTrackLengthFraction = f;
        } else {
            this.totalTrackLengthFraction = 1.0f;
        }
    }

    public final void drawArc(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float f5;
        Canvas canvas2;
        float f6 = f2 >= f ? f2 - f : (f2 + 1.0f) - f;
        float f7 = f % 1.0f;
        if (f7 < 0.0f) {
            f7 += 1.0f;
        }
        if (this.totalTrackLengthFraction < 1.0f) {
            float f8 = f7 + f6;
            if (f8 > 1.0f) {
                drawArc(canvas, paint, f7, 1.0f, i, i2, 0, f3, f4, z);
                drawArc(canvas, paint, 1.0f, f8, i, 0, i3, f3, f4, z);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.displayedCornerRadius / this.adjustedRadius);
        float f9 = f6 - 0.99f;
        if (f9 >= 0.0f) {
            float f10 = ((f9 * degrees) / 180.0f) / 0.01f;
            f6 += f10;
            if (!z) {
                f7 -= f10 / 2.0f;
            }
        }
        float fLerp = MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, f7);
        float fLerp2 = MathUtils.lerp(0.0f, this.totalTrackLengthFraction, f6);
        float degrees2 = (float) Math.toDegrees(i2 / this.adjustedRadius);
        float degrees3 = ((fLerp2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i3 / this.adjustedRadius));
        float f11 = (fLerp * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.spec;
        boolean z2 = circularProgressIndicatorSpec.hasWavyEffect(this.drawingDeterminateIndicator) && z && f3 > 0.0f;
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.displayedTrackThickness);
        float f12 = this.displayedCornerRadius * 2.0f;
        float f13 = degrees * 2.0f;
        if (degrees3 < f13) {
            float f14 = degrees3 / f13;
            float f15 = (degrees * f14) + f11;
            DrawingDelegate.PathPoint pathPoint = new DrawingDelegate.PathPoint();
            if (z2) {
                float length = (this.activePathMeasure.getLength() * (f15 / 360.0f)) / 2.0f;
                float f16 = this.displayedAmplitude * f3;
                float f17 = this.adjustedRadius;
                if (f17 != this.cachedRadius || f16 != this.cachedAmplitude) {
                    this.cachedAmplitude = f16;
                    this.cachedRadius = f17;
                    invalidateCachedPaths();
                }
                this.activePathMeasure.getPosTan(length, pathPoint.posVec, pathPoint.tanVec);
            } else {
                pathPoint.rotate(f15 + 90.0f);
                pathPoint.moveAcross(-this.adjustedRadius);
            }
            paint.setStyle(Paint.Style.FILL);
            drawRoundedBlock(canvas, paint, pathPoint, f12, this.displayedTrackThickness, f14);
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(circularProgressIndicatorSpec.useStrokeCap() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f18 = f11 + degrees;
        float f19 = degrees3 - f13;
        ((DrawingDelegate.PathPoint) this.endPoints.first).reset();
        ((DrawingDelegate.PathPoint) this.endPoints.second).reset();
        if (z2) {
            PathMeasure pathMeasure = this.activePathMeasure;
            Path path = this.displayedActivePath;
            Pair pair = this.endPoints;
            float f20 = f18 / 360.0f;
            float f21 = f19 / 360.0f;
            float f22 = this.displayedAmplitude * f3;
            int i4 = this.drawingDeterminateIndicator ? circularProgressIndicatorSpec.wavelengthDeterminate : circularProgressIndicatorSpec.wavelengthIndeterminate;
            float f23 = this.adjustedRadius;
            if (f23 != this.cachedRadius || f22 != this.cachedAmplitude || i4 != this.cachedWavelength) {
                this.cachedAmplitude = f22;
                this.cachedWavelength = i4;
                this.cachedRadius = f23;
                invalidateCachedPaths();
            }
            path.rewind();
            float fClamp = androidx.core.math.MathUtils.clamp(f21, 0.0f, 1.0f);
            if (circularProgressIndicatorSpec.hasWavyEffect(this.drawingDeterminateIndicator)) {
                float f24 = f4 / ((float) ((this.adjustedRadius * 6.283185307179586d) / this.adjustedWavelength));
                f20 += f24;
                f5 = 0.0f - (f24 * 360.0f);
            } else {
                f5 = 0.0f;
            }
            float f25 = f20 % 1.0f;
            float length2 = (pathMeasure.getLength() * f25) / 2.0f;
            float length3 = (pathMeasure.getLength() * (f25 + fClamp)) / 2.0f;
            pathMeasure.getSegment(length2, length3, path, true);
            DrawingDelegate.PathPoint pathPoint2 = (DrawingDelegate.PathPoint) pair.first;
            pathPoint2.reset();
            pathMeasure.getPosTan(length2, pathPoint2.posVec, pathPoint2.tanVec);
            DrawingDelegate.PathPoint pathPoint3 = (DrawingDelegate.PathPoint) pair.second;
            pathPoint3.reset();
            pathMeasure.getPosTan(length3, pathPoint3.posVec, pathPoint3.tanVec);
            this.transform.reset();
            this.transform.setRotate(f5);
            pathPoint2.rotate(f5);
            pathPoint3.rotate(f5);
            path.transform(this.transform);
            canvas2 = canvas;
            canvas2.drawPath(this.displayedActivePath, paint);
        } else {
            ((DrawingDelegate.PathPoint) this.endPoints.first).rotate(f18 + 90.0f);
            ((DrawingDelegate.PathPoint) this.endPoints.first).moveAcross(-this.adjustedRadius);
            ((DrawingDelegate.PathPoint) this.endPoints.second).rotate(f18 + f19 + 90.0f);
            ((DrawingDelegate.PathPoint) this.endPoints.second).moveAcross(-this.adjustedRadius);
            RectF rectF = this.arcBounds;
            float f26 = this.adjustedRadius;
            float f27 = -f26;
            rectF.set(f27, f27, f26, f26);
            canvas.drawArc(this.arcBounds, f18, f19, false, paint);
            canvas2 = canvas;
        }
        if (circularProgressIndicatorSpec.useStrokeCap() || this.displayedCornerRadius <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        drawRoundedBlock(canvas2, paint, (DrawingDelegate.PathPoint) this.endPoints.first, f12, this.displayedTrackThickness, 1.0f);
        drawRoundedBlock(canvas, paint, (DrawingDelegate.PathPoint) this.endPoints.second, f12, this.displayedTrackThickness, 1.0f);
    }

    public final void drawRoundedBlock(Canvas canvas, Paint paint, DrawingDelegate.PathPoint pathPoint, float f, float f2, float f3) {
        float fMin = Math.min(f2, this.displayedTrackThickness);
        float f4 = f / 2.0f;
        float fMin2 = Math.min(f4, (this.displayedCornerRadius * fMin) / this.displayedTrackThickness);
        RectF rectF = new RectF((-f) / 2.0f, (-fMin) / 2.0f, f4, fMin / 2.0f);
        canvas.save();
        float[] fArr = pathPoint.posVec;
        canvas.translate(fArr[0], fArr[1]);
        canvas.rotate(DrawingDelegate.vectorToCanvasRotation(pathPoint.tanVec));
        canvas.scale(f3, f3);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void drawStopIndicator(int i, int i2, Canvas canvas, Paint paint) {
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void fillIndicator(Canvas canvas, Paint paint, DrawingDelegate.ActiveIndicator activeIndicator, int i) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(activeIndicator.color, i);
        canvas.save();
        canvas.rotate(activeIndicator.rotationDegree);
        this.drawingDeterminateIndicator = activeIndicator.isDeterminate;
        float f = activeIndicator.startFraction;
        float f2 = activeIndicator.endFraction;
        int i2 = activeIndicator.gapSize;
        drawArc(canvas, paint, f, f2, iCompositeARGBWithAlpha, i2, i2, activeIndicator.amplitudeFraction, activeIndicator.phaseFraction, true);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void fillTrack(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i, i2);
        this.drawingDeterminateIndicator = false;
        drawArc(canvas, paint, f, f2, iCompositeARGBWithAlpha, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        return getSize();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        return getSize();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void invalidateCachedPaths() {
        int i;
        this.cachedActivePath.rewind();
        this.cachedActivePath.moveTo(1.0f, 0.0f);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = 2;
            if (i3 >= 2) {
                break;
            }
            this.cachedActivePath.cubicTo(1.0f, 0.5522848f, 0.5522848f, 1.0f, 0.0f, 1.0f);
            this.cachedActivePath.cubicTo(-0.5522848f, 1.0f, -1.0f, 0.5522848f, -1.0f, 0.0f);
            this.cachedActivePath.cubicTo(-1.0f, -0.5522848f, -0.5522848f, -1.0f, 0.0f, -1.0f);
            this.cachedActivePath.cubicTo(0.5522848f, -1.0f, 1.0f, -0.5522848f, 1.0f, 0.0f);
            i3++;
        }
        this.transform.reset();
        Matrix matrix = this.transform;
        float f = this.adjustedRadius;
        matrix.setScale(f, f);
        this.cachedActivePath.transform(this.transform);
        if (((CircularProgressIndicatorSpec) this.spec).hasWavyEffect(this.drawingDeterminateIndicator)) {
            this.activePathMeasure.setPath(this.cachedActivePath, false);
            PathMeasure pathMeasure = this.activePathMeasure;
            Path path = this.cachedActivePath;
            float f2 = this.cachedAmplitude;
            path.rewind();
            float length = pathMeasure.getLength();
            float f3 = 2.0f;
            int iMax = Math.max(3, (int) ((length / (this.drawingDeterminateIndicator ? r2.wavelengthDeterminate : r2.wavelengthIndeterminate)) / 2.0f)) * 2;
            this.adjustedWavelength = length / iMax;
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < iMax; i4++) {
                DrawingDelegate.PathPoint pathPoint = new DrawingDelegate.PathPoint();
                float f4 = i4;
                pathMeasure.getPosTan(this.adjustedWavelength * f4, pathPoint.posVec, pathPoint.tanVec);
                DrawingDelegate.PathPoint pathPoint2 = new DrawingDelegate.PathPoint();
                float f5 = this.adjustedWavelength;
                pathMeasure.getPosTan((f5 / 2.0f) + (f4 * f5), pathPoint2.posVec, pathPoint2.tanVec);
                arrayList.add(pathPoint);
                pathPoint2.moveAcross(f2 * 2.0f);
                arrayList.add(pathPoint2);
            }
            arrayList.add((DrawingDelegate.PathPoint) arrayList.get(0));
            DrawingDelegate.PathPoint pathPoint3 = (DrawingDelegate.PathPoint) arrayList.get(0);
            float[] fArr = pathPoint3.posVec;
            path.moveTo(fArr[0], fArr[1]);
            int i5 = 1;
            while (i5 < arrayList.size()) {
                DrawingDelegate.PathPoint pathPoint4 = (DrawingDelegate.PathPoint) arrayList.get(i5);
                float f6 = (this.adjustedWavelength / f3) * 0.48f;
                float[] fArr2 = pathPoint3.posVec;
                float[] fArr3 = new float[i];
                System.arraycopy(fArr2, i2, fArr3, i2, i);
                System.arraycopy(pathPoint3.tanVec, i2, new float[i], i2, i);
                new Matrix();
                float[] fArr4 = pathPoint4.posVec;
                float[] fArr5 = new float[i];
                System.arraycopy(fArr4, i2, fArr5, i2, i);
                System.arraycopy(pathPoint4.tanVec, i2, new float[i], i2, i);
                new Matrix();
                float fAtan2 = (float) Math.atan2(r9[1], r9[i2]);
                double d = fArr3[i2];
                double d2 = f6;
                int i6 = i2;
                double d3 = fAtan2;
                fArr3[i6] = (float) ((Math.cos(d3) * d2) + d);
                fArr3[1] = (float) ((Math.sin(d3) * d2) + fArr3[1]);
                double d4 = -f6;
                double dAtan2 = (float) Math.atan2(r11[1], r11[i6]);
                fArr5[i6] = (float) ((Math.cos(dAtan2) * d4) + fArr5[i6]);
                float fSin = (float) ((Math.sin(dAtan2) * d4) + fArr5[1]);
                fArr5[1] = fSin;
                float f7 = fArr3[i6];
                float f8 = fArr3[1];
                float f9 = fArr5[i6];
                float[] fArr6 = pathPoint4.posVec;
                path.cubicTo(f7, f8, f9, fSin, fArr6[i6], fArr6[1]);
                i5++;
                pathPoint3 = pathPoint4;
                arrayList = arrayList;
                i2 = i6;
                i = 2;
                f3 = 2.0f;
            }
        }
        this.activePathMeasure.setPath(this.cachedActivePath, i2);
    }
}
