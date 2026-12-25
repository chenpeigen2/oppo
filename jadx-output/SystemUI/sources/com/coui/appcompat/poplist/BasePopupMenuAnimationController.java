package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.View;
import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.anim.ability.MenuTransitionUnit;
import com.coui.appcompat.anim.ability.ParentInfluenceUnit;
import com.coui.appcompat.anim.ability.PopupMotionAnimateKitBridgeUnit;
import com.coui.appcompat.anim.ability.PopupMotionAnimateKitController;
import com.coui.appcompat.anim.ability.SubMenuTransitionUnit;
import com.coui.appcompat.anim.param.PopupGravityMotionParams;
import com.coui.appcompat.anim.param.PopupGravityMotionParamsExtKt;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.rt.RtViewWrites;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.TouchMotionParamConfig;
import com.coui.appcompat.log.COUILog;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class BasePopupMenuAnimationController {
    public PopupMenuDomain mDomain;
    public RoundFrameLayout mMainMenuRoot;
    public COUIPopupTouchMotionAnimator mMainMenuTouchAnimator;
    public COUIComposeMotionAnimator.OnAnimationUpdateCallback mMainMenuUpdateCallback;
    public MenuTransitionUnit mMenuTransitionUnit;
    public ParentInfluenceUnit mParentInfluenceUnit;
    public View mRootView;
    public RoundFrameLayout mSubMenuRoot;
    public COUIPopupTouchMotionAnimator mSubMenuTouchAnimator;
    public SubMenuTransitionUnit mSubMenuTransitionUnit;
    public COUIComposeMotionAnimator.OnAnimationUpdateCallback mSubMenuUpdateCallback;
    public float mLastGlobalTranslateX = 0.0f;
    public float mLastGlobalTranslateY = 0.0f;
    public float mLastGlobalScaleX = 1.0f;
    public float mLastGlobalScaleY = 1.0f;
    public float mRootViewAlpha = 1.0f;
    public final float[] mMainMenuPopupPathOffset = new float[2];
    public OnMenuStateChangedListener mMenuStateChangedListener = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMenuStateChangedListener {
    }

    public static void applyMainMenuRootAlphaFromGlobal(float f, View view) {
        if (view == null) {
            return;
        }
        if (!(view instanceof RoundFrameLayout) || !((RoundFrameLayout) view).getUseBackgroundBlur()) {
            f = 1.0f;
        }
        RtViewWrites.setAlpha(view, f, false);
    }

    public static void applyMainMenuScaleFromCollector(COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator, RoundFrameLayout roundFrameLayout, float f, float f2, float f3, float f4) {
        if (roundFrameLayout == null || cOUIPopupTouchMotionAnimator == null) {
            return;
        }
        PopupMotionAnimateKitBridgeUnit bridge = cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getBridge();
        if (!bridge.isViewRtDrivesScale()) {
            RtViewWrites.setScaleXY(roundFrameLayout, f * f3, f2 * f4, false);
        } else {
            if (f3 == 1.0f && f4 == 1.0f) {
                return;
            }
            float currentScale = bridge.getCurrentScale();
            RtViewWrites.setScaleXY(roundFrameLayout, f3 * currentScale, currentScale * f4, false);
        }
    }

    public static void applyMainMenuTranslationFromCollector(COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator, RoundFrameLayout roundFrameLayout, float f, float f2, float f3) {
        if (roundFrameLayout == null || cOUIPopupTouchMotionAnimator == null) {
            return;
        }
        if ((cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getBridge().viewRtDriveMask & 2) == 0) {
            RtViewWrites.setTranslationXY(roundFrameLayout, f, f2 + f3, false);
        } else if (f3 != 0.0f) {
            RtViewWrites.setTranslationY(roundFrameLayout, roundFrameLayout.getTranslationY() + f3, false);
        }
    }

    public static void applyPopupAlphaFromCollector(COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator, View view, RoundFrameLayout roundFrameLayout, float f) {
        if (cOUIPopupTouchMotionAnimator == null) {
            setPopupMenuAlpha(view, f, false);
            applyMainMenuRootAlphaFromGlobal(f, roundFrameLayout);
            return;
        }
        PopupMotionAnimateKitBridgeUnit bridge = cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getBridge();
        if ((bridge.viewRtDriveMask & 4) == 0) {
            setPopupMenuAlpha(view, f, false);
            applyMainMenuRootAlphaFromGlobal(f, roundFrameLayout);
        } else {
            float currentAlpha = bridge.getCurrentAlpha();
            setPopupMenuAlpha(view, currentAlpha, false);
            applyMainMenuRootAlphaFromGlobal(currentAlpha, roundFrameLayout);
        }
    }

    public static void setPopupMenuAlpha(View view, float f, boolean z) {
        if (view == null) {
            return;
        }
        RtViewWrites.setAlpha(view, f, z && !((view instanceof RoundFrameLayout) && ((RoundFrameLayout) view).getUseBackgroundBlur()));
    }

    public final void applySubMenuVisibilityForBlurAlpha(float f) {
        RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
        if (roundFrameLayout == null) {
            return;
        }
        if (roundFrameLayout.getUseBackgroundBlur()) {
            int i = f <= 0.1f ? 4 : 0;
            if (this.mSubMenuRoot.getVisibility() != i) {
                this.mSubMenuRoot.setVisibility(i);
                return;
            }
            return;
        }
        if (this.mSubMenuRoot.getVisibility() == 0 || f <= 0.1f) {
            return;
        }
        this.mSubMenuRoot.setVisibility(0);
    }

    public final void configureMainMenuPopupPathGeometryOnDomain() {
        Rect rect;
        PopupMenuDomain popupMenuDomain = this.mDomain;
        float[] fArr = this.mMainMenuPopupPathOffset;
        if (popupMenuDomain == null || popupMenuDomain.mMainMenu.isEmpty() || (rect = this.mDomain.mAnchor) == null || (rect.isEmpty() && !(rect.left == rect.right && rect.top == rect.bottom))) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            return;
        }
        PopupGravityMotionParams popupGravityMotionParams = PopupGravityMotionParamsExtKt.get(PopupGravityMotionParams.Companion, PopupMotionAnimateKitController.POPUP_MOTION_INSTANCE_KEY, null);
        PopupMenuDomain popupMenuDomain2 = this.mDomain;
        if (popupGravityMotionParams == null) {
            int i = popupMenuDomain2.mPathAnchorModeOverride;
            popupMenuDomain2.computeMainMenuPopupPathAnchorOffset(0.0f, i != -1 ? i : 0, Float.isNaN(popupMenuDomain2.mPathAnchorAutoPaddingOverride) ? 0.0f : popupMenuDomain2.mPathAnchorAutoPaddingOverride, -1, fArr);
            return;
        }
        popupMenuDomain2.getClass();
        float pathAnchorEdgeOffsetY = popupGravityMotionParams.getPathAnchorEdgeOffsetY();
        float pathAnchorMode = popupGravityMotionParams.getPathAnchorMode();
        int i2 = popupMenuDomain2.mPathAnchorModeOverride;
        int i3 = i2 == -1 ? pathAnchorMode >= 1.0f ? 1 : 0 : i2;
        float pathAnchorAutoPadding = popupGravityMotionParams.getPathAnchorAutoPadding();
        if (!Float.isNaN(popupMenuDomain2.mPathAnchorAutoPaddingOverride)) {
            pathAnchorAutoPadding = popupMenuDomain2.mPathAnchorAutoPaddingOverride;
        }
        int iRound = Math.round(popupGravityMotionParams.getPathAnchorSlotOverride());
        popupMenuDomain2.computeMainMenuPopupPathAnchorOffset(pathAnchorEdgeOffsetY, i3, pathAnchorAutoPadding, (iRound == 0 || iRound == 1 || iRound == 2) ? iRound : -1, fArr);
    }

    public abstract void detach();

    public abstract void ensureSubMenuCallback();

    public abstract boolean isSubMenuVisible();

    public final void prepareMainMenuEnterBeforePopupAnim() {
        View childAt;
        View childAt2;
        if (this.mMainMenuRoot == null) {
            return;
        }
        if (this.mMainMenuTouchAnimator == null) {
            setPopupMenuAlpha(this.mRootView, 1.0f, false);
            setPopupMenuAlpha(this.mMainMenuRoot, 1.0f, false);
            RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
            if (roundFrameLayout == null || (childAt2 = roundFrameLayout.getChildAt(0)) == null) {
                return;
            }
            setPopupMenuAlpha(childAt2, 1.0f, false);
            return;
        }
        setPopupMenuAlpha(this.mRootView, 0.0f, false);
        setPopupMenuAlpha(this.mMainMenuRoot, 0.0f, false);
        RoundFrameLayout roundFrameLayout2 = this.mMainMenuRoot;
        if (roundFrameLayout2 != null) {
            RtViewWrites.setScaleXY(roundFrameLayout2, 0.0f, 0.0f, false);
        }
        RoundFrameLayout roundFrameLayout3 = this.mMainMenuRoot;
        if (roundFrameLayout3 == null || (childAt = roundFrameLayout3.getChildAt(0)) == null) {
            return;
        }
        RtViewWrites.setAlpha(childAt, 0.0f, false);
    }

    public final void prepareSubMenuEnterBeforeAnim(float f, float f2) {
        RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
        if (roundFrameLayout == null) {
            return;
        }
        if (this.mSubMenuTouchAnimator == null) {
            setPopupMenuAlpha(roundFrameLayout, 1.0f, false);
            RoundFrameLayout roundFrameLayout2 = this.mSubMenuRoot;
            if (roundFrameLayout2 == null) {
                return;
            }
            RtViewWrites.setScaleXY(roundFrameLayout2, 1.0f, 1.0f, false);
            return;
        }
        RtViewWrites.setAlpha(roundFrameLayout, f, false);
        RoundFrameLayout roundFrameLayout3 = this.mSubMenuRoot;
        if (roundFrameLayout3 != null) {
            RtViewWrites.setScaleXY(roundFrameLayout3, f2, f2, false);
        }
        if (this.mSubMenuRoot.getVisibility() == 8) {
            this.mSubMenuRoot.setVisibility(4);
        }
    }

    public void setDomain(PopupMenuDomain popupMenuDomain) {
        this.mDomain = popupMenuDomain;
    }

    public final void setMainMenuSize(int i, int i2) {
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            cOUIPopupTouchMotionAnimator.onSizeChange(i, i2);
            return;
        }
        COUILog.w("PopupAnimController", "[PopupLifecycle] setMainMenuSize skipped, animator is null, size=" + i + SurfaceAnimValueHolder.PROPERTY_X + i2);
    }

    public void setMainMenuView(RoundFrameLayout roundFrameLayout) {
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator;
        this.mMainMenuRoot = roundFrameLayout;
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator2 != null) {
            cOUIPopupTouchMotionAnimator2.cancel();
            COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator3 = this.mMainMenuTouchAnimator;
            cOUIPopupTouchMotionAnimator3.mKitController.clearPopupMotionAnimationState();
            cOUIPopupTouchMotionAnimator3.mPopupMotionEndListener = null;
            this.mMainMenuTouchAnimator.dispose();
        }
        if (roundFrameLayout == null) {
            cOUIPopupTouchMotionAnimator = null;
        } else {
            cOUIPopupTouchMotionAnimator = new COUIPopupTouchMotionAnimator(roundFrameLayout.getContext(), 0);
            cOUIPopupTouchMotionAnimator.setTouchMotionTarget(roundFrameLayout);
            cOUIPopupTouchMotionAnimator.setDeformationCollectorOnly(true).setRubberCollectorOnly(true).setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(false);
            cOUIPopupTouchMotionAnimator.config(new TouchMotionParamConfig().setAnimationParamsType(COUITouchMotionAnimator.AnimationParamsType.MAX));
            BasePopupMenuAnimationController$$ExternalSyntheticLambda0 basePopupMenuAnimationController$$ExternalSyntheticLambda0 = new BasePopupMenuAnimationController$$ExternalSyntheticLambda0(0);
            basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$1 = roundFrameLayout;
            basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$2 = cOUIPopupTouchMotionAnimator;
            VarHandle.storeStoreFence();
            roundFrameLayout.mOnDispatchTouchEventListener = basePopupMenuAnimationController$$ExternalSyntheticLambda0;
        }
        this.mMainMenuTouchAnimator = cOUIPopupTouchMotionAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            PopupMotionAnimateKitController popupMotionKitController = cOUIPopupTouchMotionAnimator.getPopupMotionKitController();
            popupMotionKitController.setRtMotionView(this.mMainMenuRoot);
            popupMotionKitController.setRtAlphaView(this.mRootView);
        }
        this.mMainMenuUpdateCallback = null;
        this.mMenuTransitionUnit = null;
    }

    public void setMenuRootView(View view) {
        this.mRootView = view;
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator == null) {
            return;
        }
        PopupMotionAnimateKitController popupMotionKitController = cOUIPopupTouchMotionAnimator.getPopupMotionKitController();
        popupMotionKitController.setRtMotionView(this.mMainMenuRoot);
        popupMotionKitController.setRtAlphaView(this.mRootView);
    }

    public void setOnSubMenuStateChangedListener(OnMenuStateChangedListener onMenuStateChangedListener) {
        this.mMenuStateChangedListener = onMenuStateChangedListener;
    }

    public final void setSubMenuSize(int i, int i2) {
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mSubMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            cOUIPopupTouchMotionAnimator.onSizeChange(i, i2);
            return;
        }
        COUILog.w("PopupAnimController", "[PopupLifecycle] setSubMenuSize skipped, animator is null, size=" + i + SurfaceAnimValueHolder.PROPERTY_X + i2);
    }

    public void setSubMenuView(RoundFrameLayout roundFrameLayout) {
        SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = null;
        if (subMenuTransitionUnit != null) {
            subMenuTransitionUnit.cancel();
            this.mSubMenuTransitionUnit = null;
        }
        ParentInfluenceUnit parentInfluenceUnit = this.mParentInfluenceUnit;
        if (parentInfluenceUnit != null) {
            parentInfluenceUnit.reset(false);
            this.mParentInfluenceUnit = null;
        }
        this.mSubMenuUpdateCallback = null;
        this.mSubMenuRoot = roundFrameLayout;
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = this.mSubMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator2 != null) {
            cOUIPopupTouchMotionAnimator2.cancel();
            COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator3 = this.mSubMenuTouchAnimator;
            cOUIPopupTouchMotionAnimator3.mKitController.clearPopupMotionAnimationState();
            cOUIPopupTouchMotionAnimator3.mPopupMotionEndListener = null;
            this.mSubMenuTouchAnimator.dispose();
        }
        if (roundFrameLayout != null) {
            cOUIPopupTouchMotionAnimator = new COUIPopupTouchMotionAnimator(roundFrameLayout.getContext(), 0);
            cOUIPopupTouchMotionAnimator.setTouchMotionTarget(roundFrameLayout);
            cOUIPopupTouchMotionAnimator.setDeformationCollectorOnly(true).setRubberCollectorOnly(true).setDeformationEnable(true).setRubberEnable(true).setPressScaleEnable(false);
            cOUIPopupTouchMotionAnimator.setSkipPivotCorrection(true);
            BasePopupMenuAnimationController$$ExternalSyntheticLambda0 basePopupMenuAnimationController$$ExternalSyntheticLambda0 = new BasePopupMenuAnimationController$$ExternalSyntheticLambda0(1);
            basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$1 = roundFrameLayout;
            basePopupMenuAnimationController$$ExternalSyntheticLambda0.f$2 = cOUIPopupTouchMotionAnimator;
            VarHandle.storeStoreFence();
            roundFrameLayout.mOnDispatchTouchEventListener = basePopupMenuAnimationController$$ExternalSyntheticLambda0;
        }
        this.mSubMenuTouchAnimator = cOUIPopupTouchMotionAnimator;
        if (cOUIPopupTouchMotionAnimator == null || roundFrameLayout == null) {
            return;
        }
        ParentInfluenceUnit parentInfluenceUnit2 = new ParentInfluenceUnit();
        parentInfluenceUnit2.mTranslateX = 0.0f;
        parentInfluenceUnit2.mTranslateY = 0.0f;
        parentInfluenceUnit2.mScaleX = 1.0f;
        parentInfluenceUnit2.mScaleY = 1.0f;
        parentInfluenceUnit2.mAlpha = 1.0f;
        this.mParentInfluenceUnit = parentInfluenceUnit2;
        cOUIPopupTouchMotionAnimator.addUnit(parentInfluenceUnit2);
        SubMenuTransitionUnit subMenuTransitionUnit2 = new SubMenuTransitionUnit();
        subMenuTransitionUnit2.mCurrentScaleX = 1.0f;
        subMenuTransitionUnit2.mCurrentScaleY = 1.0f;
        subMenuTransitionUnit2.mCurrentAlpha = 1.0f;
        subMenuTransitionUnit2.mCurrentTranslateY = 0.0f;
        subMenuTransitionUnit2.mTargetScaleStartX = 1.0f;
        subMenuTransitionUnit2.mTargetScaleEndX = 1.0f;
        subMenuTransitionUnit2.mTargetScaleStartY = 1.0f;
        subMenuTransitionUnit2.mTargetScaleEndY = 1.0f;
        subMenuTransitionUnit2.mTargetAlphaStart = 1.0f;
        subMenuTransitionUnit2.mTargetAlphaEnd = 1.0f;
        subMenuTransitionUnit2.mTargetTranslateYStart = 0.0f;
        this.mSubMenuTransitionUnit = subMenuTransitionUnit2;
        this.mSubMenuTouchAnimator.addUnit(subMenuTransitionUnit2);
        ensureSubMenuCallback();
    }

    public final void showMainMenuRootIfNeeded() {
        RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
        if (roundFrameLayout == null || roundFrameLayout.getVisibility() != 8) {
            return;
        }
        this.mMainMenuRoot.setVisibility(0);
    }

    public abstract void startMainMenuEnter$1();

    public abstract void startMainMenuExit$1();

    public abstract void startSubMenuEnter$1();

    public void startSubMenuExit(boolean z) {
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mSubMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : cOUIPopupTouchMotionAnimator.mAnimationLists) {
                if (cOUIIComposeMotionUnit instanceof COUIITouchMotionUnit) {
                    cOUIIComposeMotionUnit.reset(z);
                }
            }
        }
        RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
        if (roundFrameLayout == null || this.mSubMenuRoot == null) {
            return;
        }
        roundFrameLayout.getTranslationX();
        this.mSubMenuRoot.getScaleX();
        this.mSubMenuRoot.getScaleY();
    }

    public void stopAllAnimation() {
        SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
        if (subMenuTransitionUnit != null) {
            subMenuTransitionUnit.cancel();
            this.mSubMenuTransitionUnit.reset(false);
        }
        ParentInfluenceUnit parentInfluenceUnit = this.mParentInfluenceUnit;
        if (parentInfluenceUnit != null) {
            parentInfluenceUnit.reset(false);
        }
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            cOUIPopupTouchMotionAnimator.mAnimationEndListener = null;
            cOUIPopupTouchMotionAnimator.cancel();
            COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = this.mMainMenuTouchAnimator;
            cOUIPopupTouchMotionAnimator2.mKitController.clearPopupMotionAnimationState();
            cOUIPopupTouchMotionAnimator2.mPopupMotionEndListener = null;
        }
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator3 = this.mSubMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator3 != null) {
            cOUIPopupTouchMotionAnimator3.mAnimationEndListener = null;
            cOUIPopupTouchMotionAnimator3.cancel();
            COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator4 = this.mSubMenuTouchAnimator;
            cOUIPopupTouchMotionAnimator4.mKitController.clearPopupMotionAnimationState();
            cOUIPopupTouchMotionAnimator4.mPopupMotionEndListener = null;
        }
        MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
        if (menuTransitionUnit != null) {
            menuTransitionUnit.cancel();
            this.mMenuTransitionUnit.reset(false);
        }
        this.mLastGlobalTranslateX = 0.0f;
        this.mLastGlobalTranslateY = 0.0f;
        this.mLastGlobalScaleX = 1.0f;
        this.mLastGlobalScaleY = 1.0f;
        this.mRootViewAlpha = 1.0f;
    }

    public final void syncMainMenuEnterPivotFromDomain() {
        PopupMenuDomain popupMenuDomain;
        configureMainMenuPopupPathGeometryOnDomain();
        RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
        if (roundFrameLayout == null || (popupMenuDomain = this.mDomain) == null) {
            return;
        }
        roundFrameLayout.setPivotX(popupMenuDomain.getMainMenuEnterPivotX());
        this.mMainMenuRoot.setPivotY(this.mDomain.getMainMenuEnterPivotY());
    }
}
