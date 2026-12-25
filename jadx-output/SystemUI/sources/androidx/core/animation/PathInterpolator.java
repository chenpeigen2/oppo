package androidx.core.animation;

import android.graphics.Path;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PathInterpolator implements Interpolator {
    public float[] mData;

    public PathInterpolator(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        initPath(path);
    }

    public static boolean floatEquals(float f, float f2) {
        return Math.abs(f - f2) < 0.01f;
    }

    private int getNumOfPoints() {
        return this.mData.length / 3;
    }

    @Override // androidx.core.animation.Interpolator
    public final float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int numOfPoints = getNumOfPoints() - 1;
        int i = 0;
        while (numOfPoints - i > 1) {
            int i2 = (i + numOfPoints) / 2;
            if (f < getXAtIndex(i2)) {
                numOfPoints = i2;
            } else {
                i = i2;
            }
        }
        float xAtIndex = getXAtIndex(numOfPoints) - getXAtIndex(i);
        if (xAtIndex == 0.0f) {
            return getYAtIndex(i);
        }
        float xAtIndex2 = (f - getXAtIndex(i)) / xAtIndex;
        float yAtIndex = getYAtIndex(i);
        return ((getYAtIndex(numOfPoints) - yAtIndex) * xAtIndex2) + yAtIndex;
    }

    public final float getXAtIndex(int i) {
        return this.mData[(i * 3) + 1];
    }

    public final float getYAtIndex(int i) {
        return this.mData[(i * 3) + 2];
    }

    public final void initPath(Path path) {
        this.mData = path.approximate(0.002f);
        int numOfPoints = getNumOfPoints();
        int i = 0;
        float f = 0.0f;
        if (floatEquals(getXAtIndex(0), 0.0f) && floatEquals(getYAtIndex(0), 0.0f)) {
            int i2 = numOfPoints - 1;
            if (floatEquals(getXAtIndex(i2), 1.0f) && floatEquals(getYAtIndex(i2), 1.0f)) {
                float f2 = 0.0f;
                while (i < numOfPoints) {
                    float f3 = this.mData[i * 3];
                    float xAtIndex = getXAtIndex(i);
                    if (f3 == f && xAtIndex != f2) {
                        Path$$ExternalSyntheticBUOutline0.m("The Path cannot have discontinuity in the X axis.");
                        return;
                    } else if (xAtIndex < f2) {
                        Path$$ExternalSyntheticBUOutline0.m("The Path cannot loop back on itself.");
                        return;
                    } else {
                        i++;
                        f = f3;
                        f2 = xAtIndex;
                    }
                }
                return;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("The Path must start at (0,0) and end at (1,1)");
    }
}
