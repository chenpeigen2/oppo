package com.android.systemui.biometrics.udfps;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.EllipseOverlapDetectorParams;
import kotlin.internal.ProgressionUtilKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EllipseOverlapDetector implements OverlapDetector {
    private final EllipseOverlapDetectorParams params;

    public EllipseOverlapDetector(EllipseOverlapDetectorParams ellipseOverlapDetectorParams) {
        this.params = ellipseOverlapDetectorParams;
    }

    @Override // com.android.systemui.biometrics.udfps.OverlapDetector
    public boolean isGoodOverlap(NormalizedTouchData normalizedTouchData, Rect rect, Rect rect2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        Rect rect3 = rect;
        boolean z4 = true;
        if (normalizedTouchData.isWithinBounds(rect)) {
            return true;
        }
        boolean z5 = false;
        if (!normalizedTouchData.isWithinBounds(rect2)) {
            return false;
        }
        int i3 = rect3.top;
        int i4 = rect3.bottom;
        int stepSize = this.params.getStepSize();
        if (stepSize <= 0) {
            Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(stepSize, "Step must be positive, was: ", "."));
            return false;
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i3, i4, stepSize);
        if (i3 <= progressionLastElement) {
            z3 = false;
            i = 0;
            i2 = 0;
            while (true) {
                int i5 = rect3.left;
                int i6 = rect3.right;
                int stepSize2 = this.params.getStepSize();
                if (stepSize2 <= 0) {
                    boolean z6 = z5;
                    Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(stepSize2, "Step must be positive, was: ", "."));
                    return z6;
                }
                int progressionLastElement2 = ProgressionUtilKt.getProgressionLastElement(i5, i6, stepSize2);
                if (i5 <= progressionLastElement2) {
                    while (true) {
                        int iCenterX = rect3.centerX();
                        int iCenterY = rect3.centerY();
                        z = z4;
                        int iWidth = rect3.width() / 2;
                        int i7 = iCenterX - i5;
                        int i8 = iCenterY - i3;
                        z2 = z5;
                        int i9 = (i8 * i8) + (i7 * i7);
                        float f = iWidth;
                        SensorPixelPosition sensorPixelPosition = ((float) i9) <= (this.params.getTargetSize() * f) * (this.params.getTargetSize() * f) ? SensorPixelPosition.TARGET : i9 <= iWidth * iWidth ? SensorPixelPosition.SENSOR : SensorPixelPosition.OUTSIDE;
                        if (sensorPixelPosition != SensorPixelPosition.OUTSIDE) {
                            int i10 = i + 1;
                            Point point = new Point(i5, i3);
                            boolean z7 = z3;
                            float x = ((point.x - normalizedTouchData.getX()) * ((float) Math.cos(normalizedTouchData.getOrientation()))) + ((point.y - normalizedTouchData.getY()) * ((float) Math.sin(normalizedTouchData.getOrientation())));
                            float x2 = ((point.x - normalizedTouchData.getX()) * ((float) Math.sin(normalizedTouchData.getOrientation()))) - ((point.y - normalizedTouchData.getY()) * ((float) Math.cos(normalizedTouchData.getOrientation())));
                            if (((x2 * x2) / ((normalizedTouchData.getMajor() / 2.0f) * (normalizedTouchData.getMajor() / 2.0f))) + ((x * x) / ((normalizedTouchData.getMinor() / 2.0f) * (normalizedTouchData.getMinor() / 2.0f))) <= 1.0f) {
                                i2++;
                                z3 = z7 | (sensorPixelPosition == SensorPixelPosition.TARGET ? z : z2);
                            } else {
                                z3 = z7;
                            }
                            i = i10;
                        }
                        if (i5 == progressionLastElement2) {
                            break;
                        }
                        i5 += stepSize2;
                        rect3 = rect;
                        z5 = z2;
                        z4 = z;
                    }
                } else {
                    z = z4;
                    z2 = z5;
                }
                if (i3 == progressionLastElement) {
                    break;
                }
                i3 += stepSize;
                rect3 = rect;
                z5 = z2;
                z4 = z;
            }
        } else {
            z = true;
            z2 = false;
            z3 = false;
            i = 0;
            i2 = 0;
        }
        return (((float) i2) / ((float) i) < this.params.getMinOverlap() || !z3) ? z2 : z;
    }
}
