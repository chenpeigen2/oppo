package com.android.systemui.accessibility.floatingmenu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuViewAppearance {
    public boolean isNavBarVisible;
    public InstantInsetLayerDrawable mBackgroundDrawable;
    public String mContentDescription;
    public Context mContext;
    public int mElevation;
    public int mImeShiftingSpace;
    public float mImeTop;
    public int mInset;
    public boolean mIsImeShowing;
    public int mLargeBadgeSize;
    public int mLargeIconSize;
    public int mLargeMultipleRadius;
    public int mLargePadding;
    public int mLargeSingleRadius;
    public int mMargin;
    public Position mPercentagePosition;
    public float[] mRadii;
    public Resources mRes;
    public int mSizeType;
    public int mSmallBadgeSize;
    public int mSmallIconSize;
    public int mSmallMultipleRadius;
    public int mSmallPadding;
    public int mSmallSingleRadius;
    public int mStrokeColor;
    public int mStrokeWidth;
    public int mTargetFeaturesSize;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;
    public WindowManager mWindowManager;

    @VisibleForTesting
    public static float avoidVerticalDisplayCutout(float f, float f2, Rect rect, Rect rect2) {
        int i = rect2.top;
        if (i <= f + f2) {
            int i2 = rect2.bottom;
            if (i2 >= f) {
                int i3 = rect.top;
                boolean z = ((float) (i - i3)) >= f2;
                int i4 = rect.bottom;
                boolean z2 = ((float) (i4 - i2)) >= f2;
                if (!z && !z2) {
                    float f3 = f2 / 2.0f;
                    return Float.min(i4 - f3, Float.max(i3 + f3, f));
                }
                float f4 = ((!z || z2) && (!z || (0.5f * f2) + f >= ((float) rect2.centerY()))) ? rect2.bottom : rect2.top - f2;
                float f5 = f2 / 2.0f;
                return Float.min(rect.bottom - f5, Float.max(rect.top + f5, f4));
            }
        }
        float f6 = f2 / 2.0f;
        return Float.min(rect.bottom - f6, Float.max(rect.top + f6, f));
    }

    public static float[] createRadii(float f, boolean z) {
        return z ? new float[]{0.0f, 0.0f, f, f, f, f, 0.0f, 0.0f} : new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
    }

    private int getMenuMargin() {
        return this.mMargin;
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    public final int calculateActualMenuHeight() {
        return (getMenuIconSize() + (getMenuPadding() * 2)) * this.mTargetFeaturesSize;
    }

    public int getBadgeIconSize() {
        return this.mSizeType == 0 ? this.mSmallBadgeSize : this.mLargeBadgeSize;
    }

    public String getContentDescription() {
        return this.mContentDescription;
    }

    public DisplayCutout getDisplayCutout() {
        return this.mWindowManager.getCurrentWindowMetrics().getWindowInsets().getDisplayCutout();
    }

    public Drawable getMenuBackground() {
        return this.mBackgroundDrawable;
    }

    public Rect getMenuDraggableBounds() {
        return getMenuDraggableBoundsWith(true);
    }

    public Rect getMenuDraggableBoundsExcludeIme() {
        return getMenuDraggableBoundsWith(false);
    }

    public final Rect getMenuDraggableBoundsWith(boolean z) {
        int menuMargin = getMenuMargin();
        Rect rect = new Rect(getWindowAvailableBounds());
        int rotation = this.mContext.getDisplay().getRotation();
        boolean zIsVirtualKeyMode = getUtilsStaticToolsEx().isVirtualKeyMode();
        boolean zIsLargeDevice = getUtilsStaticToolsEx().isLargeDevice();
        if (rotation == 3 && zIsVirtualKeyMode && !this.isNavBarVisible && !zIsLargeDevice) {
            rect.offsetTo(getUtilsStaticToolsEx().getNavBarHeight(this.mContext), 0);
        }
        rect.top += menuMargin;
        rect.right -= getMenuWidth();
        if (z && this.mIsImeShowing) {
            int i = rect.bottom;
            rect.bottom = i - (((int) (i - this.mImeTop)) + this.mImeShiftingSpace);
        }
        int iCalculateActualMenuHeight = rect.bottom - (calculateActualMenuHeight() + menuMargin);
        rect.bottom = iCalculateActualMenuHeight;
        rect.bottom = Math.max(rect.top, iCalculateActualMenuHeight);
        return rect;
    }

    public int getMenuElevation() {
        return this.mElevation;
    }

    public int getMenuHeight() {
        return Math.min(getWindowAvailableBounds().height() - (this.mMargin * 2), calculateActualMenuHeight());
    }

    public int getMenuIconSize() {
        return this.mSizeType == 0 ? this.mSmallIconSize : this.mLargeIconSize;
    }

    public int[] getMenuInsets() {
        return new int[]{isMenuOnLeftSide() ? this.mInset : 0, 0, isMenuOnLeftSide() ? 0 : this.mInset, 0};
    }

    public int[] getMenuMovingStateInsets() {
        return new int[]{0, 0, 0, 0};
    }

    public float[] getMenuMovingStateRadii() {
        float menuRadius = getMenuRadius(this.mTargetFeaturesSize);
        return new float[]{menuRadius, menuRadius, menuRadius, menuRadius, menuRadius, menuRadius, menuRadius, menuRadius};
    }

    public int getMenuPadding() {
        return this.mSizeType == 0 ? this.mSmallPadding : this.mLargePadding;
    }

    public PointF getMenuPosition() {
        Rect menuDraggableBoundsExcludeIme = getMenuDraggableBoundsExcludeIme();
        float f = menuDraggableBoundsExcludeIme.left;
        float fWidth = menuDraggableBoundsExcludeIme.width();
        Position position = this.mPercentagePosition;
        float percentageX = (position.getPercentageX() * fWidth) + f;
        float percentageY = (position.getPercentageY() * menuDraggableBoundsExcludeIme.height()) + menuDraggableBoundsExcludeIme.top;
        float menuHeight = getMenuHeight() + percentageY + this.mMargin;
        if (this.mIsImeShowing) {
            float f2 = this.mImeTop;
            if (menuHeight >= f2) {
                percentageY = Math.max(menuDraggableBoundsExcludeIme.top, ((f2 - getMenuHeight()) - this.mMargin) - this.mImeShiftingSpace);
            }
        }
        return new PointF(percentageX, percentageY);
    }

    public float[] getMenuRadii() {
        return this.mRadii;
    }

    public final int getMenuRadius(int i) {
        return this.mSizeType == 0 ? i > 1 ? this.mSmallMultipleRadius : this.mSmallSingleRadius : i > 1 ? this.mLargeMultipleRadius : this.mLargeSingleRadius;
    }

    public int getMenuScrollMode() {
        return calculateActualMenuHeight() > getWindowAvailableBounds().height() ? 0 : 2;
    }

    public int getMenuStrokeColor() {
        return this.mStrokeColor;
    }

    public int getMenuStrokeWidth() {
        return this.mStrokeWidth;
    }

    public int getMenuWidth() {
        return getMenuIconSize() + (getMenuPadding() * 2);
    }

    public Rect getWindowAvailableBounds() {
        WindowMetrics currentWindowMetrics = this.mWindowManager.getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        rect.left += insetsIgnoringVisibility.left;
        rect.right -= insetsIgnoringVisibility.right;
        rect.top += insetsIgnoringVisibility.top;
        rect.bottom -= insetsIgnoringVisibility.bottom;
        return rect;
    }

    public final boolean isMenuOnLeftSide() {
        return this.mPercentagePosition.getPercentageX() < 0.5f;
    }

    public void setIsNavBarVisible(boolean z) {
        this.isNavBarVisible = z;
    }

    public void setPercentagePosition(Position position) {
        Position position2 = this.mPercentagePosition;
        position2.getClass();
        float percentageX = position.getPercentageX();
        float percentageY = position.getPercentageY();
        position2.mPercentageX = percentageX;
        position2.mPercentageY = percentageY;
        this.mRadii = createRadii(getMenuRadius(this.mTargetFeaturesSize), isMenuOnLeftSide());
    }

    public void setSizeType(int i) {
        this.mSizeType = i;
        this.mRadii = createRadii(getMenuRadius(this.mTargetFeaturesSize), isMenuOnLeftSide());
    }

    public void setTargetFeaturesSize(int i) {
        this.mTargetFeaturesSize = i;
        this.mRadii = createRadii(getMenuRadius(i), isMenuOnLeftSide());
    }

    public final void update() {
        this.mMargin = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_margin);
        this.mSmallPadding = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_padding);
        this.mLargePadding = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_padding);
        this.mSmallIconSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_width_height);
        this.mLargeIconSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_width_height);
        this.mSmallBadgeSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_badge_width_height);
        this.mLargeBadgeSize = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_badge_width_height);
        this.mSmallSingleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_single_radius);
        this.mSmallMultipleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_small_multiple_radius);
        this.mRadii = createRadii(getMenuRadius(this.mTargetFeaturesSize), isMenuOnLeftSide());
        this.mLargeSingleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_single_radius);
        this.mLargeMultipleRadius = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_large_multiple_radius);
        this.mStrokeWidth = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_stroke_width);
        this.mStrokeColor = this.mRes.getColor(R.color.accessibility_floating_menu_stroke_dark);
        this.mInset = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_stroke_inset);
        this.mElevation = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_elevation);
        this.mImeShiftingSpace = this.mRes.getDimensionPixelSize(R.dimen.accessibility_floating_menu_ime_shifting_space);
        this.mBackgroundDrawable = new InstantInsetLayerDrawable(new Drawable[]{this.mRes.getDrawable(R.drawable.accessibility_floating_menu_background)});
        this.mContentDescription = this.mRes.getString(android.R.string.accessibility_shortcut_spoken_feedback);
    }
}
