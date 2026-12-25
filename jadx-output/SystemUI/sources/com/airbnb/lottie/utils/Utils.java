package com.airbnb.lottie.utils;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import java.io.Closeable;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Utils {
    public static final float INV_SQRT_2 = (float) (Math.sqrt(2.0d) / 2.0d);
    public static final AnonymousClass1 threadLocalPathMeasure;
    public static final AnonymousClass1 threadLocalPoints;
    public static final AnonymousClass1 threadLocalTempPath;
    public static final AnonymousClass1 threadLocalTempPath2;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.airbnb.lottie.utils.Utils$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.airbnb.lottie.utils.Utils$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.airbnb.lottie.utils.Utils$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.airbnb.lottie.utils.Utils$1] */
    static {
        final int i = 0;
        threadLocalPathMeasure = new ThreadLocal() { // from class: com.airbnb.lottie.utils.Utils.1
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                switch (i) {
                    case 0:
                        return new PathMeasure();
                    case 1:
                        return new Path();
                    case 2:
                        return new Path();
                    default:
                        return new float[4];
                }
            }
        };
        final int i2 = 1;
        threadLocalTempPath = new ThreadLocal() { // from class: com.airbnb.lottie.utils.Utils.1
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                switch (i2) {
                    case 0:
                        return new PathMeasure();
                    case 1:
                        return new Path();
                    case 2:
                        return new Path();
                    default:
                        return new float[4];
                }
            }
        };
        final int i3 = 2;
        threadLocalTempPath2 = new ThreadLocal() { // from class: com.airbnb.lottie.utils.Utils.1
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                switch (i3) {
                    case 0:
                        return new PathMeasure();
                    case 1:
                        return new Path();
                    case 2:
                        return new Path();
                    default:
                        return new float[4];
                }
            }
        };
        final int i4 = 3;
        threadLocalPoints = new ThreadLocal() { // from class: com.airbnb.lottie.utils.Utils.1
            @Override // java.lang.ThreadLocal
            public final Object initialValue() {
                switch (i4) {
                    case 0:
                        return new PathMeasure();
                    case 1:
                        return new Path();
                    case 2:
                        return new Path();
                    default:
                        return new float[4];
                }
            }
        };
    }

    public static void applyTrimPathIfNeeded(Path path, float f, float f2, float f3) {
        if (L.traceEnabled) {
            L.beginSection("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = (PathMeasure) threadLocalPathMeasure.get();
        Path path2 = (Path) threadLocalTempPath.get();
        Path path3 = (Path) threadLocalTempPath2.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            if (L.traceEnabled) {
                L.endSection("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            if (L.traceEnabled) {
                L.endSection("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float fMin = Math.min(f4, f5) + f6;
        float fMax = Math.max(f4, f5) + f6;
        if (fMin >= length && fMax >= length) {
            fMin = MiscUtils.floorMod(fMin, length);
            fMax = MiscUtils.floorMod(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = MiscUtils.floorMod(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = MiscUtils.floorMod(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (L.traceEnabled) {
                L.endSection("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (L.traceEnabled) {
            L.endSection("applyTrimPathIfNeeded");
        }
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float dpScale() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static Bitmap resizeBitmapIfNeeded(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void saveLayerCompat$1(Canvas canvas, RectF rectF, Paint paint) {
        if (L.traceEnabled) {
            L.beginSection("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (L.traceEnabled) {
            L.endSection("Utils#saveLayer");
        }
    }
}
