package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.Easing;
import androidx.compose.ui.graphics.vector.PathNode;
import androidx.compose.ui.util.MathHelpersKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PropertyValuesHolderPath extends PropertyValuesHolder1D {
    private final List<Keyframe> animatorKeyframes;

    public PropertyValuesHolderPath(String str, List<Keyframe> list) {
        super(str);
        this.animatorKeyframes = list;
    }

    @Override // androidx.compose.animation.graphics.vector.PropertyValuesHolder1D
    public List<Keyframe> getAnimatorKeyframes() {
        return this.animatorKeyframes;
    }

    public final List<PathNode> interpolate(float f) {
        PathNode reflectiveQuadTo;
        PathNode arcTo;
        Iterator<Keyframe> it = getAnimatorKeyframes().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getFraction() >= f) {
                break;
            }
            i++;
        }
        int i2 = i - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = i2 + 1;
        Easing interpolator = getAnimatorKeyframes().get(i3).getInterpolator();
        float fraction = (f - getAnimatorKeyframes().get(i2).getFraction()) / (getAnimatorKeyframes().get(i3).getFraction() - getAnimatorKeyframes().get(i2).getFraction());
        if (fraction < 0.0f) {
            fraction = 0.0f;
        }
        if (fraction > 1.0f) {
            fraction = 1.0f;
        }
        float fTransform = interpolator.transform(fraction);
        List list = (List) getAnimatorKeyframes().get(i2).getValue();
        List list2 = (List) getAnimatorKeyframes().get(i3).getValue();
        int iMin = Math.min(list.size(), list2.size());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i4 = 0; i4 < iMin; i4++) {
            Object obj = list.get(i4);
            PathNode pathNode = (PathNode) list2.get(i4);
            PathNode pathNode2 = (PathNode) obj;
            if (pathNode2 instanceof PathNode.RelativeMoveTo) {
                if (!(pathNode instanceof PathNode.RelativeMoveTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode2;
                PathNode.RelativeMoveTo relativeMoveTo2 = (PathNode.RelativeMoveTo) pathNode;
                reflectiveQuadTo = new PathNode.RelativeMoveTo(MathHelpersKt.lerp(relativeMoveTo.getDx(), relativeMoveTo2.getDx(), fTransform), MathHelpersKt.lerp(relativeMoveTo.getDy(), relativeMoveTo2.getDy(), fTransform));
            } else if (pathNode2 instanceof PathNode.MoveTo) {
                if (!(pathNode instanceof PathNode.MoveTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode2;
                PathNode.MoveTo moveTo2 = (PathNode.MoveTo) pathNode;
                reflectiveQuadTo = new PathNode.MoveTo(MathHelpersKt.lerp(moveTo.getX(), moveTo2.getX(), fTransform), MathHelpersKt.lerp(moveTo.getY(), moveTo2.getY(), fTransform));
            } else if (pathNode2 instanceof PathNode.RelativeLineTo) {
                if (!(pathNode instanceof PathNode.RelativeLineTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode2;
                PathNode.RelativeLineTo relativeLineTo2 = (PathNode.RelativeLineTo) pathNode;
                reflectiveQuadTo = new PathNode.RelativeLineTo(MathHelpersKt.lerp(relativeLineTo.getDx(), relativeLineTo2.getDx(), fTransform), MathHelpersKt.lerp(relativeLineTo.getDy(), relativeLineTo2.getDy(), fTransform));
            } else if (pathNode2 instanceof PathNode.LineTo) {
                if (!(pathNode instanceof PathNode.LineTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                PathNode.LineTo lineTo = (PathNode.LineTo) pathNode2;
                PathNode.LineTo lineTo2 = (PathNode.LineTo) pathNode;
                reflectiveQuadTo = new PathNode.LineTo(MathHelpersKt.lerp(lineTo.getX(), lineTo2.getX(), fTransform), MathHelpersKt.lerp(lineTo.getY(), lineTo2.getY(), fTransform));
            } else if (pathNode2 instanceof PathNode.RelativeHorizontalTo) {
                if (!(pathNode instanceof PathNode.RelativeHorizontalTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                reflectiveQuadTo = new PathNode.RelativeHorizontalTo(MathHelpersKt.lerp(((PathNode.RelativeHorizontalTo) pathNode2).getDx(), ((PathNode.RelativeHorizontalTo) pathNode).getDx(), fTransform));
            } else if (pathNode2 instanceof PathNode.HorizontalTo) {
                if (!(pathNode instanceof PathNode.HorizontalTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                reflectiveQuadTo = new PathNode.HorizontalTo(MathHelpersKt.lerp(((PathNode.HorizontalTo) pathNode2).getX(), ((PathNode.HorizontalTo) pathNode).getX(), fTransform));
            } else if (pathNode2 instanceof PathNode.RelativeVerticalTo) {
                if (!(pathNode instanceof PathNode.RelativeVerticalTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                reflectiveQuadTo = new PathNode.RelativeVerticalTo(MathHelpersKt.lerp(((PathNode.RelativeVerticalTo) pathNode2).getDy(), ((PathNode.RelativeVerticalTo) pathNode).getDy(), fTransform));
            } else if (!(pathNode2 instanceof PathNode.VerticalTo)) {
                if (pathNode2 instanceof PathNode.RelativeCurveTo) {
                    if (!(pathNode instanceof PathNode.RelativeCurveTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode2;
                    PathNode.RelativeCurveTo relativeCurveTo2 = (PathNode.RelativeCurveTo) pathNode;
                    arcTo = new PathNode.RelativeCurveTo(MathHelpersKt.lerp(relativeCurveTo.getDx1(), relativeCurveTo2.getDx1(), fTransform), MathHelpersKt.lerp(relativeCurveTo.getDy1(), relativeCurveTo2.getDy1(), fTransform), MathHelpersKt.lerp(relativeCurveTo.getDx2(), relativeCurveTo2.getDx2(), fTransform), MathHelpersKt.lerp(relativeCurveTo.getDy2(), relativeCurveTo2.getDy2(), fTransform), MathHelpersKt.lerp(relativeCurveTo.getDx3(), relativeCurveTo2.getDx3(), fTransform), MathHelpersKt.lerp(relativeCurveTo.getDy3(), relativeCurveTo2.getDy3(), fTransform));
                } else if (pathNode2 instanceof PathNode.CurveTo) {
                    if (!(pathNode instanceof PathNode.CurveTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode2;
                    PathNode.CurveTo curveTo2 = (PathNode.CurveTo) pathNode;
                    arcTo = new PathNode.CurveTo(MathHelpersKt.lerp(curveTo.getX1(), curveTo2.getX1(), fTransform), MathHelpersKt.lerp(curveTo.getY1(), curveTo2.getY1(), fTransform), MathHelpersKt.lerp(curveTo.getX2(), curveTo2.getX2(), fTransform), MathHelpersKt.lerp(curveTo.getY2(), curveTo2.getY2(), fTransform), MathHelpersKt.lerp(curveTo.getX3(), curveTo2.getX3(), fTransform), MathHelpersKt.lerp(curveTo.getY3(), curveTo2.getY3(), fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeReflectiveCurveTo) {
                    if (!(pathNode instanceof PathNode.RelativeReflectiveCurveTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode2;
                    PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo2 = (PathNode.RelativeReflectiveCurveTo) pathNode;
                    reflectiveQuadTo = new PathNode.RelativeReflectiveCurveTo(MathHelpersKt.lerp(relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo2.getDx1(), fTransform), MathHelpersKt.lerp(relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo2.getDy1(), fTransform), MathHelpersKt.lerp(relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo2.getDx2(), fTransform), MathHelpersKt.lerp(relativeReflectiveCurveTo.getDy2(), relativeReflectiveCurveTo2.getDy2(), fTransform));
                } else if (pathNode2 instanceof PathNode.ReflectiveCurveTo) {
                    if (!(pathNode instanceof PathNode.ReflectiveCurveTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode2;
                    PathNode.ReflectiveCurveTo reflectiveCurveTo2 = (PathNode.ReflectiveCurveTo) pathNode;
                    reflectiveQuadTo = new PathNode.ReflectiveCurveTo(MathHelpersKt.lerp(reflectiveCurveTo.getX1(), reflectiveCurveTo2.getX1(), fTransform), MathHelpersKt.lerp(reflectiveCurveTo.getY1(), reflectiveCurveTo2.getY1(), fTransform), MathHelpersKt.lerp(reflectiveCurveTo.getX2(), reflectiveCurveTo2.getX2(), fTransform), MathHelpersKt.lerp(reflectiveCurveTo.getY2(), reflectiveCurveTo2.getY2(), fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeQuadTo) {
                    if (!(pathNode instanceof PathNode.RelativeQuadTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode2;
                    PathNode.RelativeQuadTo relativeQuadTo2 = (PathNode.RelativeQuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.RelativeQuadTo(MathHelpersKt.lerp(relativeQuadTo.getDx1(), relativeQuadTo2.getDx1(), fTransform), MathHelpersKt.lerp(relativeQuadTo.getDy1(), relativeQuadTo2.getDy1(), fTransform), MathHelpersKt.lerp(relativeQuadTo.getDx2(), relativeQuadTo2.getDx2(), fTransform), MathHelpersKt.lerp(relativeQuadTo.getDy2(), relativeQuadTo2.getDy2(), fTransform));
                } else if (pathNode2 instanceof PathNode.QuadTo) {
                    if (!(pathNode instanceof PathNode.QuadTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode2;
                    PathNode.QuadTo quadTo2 = (PathNode.QuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.QuadTo(MathHelpersKt.lerp(quadTo.getX1(), quadTo2.getX1(), fTransform), MathHelpersKt.lerp(quadTo.getY1(), quadTo2.getY1(), fTransform), MathHelpersKt.lerp(quadTo.getX2(), quadTo2.getX2(), fTransform), MathHelpersKt.lerp(quadTo.getY2(), quadTo2.getY2(), fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeReflectiveQuadTo) {
                    if (!(pathNode instanceof PathNode.RelativeReflectiveQuadTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode2;
                    PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo2 = (PathNode.RelativeReflectiveQuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.RelativeReflectiveQuadTo(MathHelpersKt.lerp(relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo2.getDx(), fTransform), MathHelpersKt.lerp(relativeReflectiveQuadTo.getDy(), relativeReflectiveQuadTo2.getDy(), fTransform));
                } else if (pathNode2 instanceof PathNode.ReflectiveQuadTo) {
                    if (!(pathNode instanceof PathNode.ReflectiveQuadTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.ReflectiveQuadTo reflectiveQuadTo2 = (PathNode.ReflectiveQuadTo) pathNode2;
                    PathNode.ReflectiveQuadTo reflectiveQuadTo3 = (PathNode.ReflectiveQuadTo) pathNode;
                    reflectiveQuadTo = new PathNode.ReflectiveQuadTo(MathHelpersKt.lerp(reflectiveQuadTo2.getX(), reflectiveQuadTo3.getX(), fTransform), MathHelpersKt.lerp(reflectiveQuadTo2.getY(), reflectiveQuadTo3.getY(), fTransform));
                } else if (pathNode2 instanceof PathNode.RelativeArcTo) {
                    if (!(pathNode instanceof PathNode.RelativeArcTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode2;
                    PathNode.RelativeArcTo relativeArcTo2 = (PathNode.RelativeArcTo) pathNode;
                    arcTo = new PathNode.RelativeArcTo(MathHelpersKt.lerp(relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo2.getHorizontalEllipseRadius(), fTransform), MathHelpersKt.lerp(relativeArcTo.getVerticalEllipseRadius(), relativeArcTo2.getVerticalEllipseRadius(), fTransform), MathHelpersKt.lerp(relativeArcTo.getTheta(), relativeArcTo2.getTheta(), fTransform), relativeArcTo.isMoreThanHalf, relativeArcTo.isPositiveArc, MathHelpersKt.lerp(relativeArcTo.getArcStartDx(), relativeArcTo2.getArcStartDx(), fTransform), MathHelpersKt.lerp(relativeArcTo.getArcStartDy(), relativeArcTo2.getArcStartDy(), fTransform));
                } else if (!(pathNode2 instanceof PathNode.ArcTo)) {
                    reflectiveQuadTo = PathNode.Close.INSTANCE;
                    if (!Intrinsics.areEqual(pathNode2, reflectiveQuadTo)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                } else {
                    if (!(pathNode instanceof PathNode.ArcTo)) {
                        Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                        return null;
                    }
                    PathNode.ArcTo arcTo2 = (PathNode.ArcTo) pathNode2;
                    PathNode.ArcTo arcTo3 = (PathNode.ArcTo) pathNode;
                    arcTo = new PathNode.ArcTo(MathHelpersKt.lerp(arcTo2.getHorizontalEllipseRadius(), arcTo3.getHorizontalEllipseRadius(), fTransform), MathHelpersKt.lerp(arcTo2.getVerticalEllipseRadius(), arcTo3.getVerticalEllipseRadius(), fTransform), MathHelpersKt.lerp(arcTo2.getTheta(), arcTo3.getTheta(), fTransform), arcTo2.isMoreThanHalf, arcTo2.isPositiveArc, MathHelpersKt.lerp(arcTo2.getArcStartX(), arcTo3.getArcStartX(), fTransform), MathHelpersKt.lerp(arcTo2.getArcStartY(), arcTo3.getArcStartY(), fTransform));
                }
                reflectiveQuadTo = arcTo;
            } else {
                if (!(pathNode instanceof PathNode.VerticalTo)) {
                    Path$$ExternalSyntheticBUOutline0.m("start and stop path nodes have different types");
                    return null;
                }
                reflectiveQuadTo = new PathNode.VerticalTo(MathHelpersKt.lerp(((PathNode.VerticalTo) pathNode2).getY(), ((PathNode.VerticalTo) pathNode).getY(), fTransform));
            }
            arrayList.add(reflectiveQuadTo);
        }
        return arrayList;
    }
}
