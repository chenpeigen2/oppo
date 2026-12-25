package com.coui.appcompat.animation.touchanimation.param;

import com.coui.iola.BezierData;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ITouchMotionTierParams {
    float getDeformRubberCurveRatio();

    float getDragSpringBounce();

    float getDragSpringResponse();

    BezierData getHandUpAreaBezier();

    int getHandUpLargeAreaRefWidthDp();

    float getHandUpLargeAreaSpringBounce();

    float getHandUpLargeAreaSpringResponse();

    float getHandUpMaxInitialVelocity();

    int getHandUpSmallAreaRefWidthDp();

    float getHandUpSpringBounce();

    float getHandUpSpringResponse();

    float getMaxDeformRubberDistance();

    @Deprecated
    float getMaxGestureDragDistance();

    float getMaxStretchDistance();

    float getRubberCurveRatio();

    void setDeformRubberCurveRatio(float f);

    void setMaxDeformRubberDistance(float f);

    @Deprecated
    void setMaxGestureDragDistance(float f);

    void setMaxStretchDistance(float f);

    void setRubberCurveRatio(float f);
}
