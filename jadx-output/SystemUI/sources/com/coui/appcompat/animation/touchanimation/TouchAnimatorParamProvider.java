package com.coui.appcompat.animation.touchanimation;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.param.ICommonParams;
import com.coui.appcompat.animation.touchanimation.param.ITouchMotionTierParams;
import com.coui.appcompat.animation.touchanimation.param.olivelink.CommonParams;
import com.coui.appcompat.animation.touchanimation.param.olivelink.CommonParamsExtKt;
import com.coui.appcompat.animation.touchanimation.param.olivelink.PressParams;
import com.coui.appcompat.animation.touchanimation.param.olivelink.PressParamsExtKt;
import com.coui.appcompat.animation.touchanimation.param.olivelink.TouchMotionTierParams;
import com.coui.appcompat.animation.touchanimation.param.olivelink.TouchMotionTierParamsExtKt;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TouchAnimatorParamProvider {
    public static final Companion Companion = new Companion();
    public static volatile int sMaxArea;
    public static volatile int sMinArea;
    public boolean mAutoDeformAnchorEnable;
    private COUITouchMotionAnimator.DeformAnchor mDeformAnchor = COUITouchMotionAnimator.DeformAnchor.CENTER;
    public boolean mDeformAnchorSet;
    private Rect mDragEffectBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int dp2px(Context context, float f) {
            return (int) Math.rint(RowView$$ExternalSyntheticOutline0.m(context, 1, f));
        }

        public final float dp2pxF(Context context, float f) {
            return RowView$$ExternalSyntheticOutline0.m(context, 1, f);
        }

        public final int getMaxArea(Context context) {
            if (TouchAnimatorParamProvider.sMaxArea == 0) {
                TouchAnimatorParamProvider.sMaxArea = dp2px(context, 68.0f) * dp2px(context, 328.0f);
            }
            return TouchAnimatorParamProvider.sMaxArea;
        }

        public final int getMinArea(Context context) {
            if (TouchAnimatorParamProvider.sMinArea == 0) {
                TouchAnimatorParamProvider.sMinArea = dp2px(context, 56.0f) * dp2px(context, 56.0f);
            }
            return TouchAnimatorParamProvider.sMinArea;
        }

        public final float px2dp(Context context, float f) {
            return f / context.getResources().getDisplayMetrics().density;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OlivelinkDefault extends TouchAnimatorParamProvider {
        private COUITouchMotionAnimator.AnimationParamsType mAnimationParamsType;
        private CommonParams mCommonOverride;
        private final Context mContext;
        private TouchMotionTierParams mTierOverride;
        public static final Companion Companion = new Companion();
        private static final String TAG = "OlivelinkDefaultParam";
        public static final boolean DEBUG = Log.isLoggable(TAG, 3);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        public OlivelinkDefault(Context context) {
            this.mContext = context;
        }

        @Override // com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider
        public void configureParams(TouchMotionParamConfig touchMotionParamConfig, int i, int i2) {
            if (touchMotionParamConfig == null || (touchMotionParamConfig.mSetFlags & 256) == 0) {
                this.mAnimationParamsType = null;
            } else {
                setAnimationParamsType(touchMotionParamConfig.getAnimationParamsType());
            }
            CommonParams commonParams = CommonParamsExtKt.get(CommonParams.Companion);
            TouchMotionTierParams touchMotionTierParams = TouchMotionTierParamsExtKt.get(TouchMotionTierParams.Companion);
            PressParamsExtKt.get(PressParams.Companion);
            if (touchMotionParamConfig != null) {
                this.mCommonOverride = commonParams.copy(commonParams.iolDeadZone, commonParams.iolDragDirection, commonParams.iolPivotX, commonParams.iolPivotY, commonParams.iolMaxScale, commonParams.iolK1, commonParams.iolK2, commonParams.iolPressMinimumVisibleChange, commonParams.iolPressHandUpMinimumVisibleChange, commonParams.iolDeformMinimumVisibleChange, commonParams.iolRubberMinimumVisibleChange);
                this.mTierOverride = touchMotionTierParams.copy(touchMotionTierParams.iolMaxStretchDistance, touchMotionTierParams.iolRubberCurveRatio, touchMotionTierParams.iolMaxDeformRubberDistance, touchMotionTierParams.iolDeformRubberCurveRatio, touchMotionTierParams.iolDragSpring, touchMotionTierParams.iolHandUpSpring, touchMotionTierParams.iolHandUpSpringLargeArea, touchMotionTierParams.iolHandUpMaxInitialVelocity, touchMotionTierParams.iolHandUpSmallAreaRefWidthDp, touchMotionTierParams.iolHandUpLargeAreaRefWidthDp, touchMotionTierParams.iolHandUpAreaBezier, touchMotionTierParams.iolHandUpAreaAttenuationEnabled);
            } else {
                this.mCommonOverride = null;
                this.mTierOverride = null;
            }
            applyConfig(this.mContext, touchMotionParamConfig);
            if (DEBUG) {
                Log.d(TAG, "configureParams tier = " + getTierParams().getClass().getSimpleName() + " w = " + i + " h = " + i2 + ", mCommonOverride = " + this.mCommonOverride + ", mTierOverride = " + this.mTierOverride);
            }
        }

        @Override // com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider
        public COUITouchMotionAnimator.AnimationParamsType getAnimationParamsType() {
            return this.mAnimationParamsType;
        }

        @Override // com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider
        public ICommonParams getCommonParams() {
            CommonParams commonParams = this.mCommonOverride;
            return commonParams != null ? commonParams : CommonParamsExtKt.get(CommonParams.Companion);
        }

        @Override // com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider
        public PressParams getPressParams() {
            return PressParamsExtKt.get(PressParams.Companion);
        }

        @Override // com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider
        public ITouchMotionTierParams getTierParams() {
            TouchMotionTierParams touchMotionTierParams = this.mTierOverride;
            return touchMotionTierParams != null ? touchMotionTierParams : TouchMotionTierParamsExtKt.get(TouchMotionTierParams.Companion);
        }

        @Override // com.coui.appcompat.animation.touchanimation.TouchAnimatorParamProvider
        public void setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType animationParamsType) {
            this.mAnimationParamsType = animationParamsType;
        }
    }

    public static final int dp2px(Context context, float f) {
        return Companion.dp2px(context, f);
    }

    public static final float dp2pxF(Context context, float f) {
        return Companion.dp2pxF(context, f);
    }

    public static final int getMaxArea(Context context) {
        return Companion.getMaxArea(context);
    }

    public static final int getMinArea(Context context) {
        return Companion.getMinArea(context);
    }

    public static final float px2dp(Context context, float f) {
        return Companion.px2dp(context, f);
    }

    public final void applyConfig(Context context, TouchMotionParamConfig touchMotionParamConfig) {
        int i;
        int i2;
        int i3;
        if (touchMotionParamConfig == null) {
            return;
        }
        ITouchMotionTierParams tierParams = getTierParams();
        ICommonParams commonParams = getCommonParams();
        int i4 = touchMotionParamConfig.mSetFlags;
        if ((i4 & 1) != 0) {
            commonParams.setDeadZone(touchMotionParamConfig.getDeadZone());
        } else {
            if ((i4 & 2) != 0) {
                commonParams.setDeadZone(touchMotionParamConfig.getDeadZoneX());
            }
            if ((touchMotionParamConfig.mSetFlags & 4) != 0) {
                commonParams.setDeadZone(touchMotionParamConfig.getDeadZoneY());
            }
        }
        if ((touchMotionParamConfig.mSetFlags & 8) != 0) {
            commonParams.setPivotX(touchMotionParamConfig.getPivotX());
        }
        if ((touchMotionParamConfig.mSetFlags & 16) != 0) {
            commonParams.setPivotY(touchMotionParamConfig.getPivotY());
        }
        if ((touchMotionParamConfig.mSetFlags & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0) {
            COUITouchMotionAnimator.DeformAnchor deformAnchor = touchMotionParamConfig.getDeformAnchor();
            if (deformAnchor == null) {
                deformAnchor = COUITouchMotionAnimator.DeformAnchor.CENTER;
            }
            this.mDeformAnchor = deformAnchor;
            this.mDeformAnchorSet = true;
        }
        int i5 = touchMotionParamConfig.mSetFlags;
        if ((131072 & i5) != 0) {
            this.mAutoDeformAnchorEnable = touchMotionParamConfig.mAutoDeformAnchorEnable;
        }
        if ((i5 & 32) != 0) {
            commonParams.setDragDirection(touchMotionParamConfig.getDragDirection());
        }
        int i6 = touchMotionParamConfig.mSetFlags;
        if ((i6 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 || (i2 = i6 & 4096) != 0 || (i3 = i6 & 128) != 0 || i2 != 0 || i3 != 0) {
            tierParams.setMaxDeformRubberDistance(Companion.px2dp(context, touchMotionParamConfig.getMaxDeformRubberDistance()));
        } else if (i3 != 0 || i2 != 0) {
            tierParams.setMaxDeformRubberDistance(Companion.px2dp(context, touchMotionParamConfig.getMaxDragDistance()));
        }
        int i7 = touchMotionParamConfig.mSetFlags;
        int i8 = i7 & 2048;
        if (i8 != 0 || (i = i7 & 512) != 0) {
            tierParams.setMaxStretchDistance(Companion.px2dp(context, touchMotionParamConfig.getMaxStretchDistance()));
        } else if (i != 0 || i8 != 0) {
            tierParams.setMaxStretchDistance(Companion.px2dp(context, touchMotionParamConfig.getRubberBandMaxDistance()));
        }
        if ((touchMotionParamConfig.mSetFlags & 8192) != 0) {
            tierParams.setRubberCurveRatio(touchMotionParamConfig.getRubberCurveRatio());
        }
        if ((touchMotionParamConfig.mSetFlags & 32768) != 0) {
            tierParams.setDeformRubberCurveRatio(touchMotionParamConfig.getDeformRubberCurveRatio());
        }
        if ((touchMotionParamConfig.mSetFlags & 1024) != 0) {
            Rect dragEffectBounds = touchMotionParamConfig.getDragEffectBounds();
            if (dragEffectBounds.isEmpty()) {
                dragEffectBounds = null;
            }
            this.mDragEffectBounds = dragEffectBounds;
        }
    }

    public abstract void configureParams(TouchMotionParamConfig touchMotionParamConfig, int i, int i2);

    public abstract COUITouchMotionAnimator.AnimationParamsType getAnimationParamsType();

    public abstract ICommonParams getCommonParams();

    public final COUITouchMotionAnimator.DeformAnchor getDeformAnchor() {
        return this.mDeformAnchor;
    }

    @Deprecated
    public ITouchMotionTierParams getDeformParams() {
        return getTierParams();
    }

    public final Rect getDragEffectBoundsForHitTest() {
        return this.mDragEffectBounds;
    }

    public abstract PressParams getPressParams();

    @Deprecated
    public ITouchMotionTierParams getRubberParams() {
        return getTierParams();
    }

    public abstract ITouchMotionTierParams getTierParams();

    public abstract void setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType animationParamsType);

    public TouchMotionParamConfig toConfig(Context context) {
        TouchMotionParamConfig touchMotionParamConfig = new TouchMotionParamConfig();
        ITouchMotionTierParams tierParams = getTierParams();
        touchMotionParamConfig.setDeadZone(getCommonParams().getDeadZone());
        touchMotionParamConfig.setPivotX(getCommonParams().getPivotX());
        touchMotionParamConfig.setPivotY(getCommonParams().getPivotY());
        touchMotionParamConfig.setDeformAnchor(this.mDeformAnchor);
        touchMotionParamConfig.setAutoDeformAnchorEnable(this.mAutoDeformAnchorEnable);
        touchMotionParamConfig.setDragDirection(getCommonParams().getDragDirection());
        Companion companion = Companion;
        touchMotionParamConfig.setMaxStretchDistance(companion.dp2pxF(context, tierParams.getMaxStretchDistance()));
        touchMotionParamConfig.setMaxDeformRubberDistance(companion.dp2pxF(context, tierParams.getMaxDeformRubberDistance()));
        touchMotionParamConfig.setRubberCurveRatio(tierParams.getRubberCurveRatio());
        touchMotionParamConfig.setDeformRubberCurveRatio(tierParams.getDeformRubberCurveRatio());
        COUITouchMotionAnimator.AnimationParamsType animationParamsType = getAnimationParamsType();
        if (animationParamsType != null) {
            touchMotionParamConfig.setAnimationParamsType(animationParamsType);
        }
        Rect rect = this.mDragEffectBounds;
        if (rect != null && !rect.isEmpty()) {
            touchMotionParamConfig.setDragEffectBounds(new Rect(rect));
        }
        return touchMotionParamConfig;
    }
}
