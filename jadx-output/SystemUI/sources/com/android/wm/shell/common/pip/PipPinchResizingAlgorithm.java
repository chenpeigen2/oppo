package com.android.wm.shell.common.pip;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipPinchResizingAlgorithm {
    private static final float ANGLE_THRESHOLD = 5.0f;
    private static final float OVERRESIZE_DAMP_FACTOR = 0.25f;
    private static final float OVERROTATE_DAMP_FACTOR = 0.4f;
    private static final int PINCH_RESIZE_MAX_ANGLE_ROTATION = 45;
    private final PointF mTmpDownVector = new PointF();
    private final PointF mTmpLastVector = new PointF();
    private final PointF mTmpDownCentroid = new PointF();
    private final PointF mTmpLastCentroid = new PointF();

    private float constrainRotationAngle(float f) {
        return Math.max(0.0f, Math.abs(dampedRotate(f)) - ANGLE_THRESHOLD) * Math.signum(f);
    }

    private float cross(PointF pointF, PointF pointF2) {
        return (pointF.x * pointF2.y) - (pointF.y * pointF2.x);
    }

    private float dampedRotate(float f) {
        if (Float.compare(f, 0.0f) == 0) {
            return 0.0f;
        }
        float f2 = f / 45.0f;
        float fAbs = (f2 / Math.abs(f2)) * overRotateInfluenceCurve(Math.abs(f2));
        if (Math.abs(fAbs) >= 1.0f) {
            fAbs /= Math.abs(fAbs);
        }
        return fAbs * 0.4f * 45.0f;
    }

    private float dot(PointF pointF, PointF pointF2) {
        return (pointF.y * pointF2.y) + (pointF.x * pointF2.x);
    }

    private void getCentroid(PointF pointF, PointF pointF2, PointF pointF3) {
        pointF3.set((pointF2.x + pointF.x) / 2.0f, (pointF2.y + pointF.y) / 2.0f);
    }

    private float getMaxScale(Rect rect, Point point) {
        return Math.min(point.x / rect.width(), point.y / rect.height());
    }

    private float getMinScale(Rect rect, Point point) {
        return Math.max(point.x / rect.width(), point.y / rect.height());
    }

    private float overRotateInfluenceCurve(float f) {
        float f2 = f - 1.0f;
        return Cam$$ExternalSyntheticOutline0.m(f2, f2, f2, 1.0f);
    }

    private void scaleRectAboutCenter(Rect rect, float f) {
        if (f != 1.0f) {
            int iCenterX = rect.centerX();
            int iCenterY = rect.centerY();
            rect.offset(-iCenterX, -iCenterY);
            rect.scale(f);
            rect.offset(iCenterX, iCenterY);
        }
    }

    public float calculateBoundsAndAngle(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, Point point, Point point2, Rect rect, Rect rect2) {
        float fHypot = (float) Math.hypot(pointF2.x - pointF.x, pointF2.y - pointF.y);
        float fHypot2 = (float) Math.hypot(pointF4.x - pointF3.x, pointF4.y - pointF3.y);
        float minScale = getMinScale(rect, point);
        float maxScale = getMaxScale(rect, point2);
        float f = fHypot2 / fHypot;
        float f2 = minScale - f;
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        float f3 = f - maxScale;
        float fMax = Math.max(minScale - (f2 * 0.25f), Math.min(((f3 > 0.0f ? f3 : 0.0f) * 0.25f) + maxScale, f));
        rect2.set(rect);
        scaleRectAboutCenter(rect2, fMax);
        getCentroid(pointF, pointF2, this.mTmpDownCentroid);
        getCentroid(pointF3, pointF4, this.mTmpLastCentroid);
        PointF pointF5 = this.mTmpLastCentroid;
        float f4 = pointF5.x;
        PointF pointF6 = this.mTmpDownCentroid;
        rect2.offset((int) (f4 - pointF6.x), (int) (pointF5.y - pointF6.y));
        this.mTmpDownVector.set(pointF2.x - pointF.x, pointF2.y - pointF.y);
        this.mTmpLastVector.set(pointF4.x - pointF3.x, pointF4.y - pointF3.y);
        return constrainRotationAngle((float) Math.toDegrees((float) Math.atan2(cross(this.mTmpDownVector, this.mTmpLastVector), dot(this.mTmpDownVector, this.mTmpLastVector))));
    }
}
