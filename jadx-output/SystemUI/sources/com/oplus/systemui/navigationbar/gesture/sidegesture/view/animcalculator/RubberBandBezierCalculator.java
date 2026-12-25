package com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator;

import android.content.Context;
import android.graphics.PointF;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.navigationbar.SideGestureConfigurationEx;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.navigationbar.gesture.olivelink.NavBarOliveLinkConnector;
import com.oplus.systemui.navigationbar.gesture.utils.RubberbandKt;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RubberBandBezierCalculator extends BaseBezierCalculator {
    public static final Companion Companion = new Companion();
    private COUISpringAnimation followHandXAnim;
    private COUISpringAnimation followHandYAnim;
    private final Spring springFollowHandConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public RubberBandBezierCalculator(Context context, int i, int i2, SideGestureConfigurationEx sideGestureConfigurationEx, BezierCalculationCallback bezierCalculationCallback) {
        super(context, i, i2, sideGestureConfigurationEx, bezierCalculationCallback);
        this.springFollowHandConfig = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, NavBarOliveLinkConnector.SEP_NAV_BAR_NAME, "侧滑手势弹性跟手Spring参数", 0.0f, 0.1f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
    }

    @Override // com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator.BaseBezierCalculator
    public PointF calculateTargetPoint(PointF pointF) {
        PointF pointF2 = new PointF();
        float downY = pointF.y - getDownY();
        NavBarOliveLinkConnector navBarOliveLinkConnector = NavBarOliveLinkConnector.INSTANCE;
        int downY2 = (int) (getDownY() + RubberbandKt.calculateRubberBand(navBarOliveLinkConnector.getRUBBER_BAND_RATIO_Y().get().floatValue(), downY, getConfiguration().getRubberbandMaxDistanceY()));
        pointF2.y = getConfiguration().boundToRange(downY2, getConfiguration().getAnimRadius() + ((int) (getScreenHeight() * 0.0f)), getScreenHeight() - getConfiguration().getAnimRadius());
        if (getPosition() == 0) {
            pointF2.x = RubberbandKt.calculateRubberBand(navBarOliveLinkConnector.getRUBBER_BAND_RATIO_X().get().floatValue(), pointF.x, getConfiguration().getRubberbandMaxDistance());
            return pointF2;
        }
        if (getPosition() == 1) {
            pointF2.x = getScreenWidth() - RubberbandKt.calculateRubberBand(navBarOliveLinkConnector.getRUBBER_BAND_RATIO_X().get().floatValue(), getScreenWidth() - pointF.x, getConfiguration().getRubberbandMaxDistance());
        }
        return pointF2;
    }

    @Override // com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator.BaseBezierCalculator
    public void gestureFinished(PointF pointF) {
        COUISpringAnimation cOUISpringAnimation = this.followHandXAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.followHandYAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
    }

    @Override // com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator.BaseBezierCalculator
    public final void initAnim() {
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(this.springFollowHandConfig.bounce());
        cOUISpringForce.setResponse(this.springFollowHandConfig.response());
        cOUISpringAnimation.setEnableNonMainThread(true);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        RubberBandBezierCalculator$initAnim$1$2 rubberBandBezierCalculator$initAnim$1$2 = new RubberBandBezierCalculator$initAnim$1$2(0);
        rubberBandBezierCalculator$initAnim$1$2.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(rubberBandBezierCalculator$initAnim$1$2);
        this.followHandYAnim = cOUISpringAnimation;
        COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
        COUISpringForce cOUISpringForce2 = new COUISpringForce();
        cOUISpringForce2.setBounce(this.springFollowHandConfig.bounce());
        cOUISpringForce2.setResponse(this.springFollowHandConfig.response());
        cOUISpringAnimation2.setEnableNonMainThread(true);
        cOUISpringAnimation2.setSpring(cOUISpringForce2);
        RubberBandBezierCalculator$initAnim$1$2 rubberBandBezierCalculator$initAnim$1$22 = new RubberBandBezierCalculator$initAnim$1$2(1);
        rubberBandBezierCalculator$initAnim$1$22.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimation2.addUpdateListener(rubberBandBezierCalculator$initAnim$1$22);
        this.followHandXAnim = cOUISpringAnimation2;
        if (this.chainFromPreviousExit) {
            COUISpringAnimation cOUISpringAnimation3 = this.followHandYAnim;
            if (cOUISpringAnimation3 != null) {
                return;
            }
            return;
        }
        int position = getPosition();
        COUISpringAnimation cOUISpringAnimation4 = this.followHandXAnim;
        if (position == 0) {
            if (cOUISpringAnimation4 != null) {
            }
        } else if (cOUISpringAnimation4 != null) {
        }
        COUISpringAnimation cOUISpringAnimation5 = this.followHandYAnim;
        if (cOUISpringAnimation5 != null) {
        }
    }

    @Override // com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator.BaseBezierCalculator
    public final void reset() {
        COUISpringAnimation cOUISpringAnimation = this.followHandXAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.followHandYAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        this.followHandXAnim = null;
        this.followHandYAnim = null;
    }

    @Override // com.oplus.systemui.navigationbar.gesture.sidegesture.view.animcalculator.BaseBezierCalculator
    public void updateTargetPoint(PointF pointF) {
        COUISpringAnimation cOUISpringAnimation = this.followHandXAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.animateToFinalPosition(pointF.x);
        }
        COUISpringAnimation cOUISpringAnimation2 = this.followHandYAnim;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.animateToFinalPosition(pointF.y);
        }
    }
}
