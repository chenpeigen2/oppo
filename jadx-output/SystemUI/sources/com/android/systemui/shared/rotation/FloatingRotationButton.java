package com.android.systemui.shared.rotation;

import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.shared.navigationbar.KeyButtonRipple;
import com.android.systemui.shared.rotation.FloatingRotationButtonPositionCalculator;
import com.android.systemui.shared.rotation.RotationButton;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FloatingRotationButton implements RotationButton {
    public AnimatedVectorDrawable mAnimatedDrawable;
    public int mBottomMargin;
    public int mContainerSize;
    public Context mContext;
    public int mDisplayRotation;
    public boolean mIsShowing;
    public boolean mIsTaskbarStashed;
    public boolean mIsTaskbarVisible;
    public ViewGroup mKeyButtonContainer;
    public FloatingRotationButtonView mKeyButtonView;
    public FloatingRotationButtonPositionCalculator.Position mPosition;
    public FloatingRotationButtonPositionCalculator mPositionCalculator;
    public RotationButtonController mRotationButtonController;
    public int mSideMargin;
    public RotationButton.RotationButtonUpdatesCallback mUpdatesCallback;
    public WindowManager mWindowManager;

    public final WindowManager.LayoutParams adjustViewPositionAndCreateLayoutParams() {
        int i = this.mContainerSize;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i, 0, this.mBottomMargin, 2024, 8, -3);
        layoutParams.privateFlags |= 16;
        layoutParams.setTitle("FloatingRotationButton");
        layoutParams.setFitInsetsTypes(0);
        int rotation = this.mWindowManager.getDefaultDisplay().getRotation();
        this.mDisplayRotation = rotation;
        FloatingRotationButtonPositionCalculator.Position positionCalculatePosition = this.mPositionCalculator.calculatePosition(rotation, this.mIsTaskbarVisible, this.mIsTaskbarStashed);
        this.mPosition = positionCalculatePosition;
        layoutParams.gravity = positionCalculatePosition.getGravity();
        ((FrameLayout.LayoutParams) this.mKeyButtonView.getLayoutParams()).gravity = this.mPosition.getGravity();
        updateTranslation(false);
        return layoutParams;
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public View getCurrentView() {
        return this.mKeyButtonView;
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public Drawable getImageDrawable() {
        return this.mAnimatedDrawable;
    }

    public final boolean hide() {
        if (!this.mIsShowing) {
            return false;
        }
        this.mWindowManager.removeViewImmediate(this.mKeyButtonContainer);
        this.mIsShowing = false;
        RotationButton.RotationButtonUpdatesCallback rotationButtonUpdatesCallback = this.mUpdatesCallback;
        if (rotationButtonUpdatesCallback == null) {
            return true;
        }
        ((NavigationBarView.AnonymousClass2) rotationButtonUpdatesCallback).this$0.notifyActiveTouchRegions();
        return true;
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public void setDarkIntensity(float f) {
        this.mKeyButtonView.setDarkIntensity(f);
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mKeyButtonView.setOnClickListener(onClickListener);
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public void setOnHoverListener(View.OnHoverListener onHoverListener) {
        this.mKeyButtonView.setOnHoverListener(onHoverListener);
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public void setRotationButtonController(@Nullable RotationButtonController rotationButtonController) {
        this.mRotationButtonController = rotationButtonController;
        if (rotationButtonController != null) {
            updateIcon(rotationButtonController.getLightIconColor(), this.mRotationButtonController.getDarkIconColor());
        }
    }

    @Override // com.android.systemui.shared.rotation.RotationButton
    public void setUpdatesCallback(@Nullable RotationButton.RotationButtonUpdatesCallback rotationButtonUpdatesCallback) {
        this.mUpdatesCallback = rotationButtonUpdatesCallback;
    }

    public final void updateDimensionResources() {
        Resources resources = this.mContext.getResources();
        int iMax = Math.max(resources.getDimensionPixelSize(R.dimen.floating_rotation_button_min_margin), resources.getDimensionPixelSize(R.dimen.rounded_corner_content_padding));
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.floating_rotation_button_taskbar_left_margin);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.floating_rotation_button_taskbar_bottom_margin);
        resources.getBoolean(R.bool.floating_rotation_button_position_left);
        FloatingRotationButtonPositionCalculator floatingRotationButtonPositionCalculator = new FloatingRotationButtonPositionCalculator();
        floatingRotationButtonPositionCalculator.defaultMargin = iMax;
        floatingRotationButtonPositionCalculator.taskbarMarginLeft = dimensionPixelSize;
        floatingRotationButtonPositionCalculator.taskbarMarginBottom = dimensionPixelSize2;
        VarHandle.storeStoreFence();
        this.mPositionCalculator = floatingRotationButtonPositionCalculator;
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.floating_rotation_button_diameter);
        FloatingRotationButtonView floatingRotationButtonView = this.mKeyButtonView;
        floatingRotationButtonView.setDiameter(dimensionPixelSize3);
        this.mContainerSize = Math.max(iMax, Math.max(dimensionPixelSize, dimensionPixelSize2)) + dimensionPixelSize3;
        this.mSideMargin = resources.getDimensionPixelSize(R.dimen.oplus_floating_rotation_button_side_margin);
        this.mBottomMargin = resources.getDimensionPixelSize(R.dimen.oplus_floating_rotation_button_bottom_margin);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) floatingRotationButtonView.getLayoutParams();
        layoutParams.width = dimensionPixelSize3;
        layoutParams.height = dimensionPixelSize3;
        floatingRotationButtonView.setLayoutParams(layoutParams);
    }

    public final void updateIcon(int i, int i2) {
        FloatingRotationButtonView floatingRotationButtonView = this.mKeyButtonView;
        if (this.mRotationButtonController != null) {
            AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) floatingRotationButtonView.getContext().getDrawable(this.mRotationButtonController.getIconResId());
            this.mAnimatedDrawable = animatedVectorDrawable;
            animatedVectorDrawable.setBounds(0, 0, floatingRotationButtonView.getWidth(), floatingRotationButtonView.getHeight());
        }
        floatingRotationButtonView.setImageDrawable(this.mAnimatedDrawable);
        floatingRotationButtonView.getDrawable().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        floatingRotationButtonView.mOvalBgPaint.setColor(Color.valueOf(Color.red(i2), Color.green(i2), Color.blue(i2), 0.95f).toArgb());
        floatingRotationButtonView.mRipple.setType(KeyButtonRipple.Type.OVAL);
    }

    public final void updateTranslation(boolean z) {
        int i = this.mSideMargin;
        FloatingRotationButtonView floatingRotationButtonView = this.mKeyButtonView;
        if (!z) {
            floatingRotationButtonView.setTranslationX(i);
            floatingRotationButtonView.setTranslationY(0.0f);
            return;
        }
        ViewPropertyAnimator interpolator = floatingRotationButtonView.animate().translationX(i).translationY(0.0f).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator());
        FloatingRotationButton$$ExternalSyntheticLambda0 floatingRotationButton$$ExternalSyntheticLambda0 = new FloatingRotationButton$$ExternalSyntheticLambda0(0);
        floatingRotationButton$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        interpolator.withEndAction(floatingRotationButton$$ExternalSyntheticLambda0).start();
    }
}
