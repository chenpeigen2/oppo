package com.coui.appcompat.poplist;

import android.view.View;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.anim.ability.MenuTransitionUnit;
import com.coui.appcompat.anim.ability.ParentInfluenceUnit;
import com.coui.appcompat.anim.ability.PopupMotionAnimateKitBridgeUnit;
import com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator;
import com.coui.appcompat.animation.rt.RtViewWrites;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultScreenAnimationController$$ExternalSyntheticLambda0 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DefaultScreenAnimationController f$0;

    public /* synthetic */ DefaultScreenAnimationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        RoundFrameLayout roundFrameLayout;
        View rtMotionView;
        View rtMotionView2;
        View childAt;
        int i = this.$r8$classId;
        DefaultScreenAnimationController defaultScreenAnimationController = this.f$0;
        switch (i) {
            case 0:
                RoundFrameLayout roundFrameLayout2 = defaultScreenAnimationController.mSubMenuRoot;
                if (roundFrameLayout2 != null && roundFrameLayout2.isAttachedToWindow()) {
                    defaultScreenAnimationController.mSubMenuTouchAnimator.getClass();
                    COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
                    float alpha = touchMotionCollector.getAlpha();
                    if (!defaultScreenAnimationController.mSubMenuManuallyHidden) {
                        defaultScreenAnimationController.applySubMenuVisibilityForBlurAlpha(alpha);
                        float translateX = touchMotionCollector.getTranslateX();
                        float translateY = touchMotionCollector.getTranslateY();
                        float scaleX = touchMotionCollector.getScaleX();
                        float scaleY = touchMotionCollector.getScaleY();
                        if (defaultScreenAnimationController.mSubMenuPivotCompensationEnabled) {
                            translateX = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, defaultScreenAnimationController.mLastGlobalScaleX, defaultScreenAnimationController.mSubMenuPivotDeltaX, translateX);
                            translateY = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, defaultScreenAnimationController.mLastGlobalScaleY, defaultScreenAnimationController.mSubMenuPivotDeltaY, translateY);
                        }
                        RtViewWrites.setTranslationXY(defaultScreenAnimationController.mSubMenuRoot, translateX, translateY, false);
                        RoundFrameLayout roundFrameLayout3 = defaultScreenAnimationController.mSubMenuRoot;
                        if (roundFrameLayout3 != null) {
                            RtViewWrites.setScaleXY(roundFrameLayout3, scaleX, scaleY, false);
                        }
                        BasePopupMenuAnimationController.setPopupMenuAlpha(defaultScreenAnimationController.mSubMenuRoot, alpha, false);
                        break;
                    }
                }
                break;
            default:
                RoundFrameLayout roundFrameLayout4 = defaultScreenAnimationController.mMainMenuRoot;
                if (roundFrameLayout4 != null && roundFrameLayout4.isAttachedToWindow()) {
                    defaultScreenAnimationController.mMainMenuTouchAnimator.getClass();
                    COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector2 = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
                    float translateX2 = touchMotionCollector2.getTranslateX();
                    float translateY2 = touchMotionCollector2.getTranslateY();
                    float scaleX2 = touchMotionCollector2.getScaleX();
                    float scaleY2 = touchMotionCollector2.getScaleY();
                    float alpha2 = touchMotionCollector2.getAlpha();
                    defaultScreenAnimationController.mLastGlobalTranslateX = translateX2;
                    defaultScreenAnimationController.mLastGlobalTranslateY = translateY2;
                    defaultScreenAnimationController.mLastGlobalScaleX = scaleX2;
                    defaultScreenAnimationController.mLastGlobalScaleY = scaleY2;
                    defaultScreenAnimationController.mRootViewAlpha = alpha2;
                    MenuTransitionUnit menuTransitionUnit = defaultScreenAnimationController.mMenuTransitionUnit;
                    float currentScaleX = menuTransitionUnit != null ? menuTransitionUnit.getCurrentScaleX() : 1.0f;
                    MenuTransitionUnit menuTransitionUnit2 = defaultScreenAnimationController.mMenuTransitionUnit;
                    BasePopupMenuAnimationController.applyMainMenuScaleFromCollector(defaultScreenAnimationController.mMainMenuTouchAnimator, defaultScreenAnimationController.mMainMenuRoot, scaleX2, scaleY2, currentScaleX, menuTransitionUnit2 != null ? menuTransitionUnit2.getCurrentScaleY() : 1.0f);
                    MenuTransitionUnit menuTransitionUnit3 = defaultScreenAnimationController.mMenuTransitionUnit;
                    BasePopupMenuAnimationController.applyMainMenuTranslationFromCollector(defaultScreenAnimationController.mMainMenuTouchAnimator, defaultScreenAnimationController.mMainMenuRoot, translateX2, translateY2, menuTransitionUnit3 != null ? menuTransitionUnit3.getCurrentTranslationY() : 0.0f);
                    RoundFrameLayout roundFrameLayout5 = defaultScreenAnimationController.mMainMenuRoot;
                    if (roundFrameLayout5 != null && (childAt = roundFrameLayout5.getChildAt(0)) != null) {
                        MenuTransitionUnit menuTransitionUnit4 = defaultScreenAnimationController.mMenuTransitionUnit;
                        RtViewWrites.setAlpha(childAt, menuTransitionUnit4 != null ? menuTransitionUnit4.getCurrentContentAlpha() : 1.0f, false);
                    }
                    if (defaultScreenAnimationController.mParentInfluenceUnit != null && (roundFrameLayout = defaultScreenAnimationController.mSubMenuRoot) != null && roundFrameLayout.getVisibility() == 0) {
                        ParentInfluenceUnit parentInfluenceUnit = defaultScreenAnimationController.mParentInfluenceUnit;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = defaultScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator != null && (cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getBridge().viewRtDriveMask & 2) != 0 && (rtMotionView2 = cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getRtMotionView()) != null) {
                            translateX2 = rtMotionView2.getTranslationX();
                        }
                        float f = translateX2;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = defaultScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator2 != null && (cOUIPopupTouchMotionAnimator2.getPopupMotionKitController().getBridge().viewRtDriveMask & 2) != 0 && (rtMotionView = cOUIPopupTouchMotionAnimator2.getPopupMotionKitController().getRtMotionView()) != null) {
                            translateY2 = rtMotionView.getTranslationY();
                        }
                        float f2 = translateY2;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator3 = defaultScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator3 != null) {
                            PopupMotionAnimateKitBridgeUnit bridge = cOUIPopupTouchMotionAnimator3.getPopupMotionKitController().getBridge();
                            if (bridge.isViewRtDrivesScale()) {
                                scaleX2 = bridge.getCurrentScale();
                            }
                        }
                        float f3 = scaleX2;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator4 = defaultScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator4 != null) {
                            PopupMotionAnimateKitBridgeUnit bridge2 = cOUIPopupTouchMotionAnimator4.getPopupMotionKitController().getBridge();
                            if (bridge2.isViewRtDrivesScale()) {
                                scaleY2 = bridge2.getCurrentScale();
                            }
                        }
                        parentInfluenceUnit.updateFromParent(f, f2, f3, scaleY2, alpha2);
                    }
                    BasePopupMenuAnimationController.applyPopupAlphaFromCollector(defaultScreenAnimationController.mMainMenuTouchAnimator, defaultScreenAnimationController.mRootView, defaultScreenAnimationController.mMainMenuRoot, alpha2);
                    break;
                }
                break;
        }
    }
}
