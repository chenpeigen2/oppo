package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.ability.COUIPopupTouchMotionAnimator;
import com.coui.appcompat.anim.ability.MenuTransitionUnit;
import com.coui.appcompat.anim.ability.ParentInfluenceUnit;
import com.coui.appcompat.anim.ability.PopupMotionAnimateKitController;
import com.coui.appcompat.anim.ability.SubMenuTransitionUnit;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUIITouchMotionUnit;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator;
import com.coui.appcompat.animation.touchanimation.OnAnimationEndListener;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.BasePopupMenuAnimationController;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.uiutil.UIUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SmallScreenAnimationController extends BasePopupMenuAnimationController {
    public static final boolean COUI_DEBUG;
    public Rect mDynamicSubmenuAnchorBounds;
    public float mLastRealProgress;
    public float mMainMenuAlphaPercent;
    public float mMainMenuScalePercentX;
    public float mMainMenuScalePercentY;
    public float mMainMenuSubTranslation;
    public int mMenuInnerPaddingVertical;
    public int mMinGapBetweenMainAndSubMenu;
    public int mSubMenuClippedBottomEnd;
    public int mSubMenuClippedBottomStart;
    public int mSubMenuClippedTopStart;
    public int mSubMenuTranslateStartY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.poplist.SmallScreenAnimationController$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnAnimationEndListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SmallScreenAnimationController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.coui.appcompat.animation.touchanimation.OnAnimationEndListener
        public final void onAnimationEnd(COUIIComposeMotionUnit cOUIIComposeMotionUnit, boolean z, float f, float f2) {
            switch (this.$r8$classId) {
                case 0:
                    if (SmallScreenAnimationController.COUI_DEBUG) {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("onAnimationEnd enter popupKit: canceled=", "PopupMenuAnimCtrl-S", z);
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
                    if (SmallScreenAnimationController.COUI_DEBUG) {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("onAnimationEnd exit popupKit: canceled=", "PopupMenuAnimCtrl-S", z);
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

    /* renamed from: $r8$lambda$y9Ig-cLJ4-OBakhdJqzP4JkbVdc, reason: not valid java name */
    public static void m8920$r8$lambda$y9IgcLJ4OBakhdJqzP4JkbVdc(SmallScreenAnimationController smallScreenAnimationController, float f) {
        View view;
        if (smallScreenAnimationController.mSubMenuRoot == null) {
            return;
        }
        if (f < smallScreenAnimationController.getLastRealProgress() && (view = smallScreenAnimationController.mDomain.mAnchorView) != null) {
            int i = smallScreenAnimationController.mSubMenuTranslateStartY;
            view.getGlobalVisibleRect(smallScreenAnimationController.mDynamicSubmenuAnchorBounds);
            RoundFrameLayout roundFrameLayout = smallScreenAnimationController.mMainMenuRoot;
            if (roundFrameLayout != null) {
                smallScreenAnimationController.mDynamicSubmenuAnchorBounds.offset(-((int) roundFrameLayout.getTranslationX()), -((int) smallScreenAnimationController.mMainMenuRoot.getTranslationY()));
            }
            int i2 = (smallScreenAnimationController.mDynamicSubmenuAnchorBounds.top - smallScreenAnimationController.mDomain.mSubMenu.top) - smallScreenAnimationController.mMenuInnerPaddingVertical;
            smallScreenAnimationController.mSubMenuTranslateStartY = i2;
            if (i != i2) {
                if (COUI_DEBUG) {
                    StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onSubMenuProgressUpdate: dynamic anchor recalc, old=", ", new=");
                    sbM.append(smallScreenAnimationController.mSubMenuTranslateStartY);
                    sbM.append(", dynamicAnchorTop=");
                    sbM.append(smallScreenAnimationController.mDynamicSubmenuAnchorBounds.top);
                    sbM.append(", subMenuTop=");
                    Fragment$5$$ExternalSyntheticOutline0.m(smallScreenAnimationController.mDomain.mSubMenu.top, "PopupMenuAnimCtrl-S", sbM);
                }
                SubMenuTransitionUnit subMenuTransitionUnit = smallScreenAnimationController.mSubMenuTransitionUnit;
                if (subMenuTransitionUnit != null) {
                    subMenuTransitionUnit.mTargetTranslateYStart = smallScreenAnimationController.mSubMenuTranslateStartY;
                }
            }
        }
        smallScreenAnimationController.mLastRealProgress = f;
        if (smallScreenAnimationController.mSubMenuRoot.getVisibility() != 0) {
            smallScreenAnimationController.mSubMenuRoot.setVisibility(0);
        }
        int convertedFraction = (int) UIUtil.getConvertedFraction(smallScreenAnimationController.mSubMenuClippedTopStart, 0.0f, f);
        int convertedFraction2 = (int) UIUtil.getConvertedFraction(smallScreenAnimationController.mSubMenuClippedBottomStart, smallScreenAnimationController.mSubMenuClippedBottomEnd, f);
        RoundFrameLayout roundFrameLayout2 = smallScreenAnimationController.mSubMenuRoot;
        roundFrameLayout2.mOutlineAlpha = f;
        roundFrameLayout2.mOverrideRect.set(0, convertedFraction, smallScreenAnimationController.mDomain.mSubMenu.width(), convertedFraction2 + convertedFraction);
        if (roundFrameLayout2.getBackground() != null) {
            roundFrameLayout2.getBackground().setBounds(roundFrameLayout2.mOverrideRect);
        }
        roundFrameLayout2.invalidateOutline();
        View childAt = smallScreenAnimationController.mSubMenuRoot.getChildAt(0);
        if (!(childAt instanceof ListView)) {
            return;
        }
        int i3 = 1;
        while (true) {
            ListView listView = (ListView) childAt;
            if (i3 > listView.getChildCount()) {
                return;
            }
            View childAt2 = listView.getChildAt(i3);
            if (childAt2 != null && childAt2.getAlpha() != 1.0f) {
                childAt2.setAlpha(1.0f);
            }
            i3++;
        }
    }

    static {
        COUI_DEBUG = COUILog.LOG_DEBUG || Log.isLoggable("PopupMenuAnimCtrl-S", 3);
    }

    private float getLastRealProgress() {
        return this.mLastRealProgress;
    }

    public final float clampSubMenuTranslationY(float f) {
        if (this.mDomain.mSubMenu.isEmpty()) {
            return f;
        }
        PopupMenuDomain popupMenuDomain = this.mDomain;
        return Math.max((popupMenuDomain.mWindow.top + popupMenuDomain.mWindowBarriers.top) - popupMenuDomain.mSubMenu.top, f);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void detach() {
        RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
        if (roundFrameLayout != null) {
            roundFrameLayout.setTranslationY(0.0f);
            this.mSubMenuRoot.setTranslationX(0.0f);
            this.mSubMenuRoot.setScaleX(1.0f);
            this.mSubMenuRoot.setScaleY(1.0f);
            RoundFrameLayout roundFrameLayout2 = this.mSubMenuRoot;
            roundFrameLayout2.mOverrideRect.setEmpty();
            roundFrameLayout2.mOutlineAlpha = 1.0f;
            roundFrameLayout2.invalidateOutline();
        }
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : cOUIPopupTouchMotionAnimator.mAnimationLists) {
                if (cOUIIComposeMotionUnit != null && !cOUIIComposeMotionUnit.isAnimationEnded()) {
                    return;
                }
            }
        }
        RoundFrameLayout roundFrameLayout3 = this.mMainMenuRoot;
        if (roundFrameLayout3 != null) {
            roundFrameLayout3.setScaleX(1.0f);
            this.mMainMenuRoot.setScaleY(1.0f);
            this.mMainMenuRoot.setTranslationX(0.0f);
            this.mMainMenuRoot.setTranslationY(0.0f);
        }
        View view = this.mRootView;
        if (view != null) {
            view.setScaleX(1.0f);
            this.mRootView.setScaleY(1.0f);
            this.mRootView.setAlpha(1.0f);
        }
    }

    public final void ensureAbility$1() {
        if (this.mMainMenuTouchAnimator != null) {
            int iWidth = this.mDomain.mMainMenu.width();
            int iHeight = this.mDomain.mMainMenu.height();
            boolean z = !this.mDomain.isMainMenuBelowAnchor();
            int i = 0;
            boolean z2 = this.mDomain.getMainMenuHorizontalAlignment() == 1;
            boolean z3 = this.mDomain.getMainMenuHorizontalAlignment() == 0;
            if (this.mMainMenuRoot != null) {
                int i2 = (int) (iHeight - this.mMainMenuSubTranslation);
                if (COUI_DEBUG) {
                    StringBuilder sb = new StringBuilder("ensureAbility: View layout - left=");
                    sb.append(this.mMainMenuRoot.getLeft());
                    sb.append(", top=");
                    sb.append(this.mMainMenuRoot.getTop());
                    sb.append(", translationY=");
                    sb.append(this.mMainMenuRoot.getTranslationY());
                    sb.append(", visibility=");
                    sb.append(this.mMainMenuRoot.getVisibility());
                    sb.append(", menuHeightPx=");
                    sb.append(iHeight);
                    sb.append(", isAboveAnchor=");
                    ChildHelper$$ExternalSyntheticOutline0.m("PopupMenuAnimCtrl-S", sb, z);
                }
                COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
                cOUIPopupTouchMotionAnimator.mTargetWidth = iWidth;
                cOUIPopupTouchMotionAnimator.mTargetHeight = i2;
                COUITouchMotionAnimator.TouchMotionCollector touchMotionCollector = cOUIPopupTouchMotionAnimator.mGlobalCollector;
                touchMotionCollector.mViewWidth = iWidth;
                touchMotionCollector.mViewHeight = i2;
                cOUIPopupTouchMotionAnimator.setIsAboveAnchor(z);
                this.mMainMenuTouchAnimator.setIsCenter(z2);
                this.mMainMenuTouchAnimator.setIsLeft(z3);
                if (this.mMenuTransitionUnit == null) {
                    MenuTransitionUnit menuTransitionUnit = new MenuTransitionUnit();
                    this.mMenuTransitionUnit = menuTransitionUnit;
                    this.mMainMenuTouchAnimator.addUnit(menuTransitionUnit);
                }
                if (this.mMainMenuUpdateCallback == null) {
                    SmallScreenAnimationController$$ExternalSyntheticLambda2 smallScreenAnimationController$$ExternalSyntheticLambda2 = new SmallScreenAnimationController$$ExternalSyntheticLambda2(i);
                    smallScreenAnimationController$$ExternalSyntheticLambda2.f$0 = this;
                    VarHandle.storeStoreFence();
                    this.mMainMenuUpdateCallback = smallScreenAnimationController$$ExternalSyntheticLambda2;
                    this.mMainMenuTouchAnimator.addOnAnimationUpdateCallback(smallScreenAnimationController$$ExternalSyntheticLambda2);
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
        SmallScreenAnimationController$$ExternalSyntheticLambda2 smallScreenAnimationController$$ExternalSyntheticLambda2 = new SmallScreenAnimationController$$ExternalSyntheticLambda2(1);
        smallScreenAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSubMenuUpdateCallback = smallScreenAnimationController$$ExternalSyntheticLambda2;
        cOUIPopupTouchMotionAnimator.addOnAnimationUpdateCallback(smallScreenAnimationController$$ExternalSyntheticLambda2);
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
        this.mMainMenuSubTranslation = 0.0f;
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public void setSubMenuView(RoundFrameLayout roundFrameLayout) {
        PopupMenuDomain popupMenuDomain = this.mDomain;
        this.mSubMenuTranslateStartY = (popupMenuDomain.mSubMenuAnchor.top - popupMenuDomain.mSubMenu.top) - this.mMenuInnerPaddingVertical;
        super.setSubMenuView(roundFrameLayout);
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startMainMenuEnter$1() {
        if (this.mMainMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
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
            COUILog.d("PopupMenuAnimCtrl-S", "startMainMenuEnter: sub menu is visible, force hide!");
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
                this.mSubMenuRoot.setTranslationY(0.0f);
                this.mSubMenuRoot.setTranslationX(0.0f);
                this.mSubMenuRoot.setScaleX(1.0f);
                this.mSubMenuRoot.setScaleY(1.0f);
                RoundFrameLayout roundFrameLayout2 = this.mSubMenuRoot;
                roundFrameLayout2.mOverrideRect.setEmpty();
                roundFrameLayout2.mOutlineAlpha = 1.0f;
                roundFrameLayout2.invalidateOutline();
            }
            this.mMainMenuRoot.setTranslationY(0.0f);
            this.mMainMenuRoot.setScaleX(1.0f);
        }
        this.mMainMenuSubTranslation = 0.0f;
        ensureAbility$1();
        syncPivotToAnimator$1();
        MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
        if (menuTransitionUnit != null) {
            menuTransitionUnit.cancel();
            this.mMenuTransitionUnit.reset(false);
        }
        prepareMainMenuEnterBeforePopupAnim();
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator == null) {
            Log.w("PopupMenuAnimCtrl-S", "startMainMenuEnter: mMainMenuTouchAnimator is null, skip popup anim");
            showMainMenuRootIfNeeded();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIPopupTouchMotionAnimator.setPopupMotionEndListener(anonymousClass1);
        this.mMainMenuTouchAnimator.startPopupAnim();
        showMainMenuRootIfNeeded();
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startMainMenuExit$1() {
        if (this.mMainMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-S", "No main menu root view! Set a main menu view before starting animation!");
            return;
        }
        if (isSubMenuVisible()) {
            SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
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
                this.mSubMenuRoot.setPivotX(left);
                this.mSubMenuRoot.setPivotY(top);
                if (this.mSubMenuRoot.getVisibility() != 0) {
                    this.mSubMenuRoot.setVisibility(0);
                }
            }
        }
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        int i = 1;
        if (onMenuStateChangedListener != null) {
            COUIPopupMenuRootView cOUIPopupMenuRootView = ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).this$0;
            COUIPopupMenuRootView.OnMenuStateChangedListener onMenuStateChangedListener2 = cOUIPopupMenuRootView.mMenuStateChangedListener;
            if (onMenuStateChangedListener2 != null) {
                ((COUIPopupListWindow.AnonymousClass6) onMenuStateChangedListener2).this$0.mIsDismissing = true;
            }
            RoundFrameLayout roundFrameLayout = cOUIPopupMenuRootView.mMainMenuRootView;
            if (roundFrameLayout != null) {
                roundFrameLayout.setSpotLightTouchEnabled(true);
            }
        }
        ensureAbility$1();
        syncPivotToAnimator$1();
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator == null) {
            Log.w("PopupMenuAnimCtrl-S", "startMainMenuExit: mMainMenuTouchAnimator is null, skip dismiss anim");
            return;
        }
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
        int i;
        COUIPopupTouchMotionAnimator cOUIPopupTouchMotionAnimator = this.mMainMenuTouchAnimator;
        if (cOUIPopupTouchMotionAnimator != null) {
            for (COUIIComposeMotionUnit cOUIIComposeMotionUnit : cOUIPopupTouchMotionAnimator.mAnimationLists) {
                if (cOUIIComposeMotionUnit instanceof COUIITouchMotionUnit) {
                    cOUIIComposeMotionUnit.reset(true);
                }
            }
        }
        if (this.mMainMenuRoot == null) {
            Log.e("PopupMenuAnimCtrl-S", "No main menu view! Add a main menu view before showing sub menu!");
            return;
        }
        if (this.mSubMenuRoot == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        this.mMainMenuAlphaPercent = 0.3f;
        float fWidth = this.mDomain.mMainMenuRelocated.width() / this.mDomain.mMainMenu.width();
        this.mMainMenuScalePercentX = fWidth;
        this.mMainMenuScalePercentY = fWidth;
        PopupMenuDomain popupMenuDomain = this.mDomain;
        Rect rect = popupMenuDomain.mMainMenu;
        int i2 = rect.left;
        Rect rect2 = popupMenuDomain.mMainMenuRelocated;
        float fMax = 0.0f;
        if (i2 == rect2.left) {
            this.mMainMenuRoot.setPivotX(0.0f);
        } else {
            int i3 = rect.right;
            int i4 = rect2.right;
            RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
            if (i3 == i4) {
                roundFrameLayout.setPivotX(roundFrameLayout.getWidth());
            } else {
                roundFrameLayout.setPivotX(roundFrameLayout.getWidth() / 2.0f);
            }
        }
        this.mMainMenuRoot.setPivotY(0.0f);
        syncPivotToAnimator$1();
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener != null) {
            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onSubMenuStartToEnter();
        }
        this.mSubMenuClippedTopStart = this.mMenuInnerPaddingVertical;
        int iHeight = this.mDomain.mSubMenuAnchor.height();
        PopupMenuDomain popupMenuDomain2 = this.mDomain;
        this.mSubMenuClippedBottomStart = Math.min(iHeight, popupMenuDomain2.mMainMenu.bottom - popupMenuDomain2.mSubMenuAnchor.top);
        this.mSubMenuClippedBottomEnd = this.mDomain.mSubMenu.height();
        RoundFrameLayout roundFrameLayout2 = this.mSubMenuRoot;
        if (roundFrameLayout2 != null) {
            int i5 = this.mSubMenuClippedTopStart;
            int iWidth = this.mDomain.mSubMenu.width();
            int i6 = this.mSubMenuClippedTopStart + this.mSubMenuClippedBottomStart;
            roundFrameLayout2.mOutlineAlpha = 1.0f;
            roundFrameLayout2.mOverrideRect.set(0, i5, iWidth, i6);
            if (roundFrameLayout2.getBackground() != null) {
                roundFrameLayout2.getBackground().setBounds(roundFrameLayout2.mOverrideRect);
            }
            roundFrameLayout2.invalidateOutline();
        }
        prepareSubMenuEnterBeforeAnim(1.0f, 1.0f);
        ParentInfluenceUnit parentInfluenceUnit = this.mParentInfluenceUnit;
        if (parentInfluenceUnit != null) {
            parentInfluenceUnit.updateFromParent(this.mLastGlobalTranslateX, this.mLastGlobalTranslateY, this.mLastGlobalScaleX, this.mLastGlobalScaleY, this.mRootViewAlpha);
        }
        if (this.mSubMenuTransitionUnit != null) {
            MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
            float currentTranslationY = menuTransitionUnit != null ? menuTransitionUnit.getCurrentTranslationY() : 0.0f;
            float f = this.mSubMenuTranslateStartY + currentTranslationY;
            SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
            subMenuTransitionUnit.mTargetScaleStartX = 1.0f;
            subMenuTransitionUnit.mTargetScaleStartY = 1.0f;
            subMenuTransitionUnit.mTargetScaleEndX = 1.0f;
            subMenuTransitionUnit.mTargetScaleEndY = 1.0f;
            subMenuTransitionUnit.mTargetAlphaStart = 1.0f;
            subMenuTransitionUnit.mTargetAlphaEnd = 1.0f;
            subMenuTransitionUnit.mTargetTranslateYStart = f;
            if (subMenuTransitionUnit.getCurrentProgressValue() == 0.0f) {
                subMenuTransitionUnit.mCurrentAlpha = 1.0f;
                subMenuTransitionUnit.mCurrentTranslateY = f;
            }
            if (COUI_DEBUG) {
                StringBuilder sb = new StringBuilder("startSubMenuEnter: config SubMenuTransitionUnit, rawStartY=");
                IconProvider$$ExternalSyntheticOutline0.m(currentTranslationY, this.mSubMenuTranslateStartY, ", menuTranslateY=", ", adjustedStartY=", sb);
                sb.append(f);
                sb.append(", translateEndY=0, subMenuView.translationY=");
                sb.append(this.mSubMenuRoot.getTranslationY());
                sb.append(", subMenuView.translationX=");
                sb.append(this.mSubMenuRoot.getTranslationX());
                sb.append(", subMenuView.scaleX=");
                sb.append(this.mSubMenuRoot.getScaleX());
                sb.append(", subMenuView.scaleY=");
                sb.append(this.mSubMenuRoot.getScaleY());
                sb.append(", lastGlobalTY=");
                sb.append(this.mLastGlobalTranslateY);
                sb.append(", lastGlobalTX=");
                ChildHelper$$ExternalSyntheticOutline0.m(this.mLastGlobalTranslateX, "PopupMenuAnimCtrl-S", sb);
            }
            SubMenuTransitionUnit subMenuTransitionUnit2 = this.mSubMenuTransitionUnit;
            SmallScreenAnimationController$$ExternalSyntheticLambda0 smallScreenAnimationController$$ExternalSyntheticLambda0 = new SmallScreenAnimationController$$ExternalSyntheticLambda0();
            smallScreenAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            subMenuTransitionUnit2.setProgressCallback(smallScreenAnimationController$$ExternalSyntheticLambda0);
            SubMenuTransitionUnit subMenuTransitionUnit3 = this.mSubMenuTransitionUnit;
            SmallScreenAnimationController$$ExternalSyntheticLambda0 smallScreenAnimationController$$ExternalSyntheticLambda02 = new SmallScreenAnimationController$$ExternalSyntheticLambda0();
            smallScreenAnimationController$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            subMenuTransitionUnit3.mAnimationEndListener = smallScreenAnimationController$$ExternalSyntheticLambda02;
        }
        MenuTransitionUnit menuTransitionUnit2 = this.mMenuTransitionUnit;
        float fClampSubMenuTranslationY = clampSubMenuTranslationY(this.mLastGlobalTranslateY + this.mSubMenuTranslateStartY + (menuTransitionUnit2 != null ? menuTransitionUnit2.getCurrentTranslationY() : 0.0f));
        this.mSubMenuRoot.setTranslationX(this.mLastGlobalTranslateX);
        this.mSubMenuRoot.setTranslationY(fClampSubMenuTranslationY);
        this.mSubMenuRoot.setScaleX(this.mLastGlobalScaleX);
        this.mSubMenuRoot.setScaleY(this.mLastGlobalScaleY);
        ensureAbility$1();
        if (this.mMenuTransitionUnit != null) {
            if (!this.mDomain.mSubMenu.isEmpty()) {
                PopupMenuDomain popupMenuDomain3 = this.mDomain;
                int i7 = popupMenuDomain3.mMainMenu.top;
                int i8 = this.mMinGapBetweenMainAndSubMenu;
                int i9 = i7 + i8;
                int i10 = popupMenuDomain3.mSubMenu.top;
                if (i9 > i10) {
                    i = (i10 - i8) - i7;
                } else {
                    if (i9 > i10) {
                        i = i10 - i9;
                    }
                    fMax = Math.max((popupMenuDomain3.mWindow.top + popupMenuDomain3.mWindowBarriers.top) - i7, fMax);
                }
                fMax = i;
                fMax = Math.max((popupMenuDomain3.mWindow.top + popupMenuDomain3.mWindowBarriers.top) - i7, fMax);
            }
            this.mMainMenuSubTranslation = fMax;
            MenuTransitionUnit menuTransitionUnit3 = this.mMenuTransitionUnit;
            float f2 = this.mMainMenuScalePercentX;
            float f3 = this.mMainMenuScalePercentY;
            float f4 = this.mMainMenuAlphaPercent;
            menuTransitionUnit3.mTargetScaleX = f2;
            menuTransitionUnit3.mTargetScaleY = f3;
            menuTransitionUnit3.mTargetTranslationY = fMax;
            menuTransitionUnit3.mTargetContentAlpha = f4;
            menuTransitionUnit3.startAnimation(10000.0f);
        }
        SubMenuTransitionUnit subMenuTransitionUnit4 = this.mSubMenuTransitionUnit;
        if (subMenuTransitionUnit4 != null) {
            subMenuTransitionUnit4.setStartValue(subMenuTransitionUnit4.getCurrentProgress());
            this.mSubMenuTransitionUnit.startAnimation(10000.0f);
        }
    }

    @Override // com.coui.appcompat.poplist.BasePopupMenuAnimationController
    public final void startSubMenuExit(boolean z) {
        super.startSubMenuExit(z);
        RoundFrameLayout roundFrameLayout = this.mSubMenuRoot;
        if (roundFrameLayout == null) {
            Log.w("PopupMenuAnimCtrl-S", "No sub menu root view! Set a sub menu view before starting animation!");
            return;
        }
        if (roundFrameLayout.getVisibility() != 0) {
            this.mMainMenuSubTranslation = 0.0f;
            SubMenuTransitionUnit subMenuTransitionUnit = this.mSubMenuTransitionUnit;
            if (subMenuTransitionUnit != null) {
                subMenuTransitionUnit.reset(false);
            }
            syncMainMenuEnterPivotFromDomain();
            syncPivotToAnimator$1();
            BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener = this.mMenuStateChangedListener;
            if (onMenuStateChangedListener != null) {
                ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener).onSubMenuStartToExit();
                ((COUIPopupMenuRootView.AnonymousClass1) this.mMenuStateChangedListener).onSubMenuExited();
                return;
            }
            return;
        }
        PopupMenuDomain popupMenuDomain = this.mDomain;
        this.mSubMenuTranslateStartY = (popupMenuDomain.mSubMenuAnchor.top - popupMenuDomain.mSubMenu.top) - this.mMenuInnerPaddingVertical;
        if (COUI_DEBUG) {
            StringBuilder sb = new StringBuilder("startSubMenuExit: recalc mSubMenuTranslateStartY, anchorTop=");
            sb.append(this.mDomain.mSubMenuAnchor.top);
            sb.append(", subMenuTop=");
            sb.append(this.mDomain.mSubMenu.top);
            sb.append(", subMenuView.translationY=");
            sb.append(this.mSubMenuRoot.getTranslationY());
            sb.append(", subMenuView.translationX=");
            sb.append(this.mSubMenuRoot.getTranslationX());
            sb.append(", subMenuView.scaleX=");
            sb.append(this.mSubMenuRoot.getScaleX());
            sb.append(", subMenuView.scaleY=");
            sb.append(this.mSubMenuRoot.getScaleY());
            sb.append(", subMenuView.visibility=");
            sb.append(this.mSubMenuRoot.getVisibility());
            sb.append(", mainMenu.translationY=");
            sb.append(this.mMainMenuRoot.getTranslationY());
            sb.append(", mainMenu.scaleX=");
            sb.append(this.mMainMenuRoot.getScaleX());
            sb.append(", lastGlobalTY=");
            ChildHelper$$ExternalSyntheticOutline0.m(this.mLastGlobalTranslateY, "PopupMenuAnimCtrl-S", sb);
        }
        BasePopupMenuAnimationController.OnMenuStateChangedListener onMenuStateChangedListener2 = this.mMenuStateChangedListener;
        if (onMenuStateChangedListener2 != null) {
            ((COUIPopupMenuRootView.AnonymousClass1) onMenuStateChangedListener2).onSubMenuStartToExit();
        }
        MenuTransitionUnit menuTransitionUnit = this.mMenuTransitionUnit;
        if (menuTransitionUnit != null) {
            menuTransitionUnit.startAnimation(0.0f);
        }
        SubMenuTransitionUnit subMenuTransitionUnit2 = this.mSubMenuTransitionUnit;
        if (subMenuTransitionUnit2 != null) {
            subMenuTransitionUnit2.mTargetTranslateYStart = this.mSubMenuTranslateStartY;
            subMenuTransitionUnit2.setStartValue(subMenuTransitionUnit2.getCurrentProgress());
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
        this.mMainMenuSubTranslation = 0.0f;
        RoundFrameLayout roundFrameLayout = this.mMainMenuRoot;
        if (roundFrameLayout != null) {
            roundFrameLayout.setScaleX(1.0f);
            this.mMainMenuRoot.setScaleY(1.0f);
            this.mMainMenuRoot.setTranslationX(0.0f);
            this.mMainMenuRoot.setTranslationY(0.0f);
        }
        RoundFrameLayout roundFrameLayout2 = this.mSubMenuRoot;
        if (roundFrameLayout2 != null) {
            roundFrameLayout2.setScaleX(1.0f);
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

    public final void syncPivotToAnimator$1() {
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
