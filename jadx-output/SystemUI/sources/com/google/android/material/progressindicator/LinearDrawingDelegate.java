package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import androidx.core.math.MathUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.progressindicator.DrawingDelegate;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LinearDrawingDelegate extends DrawingDelegate {
    public float adjustedWavelength;
    public int cachedWavelength;
    public float displayedAmplitude;
    public float displayedCornerRadius;
    public float displayedInnerCornerRadius;
    public float displayedTrackThickness;
    public boolean drawingDeterminateIndicator;
    public Pair endPoints;
    public float totalTrackLengthFraction;
    public float trackLength;

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void adjustCanvas(Canvas canvas, Rect rect, float f, boolean z, boolean z2) {
        if (this.trackLength != rect.width()) {
            this.trackLength = rect.width();
            invalidateCachedPaths();
        }
        float preferredHeight = getPreferredHeight();
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - preferredHeight) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        if (linearProgressIndicatorSpec.drawHorizontallyInverse) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f2 = this.trackLength / 2.0f;
        float f3 = preferredHeight / 2.0f;
        canvas.clipRect(-f2, -f3, f2, f3);
        this.displayedTrackThickness = linearProgressIndicatorSpec.trackThickness * f;
        this.displayedCornerRadius = Math.min(r0 / 2, linearProgressIndicatorSpec.getTrackCornerRadiusInPx()) * f;
        this.displayedAmplitude = linearProgressIndicatorSpec.waveAmplitude * f;
        this.displayedInnerCornerRadius = Math.min(linearProgressIndicatorSpec.trackThickness / 2.0f, linearProgressIndicatorSpec.getTrackInnerCornerRadiusInPx()) * f;
        if (z || z2) {
            if ((z && linearProgressIndicatorSpec.showAnimationBehavior == 2) || (z2 && linearProgressIndicatorSpec.hideAnimationBehavior == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z || (z2 && linearProgressIndicatorSpec.hideAnimationBehavior != 3)) {
                canvas.translate(0.0f, ((1.0f - f) * linearProgressIndicatorSpec.trackThickness) / 2.0f);
            }
        }
        if (z2 && linearProgressIndicatorSpec.hideAnimationBehavior == 3) {
            this.totalTrackLengthFraction = f;
        } else {
            this.totalTrackLengthFraction = 1.0f;
        }
    }

    public final void drawLine(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3, float f3, float f4, boolean z) {
        float fLerp;
        float fLerp2;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec;
        int i4;
        float f5;
        Canvas canvas2;
        float fClamp = MathUtils.clamp(f, 0.0f, 1.0f);
        float fClamp2 = MathUtils.clamp(f2, 0.0f, 1.0f);
        float fLerp3 = com.google.android.material.math.MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, fClamp);
        float fLerp4 = com.google.android.material.math.MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, fClamp2);
        int iClamp = (int) ((MathUtils.clamp(fLerp3, 0.0f, 0.01f) * i2) / 0.01f);
        int iClamp2 = (int) (((1.0f - MathUtils.clamp(fLerp4, 0.99f, 1.0f)) * i3) / 0.01f);
        float f6 = this.trackLength;
        int i5 = (int) ((fLerp3 * f6) + iClamp);
        int i6 = (int) ((fLerp4 * f6) - iClamp2);
        float f7 = this.displayedCornerRadius;
        float f8 = this.displayedInnerCornerRadius;
        if (f7 != f8) {
            float fMax = Math.max(f7, f8);
            float f9 = this.trackLength;
            float f10 = fMax / f9;
            fLerp = com.google.android.material.math.MathUtils.lerp(this.displayedCornerRadius, this.displayedInnerCornerRadius, MathUtils.clamp(i5 / f9, 0.0f, f10) / f10);
            float f11 = this.displayedCornerRadius;
            float f12 = this.displayedInnerCornerRadius;
            float f13 = this.trackLength;
            fLerp2 = com.google.android.material.math.MathUtils.lerp(f11, f12, MathUtils.clamp((f13 - i6) / f13, 0.0f, f10) / f10);
        } else {
            fLerp = f7;
            fLerp2 = fLerp;
        }
        float f14 = (-this.trackLength) / 2.0f;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec2 = (LinearProgressIndicatorSpec) this.spec;
        boolean z2 = linearProgressIndicatorSpec2.hasWavyEffect(this.drawingDeterminateIndicator) && z && f3 > 0.0f;
        if (i5 <= i6) {
            float f15 = i5 + fLerp;
            float f16 = i6 - fLerp2;
            float f17 = fLerp * 2.0f;
            float f18 = fLerp2 * 2.0f;
            paint.setColor(i);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.displayedTrackThickness);
            ((DrawingDelegate.PathPoint) this.endPoints.first).reset();
            ((DrawingDelegate.PathPoint) this.endPoints.second).reset();
            ((DrawingDelegate.PathPoint) this.endPoints.first).translate(f15 + f14);
            ((DrawingDelegate.PathPoint) this.endPoints.second).translate(f14 + f16);
            if (i5 == 0 && f16 + fLerp2 < f15 + fLerp) {
                Pair pair = this.endPoints;
                DrawingDelegate.PathPoint pathPoint = (DrawingDelegate.PathPoint) pair.first;
                float f19 = this.displayedTrackThickness;
                drawRoundedBlock(canvas, paint, pathPoint, f17, f19, fLerp, (DrawingDelegate.PathPoint) pair.second, f18, f19, fLerp2, true);
                return;
            }
            if (f15 - fLerp > f16 - fLerp2) {
                Pair pair2 = this.endPoints;
                DrawingDelegate.PathPoint pathPoint2 = (DrawingDelegate.PathPoint) pair2.second;
                float f20 = this.displayedTrackThickness;
                drawRoundedBlock(canvas, paint, pathPoint2, f18, f20, fLerp2, (DrawingDelegate.PathPoint) pair2.first, f17, f20, fLerp, false);
                return;
            }
            float f21 = fLerp2;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(linearProgressIndicatorSpec2.useStrokeCap() ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            if (z2) {
                PathMeasure pathMeasure = this.activePathMeasure;
                Path path = this.displayedActivePath;
                Pair pair3 = this.endPoints;
                float f22 = this.trackLength;
                float f23 = f15 / f22;
                float f24 = f16 / f22;
                if (this.drawingDeterminateIndicator) {
                    linearProgressIndicatorSpec = linearProgressIndicatorSpec2;
                    i4 = linearProgressIndicatorSpec.wavelengthDeterminate;
                } else {
                    linearProgressIndicatorSpec = linearProgressIndicatorSpec2;
                    i4 = linearProgressIndicatorSpec.wavelengthIndeterminate;
                }
                if (i4 != this.cachedWavelength) {
                    this.cachedWavelength = i4;
                    invalidateCachedPaths();
                }
                path.rewind();
                float f25 = (-this.trackLength) / 2.0f;
                boolean zHasWavyEffect = linearProgressIndicatorSpec.hasWavyEffect(this.drawingDeterminateIndicator);
                if (zHasWavyEffect) {
                    float f26 = this.trackLength;
                    float f27 = this.adjustedWavelength;
                    float f28 = f26 / f27;
                    float f29 = f4 / f28;
                    float f30 = f28 / (f28 + 1.0f);
                    f23 = (f23 + f29) * f30;
                    f24 = (f24 + f29) * f30;
                    f25 -= f4 * f27;
                }
                float length = pathMeasure.getLength() * f23;
                float length2 = pathMeasure.getLength() * f24;
                pathMeasure.getSegment(length, length2, path, true);
                DrawingDelegate.PathPoint pathPoint3 = (DrawingDelegate.PathPoint) pair3.first;
                pathPoint3.reset();
                f5 = f17;
                pathMeasure.getPosTan(length, pathPoint3.posVec, pathPoint3.tanVec);
                DrawingDelegate.PathPoint pathPoint4 = (DrawingDelegate.PathPoint) pair3.second;
                pathPoint4.reset();
                pathMeasure.getPosTan(length2, pathPoint4.posVec, pathPoint4.tanVec);
                this.transform.reset();
                this.transform.setTranslate(f25, 0.0f);
                pathPoint3.translate(f25);
                pathPoint4.translate(f25);
                if (zHasWavyEffect) {
                    float f31 = this.displayedAmplitude * f3;
                    this.transform.postScale(1.0f, f31);
                    pathPoint3.scale(f31);
                    pathPoint4.scale(f31);
                }
                path.transform(this.transform);
                canvas2 = canvas;
                canvas2.drawPath(this.displayedActivePath, paint);
            } else {
                Pair pair4 = this.endPoints;
                float[] fArr = ((DrawingDelegate.PathPoint) pair4.first).posVec;
                float f32 = fArr[0];
                float f33 = fArr[1];
                float[] fArr2 = ((DrawingDelegate.PathPoint) pair4.second).posVec;
                canvas.drawLine(f32, f33, fArr2[0], fArr2[1], paint);
                canvas2 = canvas;
                linearProgressIndicatorSpec = linearProgressIndicatorSpec2;
                f5 = f17;
            }
            if (linearProgressIndicatorSpec.useStrokeCap()) {
                return;
            }
            if (f15 > 0.0f && fLerp > 0.0f) {
                drawRoundedBlock(canvas2, paint, (DrawingDelegate.PathPoint) this.endPoints.first, f5, this.displayedTrackThickness, fLerp, null, 0.0f, 0.0f, 0.0f, false);
            }
            if (f16 >= this.trackLength || f21 <= 0.0f) {
                return;
            }
            drawRoundedBlock(canvas, paint, (DrawingDelegate.PathPoint) this.endPoints.second, f18, this.displayedTrackThickness, f21, null, 0.0f, 0.0f, 0.0f, false);
        }
    }

    public final void drawRoundedBlock(Canvas canvas, Paint paint, DrawingDelegate.PathPoint pathPoint, float f, float f2, float f3, DrawingDelegate.PathPoint pathPoint2, float f4, float f5, float f6, boolean z) {
        float f7;
        float f8;
        float fMin = Math.min(f2, this.displayedTrackThickness);
        float f9 = (-f) / 2.0f;
        float f10 = (-fMin) / 2.0f;
        float f11 = f / 2.0f;
        float f12 = fMin / 2.0f;
        RectF rectF = new RectF(f9, f10, f11, f12);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pathPoint2 != null) {
            float[] fArr = pathPoint2.tanVec;
            float[] fArr2 = pathPoint2.posVec;
            float fMin2 = Math.min(f5, this.displayedTrackThickness);
            float fMin3 = Math.min(f4 / 2.0f, (f6 * fMin2) / this.displayedTrackThickness);
            RectF rectF2 = new RectF();
            if (z) {
                float f13 = (fArr2[0] - fMin3) - (pathPoint.posVec[0] - f3);
                if (f13 > 0.0f) {
                    pathPoint2.translate((-f13) / 2.0f);
                    f8 = f4 + f13;
                } else {
                    f8 = f4;
                }
                rectF2.set(0.0f, f10, f11, f12);
            } else {
                float f14 = (fArr2[0] + fMin3) - (pathPoint.posVec[0] + f3);
                if (f14 < 0.0f) {
                    pathPoint2.translate((-f14) / 2.0f);
                    f7 = f4 - f14;
                } else {
                    f7 = f4;
                }
                rectF2.set(f9, f10, 0.0f, f12);
                f8 = f7;
            }
            RectF rectF3 = new RectF((-f8) / 2.0f, (-fMin2) / 2.0f, f8 / 2.0f, fMin2 / 2.0f);
            canvas.translate(fArr2[0], fArr2[1]);
            canvas.rotate(DrawingDelegate.vectorToCanvasRotation(fArr));
            Path path = new Path();
            path.addRoundRect(rectF3, fMin3, fMin3, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.rotate(-DrawingDelegate.vectorToCanvasRotation(fArr));
            canvas.translate(-fArr2[0], -fArr2[1]);
            float[] fArr3 = pathPoint.posVec;
            canvas.translate(fArr3[0], fArr3[1]);
            canvas.rotate(DrawingDelegate.vectorToCanvasRotation(pathPoint.tanVec));
            canvas.drawRect(rectF2, paint);
            canvas.drawRoundRect(rectF, f3, f3, paint);
        } else {
            float[] fArr4 = pathPoint.posVec;
            canvas.translate(fArr4[0], fArr4[1]);
            canvas.rotate(DrawingDelegate.vectorToCanvasRotation(pathPoint.tanVec));
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void drawStopIndicator(int i, int i2, Canvas canvas, Paint paint) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i, i2);
        this.drawingDeterminateIndicator = false;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        int actualTrackStopIndicatorSize = linearProgressIndicatorSpec.getActualTrackStopIndicatorSize();
        if (actualTrackStopIndicatorSize <= 0 || iCompositeARGBWithAlpha == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iCompositeARGBWithAlpha);
        Integer num = linearProgressIndicatorSpec.trackStopIndicatorPadding;
        float[] fArr = {(this.trackLength / 2.0f) - (num != null ? (linearProgressIndicatorSpec.trackStopIndicatorSize / 2.0f) + num.floatValue() : this.displayedTrackThickness / 2.0f), 0.0f};
        DrawingDelegate.PathPoint pathPoint = new DrawingDelegate.PathPoint();
        float[] fArr2 = new float[2];
        pathPoint.posVec = fArr2;
        float[] fArr3 = new float[2];
        pathPoint.tanVec = fArr3;
        System.arraycopy(fArr, 0, fArr2, 0, 2);
        System.arraycopy(new float[]{1.0f, 0.0f}, 0, fArr3, 0, 2);
        pathPoint.transform = new Matrix();
        VarHandle.storeStoreFence();
        float f = actualTrackStopIndicatorSize;
        drawRoundedBlock(canvas, paint, pathPoint, f, f, (this.displayedCornerRadius * f) / this.displayedTrackThickness, null, 0.0f, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void fillIndicator(Canvas canvas, Paint paint, DrawingDelegate.ActiveIndicator activeIndicator, int i) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(activeIndicator.color, i);
        this.drawingDeterminateIndicator = activeIndicator.isDeterminate;
        float f = activeIndicator.startFraction;
        float f2 = activeIndicator.endFraction;
        int i2 = activeIndicator.gapSize;
        drawLine(canvas, paint, f, f2, iCompositeARGBWithAlpha, i2, i2, activeIndicator.amplitudeFraction, activeIndicator.phaseFraction, true);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void fillTrack(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i, i2);
        this.drawingDeterminateIndicator = false;
        drawLine(canvas, paint, f, f2, iCompositeARGBWithAlpha, i3, i3, 0.0f, 0.0f, false);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.spec;
        return (((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).waveAmplitude * 2) + ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).trackThickness;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        return -1;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public final void invalidateCachedPaths() {
        this.cachedActivePath.rewind();
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.spec;
        if (linearProgressIndicatorSpec.hasWavyEffect(this.drawingDeterminateIndicator)) {
            int i = this.drawingDeterminateIndicator ? linearProgressIndicatorSpec.wavelengthDeterminate : linearProgressIndicatorSpec.wavelengthIndeterminate;
            float f = this.trackLength;
            int i2 = (int) (f / i);
            this.adjustedWavelength = f / i2;
            for (int i3 = 0; i3 <= i2; i3++) {
                int i4 = i3 * 2;
                float f2 = i4 + 1;
                this.cachedActivePath.cubicTo(i4 + 0.48f, 0.0f, f2 - 0.48f, 1.0f, f2, 1.0f);
                float f3 = i4 + 2;
                this.cachedActivePath.cubicTo(f2 + 0.48f, 1.0f, f3 - 0.48f, 0.0f, f3, 0.0f);
            }
            this.transform.reset();
            this.transform.setScale(this.adjustedWavelength / 2.0f, -2.0f);
            this.transform.postTranslate(0.0f, 1.0f);
            this.cachedActivePath.transform(this.transform);
        } else {
            this.cachedActivePath.lineTo(this.trackLength, 0.0f);
        }
        this.activePathMeasure.setPath(this.cachedActivePath, false);
    }
}
