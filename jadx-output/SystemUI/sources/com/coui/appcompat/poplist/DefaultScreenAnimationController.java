package com.coui.appcompat.poplist;

import android.util.Log;
import android.view.View;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.anim.ability.MenuTransitionUnit;
import com.coui.appcompat.anim.ability.ParentInfluenceUnit;
import com.coui.appcompat.anim.ability.PopupMotionAnimateKitController;
import com.coui.appcompat.anim.ability.SubMenuTransitionUnit;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.BasePopupMenuAnimationController;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultScreenAnimationController extends BasePopupMenuAnimationController {
    public static final boolean COUI_DEBUG;
    public float mMainMenuAlphaPercent;
    public float mMainMenuScalePercent;
    public boolean mSubMenuManuallyHidden;
    public boolean mSubMenuPivotCompensationEnabled;
    public float mSubMenuPivotDeltaX;
    public float mSubMenuPivotDeltaY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.DefaultScreenAnimationController$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnAnimationEndListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DefaultScreenAnimationController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
            switch (this.$r8$classId) {
                case 0:
                    if (DefaultScreenAnimationController.COUI_DEBUG) {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("onAnimationEnd enter popupKit: canceled=", "PopupMenuAnimCtrl-D", z);
                    }
                    BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.this$0.mMenuStateChangedListener;
                    if (onMenuStateChangedListener != null) {
                        if (!z) {
                            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onMainMenuEntered();
                            break;
                        } else {
                            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onMainMenuAnimationCanceled();
                            break;
                        }
                    }
                    break;
                default:
                    if (DefaultScreenAnimationController.COUI_DEBUG) {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("onAnimationEnd exit popupKit: canceled=", "PopupMenuAnimCtrl-D", z);
                    }
                    BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener2 = this.this$0.mMenuStateChangedListener;
                    if (onMenuStateChangedListener2 != null) {
                        if (!z) {
                            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener2).onMainMenuExited();
                            break;
                        } else {
                            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener2).onMainMenuAnimationCanceled();
                            break;
                        }
                    }
                    break;
            }
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("PopupMenuAnimCtrl-D", 3);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void detach() {
        View childAt;
        RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
        if (roundFrameLayout != null) {
            roundFrameLayout.setAlpha(1.0f);
            this.mSubMenuRoot.setScaleX(1.0f);
            this.mSubMenuRoot.setScaleY(1.0f);
        }
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : cOUIPopupTouchMotionAnimator.mAnimationLists) {
                if (cOUIIComposeMotionUnit != null && !cOUIIComposeMotionUnit.isAnimationEnded()) {
                    return;
                }
            }
        }
        RoundFrameLayout roundFrameLayout2 = this.mMainMenuRoot;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setScaleX(1.0f);
            this.mMainMenuRoot.setScaleY(1.0f);
            this.mMainMenuRoot.setTranslationX(0.0f);
            this.mMainMenuRoot.setTranslationY(0.0f);
            RoundFrameLayout roundFrameLayout3 = this.mMainMenuRoot;
            if (roundFrameLayout3 != null && (childAt = roundFrameLayout3.getChildAt(0)) != null) {
                childAt.setAlpha(1.0f);
            }
        }
        View view = this.mRootView;
        if (view != null) {
            view.setScaleX(1.0f);
            this.mRootView.setScaleY(1.0f);
            this.mRootView.setAlpha(1.0f);
        }
    }

    public final void ensureAbility() {
        if (this.mMainMenuTouchAnimator != null) {
            int iWidth = this.mDomain.mMainMenu.width();
            int iHeight = this.mDomain.mMainMenu.height();
            int i = 1;
            boolean z = !this.mDomain.isMainMenuBelowAnchor();
            boolean z2 = this.mDomain.getMainMenuHorizontalAlignment() == 1;
            boolean z3 = this.mDomain.getMainMenuHorizontalAlignment() == 0;
            if (this.mMainMenuRoot != null) {
                if (COUI_DEBUG) {
                    Log.d("PopupMenuAnimCtrl-D", "ensureAbility: View layout - left=" + this.mMainMenuRoot.getLeft() + ", top=" + this.mMainMenuRoot.getTop() + ", translationY=" + this.mMainMenuRoot.getTranslationY() + ", visibility=" + this.mMainMenuRoot.getVisibility() + ", menuWidthPx=" + iWidth + ", menuHeightPx=" + iHeight + ", isAboveAnchor=" + z);
                }
                COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
                cOUIPopupTouchMotionAnimator.mTargetWidth = iWidth;
                cOUIPopupTouchMotionAnimator.mTargetHeight = iHeight;
                COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = cOUIPopupTouchMotionAnimator.mGlobalCollector;
                touchMotionCollector.mViewWidth = iWidth;
                touchMotionCollector.mViewHeight = iHeight;
                cOUIPopupTouchMotionAnimator.setIsAboveAnchor(z);
                this.mMainMenuTouchAnimator.setIsCenter(z2);
                this.mMainMenuTouchAnimator.setIsLeft(z3);
                if (this.mMenuTransitionUnit == null) {
                    MenuTransitionUnit menuTransitionUnit = new MenuTransitionUnit();
                    this.mMenuTransitionUnit = menuTransitionUnit;
                    this.mMainMenuTouchAnimator.addUnit(menuTransitionUnit);
                }
                if (this.mMainMenuUpdateCallback == null) {
                    DefaultScreenAnimationController$$ExternalSyntheticLambda0 defaultScreenAnimationController$$ExternalSyntheticLambda0 = new DefaultScreenAnimationController$$ExternalSyntheticLambda0(i);
                    defaultScreenAnimationController$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    this.mMainMenuUpdateCallback = defaultScreenAnimationController$$ExternalSyntheticLambda0;
                    this.mMainMenuTouchAnimator.addOnAnimationUpdateCallback(defaultScreenAnimationController$$ExternalSyntheticLambda0);
                }
                configureMainMenuPopupPathGeometryOnDomain();
                COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = this.mMainMenuTouchAnimator;
                if (cOUIPopupTouchMotionAnimator2 == null) {
                    return;
                }
                float[] fArr = this.mMainMenuPopupPathOffset;
                float f = fArr[0];
                float f2 = fArr[1];
                PopupMotionAnimateKitController popupMotionAnimateKitController = cOUIPopupTouchMotionAnimator2.mKitController;
                popupMotionAnimateKitController.anchorOx = f;
                popupMotionAnimateKitController.anchorOy = f2;
            }
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void ensureSubMenuCallback() {
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator;
        if (this.mSubMenuUpdateCallback != null || (cOUIPopupTouchMotionAnimator = this.mSubMenuTouchAnimator) == null) {
            return;
        }
        DefaultScreenAnimationController$$ExternalSyntheticLambda0 defaultScreenAnimationController$$ExternalSyntheticLambda0 = new DefaultScreenAnimationController$$ExternalSyntheticLambda0(0);
        defaultScreenAnimationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSubMenuUpdateCallback = defaultScreenAnimationController$$ExternalSyntheticLambda0;
        cOUIPopupTouchMotionAnimator.addOnAnimationUpdateCallback(defaultScreenAnimationController$$ExternalSyntheticLambda0);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final boolean isSubMenuVisible() {
        RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
        return roundFrameLayout != null && roundFrameLayout.getVisibility() == 0;
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setMainMenuView(RoundFrameLayout roundFrameLayout) {
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null && this.mMainMenuRoot != roundFrameLayout) {
            cOUIPopupTouchMotionAnimator.cancel();
            this.mMainMenuTouchAnimator = null;
        }
        super.setMainMenuView(roundFrameLayout);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setSubMenuView(RoundFrameLayout roundFrameLayout) {
        this.mSubMenuManuallyHidden = false;
        this.mSubMenuPivotCompensationEnabled = false;
        super.setSubMenuView(roundFrameLayout);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startMainMenuEnter$1() {
        if (this.mMainMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        this.mRootView.setTranslationY(0.0f);
        this.mRootView.setScaleX(1.0f);
        this.mRootView.setScaleY(1.0f);
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener != null) {
            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onMainMenuStartToEnter();
        }
        int i = 0;
        if (this.mMainMenuRoot.getVisibility() == 8) {
            this.mMainMenuRoot.setVisibility(0);
        }
        this.mMainMenuRoot.setAlpha(1.0f);
        syncMainMenuEnterPivotFromDomain();
        if (isSubMenuVisible()) {
            this.mSubMenuManuallyHidden = true;
            COUILog.d("PopupMenuAnimCtrl-D", "startMainMenuEnter: sub menu is visible, force hide!");
            SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
            if (subMenuTransitionUnit != null) {
                subMenuTransitionUnit.cancel();
                this.mSubMenuTransitionUnit.reset(false);
            }
            ParentInfluenceUnit parentInfluenceUnit = this.mParentInfluenceUnit;
            if (parentInfluenceUnit != null) {
                parentInfluenceUnit.reset(false);
            }
            RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
            if (roundFrameLayout != null) {
                roundFrameLayout.setVisibility(8);
                this.mSubMenuRoot.setAlpha(1.0f);
                this.mSubMenuRoot.setScaleX(1.0f);
                this.mSubMenuRoot.setScaleY(1.0f);
                this.mSubMenuRoot.setTranslationX(0.0f);
                this.mSubMenuRoot.setTranslationY(0.0f);
            }
            this.mSubMenuPivotCompensationEnabled = false;
        }
        ensureAbility();
        syncPivotToAnimator();
        MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
        if (menuTransitionUnit != null) {
            menuTransitionUnit.cancel();
            this.mMenuTransitionUnit.reset(false);
        }
        prepareMainMenuEnterBeforePopupAnim();
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator == null) {
            showMainMenuRootIfNeeded();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIPopupTouchMotionAnimator.setPopupMotionEndListener(anonymousClass1);
        showMainMenuRootIfNeeded();
        this.mMainMenuTouchAnimator.startPopupAnim();
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startMainMenuExit$1() {
        COUISpringAnimation cOUISpringAnimation;
        if (this.mMainMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-D", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        int i = 1;
        if (isSubMenuVisible()) {
            SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
            boolean z = (subMenuTransitionUnit == null || (cOUISpringAnimation = subMenuTransitionUnit.mTransitionSpring) == null || !cOUISpringAnimation.mRunning) ? false : true;
            if (subMenuTransitionUnit != null) {
                subMenuTransitionUnit.cancel();
            }
            MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
            if (menuTransitionUnit != null) {
                menuTransitionUnit.cancel();
            }
            if (this.mSubMenuRoot != null) {
                float pivotX = this.mMainMenuRoot.getPivotX() + this.mMainMenuRoot.getTranslationX() + this.mMainMenuRoot.getLeft();
                float pivotY = this.mMainMenuRoot.getPivotY() + this.mMainMenuRoot.getTranslationY() + this.mMainMenuRoot.getTop();
                float left = (pivotX - this.mSubMenuRoot.getLeft()) - this.mSubMenuRoot.getTranslationX();
                float top = (pivotY - this.mSubMenuRoot.getTop()) - this.mSubMenuRoot.getTranslationY();
                RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
                if (z) {
                    this.mSubMenuPivotDeltaX = left - roundFrameLayout.getPivotX();
                    this.mSubMenuPivotDeltaY = top - this.mSubMenuRoot.getPivotY();
                    this.mSubMenuPivotCompensationEnabled = true;
                    if (COUI_DEBUG) {
                        Log.d("PopupMenuAnimCtrl-D", "startMainMenuExit: pivot compensation enabled, pivotDelta=(" + this.mSubMenuPivotDeltaX + "," + this.mSubMenuPivotDeltaY + "), subPivot=(" + this.mSubMenuRoot.getPivotX() + "," + this.mSubMenuRoot.getPivotY() + "), idealPivot=(" + left + "," + top + ")");
                    }
                } else {
                    roundFrameLayout.setPivotX(left);
                    this.mSubMenuRoot.setPivotY(top);
                    this.mSubMenuPivotCompensationEnabled = false;
                }
                if (this.mSubMenuRoot.getVisibility() != 0) {
                    this.mSubMenuRoot.setVisibility(0);
                }
            }
        }
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener != null) {
            COUIPopupMenuRootView cOUIPopupMenuRootView = ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).this$0;
            COUIPopupMenuRootView.OnMenuStateChangedListener onMenuStateChangedListener2 = cOUIPopupMenuRootView.mMenuStateChangedListener;
            if (onMenuStateChangedListener2 != null) {
                ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener2).this$0.mIsDismissing = true;
            }
            RoundFrameLayout roundFrameLayout2 = cOUIPopupMenuRootView.mMainMenuRootView;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setSpotLightTouchEnabled(true);
            }
        }
        ensureAbility();
        syncPivotToAnimator();
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIPopupTouchMotionAnimator.setPopupMotionEndListener(anonymousClass1);
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator2 = this.mMainMenuTouchAnimator;
        COUIPopupTouchMotionAnimator.AnimationType animationType = cOUIPopupTouchMotionAnimator2.mCurrentPopupType;
        COUIPopupTouchMotionAnimator.AnimationType animationType2 = COUIPopupTouchMotionAnimator.AnimationType.DISMISS;
        if (animationType == animationType2) {
            return;
        }
        cOUIPopupTouchMotionAnimator2.mCurrentPopupType = animationType2;
        cOUIPopupTouchMotionAnimator2.mKitController.startDismissPopupMotion();
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startSubMenuEnter$1() {
        RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
        if (roundFrameLayout != null && this.mSubMenuRoot != null) {
            this.mMainMenuScalePercent = 0.9f;
            this.mMainMenuAlphaPercent = 0.7f;
            roundFrameLayout.setPivotX(roundFrameLayout.getWidth() * 0.5f);
            this.mMainMenuRoot.setPivotY(r0.getHeight() * 0.5f);
            syncPivotToAnimator();
        }
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : cOUIPopupTouchMotionAnimator.mAnimationLists) {
                if (cOUIIComposeMotionUnit instanceof COUIITouchMotionUnit) {
                    cOUIIComposeMotionUnit.reset(true);
                }
            }
        }
        if (this.mMainMenuRoot == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.mSubMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        this.mSubMenuManuallyHidden = false;
        this.mSubMenuPivotCompensationEnabled = false;
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener != null) {
            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onSubMenuStartToEnter();
        }
        this.mSubMenuRoot.setPivotX(this.mDomain.getSubMenuEnterPivotX());
        this.mSubMenuRoot.setPivotY(this.mDomain.getSubMenuEnterPivotY());
        prepareSubMenuEnterBeforeAnim(0.0f, 0.0f);
        ParentInfluenceUnit parentInfluenceUnit = this.mParentInfluenceUnit;
        if (parentInfluenceUnit != null) {
            parentInfluenceUnit.updateFromParent(this.mLastGlobalTranslateX, this.mLastGlobalTranslateY, this.mLastGlobalScaleX, this.mLastGlobalScaleY, this.mRootViewAlpha);
        }
        SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
        if (subMenuTransitionUnit != null) {
            subMenuTransitionUnit.mTargetScaleStartX = 0.0f;
            subMenuTransitionUnit.mTargetScaleStartY = 0.0f;
            subMenuTransitionUnit.mTargetScaleEndX = 1.0f;
            subMenuTransitionUnit.mTargetScaleEndY = 1.0f;
            subMenuTransitionUnit.mTargetAlphaStart = 0.0f;
            subMenuTransitionUnit.mTargetAlphaEnd = 1.0f;
            subMenuTransitionUnit.mTargetTranslateYStart = 0.0f;
            subMenuTransitionUnit.setProgressCallback(null);
            SubMenuTransitionUnit subMenuTransitionUnit2 = this.mSubMenuTransitionUnit;
            DefaultScreenAnimationController$$ExternalSyntheticLambda1 defaultScreenAnimationController$$ExternalSyntheticLambda1 = new DefaultScreenAnimationController$$ExternalSyntheticLambda1();
            defaultScreenAnimationController$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            subMenuTransitionUnit2.mAnimationEndListener = defaultScreenAnimationController$$ExternalSyntheticLambda1;
        }
        ensureAbility();
        MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
        if (menuTransitionUnit != null) {
            float f = this.mMainMenuScalePercent;
            float f2 = this.mMainMenuAlphaPercent;
            menuTransitionUnit.mTargetScaleX = f;
            menuTransitionUnit.mTargetScaleY = f;
            menuTransitionUnit.mTargetTranslationY = 0.0f;
            menuTransitionUnit.mTargetContentAlpha = f2;
            menuTransitionUnit.startAnimation(10000.0f);
        }
        SubMenuTransitionUnit subMenuTransitionUnit3 = this.mSubMenuTransitionUnit;
        if (subMenuTransitionUnit3 != null) {
            subMenuTransitionUnit3.setStartValue(subMenuTransitionUnit3.getCurrentProgress());
            this.mSubMenuTransitionUnit.startAnimation(10000.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startSubMenuExit(boolean z) {
        super.startSubMenuExit(z);
        if (this.mMainMenuRoot == null) {
            Log.e("PopupMenuAnimCtrl-D", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.mSubMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-D", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener != null) {
            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onSubMenuStartToExit();
        }
        MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
        if (menuTransitionUnit != null) {
            menuTransitionUnit.startAnimation(0.0f);
        }
        SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
        if (subMenuTransitionUnit != null) {
            subMenuTransitionUnit.setStartValue(subMenuTransitionUnit.getCurrentProgress());
            this.mSubMenuTransitionUnit.startAnimation(0.0f);
            if (z || !this.mSubMenuTransitionUnit.canSkipToEnd()) {
                return;
            }
            this.mSubMenuTransitionUnit.skipToEnd();
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void stopAllAnimation() {
        super.stopAllAnimation();
        this.mSubMenuManuallyHidden = false;
        this.mSubMenuPivotCompensationEnabled = false;
        RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
        if (roundFrameLayout != null) {
            roundFrameLayout.setScaleX(1.0f);
            this.mMainMenuRoot.setScaleY(1.0f);
            this.mMainMenuRoot.setTranslationX(0.0f);
            this.mMainMenuRoot.setTranslationY(0.0f);
        }
        RoundFrameLayout roundFrameLayout2 = this.mSubMenuRoot;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setAlpha(1.0f);
            this.mSubMenuRoot.setScaleX(1.0f);
            this.mSubMenuRoot.setScaleY(1.0f);
            this.mSubMenuRoot.setTranslationX(0.0f);
            this.mSubMenuRoot.setTranslationY(0.0f);
        }
        View view = this.mRootView;
        if (view != null) {
            view.setScaleX(1.0f);
            this.mRootView.setScaleY(1.0f);
            this.mRootView.setAlpha(1.0f);
        }
    }

    public final void syncPivotToAnimator() {
        RoundFrameLayout roundFrameLayout;
        PopupMenuDomain popupMenuDomain;
        if (this.mMainMenuTouchAnimator == null || (roundFrameLayout = this.mMainMenuRoot) == null) {
            return;
        }
        float width = roundFrameLayout.getWidth();
        float height = this.mMainMenuRoot.getHeight();
        if (width <= 0.0f && (popupMenuDomain = this.mDomain) != null && !popupMenuDomain.mMainMenu.isEmpty()) {
            width = this.mDomain.mMainMenu.width();
            height = this.mDomain.mMainMenu.height();
        }
        if (width > 0.0f) {
            this.mMainMenuTouchAnimator.setPivotPx(this.mMainMenuRoot.getPivotX(), this.mMainMenuRoot.getPivotY(), width, height);
        }
    }
}
