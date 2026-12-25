package androidx.compose.ui.graphics.vector;

import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.vector.PathNode;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PathParserKt {
    private static final float[] EmptyArray = new float[0];

    public static final void drawArc(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d5;
        double d11 = (d7 / 180.0d) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dSin) + (d * dCos)) / d10;
        double d13 = ((d2 * dCos) + ((-d) * dSin)) / d6;
        double d14 = ((d4 * dSin) + (d3 * dCos)) / d10;
        double d15 = ((d4 * dCos) + ((-d3) * dSin)) / d6;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = (d12 + d14) / 2.0d;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d17 * d17) + (d16 * d16);
        if (d20 == 0.0d) {
            return;
        }
        double d21 = (1.0d / d20) - 0.25d;
        if (d21 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d20) / 1.99999d);
            drawArc(path, d, d2, d3, d4, d10 * dSqrt, d6 * dSqrt, d7, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d21);
        double d22 = d16 * dSqrt2;
        double d23 = dSqrt2 * d17;
        if (z == z2) {
            d8 = d18 - d23;
            d9 = d19 + d22;
        } else {
            d8 = d18 + d23;
            d9 = d19 - d22;
        }
        double dAtan2 = Math.atan2(d13 - d9, d12 - d8);
        double dAtan22 = Math.atan2(d15 - d9, d14 - d8) - dAtan2;
        if (z2 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d24 = d8 * d10;
        double d25 = d9 * d6;
        double d26 = (d24 * dCos) - (d25 * dSin);
        double d27 = (d25 * dCos) + (d24 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(d11);
        double dSin2 = Math.sin(d11);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d28 = -d10;
        double d29 = d28 * dCos2;
        double d30 = d6 * dSin2;
        double d31 = (d29 * dSin3) - (d30 * dCos3);
        double d32 = d28 * dSin2;
        double d33 = d6 * dCos2;
        double d34 = (dCos3 * d33) + (dSin3 * d32);
        double d35 = dAtan22 / iCeil;
        double d36 = d;
        double d37 = dAtan2;
        double d38 = d34;
        double d39 = d31;
        int i = 0;
        double d40 = d2;
        while (i < iCeil) {
            double d41 = d37 + d35;
            double dSin4 = Math.sin(d41);
            double dCos4 = Math.cos(d41);
            double dM = Cam$$ExternalSyntheticOutline0.m(d10, dCos2, dCos4, d26) - (d30 * dSin4);
            double d42 = dSin2;
            double dM2 = (d33 * dSin4) + Cam$$ExternalSyntheticOutline0.m(d5, d42, dCos4, d27);
            double d43 = (d29 * dSin4) - (d30 * dCos4);
            double d44 = (dCos4 * d33) + (dSin4 * d32);
            double d45 = d41 - d37;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt3 = ((Math.sqrt(Cam$$ExternalSyntheticOutline0.m(dTan, 3.0d, dTan, 4.0d)) - 1.0d) * Math.sin(d45)) / 3.0d;
            ((AndroidPath) path).cubicTo((float) ((d39 * dSqrt3) + d36), (float) ((d38 * dSqrt3) + d40), (float) (dM - (dSqrt3 * d43)), (float) (dM2 - (dSqrt3 * d44)), (float) dM, (float) dM2);
            i++;
            iCeil = iCeil;
            d35 = d35;
            d26 = d26;
            d36 = dM;
            d40 = dM2;
            d37 = d41;
            dSin2 = d42;
            d39 = d43;
            d38 = d44;
            d10 = d5;
        }
    }

    public static final float[] getEmptyArray() {
        return EmptyArray;
    }

    public static final Path toPath(List<? extends PathNode> list, Path path) {
        AndroidPath androidPath;
        int i;
        float f;
        int i2;
        PathNode pathNode;
        float f2;
        float f3;
        float x2;
        float y2;
        float dy2;
        float f4;
        float f5;
        float y;
        float x;
        float x3;
        float y3;
        List<? extends PathNode> list2 = list;
        int iMo2924getFillTypeRgk1Os = path.mo2924getFillTypeRgk1Os();
        AndroidPath androidPath2 = (AndroidPath) path;
        androidPath2.rewind();
        path.mo2926setFillTypeoQ8Xj4U(iMo2924getFillTypeRgk1Os);
        PathNode pathNode2 = list2.isEmpty() ? PathNode.Close.INSTANCE : list2.get(0);
        int size = list2.size();
        float f6 = 0.0f;
        int i3 = 0;
        float x1 = 0.0f;
        float arcStartY = 0.0f;
        float x4 = 0.0f;
        float y4 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        while (i3 < size) {
            PathNode pathNode3 = list2.get(i3);
            if (pathNode3 instanceof PathNode.Close) {
                androidPath2.close();
                androidPath = androidPath2;
                i = size;
                f = f6;
                i2 = i3;
                pathNode = pathNode3;
                x1 = f7;
                x4 = x1;
                arcStartY = f8;
                y4 = arcStartY;
            } else {
                if (pathNode3 instanceof PathNode.RelativeMoveTo) {
                    PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode3;
                    x3 = relativeMoveTo.getDx() + x4;
                    y3 = relativeMoveTo.getDy() + y4;
                    androidPath2.relativeMoveTo(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                } else if (pathNode3 instanceof PathNode.MoveTo) {
                    PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode3;
                    x3 = moveTo.getX();
                    y3 = moveTo.getY();
                    androidPath2.moveTo(moveTo.getX(), moveTo.getY());
                } else {
                    if (pathNode3 instanceof PathNode.RelativeLineTo) {
                        PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode3;
                        androidPath2.relativeLineTo(relativeLineTo.getDx(), relativeLineTo.getDy());
                        x2 = relativeLineTo.getDx() + x4;
                        dy2 = relativeLineTo.getDy();
                    } else {
                        if (pathNode3 instanceof PathNode.LineTo) {
                            PathNode.LineTo lineTo = (PathNode.LineTo) pathNode3;
                            androidPath2.lineTo(lineTo.getX(), lineTo.getY());
                            x2 = lineTo.getX();
                            y2 = lineTo.getY();
                        } else {
                            if (pathNode3 instanceof PathNode.RelativeHorizontalTo) {
                                PathNode.RelativeHorizontalTo relativeHorizontalTo = (PathNode.RelativeHorizontalTo) pathNode3;
                                androidPath2.relativeLineTo(relativeHorizontalTo.getDx(), f6);
                                x = relativeHorizontalTo.getDx() + x4;
                            } else if (pathNode3 instanceof PathNode.HorizontalTo) {
                                PathNode.HorizontalTo horizontalTo = (PathNode.HorizontalTo) pathNode3;
                                androidPath2.lineTo(horizontalTo.getX(), y4);
                                x = horizontalTo.getX();
                            } else {
                                if (pathNode3 instanceof PathNode.RelativeVerticalTo) {
                                    PathNode.RelativeVerticalTo relativeVerticalTo = (PathNode.RelativeVerticalTo) pathNode3;
                                    androidPath2.relativeLineTo(f6, relativeVerticalTo.getDy());
                                    y = relativeVerticalTo.getDy() + y4;
                                } else if (pathNode3 instanceof PathNode.VerticalTo) {
                                    PathNode.VerticalTo verticalTo = (PathNode.VerticalTo) pathNode3;
                                    androidPath2.lineTo(x4, verticalTo.getY());
                                    y = verticalTo.getY();
                                } else if (pathNode3 instanceof PathNode.RelativeCurveTo) {
                                    PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode3;
                                    androidPath2.relativeCubicTo(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                    x1 = relativeCurveTo.getDx2() + x4;
                                    arcStartY = relativeCurveTo.getDy2() + y4;
                                    x2 = relativeCurveTo.getDx3() + x4;
                                    dy2 = relativeCurveTo.getDy3();
                                } else if (pathNode3 instanceof PathNode.CurveTo) {
                                    PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode3;
                                    androidPath2.cubicTo(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                    x1 = curveTo.getX2();
                                    arcStartY = curveTo.getY2();
                                    x2 = curveTo.getX3();
                                    y2 = curveTo.getY3();
                                } else if (pathNode3 instanceof PathNode.RelativeReflectiveCurveTo) {
                                    if (pathNode2.isCurve) {
                                        f5 = y4 - arcStartY;
                                        f4 = x4 - x1;
                                    } else {
                                        f4 = f6;
                                        f5 = f4;
                                    }
                                    PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode3;
                                    androidPath2.relativeCubicTo(f4, f5, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                    x1 = relativeReflectiveCurveTo.getDx1() + x4;
                                    arcStartY = relativeReflectiveCurveTo.getDy1() + y4;
                                    x2 = relativeReflectiveCurveTo.getDx2() + x4;
                                    dy2 = relativeReflectiveCurveTo.getDy2();
                                } else if (pathNode3 instanceof PathNode.ReflectiveCurveTo) {
                                    if (pathNode2.isCurve) {
                                        x4 = (x4 * 2.0f) - x1;
                                        y4 = (2.0f * y4) - arcStartY;
                                    }
                                    PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode3;
                                    androidPath2.cubicTo(x4, y4, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                    x1 = reflectiveCurveTo.getX1();
                                    arcStartY = reflectiveCurveTo.getY1();
                                    x2 = reflectiveCurveTo.getX2();
                                    y2 = reflectiveCurveTo.getY2();
                                } else if (pathNode3 instanceof PathNode.RelativeQuadTo) {
                                    PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode3;
                                    androidPath2.relativeQuadraticTo(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                    x1 = relativeQuadTo.getDx1() + x4;
                                    arcStartY = relativeQuadTo.getDy1() + y4;
                                    x2 = relativeQuadTo.getDx2() + x4;
                                    dy2 = relativeQuadTo.getDy2();
                                } else if (pathNode3 instanceof PathNode.QuadTo) {
                                    PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode3;
                                    androidPath2.quadraticTo(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                    x1 = quadTo.getX1();
                                    arcStartY = quadTo.getY1();
                                    x2 = quadTo.getX2();
                                    y2 = quadTo.getY2();
                                } else if (pathNode3 instanceof PathNode.RelativeReflectiveQuadTo) {
                                    if (pathNode2.isQuad) {
                                        f2 = x4 - x1;
                                        f3 = y4 - arcStartY;
                                    } else {
                                        f2 = f6;
                                        f3 = f2;
                                    }
                                    PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode3;
                                    androidPath2.relativeQuadraticTo(f2, f3, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                    float f9 = f2 + x4;
                                    float f10 = f3 + y4;
                                    float dx = relativeReflectiveQuadTo.getDx() + x4;
                                    androidPath = androidPath2;
                                    y4 = relativeReflectiveQuadTo.getDy() + y4;
                                    x4 = dx;
                                    i = size;
                                    f = f6;
                                    i2 = i3;
                                    pathNode = pathNode3;
                                    arcStartY = f10;
                                    x1 = f9;
                                } else if (pathNode3 instanceof PathNode.ReflectiveQuadTo) {
                                    if (pathNode2.isQuad) {
                                        x4 = (x4 * 2.0f) - x1;
                                        y4 = (2.0f * y4) - arcStartY;
                                    }
                                    PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode3;
                                    androidPath2.quadraticTo(x4, y4, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                    float f11 = x4;
                                    x4 = reflectiveQuadTo.getX();
                                    x1 = f11;
                                    androidPath = androidPath2;
                                    i = size;
                                    f = f6;
                                    i2 = i3;
                                    arcStartY = y4;
                                    pathNode = pathNode3;
                                    y4 = reflectiveQuadTo.getY();
                                } else if (pathNode3 instanceof PathNode.RelativeArcTo) {
                                    PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode3;
                                    float arcStartDx = relativeArcTo.getArcStartDx() + x4;
                                    float arcStartDy = relativeArcTo.getArcStartDy() + y4;
                                    i = size;
                                    f = 0.0f;
                                    androidPath = androidPath2;
                                    i2 = i3;
                                    drawArc(path, x4, y4, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.isMoreThanHalf, relativeArcTo.isPositiveArc);
                                    x1 = arcStartDx;
                                    x4 = x1;
                                    arcStartY = arcStartDy;
                                    y4 = arcStartY;
                                    pathNode = pathNode3;
                                } else {
                                    androidPath = androidPath2;
                                    i = size;
                                    f = f6;
                                    i2 = i3;
                                    if (!(pathNode3 instanceof PathNode.ArcTo)) {
                                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                        return null;
                                    }
                                    PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode3;
                                    pathNode = pathNode3;
                                    drawArc(path, x4, y4, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.isMoreThanHalf, arcTo.isPositiveArc);
                                    float arcStartX = arcTo.getArcStartX();
                                    arcStartY = arcTo.getArcStartY();
                                    y4 = arcStartY;
                                    x1 = arcStartX;
                                    x4 = x1;
                                }
                                y4 = y;
                                androidPath = androidPath2;
                                i = size;
                                f = f6;
                                i2 = i3;
                                pathNode = pathNode3;
                            }
                            x4 = x;
                            androidPath = androidPath2;
                            i = size;
                            f = f6;
                            i2 = i3;
                            pathNode = pathNode3;
                        }
                        y4 = y2;
                        androidPath = androidPath2;
                        x4 = x2;
                        i = size;
                        f = f6;
                        i2 = i3;
                        pathNode = pathNode3;
                    }
                    y2 = dy2 + y4;
                    y4 = y2;
                    androidPath = androidPath2;
                    x4 = x2;
                    i = size;
                    f = f6;
                    i2 = i3;
                    pathNode = pathNode3;
                }
                androidPath = androidPath2;
                x4 = x3;
                f7 = x4;
                y4 = y3;
                f8 = y4;
                i = size;
                f = f6;
                i2 = i3;
                pathNode = pathNode3;
            }
            i3 = i2 + 1;
            list2 = list;
            size = i;
            androidPath2 = androidPath;
            pathNode2 = pathNode;
            f6 = f;
        }
        return path;
    }
}
