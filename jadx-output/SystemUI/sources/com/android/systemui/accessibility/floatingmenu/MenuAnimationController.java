package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.DisplayCutout;
import android.view.animation.DecelerateInterpolator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.lifecycle.MutableLiveData;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Prefs;
import com.android.systemui.accessibility.floatingmenu.RadiiAnimator;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuAnimationController {
    public PointF mAnimationEndPosition;
    public final ValueAnimator mFadeOutAnimator;
    public final Handler mHandler;
    public boolean mIsFadeEffectEnabled;
    public final MenuView mMenuView;
    public final MenuViewAppearance mMenuViewAppearance;

    @VisibleForTesting
    final HashMap<DynamicAnimation.ViewProperty, DynamicAnimation> mPositionAnimations = new HashMap<>();

    @VisibleForTesting
    final RadiiAnimator mRadiiAnimator;
    public Runnable mSpringAnimationsEndAction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.MenuAnimationController$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public /* synthetic */ MenuAnimationController this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MenuPositionProperty extends FloatPropertyCompat {
        public DynamicAnimation.ViewProperty mProperty;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(Object obj) {
            return this.mProperty.getValue((MenuView) obj);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(Object obj, float f) {
            this.mProperty.setValue((MenuView) obj, f);
        }
    }

    public MenuAnimationController(MenuView menuView, MenuViewAppearance menuViewAppearance) {
        this.mAnimationEndPosition = new PointF();
        this.mMenuView = menuView;
        this.mMenuViewAppearance = menuViewAppearance;
        Looper looperMyLooper = Looper.myLooper();
        Objects.requireNonNull(looperMyLooper, "looper must not be null");
        this.mHandler = new Handler(looperMyLooper);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.mFadeOutAnimator = valueAnimator;
        valueAnimator.setDuration(1000L);
        MenuAnimationController$$ExternalSyntheticLambda0 menuAnimationController$$ExternalSyntheticLambda0 = new MenuAnimationController$$ExternalSyntheticLambda0();
        menuAnimationController$$ExternalSyntheticLambda0.f$0 = menuView;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(menuAnimationController$$ExternalSyntheticLambda0);
        float[] menuRadii = menuViewAppearance.getMenuRadii();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        RadiiAnimator radiiAnimator = new RadiiAnimator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        radiiAnimator.mAnimationDriver = valueAnimatorOfFloat;
        menuRadii = menuRadii.length != 8 ? Arrays.copyOf(menuRadii, 8) : menuRadii;
        radiiAnimator.mStartValues = menuRadii;
        radiiAnimator.mEndValues = menuRadii;
        valueAnimatorOfFloat.setRepeatCount(0);
        RadiiAnimator$$ExternalSyntheticLambda0 radiiAnimator$$ExternalSyntheticLambda0 = new RadiiAnimator$$ExternalSyntheticLambda0();
        radiiAnimator$$ExternalSyntheticLambda0.f$0 = radiiAnimator;
        radiiAnimator$$ExternalSyntheticLambda0.f$1 = anonymousClass1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(radiiAnimator$$ExternalSyntheticLambda0);
        RadiiAnimator.AnonymousClass1 anonymousClass12 = new RadiiAnimator.AnonymousClass1();
        anonymousClass12.this$0 = radiiAnimator;
        anonymousClass12.val$animationListener = anonymousClass1;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(anonymousClass12);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        VarHandle.storeStoreFence();
        this.mRadiiAnimator = radiiAnimator;
        this.mAnimationEndPosition = menuView.getMenuPosition();
    }

    @VisibleForTesting
    public static SpringForce createSpringForce() {
        return new SpringForce().setStiffness(700.0f).setDampingRatio(0.85f);
    }

    public final void cancelAnimation(DynamicAnimation.ViewProperty viewProperty) {
        if (this.mPositionAnimations.containsKey(viewProperty)) {
            this.mPositionAnimations.get(viewProperty).cancel();
        }
    }

    public final void constrainPositionAndUpdate(PointF pointF, boolean z) {
        MenuView menuView = this.mMenuView;
        Rect menuDraggableBoundsExcludeIme = menuView.getMenuDraggableBoundsExcludeIme();
        pointF.offset(-menuDraggableBoundsExcludeIme.left, -menuDraggableBoundsExcludeIme.top);
        float fMin = 0.0f;
        float f = pointF.x < ((float) menuDraggableBoundsExcludeIme.centerX()) ? 0.0f : 1.0f;
        if (pointF.y >= 0.0f && menuDraggableBoundsExcludeIme.height() != 0) {
            fMin = Math.min(1.0f, pointF.y / menuDraggableBoundsExcludeIme.height());
        }
        if (!z) {
            menuView.onEdgeChangedIfNeeded();
            return;
        }
        Position position = new Position(f, fMin);
        MenuViewModel menuViewModel = menuView.mMenuViewModel;
        MenuInfoRepository menuInfoRepository = menuViewModel.mInfoRepository;
        menuInfoRepository.mPercentagePosition = position;
        Prefs.get(menuInfoRepository.mCurrentUserContext).edit().putString("AccessibilityFloatingMenuPosition", position.toString()).apply();
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        MutableLiveData mutableLiveData = menuViewModel.mPositionData;
        if (looperMyLooper == mainLooper) {
            mutableLiveData.setValue(null);
        } else {
            mutableLiveData.postValue(null);
        }
        menuView.mMenuViewAppearance.setPercentagePosition(position);
        menuView.onEdgeChangedIfNeeded();
        menuView.mAdapter.setBadgeOnLeftSide(!menuView.mMenuViewAppearance.isMenuOnLeftSide());
        menuView.mAdapter.notifyDataSetChanged();
    }

    @VisibleForTesting
    public FlingAnimation createFlingAnimation(MenuView menuView, MenuPositionProperty menuPositionProperty) {
        return new FlingAnimation(menuPositionProperty, menuView);
    }

    public final void fadeInNowIfEnabled() {
        if (this.mIsFadeEffectEnabled) {
            this.mFadeOutAnimator.cancel();
            this.mHandler.removeCallbacksAndMessages(null);
            this.mMenuView.setAlpha(1.0f);
        }
    }

    public final void fadeOutIfEnabled() {
        if (this.mIsFadeEffectEnabled) {
            this.mFadeOutAnimator.cancel();
            Handler handler = this.mHandler;
            handler.removeCallbacksAndMessages(null);
            ValueAnimator valueAnimator = this.mFadeOutAnimator;
            Objects.requireNonNull(valueAnimator);
            MenuAnimationController$$ExternalSyntheticLambda2 menuAnimationController$$ExternalSyntheticLambda2 = new MenuAnimationController$$ExternalSyntheticLambda2();
            menuAnimationController$$ExternalSyntheticLambda2.f$0 = valueAnimator;
            VarHandle.storeStoreFence();
            handler.postDelayed(menuAnimationController$$ExternalSyntheticLambda2, 3000L);
        }
    }

    public final void flingMenuThenSpringToEdge(PointF pointF, float f, float f2) {
        float fAvoidVerticalDisplayCutout;
        boolean z = false;
        if (!isOnLeftSide() ? f < -750.0f : f < 750.0f) {
            z = true;
        }
        Rect menuDraggableBounds = this.mMenuView.getMenuDraggableBounds();
        float f3 = z ? menuDraggableBounds.left : menuDraggableBounds.right;
        DisplayCutout displayCutout = this.mMenuViewAppearance.getDisplayCutout();
        if (displayCutout == null) {
            fAvoidVerticalDisplayCutout = pointF.y;
        } else {
            fAvoidVerticalDisplayCutout = MenuViewAppearance.avoidVerticalDisplayCutout(pointF.y, r3.calculateActualMenuHeight(), menuDraggableBounds, z ? displayCutout.getBoundingRectLeft() : displayCutout.getBoundingRectRight());
        }
        float f4 = (f3 - pointF.x) * 7.9799995f;
        flingThenSpringMenuWith(DynamicAnimation.TRANSLATION_X, z ? Math.min(f4, f) : Math.max(f4, f), createSpringForce(), Float.valueOf(f3));
        flingThenSpringMenuWith(DynamicAnimation.TRANSLATION_Y, f2, createSpringForce(), fAvoidVerticalDisplayCutout != pointF.y ? Float.valueOf(fAvoidVerticalDisplayCutout) : null);
    }

    public final void flingThenSpringMenuWith(DynamicAnimation.ViewProperty viewProperty, float f, SpringForce springForce, Float f2) {
        MenuPositionProperty menuPositionProperty = new MenuPositionProperty(viewProperty.toString());
        menuPositionProperty.mProperty = viewProperty;
        MenuView menuView = this.mMenuView;
        float value = viewProperty.getValue(menuView);
        Rect menuDraggableBounds = menuView.getMenuDraggableBounds();
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
        float f3 = viewProperty.equals(anonymousClass1) ? menuDraggableBounds.left : menuDraggableBounds.top;
        float f4 = viewProperty.equals(anonymousClass1) ? menuDraggableBounds.right : menuDraggableBounds.bottom;
        FlingAnimation flingAnimationCreateFlingAnimation = createFlingAnimation(menuView, menuPositionProperty);
        FlingAnimation maxValue = flingAnimationCreateFlingAnimation.setFriction(1.9f).setStartVelocity(f).setMinValue(Math.min(value, f3)).setMaxValue(Math.max(value, f4));
        MenuAnimationController$$ExternalSyntheticLambda4 menuAnimationController$$ExternalSyntheticLambda4 = new MenuAnimationController$$ExternalSyntheticLambda4();
        menuAnimationController$$ExternalSyntheticLambda4.f$0 = this;
        menuAnimationController$$ExternalSyntheticLambda4.f$1 = f2;
        menuAnimationController$$ExternalSyntheticLambda4.f$2 = f3;
        menuAnimationController$$ExternalSyntheticLambda4.f$3 = f4;
        menuAnimationController$$ExternalSyntheticLambda4.f$4 = viewProperty;
        menuAnimationController$$ExternalSyntheticLambda4.f$5 = springForce;
        VarHandle.storeStoreFence();
        maxValue.addEndListener(menuAnimationController$$ExternalSyntheticLambda4);
        cancelAnimation(viewProperty);
        this.mPositionAnimations.put(viewProperty, flingAnimationCreateFlingAnimation);
        if (f2 != null) {
            setAnimationEndPosition(viewProperty, f2);
        }
        flingAnimationCreateFlingAnimation.start();
    }

    @VisibleForTesting
    public DynamicAnimation getAnimation(DynamicAnimation.ViewProperty viewProperty) {
        return this.mPositionAnimations.getOrDefault(viewProperty, null);
    }

    public PointF getTuckedMenuPosition() {
        PointF menuPosition = this.mMenuView.getMenuPosition();
        float menuWidth = r0.getMenuWidth() / 2.0f;
        return new PointF(isOnLeftSide() ? menuPosition.x - menuWidth : menuPosition.x + menuWidth, menuPosition.y);
    }

    public final boolean isOnLeftSide() {
        MenuView menuView = this.mMenuView;
        return menuView.getTranslationX() < ((float) menuView.getMenuDraggableBounds().centerX());
    }

    public final void moveAndPersistPosition(PointF pointF) {
        float f = pointF.x;
        MenuView menuView = this.mMenuView;
        menuView.setTranslationX(f);
        this.mAnimationEndPosition.x = f;
        float f2 = pointF.y;
        menuView.setTranslationY(f2);
        this.mAnimationEndPosition.y = f2;
        this.mAnimationEndPosition = pointF;
        menuView.mBoundsInParent.offsetTo((int) pointF.x, (int) pointF.y);
        constrainPositionAndUpdate(pointF, true);
    }

    public final void moveOutEdgeAndShow() {
        MenuView menuView = this.mMenuView;
        menuView.updateMenuMoveToTucked(false);
        PointF menuPosition = menuView.getMenuPosition();
        springMenuWith(DynamicAnimation.TRANSLATION_X, new SpringForce().setStiffness(700.0f).setDampingRatio(0.85f), 0.0f, menuPosition.x, true);
        springMenuWith(DynamicAnimation.TRANSLATION_Y, new SpringForce().setStiffness(700.0f).setDampingRatio(0.85f), 0.0f, menuPosition.y, true);
        menuView.onEdgeChangedIfNeeded();
    }

    public final void moveToEdgeAndHide() {
        MenuView menuView = this.mMenuView;
        menuView.updateMenuMoveToTucked(true);
        PointF menuPosition = menuView.getMenuPosition();
        PointF tuckedMenuPosition = getTuckedMenuPosition();
        flingThenSpringMenuWith(DynamicAnimation.TRANSLATION_X, Math.signum(tuckedMenuPosition.x - menuPosition.x) * 750.0f, new SpringForce().setStiffness(700.0f).setDampingRatio(0.85f), Float.valueOf(tuckedMenuPosition.x));
        menuView.mBoundsInParent.offsetTo((int) menuPosition.x, (int) menuPosition.y);
        fadeOutIfEnabled();
    }

    public final void setAnimationEndPosition(DynamicAnimation.ViewProperty viewProperty, Float f) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X)) {
            this.mAnimationEndPosition.x = f.floatValue();
        }
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            this.mAnimationEndPosition.y = f.floatValue();
        }
    }

    public void setSpringAnimationsEndAction(Runnable runnable) {
        this.mSpringAnimationsEndAction = runnable;
    }

    @VisibleForTesting
    public void springMenuWith(DynamicAnimation.ViewProperty viewProperty, SpringForce springForce, float f, float f2, boolean z) {
        MenuPositionProperty menuPositionProperty = new MenuPositionProperty(viewProperty.toString());
        menuPositionProperty.mProperty = viewProperty;
        SpringAnimation spring = new SpringAnimation(menuPositionProperty, this.mMenuView).setSpring(springForce);
        MenuAnimationController$$ExternalSyntheticLambda1 menuAnimationController$$ExternalSyntheticLambda1 = new MenuAnimationController$$ExternalSyntheticLambda1();
        menuAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        menuAnimationController$$ExternalSyntheticLambda1.f$1 = f2;
        menuAnimationController$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        spring.addEndListener(menuAnimationController$$ExternalSyntheticLambda1);
        SpringAnimation springAnimation = (SpringAnimation) spring.setStartVelocity(f);
        cancelAnimation(viewProperty);
        this.mPositionAnimations.put(viewProperty, springAnimation);
        setAnimationEndPosition(viewProperty, Float.valueOf(f2));
        springAnimation.animateToFinalPosition(f2);
    }

    public final void startRadiiAnimation(float[] fArr) {
        RadiiAnimator radiiAnimator = this.mRadiiAnimator;
        if (radiiAnimator.mAnimationDriver.isStarted()) {
            radiiAnimator.mAnimationDriver.cancel();
            radiiAnimator.mStartValues = radiiAnimator.evaluate(radiiAnimator.mAnimationDriver.getAnimatedFraction());
        } else {
            radiiAnimator.mStartValues = radiiAnimator.mEndValues;
        }
        radiiAnimator.mEndValues = fArr;
        radiiAnimator.mAnimationDriver.start();
    }

    public final void startShrinkAnimation(Runnable runnable) {
        MenuView menuView = this.mMenuView;
        menuView.animate().cancel();
        menuView.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).translationY(menuView.getTranslationY()).withEndAction(runnable).start();
    }
}
