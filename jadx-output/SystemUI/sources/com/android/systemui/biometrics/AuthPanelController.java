package com.android.systemui.biometrics;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Outline;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthPanelController extends ViewOutlineProvider {
    public int mContainerHeight;
    public int mContainerWidth;
    public int mContentHeight;
    public int mContentWidth;
    public Context mContext;
    public float mCornerRadius;
    public int mMargin;
    public View mPanelView;
    public int mPosition;
    public boolean mUseFullScreen;

    static {
        FeatureOption.INSTANCE.getClass();
        FeatureOption.isPanicVersion();
    }

    public int getContainerHeight() {
        return this.mContainerHeight;
    }

    public int getContainerWidth() {
        return this.mContainerWidth;
    }

    public final int getLeftBound(int i) {
        if (i == 1) {
            return (this.mContainerWidth - this.mContentWidth) / 2;
        }
        if (i == 2) {
            if (this.mUseFullScreen) {
                return this.mMargin;
            }
            return this.mMargin + Utils.getNavbarInsets(this.mContext).left;
        }
        if (i == 3) {
            return (this.mContainerWidth - this.mContentWidth) - this.mMargin;
        }
        Log.e("BiometricPrompt/AuthPanelController", "Unrecognized position: " + i);
        return getLeftBound(1);
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int i;
        int iMax;
        int iMin;
        int i2;
        int i3;
        int leftBound = getLeftBound(this.mPosition);
        int i4 = this.mPosition;
        if (this.mUseFullScreen) {
            i = this.mContentWidth + leftBound;
        } else {
            Insets navbarInsets = Utils.getNavbarInsets(this.mContext);
            if (i4 == 3) {
                i2 = this.mContentWidth + leftBound;
                i3 = navbarInsets.right;
            } else {
                if (i4 == 2) {
                    i2 = this.mContentWidth + leftBound;
                    i3 = navbarInsets.left;
                }
                i = this.mContentWidth + leftBound;
            }
            i = i2 - i3;
        }
        int i5 = i;
        int i6 = this.mPosition;
        if (i6 == 2 || i6 == 3) {
            iMax = Math.max((this.mContainerHeight - this.mContentHeight) / 2, this.mMargin);
        } else {
            int i7 = this.mContainerHeight - this.mContentHeight;
            int i8 = this.mMargin;
            iMax = Math.max(i7 - i8, i8);
        }
        int i9 = iMax;
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricViewCreateFactory().getOplusAuthPanelOutline(outline, this.mContentHeight, this.mContainerHeight, leftBound, i9, i5, this.mCornerRadius)) {
            return;
        }
        if (this.mUseFullScreen) {
            iMin = Math.min(i9 + this.mContentHeight, this.mContainerHeight - this.mMargin);
        } else {
            Insets navbarInsets2 = Utils.getNavbarInsets(this.mContext);
            int i10 = i9 + this.mContentHeight;
            int i11 = navbarInsets2.bottom;
            iMin = Math.min(i10 - i11, (this.mContainerHeight - this.mMargin) - i11);
        }
        outline.setRoundRect(leftBound, i9, i5, iMin, this.mCornerRadius);
    }

    public int getPosition() {
        return this.mPosition;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public void setUseFullScreen(boolean z) {
        this.mUseFullScreen = z;
    }

    public final void updateForContentDimensions(int i, int i2, int i3) {
        if (this.mContainerWidth == 0 || this.mContainerHeight == 0) {
            Log.w("BiometricPrompt/AuthPanelController", "Not done measuring yet");
            return;
        }
        int dimension = this.mUseFullScreen ? 0 : (int) this.mContext.getResources().getDimension(R.dimen.biometric_dialog_border_padding);
        float dimension2 = this.mUseFullScreen ? 0.0f : this.mContext.getResources().getDimension(R.dimen.biometric_dialog_corner_size);
        if (i3 <= 0) {
            this.mMargin = dimension;
            this.mCornerRadius = dimension2;
            this.mContentWidth = i;
            this.mContentHeight = i2;
            this.mPanelView.invalidateOutline();
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.mMargin, dimension);
        AuthPanelController$$ExternalSyntheticLambda0 authPanelController$$ExternalSyntheticLambda0 = new AuthPanelController$$ExternalSyntheticLambda0(0);
        authPanelController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(authPanelController$$ExternalSyntheticLambda0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mCornerRadius, dimension2);
        AuthPanelController$$ExternalSyntheticLambda0 authPanelController$$ExternalSyntheticLambda02 = new AuthPanelController$$ExternalSyntheticLambda0(1);
        authPanelController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(authPanelController$$ExternalSyntheticLambda02);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.mContentHeight, i2);
        AuthPanelController$$ExternalSyntheticLambda0 authPanelController$$ExternalSyntheticLambda03 = new AuthPanelController$$ExternalSyntheticLambda0(2);
        authPanelController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt2.addUpdateListener(authPanelController$$ExternalSyntheticLambda03);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(this.mContentWidth, i);
        AuthPanelController$$ExternalSyntheticLambda0 authPanelController$$ExternalSyntheticLambda04 = new AuthPanelController$$ExternalSyntheticLambda0(3);
        authPanelController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt3.addUpdateListener(authPanelController$$ExternalSyntheticLambda04);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(i3);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt2, valueAnimatorOfInt3, valueAnimatorOfInt);
        animatorSet.start();
    }
}
