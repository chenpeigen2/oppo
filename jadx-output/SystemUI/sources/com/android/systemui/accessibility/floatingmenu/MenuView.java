package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.Prefs;
import com.android.systemui.accessibility.Magnification;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuView extends FrameLayout implements ViewTreeObserver.OnComputeInternalInsetsListener, ComponentCallbacks {
    public final AccessibilityTargetAdapter mAdapter;
    public final Rect mBoundsInParent;
    public final MenuView$$ExternalSyntheticLambda1 mFadeEffectInfoObserver;
    public OnTargetFeaturesChangeListener mFeaturesChangeListener;
    public final MenuView$$ExternalSyntheticLambda1 mHearingDeviceStatusObserver;
    public final MenuView$$ExternalSyntheticLambda1 mHearingDeviceTargetIndexObserver;
    public boolean mIsMoveToTucked;
    public final MenuAnimationController mMenuAnimationController;
    public final MenuViewAppearance mMenuViewAppearance;
    public final MenuViewModel mMenuViewModel;
    public OnMoveToTuckedListener mMoveToTuckedListener;
    public final MenuView$$ExternalSyntheticLambda1 mMoveToTuckedObserver;
    public final MenuView$$ExternalSyntheticLambda1 mPercentagePositionObserver;
    public final MenuView$$ExternalSyntheticLambda1 mSizeTypeObserver;
    public final MenuView$$ExternalSyntheticLambda0 mSystemGestureExcludeUpdater;
    public final List mTargetFeatures;
    public final MenuView$$ExternalSyntheticLambda1 mTargetFeaturesObserver;
    public final RecyclerView mTargetFeaturesView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnMoveToTuckedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnTargetFeaturesChangeListener {
    }

    /* renamed from: $r8$lambda$GUI-j9OveGEj5Em-8JIyeQGgytE, reason: not valid java name */
    public static void m5439$r8$lambda$GUIj9OveGEj5Em8JIyeQGgytE(MenuView menuView) {
        int iIntValue = ((Integer) menuView.mMenuViewModel.getHearingDeviceStatusData().getValue()).intValue();
        int iIntValue2 = ((Integer) menuView.mMenuViewModel.getHearingDeviceTargetIndexData().getValue()).intValue();
        if (iIntValue2 >= 0) {
            Executor mainExecutor = ((FrameLayout) menuView).mContext.getMainExecutor();
            MenuView$$ExternalSyntheticLambda8 menuView$$ExternalSyntheticLambda8 = new MenuView$$ExternalSyntheticLambda8(0);
            menuView$$ExternalSyntheticLambda8.f$0 = menuView;
            menuView$$ExternalSyntheticLambda8.f$1 = iIntValue;
            menuView$$ExternalSyntheticLambda8.f$2 = iIntValue2;
            VarHandle.storeStoreFence();
            mainExecutor.execute(menuView$$ExternalSyntheticLambda8);
        }
    }

    public static void $r8$lambda$I0zxf9TDdcGmEJvEDSfzXX0AjDA(MenuView menuView) {
        int iIntValue = ((Integer) menuView.mMenuViewModel.getHearingDeviceStatusData().getValue()).intValue();
        int iIntValue2 = ((Integer) menuView.mMenuViewModel.getHearingDeviceTargetIndexData().getValue()).intValue();
        if (iIntValue2 >= 0) {
            Executor mainExecutor = ((FrameLayout) menuView).mContext.getMainExecutor();
            MenuView$$ExternalSyntheticLambda8 menuView$$ExternalSyntheticLambda8 = new MenuView$$ExternalSyntheticLambda8(1);
            menuView$$ExternalSyntheticLambda8.f$0 = menuView;
            menuView$$ExternalSyntheticLambda8.f$1 = iIntValue;
            menuView$$ExternalSyntheticLambda8.f$2 = iIntValue2;
            VarHandle.storeStoreFence();
            mainExecutor.execute(menuView$$ExternalSyntheticLambda8);
        }
    }

    public MenuView(Context context, MenuViewModel menuViewModel, MenuViewAppearance menuViewAppearance, Magnification magnification) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.mTargetFeatures = arrayList;
        this.mBoundsInParent = new Rect();
        MenuView$$ExternalSyntheticLambda0 menuView$$ExternalSyntheticLambda0 = new MenuView$$ExternalSyntheticLambda0();
        menuView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSystemGestureExcludeUpdater = menuView$$ExternalSyntheticLambda0;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda1 = new MenuView$$ExternalSyntheticLambda1(0);
        menuView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFadeEffectInfoObserver = menuView$$ExternalSyntheticLambda1;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda12 = new MenuView$$ExternalSyntheticLambda1(1);
        menuView$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMoveToTuckedObserver = menuView$$ExternalSyntheticLambda12;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda13 = new MenuView$$ExternalSyntheticLambda1(2);
        menuView$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPercentagePositionObserver = menuView$$ExternalSyntheticLambda13;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda14 = new MenuView$$ExternalSyntheticLambda1(3);
        menuView$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSizeTypeObserver = menuView$$ExternalSyntheticLambda14;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda15 = new MenuView$$ExternalSyntheticLambda1(4);
        menuView$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        this.mTargetFeaturesObserver = menuView$$ExternalSyntheticLambda15;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda16 = new MenuView$$ExternalSyntheticLambda1(5);
        menuView$$ExternalSyntheticLambda16.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHearingDeviceStatusObserver = menuView$$ExternalSyntheticLambda16;
        MenuView$$ExternalSyntheticLambda1 menuView$$ExternalSyntheticLambda17 = new MenuView$$ExternalSyntheticLambda1(6);
        menuView$$ExternalSyntheticLambda17.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHearingDeviceTargetIndexObserver = menuView$$ExternalSyntheticLambda17;
        this.mMenuViewModel = menuViewModel;
        this.mMenuViewAppearance = menuViewAppearance;
        this.mMenuAnimationController = new MenuAnimationController(this, menuViewAppearance);
        Context context2 = ((FrameLayout) this).mContext;
        AccessibilityTargetAdapter accessibilityTargetAdapter = new AccessibilityTargetAdapter();
        accessibilityTargetAdapter.mBadgeOnLeftSide = false;
        AccessibilityTargetAdapter$$ExternalSyntheticLambda0 accessibilityTargetAdapter$$ExternalSyntheticLambda0 = new AccessibilityTargetAdapter$$ExternalSyntheticLambda0();
        accessibilityTargetAdapter$$ExternalSyntheticLambda0.f$0 = accessibilityTargetAdapter;
        VarHandle.storeStoreFence();
        accessibilityTargetAdapter.mMagnificationEnabledListener = accessibilityTargetAdapter$$ExternalSyntheticLambda0;
        accessibilityTargetAdapter.mTargets = arrayList;
        accessibilityTargetAdapter.mContext = context2;
        accessibilityTargetAdapter.mMagnification = magnification;
        VarHandle.storeStoreFence();
        this.mAdapter = accessibilityTargetAdapter;
        RecyclerView recyclerView = new RecyclerView(context);
        this.mTargetFeaturesView = recyclerView;
        recyclerView.setAdapter(accessibilityTargetAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setClipChildren(false);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        setClipToOutline(true);
        loadLayoutResources();
        addView(recyclerView);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
    }

    private GradientDrawable getContainerViewGradient() {
        return (GradientDrawable) getContainerViewInsetLayer().getDrawable(0);
    }

    private InstantInsetLayerDrawable getContainerViewInsetLayer() {
        return (InstantInsetLayerDrawable) getBackground();
    }

    public MenuAnimationController getMenuAnimationController() {
        return this.mMenuAnimationController;
    }

    public Rect getMenuDraggableBounds() {
        return this.mMenuViewAppearance.getMenuDraggableBounds();
    }

    public Rect getMenuDraggableBoundsExcludeIme() {
        return this.mMenuViewAppearance.getMenuDraggableBoundsExcludeIme();
    }

    public int getMenuHeight() {
        return this.mMenuViewAppearance.getMenuHeight();
    }

    public PointF getMenuPosition() {
        return this.mMenuViewAppearance.getMenuPosition();
    }

    public int getMenuWidth() {
        return this.mMenuViewAppearance.getMenuWidth();
    }

    public RecyclerView getTargetFeaturesView() {
        return this.mTargetFeaturesView;
    }

    public final void loadLayoutResources() {
        this.mMenuViewAppearance.update();
        this.mTargetFeaturesView.setContentDescription(this.mMenuViewAppearance.getContentDescription());
        setBackground(this.mMenuViewAppearance.getMenuBackground());
        setElevation(this.mMenuViewAppearance.getMenuElevation());
        this.mAdapter.setItemPadding(this.mMenuViewAppearance.getMenuPadding());
        this.mAdapter.setIconWidthHeight(this.mMenuViewAppearance.getMenuIconSize());
        this.mAdapter.setBadgeWidthHeight(this.mMenuViewAppearance.getBadgeIconSize());
        this.mAdapter.notifyDataSetChanged();
        onSizeChanged();
        onEdgeChanged();
        onPositionChanged(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getContext().registerComponentCallbacks(this);
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        internalInsetsInfo.setTouchableInsets(3);
        if (getVisibility() == 0) {
            internalInsetsInfo.touchableRegion.union(this.mBoundsInParent);
        }
    }

    @Override // android.view.View, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        loadLayoutResources();
        this.mTargetFeaturesView.setOverScrollMode(this.mMenuViewAppearance.getMenuScrollMode());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getContext().unregisterComponentCallbacks(this);
    }

    public final void onDraggingStart() {
        int[] menuMovingStateInsets = this.mMenuViewAppearance.getMenuMovingStateInsets();
        getContainerViewInsetLayer().setLayerInset(0, menuMovingStateInsets[0], menuMovingStateInsets[1], menuMovingStateInsets[2], menuMovingStateInsets[3]);
        this.mMenuAnimationController.startRadiiAnimation(this.mMenuViewAppearance.getMenuMovingStateRadii());
    }

    public final void onEdgeChanged() {
        int[] menuInsets = this.mMenuViewAppearance.getMenuInsets();
        getContainerViewInsetLayer().setLayerInset(0, menuInsets[0], menuInsets[1], menuInsets[2], menuInsets[3]);
        getContainerViewGradient().setStroke(this.mMenuViewAppearance.getMenuStrokeWidth(), this.mMenuViewAppearance.getMenuStrokeColor());
        this.mMenuAnimationController.startRadiiAnimation(this.mMenuViewAppearance.getMenuRadii());
    }

    public final void onEdgeChangedIfNeeded() {
        Rect menuDraggableBounds = this.mMenuViewAppearance.getMenuDraggableBounds();
        if (getTranslationX() == menuDraggableBounds.left || getTranslationX() == menuDraggableBounds.right) {
            onEdgeChanged();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public final void onPositionChanged(boolean z) {
        PointF tuckedMenuPosition = this.mIsMoveToTucked ? this.mMenuAnimationController.getTuckedMenuPosition() : getMenuPosition();
        if (z && getVisibility() == 0) {
            MenuAnimationController menuAnimationController = this.mMenuAnimationController;
            MenuView menuView = menuAnimationController.mMenuView;
            float f = tuckedMenuPosition.x;
            menuAnimationController.springMenuWith(DynamicAnimation.TRANSLATION_X, MenuAnimationController.createSpringForce(), 0.0f, f, false);
            menuAnimationController.mAnimationEndPosition.x = f;
            float f2 = tuckedMenuPosition.y;
            menuAnimationController.springMenuWith(DynamicAnimation.TRANSLATION_Y, MenuAnimationController.createSpringForce(), 0.0f, f2, false);
            menuAnimationController.mAnimationEndPosition.y = f2;
            return;
        }
        MenuAnimationController menuAnimationController2 = this.mMenuAnimationController;
        MenuView menuView2 = menuAnimationController2.mMenuView;
        float f3 = tuckedMenuPosition.x;
        menuView2.setTranslationX(f3);
        menuAnimationController2.mAnimationEndPosition.x = f3;
        float f4 = tuckedMenuPosition.y;
        menuView2.setTranslationY(f4);
        menuAnimationController2.mAnimationEndPosition.y = f4;
        menuAnimationController2.mAnimationEndPosition = tuckedMenuPosition;
        PointF menuPosition = getMenuPosition();
        this.mBoundsInParent.offsetTo((int) menuPosition.x, (int) menuPosition.y);
        if (this.mIsMoveToTucked) {
            this.mMenuAnimationController.moveToEdgeAndHide();
        }
    }

    public final void onSizeChanged() {
        Rect rect = this.mBoundsInParent;
        int i = rect.left;
        rect.set(i, rect.top, this.mMenuViewAppearance.getMenuWidth() + i, this.mMenuViewAppearance.getMenuHeight() + this.mBoundsInParent.top);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.height = this.mMenuViewAppearance.getMenuHeight();
        setLayoutParams(layoutParams);
    }

    public void setMoveToTuckedListener(OnMoveToTuckedListener onMoveToTuckedListener) {
        this.mMoveToTuckedListener = onMoveToTuckedListener;
    }

    public void setOnTargetFeaturesChangeListener(OnTargetFeaturesChangeListener onTargetFeaturesChangeListener) {
        this.mFeaturesChangeListener = onTargetFeaturesChangeListener;
    }

    public void setRadii(float[] fArr) {
        getContainerViewGradient().setCornerRadii(fArr);
    }

    public final void updateMenuMoveToTucked(boolean z) {
        this.mIsMoveToTucked = z;
        Prefs.putBoolean(this.mMenuViewModel.mInfoRepository.mCurrentUserContext, "HasAccessibilityFloatingMenuTucked", z);
        OnMoveToTuckedListener onMoveToTuckedListener = this.mMoveToTuckedListener;
        if (onMoveToTuckedListener != null) {
            MenuViewLayer menuViewLayer = (MenuViewLayer) onMoveToTuckedListener;
            if (z) {
                Rect windowAvailableBounds = menuViewLayer.mMenuViewAppearance.getWindowAvailableBounds();
                int[] locationOnScreen = menuViewLayer.getLocationOnScreen();
                windowAvailableBounds.offset(locationOnScreen[0], locationOnScreen[1]);
                menuViewLayer.setClipBounds(windowAvailableBounds);
                Prefs.putBoolean(menuViewLayer.mMenuViewModel.mInfoRepository.mCurrentUserContext, "HasSeenAccessibilityFloatingMenuDockTooltip", true);
                menuViewLayer.mShouldShowDockTooltip = false;
            }
        }
    }
}
