package com.oplus.anim.animation.keyframe;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.anim.animation.content.RoundedCornersContent;
import com.oplus.anim.animation.content.ShapeModifierContent;
import com.oplus.anim.model.CubicCurveData;
import com.oplus.anim.model.content.ShapeData;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.Keyframe;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShapeKeyframeAnimation extends BaseKeyframeAnimation {
    public List shapeModifiers;
    public Path tempPath;
    public ShapeData tempShapeData;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [int] */
    /* JADX WARN: Type inference failed for: r10v15, types: [int] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [int] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation
    public final Object getValue(Keyframe keyframe, float f) {
        ShapeData shapeData;
        float f2;
        boolean z;
        ShapeData shapeData2 = (ShapeData) keyframe.startValue;
        ShapeData shapeData3 = (ShapeData) keyframe.endValue;
        ShapeData shapeData4 = this.tempShapeData;
        if (shapeData4.initialPoint == null) {
            shapeData4.initialPoint = new PointF();
        }
        boolean z2 = false;
        boolean z3 = true;
        shapeData4.closed = shapeData2.closed || shapeData3.closed;
        if (shapeData2.getCurves().size() != shapeData3.getCurves().size()) {
            Logger.warning("Curves must have the same number of control points. Shape 1: " + shapeData2.getCurves().size() + "\tShape 2: " + shapeData3.getCurves().size());
        }
        int iMin = Math.min(shapeData2.getCurves().size(), shapeData3.getCurves().size());
        int size = ((ArrayList) shapeData4.curves).size();
        List list = shapeData4.curves;
        if (size < iMin) {
            for (int size2 = ((ArrayList) list).size(); size2 < iMin; size2++) {
                shapeData4.curves.add(new CubicCurveData());
            }
        } else if (((ArrayList) list).size() > iMin) {
            for (int size3 = ((ArrayList) shapeData4.curves).size() - 1; size3 >= iMin; size3--) {
                List list2 = shapeData4.curves;
                list2.remove(((ArrayList) list2).size() - 1);
            }
        }
        PointF initialPoint = shapeData2.getInitialPoint();
        PointF initialPoint2 = shapeData3.getInitialPoint();
        shapeData4.setInitialPoint(MiscUtils.lerp(initialPoint.x, initialPoint2.x, f), MiscUtils.lerp(initialPoint.y, initialPoint2.y, f));
        int size4 = ((ArrayList) shapeData4.curves).size() - 1;
        while (size4 >= 0) {
            CubicCurveData cubicCurveData = shapeData2.getCurves().get(size4);
            CubicCurveData cubicCurveData2 = shapeData3.getCurves().get(size4);
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF controlPoint2 = cubicCurveData.getControlPoint2();
            PointF vertex = cubicCurveData.getVertex();
            PointF controlPoint12 = cubicCurveData2.getControlPoint1();
            PointF controlPoint22 = cubicCurveData2.getControlPoint2();
            PointF vertex2 = cubicCurveData2.getVertex();
            ((CubicCurveData) ((ArrayList) shapeData4.curves).get(size4)).controlPoint1.set(MiscUtils.lerp(controlPoint1.x, controlPoint12.x, f), MiscUtils.lerp(controlPoint1.y, controlPoint12.y, f));
            ((CubicCurveData) ((ArrayList) shapeData4.curves).get(size4)).controlPoint2.set(MiscUtils.lerp(controlPoint2.x, controlPoint22.x, f), MiscUtils.lerp(controlPoint2.y, controlPoint22.y, f));
            ((CubicCurveData) ((ArrayList) shapeData4.curves).get(size4)).vertex.set(MiscUtils.lerp(vertex.x, vertex2.x, f), MiscUtils.lerp(vertex.y, vertex2.y, f));
            size4--;
            z3 = z3;
        }
        boolean z4 = z3;
        List list3 = this.shapeModifiers;
        if (list3 != null) {
            int size5 = list3.size() - 1;
            while (size5 >= 0) {
                RoundedCornersContent roundedCornersContent = (RoundedCornersContent) ((ShapeModifierContent) this.shapeModifiers.get(size5));
                roundedCornersContent.getClass();
                List<CubicCurveData> curves = shapeData4.getCurves();
                if (curves.size() > 2) {
                    float fFloatValue = ((Float) roundedCornersContent.roundedCorners.getValue()).floatValue();
                    if (fFloatValue != 0.0f) {
                        List<CubicCurveData> curves2 = shapeData4.getCurves();
                        boolean z5 = shapeData4.closed;
                        int size6 = curves2.size() - 1;
                        ?? r11 = z2;
                        while (size6 >= 0) {
                            CubicCurveData cubicCurveData3 = curves2.get(size6);
                            CubicCurveData cubicCurveData4 = curves2.get(RoundedCornersContent.floorMod(size6 - 1, curves2.size()));
                            PointF vertex3 = (size6 != 0 || z5) ? cubicCurveData4.getVertex() : shapeData4.getInitialPoint();
                            int i = (((size6 != 0 || z5) ? cubicCurveData4.getControlPoint2() : vertex3).equals(vertex3) && cubicCurveData3.getControlPoint1().equals(vertex3) && !((shapeData4.closed || size6 != 0 || size6 != curves2.size() + (-1)) ? z2 : z4)) ? r11 + 2 : r11 + 1;
                            size6--;
                            r11 = i;
                        }
                        ShapeData shapeData5 = roundedCornersContent.shapeData;
                        if (shapeData5 == null || shapeData5.getCurves().size() != r11) {
                            ArrayList arrayList = new ArrayList((int) r11);
                            for (?? r10 = z2; r10 < r11; r10++) {
                                arrayList.add(new CubicCurveData());
                            }
                            roundedCornersContent.shapeData = new ShapeData(new PointF(0.0f, 0.0f), z2, arrayList);
                        }
                        roundedCornersContent.shapeData.setClosed(z5);
                        ShapeData shapeData6 = roundedCornersContent.shapeData;
                        shapeData6.setInitialPoint(shapeData4.getInitialPoint().x, shapeData4.getInitialPoint().y);
                        List<CubicCurveData> curves3 = shapeData6.getCurves();
                        boolean z6 = shapeData4.closed;
                        boolean z7 = z2;
                        ?? r102 = z7;
                        ?? r9 = z7;
                        while (r9 < curves.size()) {
                            CubicCurveData cubicCurveData5 = curves.get(r9);
                            CubicCurveData cubicCurveData6 = curves.get(RoundedCornersContent.floorMod(r9 - 1, curves.size()));
                            CubicCurveData cubicCurveData7 = curves.get(RoundedCornersContent.floorMod(r9 - 2, curves.size()));
                            PointF vertex4 = (r9 != 0 || z6) ? cubicCurveData6.getVertex() : shapeData4.getInitialPoint();
                            PointF controlPoint23 = (r9 != 0 || z6) ? cubicCurveData6.getControlPoint2() : vertex4;
                            PointF controlPoint13 = cubicCurveData5.getControlPoint1();
                            PointF vertex5 = cubicCurveData7.getVertex();
                            int i2 = size5;
                            PointF vertex6 = cubicCurveData5.getVertex();
                            List<CubicCurveData> list4 = curves;
                            boolean z8 = (!shapeData4.closed && r9 == 0 && r9 == list4.size() + (-1)) ? z4 : false;
                            if (controlPoint23.equals(vertex4) && controlPoint13.equals(vertex4) && !z8) {
                                float f3 = vertex4.x;
                                float f4 = f3 - vertex5.x;
                                float f5 = vertex4.y;
                                float f6 = f5 - vertex5.y;
                                float f7 = vertex6.x - f3;
                                float f8 = vertex6.y - f5;
                                shapeData = shapeData4;
                                f2 = fFloatValue;
                                float fHypot = (float) Math.hypot(f4, f6);
                                float fHypot2 = (float) Math.hypot(f7, f8);
                                float fMin = Math.min(f2 / fHypot, 0.5f);
                                float fMin2 = Math.min(f2 / fHypot2, 0.5f);
                                float f9 = vertex4.x;
                                float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(vertex5.x, f9, fMin, f9);
                                float f10 = vertex4.y;
                                float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(vertex5.y, f10, fMin, f10);
                                float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(vertex6.x, f9, fMin2, f9);
                                float fM4 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(vertex6.y, f10, fMin2, f10);
                                float fM5 = MonoSpline$$ExternalSyntheticOutline0.m(fM, f9, 0.5519f, fM);
                                float fM6 = MonoSpline$$ExternalSyntheticOutline0.m(fM2, f10, 0.5519f, fM2);
                                float fM7 = MonoSpline$$ExternalSyntheticOutline0.m(fM3, f9, 0.5519f, fM3);
                                float fM8 = MonoSpline$$ExternalSyntheticOutline0.m(fM4, f10, 0.5519f, fM4);
                                CubicCurveData cubicCurveData8 = curves3.get(RoundedCornersContent.floorMod(r102 - 1, curves3.size()));
                                CubicCurveData cubicCurveData9 = curves3.get(r102);
                                z = z6;
                                cubicCurveData8.controlPoint2.set(fM, fM2);
                                cubicCurveData8.vertex.set(fM, fM2);
                                if (r9 == 0) {
                                    shapeData6.setInitialPoint(fM, fM2);
                                }
                                cubicCurveData9.controlPoint1.set(fM5, fM6);
                                CubicCurveData cubicCurveData10 = curves3.get(r102 + 1);
                                cubicCurveData9.controlPoint2.set(fM7, fM8);
                                cubicCurveData9.vertex.set(fM3, fM4);
                                cubicCurveData10.controlPoint1.set(fM3, fM4);
                                r102 += 2;
                            } else {
                                shapeData = shapeData4;
                                f2 = fFloatValue;
                                z = z6;
                                CubicCurveData cubicCurveData11 = curves3.get(RoundedCornersContent.floorMod(r102 - 1, curves3.size()));
                                CubicCurveData cubicCurveData12 = curves3.get(r102);
                                cubicCurveData11.controlPoint2.set(cubicCurveData6.getControlPoint2().x, cubicCurveData6.getControlPoint2().y);
                                cubicCurveData11.vertex.set(cubicCurveData6.getVertex().x, cubicCurveData6.getVertex().y);
                                cubicCurveData12.controlPoint1.set(cubicCurveData5.getControlPoint1().x, cubicCurveData5.getControlPoint1().y);
                                r102++;
                            }
                            size5 = i2;
                            curves = list4;
                            shapeData4 = shapeData;
                            fFloatValue = f2;
                            z6 = z;
                            r9++;
                        }
                        shapeData4 = shapeData6;
                    }
                }
                size5--;
                z2 = false;
            }
        }
        Path path = this.tempPath;
        path.reset();
        PointF initialPoint3 = shapeData4.getInitialPoint();
        path.moveTo(initialPoint3.x, initialPoint3.y);
        MiscUtils.pathFromDataCurrentPoint.set(initialPoint3.x, initialPoint3.y);
        for (int i3 = 0; i3 < shapeData4.getCurves().size(); i3++) {
            CubicCurveData cubicCurveData13 = shapeData4.getCurves().get(i3);
            PointF controlPoint14 = cubicCurveData13.getControlPoint1();
            PointF controlPoint24 = cubicCurveData13.getControlPoint2();
            PointF vertex7 = cubicCurveData13.getVertex();
            PointF pointF = MiscUtils.pathFromDataCurrentPoint;
            if (controlPoint14.equals(pointF) && controlPoint24.equals(vertex7)) {
                path.lineTo(vertex7.x, vertex7.y);
            } else {
                path.cubicTo(controlPoint14.x, controlPoint14.y, controlPoint24.x, controlPoint24.y, vertex7.x, vertex7.y);
            }
            pointF.set(vertex7.x, vertex7.y);
        }
        if (shapeData4.closed) {
            path.close();
        }
        return this.tempPath;
    }

    public void setShapeModifiers(List<ShapeModifierContent> list) {
        this.shapeModifiers = list;
    }
}
