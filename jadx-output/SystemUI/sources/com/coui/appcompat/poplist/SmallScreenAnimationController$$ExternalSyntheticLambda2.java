package com.coui.appcompat.poplist;

import android.view.View;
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
public final /* synthetic */ class SmallScreenAnimationController$$ExternalSyntheticLambda2 implements COUIComposeMotionAnimator.OnAnimationUpdateCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenAnimationController f$0;

    public /* synthetic */ SmallScreenAnimationController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIComposeMotionAnimator.OnAnimationUpdateCallback
    public final void onAnimationUpdate(COUIIComposeMotionUnit.ContributeSink contributeSink) {
        RoundFrameLayout roundFrameLayout;
        View rtMotionView;
        View rtMotionView2;
        View childAt;
        int i = this.$r8$classId;
        SmallScreenAnimationController smallScreenAnimationController = this.f$0;
        switch (i) {
            case 0:
                RoundFrameLayout roundFrameLayout2 = smallScreenAnimationController.mMainMenuRoot;
                if (roundFrameLayout2 != null && roundFrameLayout2.isAttachedToWindow()) {
                    smallScreenAnimationController.mMainMenuTouchAnimator.getClass();
                    COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
                    float translateX = touchMotionCollector.getTranslateX();
                    float translateY = touchMotionCollector.getTranslateY();
                    float scaleX = touchMotionCollector.getScaleX();
                    float scaleY = touchMotionCollector.getScaleY();
                    float alpha = touchMotionCollector.getAlpha();
                    smallScreenAnimationController.mLastGlobalTranslateX = translateX;
                    smallScreenAnimationController.mLastGlobalTranslateY = translateY;
                    smallScreenAnimationController.mLastGlobalScaleX = scaleX;
                    smallScreenAnimationController.mLastGlobalScaleY = scaleY;
                    smallScreenAnimationController.mRootViewAlpha = alpha;
                    MenuTransitionUnit menuTransitionUnit = smallScreenAnimationController.mMenuTransitionUnit;
                    float currentScaleX = menuTransitionUnit != null ? menuTransitionUnit.getCurrentScaleX() : 1.0f;
                    MenuTransitionUnit menuTransitionUnit2 = smallScreenAnimationController.mMenuTransitionUnit;
                    BasePopupMenuAnimationController.applyMainMenuScaleFromCollector(smallScreenAnimationController.mMainMenuTouchAnimator, smallScreenAnimationController.mMainMenuRoot, scaleX, scaleY, currentScaleX, menuTransitionUnit2 != null ? menuTransitionUnit2.getCurrentScaleY() : 1.0f);
                    MenuTransitionUnit menuTransitionUnit3 = smallScreenAnimationController.mMenuTransitionUnit;
                    BasePopupMenuAnimationController.applyMainMenuTranslationFromCollector(smallScreenAnimationController.mMainMenuTouchAnimator, smallScreenAnimationController.mMainMenuRoot, translateX, translateY, menuTransitionUnit3 != null ? menuTransitionUnit3.getCurrentTranslationY() : 0.0f);
                    RoundFrameLayout roundFrameLayout3 = smallScreenAnimationController.mMainMenuRoot;
                    if (roundFrameLayout3 != null && (childAt = roundFrameLayout3.getChildAt(0)) != null) {
                        MenuTransitionUnit menuTransitionUnit4 = smallScreenAnimationController.mMenuTransitionUnit;
                        RtViewWrites.setAlpha(childAt, menuTransitionUnit4 != null ? menuTransitionUnit4.getCurrentContentAlpha() : 1.0f, false);
                    }
                    if (smallScreenAnimationController.mParentInfluenceUnit != null && (roundFrameLayout = smallScreenAnimationController.mSubMenuRoot) != null && roundFrameLayout.getVisibility() == 0) {
                        ParentInfluenceUnit parentInfluenceUnit = smallScreenAnimationController.mParentInfluenceUnit;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = smallScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator != null && (cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getBridge().viewRtDriveMask & 2) != 0 && (rtMotionView2 = cOUIPopupTouchMotionAnimator.getPopupMotionKitController().getRtMotionView()) != null) {
                            translateX = rtMotionView2.getTranslationX();
                        }
                        float f = translateX;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = smallScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator2 != null && (cOUIPopupTouchMotionAnimator2.getPopupMotionKitController().getBridge().viewRtDriveMask & 2) != 0 && (rtMotionView = cOUIPopupTouchMotionAnimator2.getPopupMotionKitController().getRtMotionView()) != null) {
                            translateY = rtMotionView.getTranslationY();
                        }
                        float f2 = translateY;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator3 = smallScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator3 != null) {
                            PopupMotionAnimateKitBridgeUnit bridge = cOUIPopupTouchMotionAnimator3.getPopupMotionKitController().getBridge();
                            if (bridge.isViewRtDrivesScale()) {
                                scaleX = bridge.getCurrentScale();
                            }
                        }
                        float f3 = scaleX;
                        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator4 = smallScreenAnimationController.mMainMenuTouchAnimator;
                        if (cOUIPopupTouchMotionAnimator4 != null) {
                            PopupMotionAnimateKitBridgeUnit bridge2 = cOUIPopupTouchMotionAnimator4.getPopupMotionKitController().getBridge();
                            if (bridge2.isViewRtDrivesScale()) {
                                scaleY = bridge2.getCurrentScale();
                            }
                        }
                        parentInfluenceUnit.updateFromParent(f, f2, f3, scaleY, alpha);
                    }
                    BasePopupMenuAnimationController.applyPopupAlphaFromCollector(smallScreenAnimationController.mMainMenuTouchAnimator, smallScreenAnimationController.mRootView, smallScreenAnimationController.mMainMenuRoot, alpha);
                    break;
                }
                break;
            default:
                RoundFrameLayout roundFrameLayout4 = smallScreenAnimationController.mSubMenuRoot;
                if (roundFrameLayout4 != null && roundFrameLayout4.isAttachedToWindow()) {
                    smallScreenAnimationController.mSubMenuTouchAnimator.getClass();
                    COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector2 = (COUITouchMotionAnimator.TouchMotionCollector) contributeSink;
                    float alpha2 = touchMotionCollector2.getAlpha();
                    smallScreenAnimationController.applySubMenuVisibilityForBlurAlpha(alpha2);
                    float fClampSubMenuTranslationY = smallScreenAnimationController.clampSubMenuTranslationY(touchMotionCollector2.getTranslateY());
                    float scaleX2 = touchMotionCollector2.getScaleX();
                    float scaleY2 = touchMotionCollector2.getScaleY();
                    RtViewWrites.setTranslationXY(smallScreenAnimationController.mSubMenuRoot, touchMotionCollector2.getTranslateX(), fClampSubMenuTranslationY, false);
                    RoundFrameLayout roundFrameLayout5 = smallScreenAnimationController.mSubMenuRoot;
                    if (roundFrameLayout5 != null) {
                        RtViewWrites.setScaleXY(roundFrameLayout5, scaleX2, scaleY2, false);
                    }
                    BasePopupMenuAnimationController.setPopupMenuAlpha(smallScreenAnimationController.mSubMenuRoot, alpha2, false);
                    break;
                }
                break;
        }
    }
}
