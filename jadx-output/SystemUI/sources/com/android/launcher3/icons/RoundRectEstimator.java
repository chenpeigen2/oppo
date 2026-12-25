package com.android.launcher3.icons;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RegionIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RoundRectEstimator {
    public static final RoundRectEstimator INSTANCE = new RoundRectEstimator();

    public final float estimateRadius(Path path, float f) {
        Region region = new Region(0, 0, 1000, 1000);
        Path path2 = new Path();
        Matrix matrix = new Matrix();
        float f2 = 1000.0f / f;
        matrix.setScale(f2, f2);
        path.transform(matrix, path2);
        Region region2 = new Region();
        region2.setPath(path2, region);
        Path path3 = new Path();
        Region region3 = new Region();
        int i = Integer.MAX_VALUE;
        float f3 = -1.0f;
        for (int i2 = 0; i2 < 21; i2++) {
            path3.reset();
            float f4 = i2 / 20.0f;
            float f5 = (f4 * 1000.0f) / 2.0f;
            path3.addRoundRect(0.0f, 0.0f, 1000.0f, 1000.0f, f5, f5, Path.Direction.CW);
            region3.setPath(path3, region);
            region3.op(region2, Region.Op.XOR);
            int area = getArea(region3);
            if (area < i) {
                i = area;
                f3 = f4;
            }
        }
        if (i < 1000) {
            return f3;
        }
        return -1.0f;
    }

    public final int getArea(Region region) {
        RegionIterator regionIterator = new RegionIterator(region);
        Rect rect = new Rect();
        int iHeight = 0;
        while (regionIterator.next(rect)) {
            iHeight += rect.height() * rect.width();
        }
        return iHeight;
    }
}
