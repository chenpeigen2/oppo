package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Region;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchItem;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GraphicsUtils {
    public static final GraphicsUtils INSTANCE = new GraphicsUtils();

    public final Path createArcPath(Context context, Point point, Point point2, double d) {
        int i = point2.x;
        int i2 = point.x;
        int i3 = (i - i2) * (i - i2);
        int i4 = point2.y;
        int i5 = point.y;
        int iSqrt = ((int) Math.sqrt(((i4 - i5) * (i4 - i5)) + i3)) / 2;
        double dAtan2 = Math.atan2(Math.abs(10), Math.abs(iSqrt));
        double dAtan22 = Math.atan2(Math.abs((iSqrt * 2) - 10), Math.abs(r2));
        int iAbs = (int) Math.abs(iSqrt / Math.cos(dAtan2));
        int iAbs2 = (int) Math.abs(((540 - iSqrt) - iSqrt) / Math.cos(dAtan22));
        double d2 = iAbs;
        double d3 = 180.0d - d;
        int iCos = (int) (Math.cos(Math.toRadians(d3) - dAtan2) * d2);
        int iSin = (int) ((-iAbs) * Math.sin(Math.toRadians(d3) - dAtan2));
        double d4 = iAbs2;
        int iCos2 = ((int) (Math.cos(Math.toRadians(d3) - dAtan22) * d4)) + iCos;
        int iSin2 = ((int) (Math.sin(Math.toRadians(d3) - dAtan22) * (-iAbs2))) + iSin;
        double d5 = 90.0d - d;
        int iCos3 = (int) ((-r0) * Math.cos(Math.toRadians(d5)));
        int iSin3 = (int) (Math.sin(Math.toRadians(d5)) * iSqrt * 6);
        int iCos4 = (int) (Math.cos(Math.toRadians(d) - dAtan22) * d4);
        int iSin4 = (int) (Math.sin(Math.toRadians(d) - dAtan22) * d4);
        int iCos5 = ((int) (Math.cos(Math.toRadians(d) - dAtan2) * d2)) + iCos4;
        int iSin5 = ((int) (Math.sin(Math.toRadians(d) - dAtan2) * d2)) + iSin4;
        Path path = new Path();
        path.moveTo(point2.x, point2.y);
        path.rQuadTo(iCos, iSin, iCos2, iSin2);
        path.rLineTo(iCos3, iSin3);
        path.rQuadTo(iCos4, iSin4, iCos5, iSin5);
        path.close();
        return path;
    }

    public final Region createArcRegion(Path path, Region region) {
        Region region2 = new Region();
        region2.setPath(path, region);
        return region2;
    }

    public final Point[] createPoint(float f, Point point, float f2, float f3) {
        int i = point.x;
        int i2 = point.y;
        float f4 = f3 - (f2 / 2.0f);
        double d = f4;
        double d2 = f * 1.41421f;
        double d3 = f4 + f2;
        return new Point[]{new Point(((int) ((-Math.cos(Math.toRadians(d))) * d2)) + i, ((int) ((-Math.sin(Math.toRadians(d))) * d2)) + i2), new Point(i + ((int) ((-Math.cos(Math.toRadians(d3))) * d2)), i2 + ((int) ((-Math.sin(Math.toRadians(d3))) * d2)))};
    }

    public final int inValidRegion(int i, int i2, ArrayList<QuickLaunchItem> arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (inValidRegion(i, i2, arrayList.get(i3).getValidRegion())) {
                return i3;
            }
        }
        return -1;
    }

    public final boolean inValidRegion(int i, int i2, Region region) {
        return region != null && region.contains(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Path createArcPath(android.content.Context r4, android.graphics.Point r5, float r6, double r7, double r9, int r11, int r12, android.graphics.Point r13) {
        /*
            r3 = this;
            com.oplus.systemui.keyguard.helper.ScreenResolutionHelper$Companion r3 = com.oplus.systemui.keyguard.helper.ScreenResolutionHelper.Companion
            com.oplus.systemui.keyguard.helper.ScreenResolutionHelper r3 = r3.getInstance(r4)
            int r3 = r3.getBaseDisplayWidth()
            double r0 = (double) r6
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 >= 0) goto L25
            int r3 = r3 / 2
            double r3 = (double) r3
            double r6 = java.lang.Math.toRadians(r0)
            double r6 = java.lang.Math.tan(r6)
            double r6 = r6 * r3
            int r3 = r5.y
            double r3 = (double) r3
            double r3 = r3 - r6
            int r3 = (int) r3
            r4 = 0
        L21:
            r2 = r4
            r4 = r3
            r3 = r2
            goto L53
        L25:
            int r4 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r4 <= 0) goto L41
            int r4 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r4 >= 0) goto L41
            double r6 = (double) r3
            double r8 = java.lang.Math.toRadians(r0)
            double r8 = java.lang.Math.tan(r8)
            double r6 = r6 / r8
            int r4 = r5.x
            double r8 = (double) r4
            double r8 = r8 - r6
            int r4 = (int) r8
            int r6 = r5.y
            int r3 = r6 - r3
            goto L21
        L41:
            int r4 = -r3
            int r4 = r4 / 2
            double r6 = (double) r4
            double r8 = java.lang.Math.toRadians(r0)
            double r8 = java.lang.Math.tan(r8)
            double r8 = r8 * r6
            int r4 = r5.y
            double r6 = (double) r4
            double r6 = r6 - r8
            int r4 = (int) r6
        L53:
            r13.x = r3
            r13.y = r4
            android.graphics.Path r6 = new android.graphics.Path
            r6.<init>()
            float r3 = (float) r3
            float r4 = (float) r4
            r6.moveTo(r3, r4)
            float r7 = (float) r11
            float r8 = (float) r12
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 != 0) goto L68
            goto L6c
        L68:
            int r9 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r9 != 0) goto L70
        L6c:
            r6.lineTo(r7, r8)
            goto L7f
        L70:
            if (r9 >= 0) goto L79
            r6.lineTo(r7, r4)
            r6.lineTo(r7, r8)
            goto L7f
        L79:
            r6.lineTo(r3, r8)
            r6.lineTo(r7, r8)
        L7f:
            int r3 = r5.x
            float r3 = (float) r3
            int r4 = r5.y
            float r4 = (float) r4
            r6.lineTo(r3, r4)
            r6.close()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.GraphicsUtils.createArcPath(android.content.Context, android.graphics.Point, float, double, double, int, int, android.graphics.Point):android.graphics.Path");
    }
}
