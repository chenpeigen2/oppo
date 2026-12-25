package com.oplus.systemui.biometrics;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.PromptInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.AuthPanelController;
import com.android.systemui.biometrics.ParentAuthBiometricView;
import com.android.systemui.biometrics.Utils;
import com.oplus.utrace.lib.HLogConst;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusAuthBiometricView extends ParentAuthBiometricView {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final AccessibilityManager mAccessibilityManager;

    @VisibleForTesting
    int mAnimationDurationHideDialog;

    @VisibleForTesting
    int mAnimationDurationLong;

    @VisibleForTesting
    int mAnimationDurationShort;
    public final OplusAuthBiometricView$$ExternalSyntheticLambda6 mBackgroundClickListener;

    @VisibleForTesting
    TextView mCancelButton;

    @VisibleForTesting
    TextView mConfirmButton;
    public TextView mDescriptionView;
    public boolean mDialogSizeAnimating;
    public final Handler mHandler;
    public float mIconOriginalY;
    public ImageView mIconView;
    public boolean mIsErrorReceived;

    @VisibleForTesting
    @Nullable
    AuthContainerView.LayoutParams mLayoutParams;

    @VisibleForTesting
    TextView mNegativeButton;
    public AuthPanelController mPanelController;
    public PromptInfo mPromptInfo;
    public boolean mRequireConfirmation;
    public final OplusAuthBiometricView$$ExternalSyntheticLambda0 mResetErrorRunnable;
    public final OplusAuthBiometricView$$ExternalSyntheticLambda0 mResetHelpRunnable;
    public Bundle mSavedState;
    public int mSize;
    public int mState;
    public TextView mSubtitleView;
    public String mTitleText;
    public OplusBiometricFailedTextView mTitleView;

    @VisibleForTesting
    View mTryAgainButton;

    @VisibleForTesting
    TextView mUseCredentialButton;

    public OplusAuthBiometricView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mAnimationDurationShort = 150;
        this.mAnimationDurationLong = 450;
        this.mAnimationDurationHideDialog = 2000;
        this.mSize = 0;
        OplusAuthBiometricView$$ExternalSyntheticLambda6 oplusAuthBiometricView$$ExternalSyntheticLambda6 = new OplusAuthBiometricView$$ExternalSyntheticLambda6(5);
        oplusAuthBiometricView$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBackgroundClickListener = oplusAuthBiometricView$$ExternalSyntheticLambda6;
        this.mHandler = new Handler(Looper.getMainLooper());
        getResources().getColor(R.color.biometric_dialog_error, context.getTheme());
        getResources().getColor(R.color.biometric_dialog_gray, context.getTheme());
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
        new LockPatternUtils(context);
        OplusAuthBiometricView$$ExternalSyntheticLambda0 oplusAuthBiometricView$$ExternalSyntheticLambda0 = new OplusAuthBiometricView$$ExternalSyntheticLambda0(4);
        oplusAuthBiometricView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetErrorRunnable = oplusAuthBiometricView$$ExternalSyntheticLambda0;
        OplusAuthBiometricView$$ExternalSyntheticLambda0 oplusAuthBiometricView$$ExternalSyntheticLambda02 = new OplusAuthBiometricView$$ExternalSyntheticLambda0(1);
        oplusAuthBiometricView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mResetHelpRunnable = oplusAuthBiometricView$$ExternalSyntheticLambda02;
        getResources().getBoolean(R.bool.use_custom_bp_size);
        getResources().getDimensionPixelSize(R.dimen.biometric_dialog_width);
        getResources().getDimensionPixelSize(R.dimen.biometric_dialog_height);
    }

    public int getConfirmationPrompt() {
        return R.string.biometric_dialog_tap_confirm;
    }

    public abstract int getDelayAfterAuthenticatedDurationMs();

    public int getSize() {
        return this.mSize;
    }

    public abstract int getStateForAfterError();

    public abstract void handleResetAfterError();

    public abstract void handleResetAfterHelp();

    public boolean ignoreUnsuccessfulEventsFrom(int i) {
        return false;
    }

    public final boolean isNightMode() {
        return 32 == (getResources().getConfiguration().uiMode & 48);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        String string = this.mPromptInfo.getTitle().toString();
        this.mTitleText = string;
        this.mTitleView.setText(string);
        PromptInfo promptInfo = this.mPromptInfo;
        boolean zIsDeviceCredentialAllowed = promptInfo == null ? false : Utils.isDeviceCredentialAllowed(promptInfo);
        TextView textView = this.mNegativeButton;
        if (zIsDeviceCredentialAllowed) {
            textView.setVisibility(8);
            this.mUseCredentialButton.setText(getResources().getString(R.string.oplus_biometric_password));
            this.mUseCredentialButton.setVisibility(0);
        } else {
            textView.setText(this.mPromptInfo.getNegativeButtonText());
        }
        TextView textView2 = this.mSubtitleView;
        CharSequence subtitle = this.mPromptInfo.getSubtitle();
        if (TextUtils.isEmpty(subtitle)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(subtitle);
        }
        Utils.notifyAccessibilityContentChanged(this.mAccessibilityManager, this);
        TextView textView3 = this.mDescriptionView;
        CharSequence description = this.mPromptInfo.getDescription();
        if (TextUtils.isEmpty(description)) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(description);
        }
        Utils.notifyAccessibilityContentChanged(this.mAccessibilityManager, this);
        Bundle bundle = this.mSavedState;
        if (bundle == null) {
            updateState(1);
        } else {
            updateState(bundle.getInt("state"));
            this.mTryAgainButton.setVisibility(this.mSavedState.getInt("try_agian_visibility"));
        }
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void onAuthenticationFailed(int i, String str) throws Resources.NotFoundException {
        if (ignoreUnsuccessfulEventsFrom(i)) {
            return;
        }
        this.mIsErrorReceived = false;
        OplusBiometricFailedTextView oplusBiometricFailedTextView = this.mTitleView;
        Animator animator = oplusBiometricFailedTextView.mFailedAnimator;
        Animator animator2 = animator;
        if (animator == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 30.0f, -28.0f, 14.0f, -8.0f, 4.0f, -3.0f, 0.0f);
            OplusBiometricFailedTextView$$ExternalSyntheticLambda0 oplusBiometricFailedTextView$$ExternalSyntheticLambda0 = new OplusBiometricFailedTextView$$ExternalSyntheticLambda0();
            oplusBiometricFailedTextView$$ExternalSyntheticLambda0.f$0 = oplusBiometricFailedTextView;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(oplusBiometricFailedTextView$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.setDuration(800L);
            animator2 = valueAnimatorOfFloat;
        }
        oplusBiometricFailedTextView.mFailedAnimator = animator2;
        if (!animator2.isRunning()) {
            oplusBiometricFailedTextView.mFailedAnimator.start();
        }
        showTemporaryMessage(this.mResetErrorRunnable);
        updateState(4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public final void onError(int i, String str) throws Resources.NotFoundException {
        if (ignoreUnsuccessfulEventsFrom(i)) {
            return;
        }
        this.mIsErrorReceived = true;
        showTemporaryMessage(this.mResetErrorRunnable);
        updateState(4);
        Handler handler = this.mHandler;
        OplusAuthBiometricView$$ExternalSyntheticLambda0 oplusAuthBiometricView$$ExternalSyntheticLambda0 = new OplusAuthBiometricView$$ExternalSyntheticLambda0(3);
        oplusAuthBiometricView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(oplusAuthBiometricView$$ExternalSyntheticLambda0, this.mAnimationDurationHideDialog);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mTitleView = (OplusBiometricFailedTextView) findViewById(R.id.title);
        this.mSubtitleView = (TextView) findViewById(R.id.subtitle);
        this.mDescriptionView = (TextView) findViewById(R.id.description);
        this.mIconView = (ImageView) findViewById(R.id.biometric_icon);
        this.mCancelButton = (TextView) findViewById(R.id.button_cancel);
        this.mNegativeButton = (TextView) findViewById(R.id.button_negative);
        this.mConfirmButton = (TextView) findViewById(R.id.button_confirm);
        this.mUseCredentialButton = (TextView) findViewById(R.id.button_use_credential);
        this.mTryAgainButton = findViewById(R.id.button_try_again);
        TextView textView = this.mNegativeButton;
        OplusAuthBiometricView$$ExternalSyntheticLambda6 oplusAuthBiometricView$$ExternalSyntheticLambda6 = new OplusAuthBiometricView$$ExternalSyntheticLambda6(1);
        oplusAuthBiometricView$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        textView.setOnClickListener(oplusAuthBiometricView$$ExternalSyntheticLambda6);
        TextView textView2 = this.mCancelButton;
        OplusAuthBiometricView$$ExternalSyntheticLambda6 oplusAuthBiometricView$$ExternalSyntheticLambda62 = new OplusAuthBiometricView$$ExternalSyntheticLambda6(2);
        oplusAuthBiometricView$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        textView2.setOnClickListener(oplusAuthBiometricView$$ExternalSyntheticLambda62);
        TextView textView3 = this.mUseCredentialButton;
        OplusAuthBiometricView$$ExternalSyntheticLambda6 oplusAuthBiometricView$$ExternalSyntheticLambda63 = new OplusAuthBiometricView$$ExternalSyntheticLambda6(3);
        oplusAuthBiometricView$$ExternalSyntheticLambda63.f$0 = this;
        VarHandle.storeStoreFence();
        textView3.setOnClickListener(oplusAuthBiometricView$$ExternalSyntheticLambda63);
        TextView textView4 = this.mConfirmButton;
        OplusAuthBiometricView$$ExternalSyntheticLambda6 oplusAuthBiometricView$$ExternalSyntheticLambda64 = new OplusAuthBiometricView$$ExternalSyntheticLambda6(4);
        oplusAuthBiometricView$$ExternalSyntheticLambda64.f$0 = this;
        VarHandle.storeStoreFence();
        textView4.setOnClickListener(oplusAuthBiometricView$$ExternalSyntheticLambda64);
        View view = this.mTryAgainButton;
        OplusAuthBiometricView$$ExternalSyntheticLambda6 oplusAuthBiometricView$$ExternalSyntheticLambda65 = new OplusAuthBiometricView$$ExternalSyntheticLambda6(0);
        oplusAuthBiometricView$$ExternalSyntheticLambda65.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(oplusAuthBiometricView$$ExternalSyntheticLambda65);
        this.mConfirmButton.setText(((LinearLayout) this).mContext.getString(R.string.biometric_dialog_confirm));
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public final void onHelp(int i, String str) throws Resources.NotFoundException {
        if (ignoreUnsuccessfulEventsFrom(i)) {
            return;
        }
        if (this.mSize == 2) {
            showTemporaryMessage(this.mResetHelpRunnable);
            updateState(3);
        } else {
            Log.w("OplusAuthBiometricView", "Help received in size: " + this.mSize);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = 2;
        if (this.mIconOriginalY != 0.0f) {
            if (this.mSize == 1) {
                this.mIconView.setY(((getHeight() - this.mIconView.getHeight()) - this.mIconView.getPaddingTop()) / 2);
                return;
            }
            return;
        }
        this.mIconOriginalY = this.mIconView.getY();
        Bundle bundle = this.mSavedState;
        if (bundle == null) {
            if (!this.mRequireConfirmation && supportsSmallDialog()) {
                i5 = 1;
            }
            updateSize(i5);
            return;
        }
        updateSize(bundle.getInt(HLogConst.KEY_SIZE));
        String string = this.mSavedState.getString("indicator_string");
        if (this.mSavedState.getBoolean("hint_is_temporary")) {
            onHelp(14, string);
        } else if (this.mSavedState.getBoolean("error_is_temporary")) {
            onAuthenticationFailed(14, string);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int iMin = Math.min(size, size2);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice()) {
            int dimensionPixelOffset = DeviceStateController.getInstance().isOpenOrHalfOpen() ? getResources().getDimensionPixelOffset(R.dimen.oplus_biometric_max_width_fold_open) : getResources().getDimensionPixelOffset(R.dimen.oplus_biometric_max_width_fold_close);
            ExifInterface$$ExternalSyntheticOutline1.m("max ", dimensionPixelOffset, iMin, " new ", "OplusAuthBiometricView");
            iMin = Math.min(iMin, dimensionPixelOffset);
        }
        int childCount = getChildCount();
        int measuredHeight = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() == R.id.biometric_icon) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            } else if (childAt.getId() == R.id.oplus_button_bar && this.mSize == 1) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), 0);
            } else if (childAt.getId() == R.id.button_try_again) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE), 1);
            } else {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            }
            if (childAt.getVisibility() != 8) {
                measuredHeight += childAt.getMeasuredHeight();
            }
        }
        AuthContainerView.LayoutParams layoutParams = new AuthContainerView.LayoutParams();
        layoutParams.mMediumWidth = iMin;
        layoutParams.mMediumHeight = measuredHeight;
        VarHandle.storeStoreFence();
        this.mLayoutParams = layoutParams;
        setMeasuredDimension(iMin, measuredHeight);
        AuthPanelController authPanelController = this.mPanelController;
        AuthContainerView.LayoutParams layoutParams2 = this.mLayoutParams;
        authPanelController.updateForContentDimensions(layoutParams2.mMediumWidth, layoutParams2.mMediumHeight, 0);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public final void onSaveState(Bundle bundle) {
        bundle.putInt("try_agian_visibility", this.mTryAgainButton.getVisibility());
        bundle.putInt("state", this.mState);
        bundle.putBoolean("error_is_temporary", this.mHandler.hasCallbacks(this.mResetErrorRunnable));
        bundle.putBoolean("hint_is_temporary", this.mHandler.hasCallbacks(this.mResetHelpRunnable));
        bundle.putInt(HLogConst.KEY_SIZE, this.mSize);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView, com.android.systemui.biometrics.AuthBiometricViewAdapter
    public void restoreState(Bundle bundle) {
        this.mSavedState = bundle;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setBackgroundView(View view) {
        view.setOnClickListener(this.mBackgroundClickListener);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setCallback(ParentAuthBiometricView.Callback callback) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setEffectiveUserId(int i) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setJankListener(Animator.AnimatorListener animatorListener) {
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setPanelController(AuthPanelController authPanelController) {
        this.mPanelController = authPanelController;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setPromptInfo(PromptInfo promptInfo) {
        this.mPromptInfo = promptInfo;
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setRequireConfirmation(boolean z) {
        this.mRequireConfirmation = z && (this instanceof OplusAuthBiometricFaceView);
    }

    @Override // com.android.systemui.biometrics.ParentAuthBiometricView
    public void setUserId(int i) {
    }

    public final void showTemporaryMessage(Runnable runnable) {
        if (!this.mIsErrorReceived) {
            boolean z = this instanceof OplusAuthBiometricFaceView;
            OplusBiometricFailedTextView oplusBiometricFailedTextView = this.mTitleView;
            if (z) {
                oplusBiometricFailedTextView.setText(R.string.oplus_biometric_face_try_again);
            } else {
                oplusBiometricFailedTextView.setText(R.string.oplus_biometric_fingerprint_try_again);
            }
        }
        this.mHandler.removeCallbacks(this.mResetHelpRunnable);
        this.mHandler.removeCallbacks(this.mResetErrorRunnable);
        this.mHandler.postDelayed(runnable, 2000L);
        Utils.notifyAccessibilityContentChanged(this.mAccessibilityManager, this);
    }

    public abstract boolean supportsSmallDialog();

    @VisibleForTesting
    public void updateSize(final int i) throws Resources.NotFoundException {
        int i2 = this.mSize;
        if (i == 1) {
            this.mTitleView.setVisibility(8);
            this.mSubtitleView.setVisibility(8);
            this.mDescriptionView.setVisibility(8);
            this.mNegativeButton.setVisibility(8);
            this.mUseCredentialButton.setVisibility(8);
            float dimension = getResources().getDimension(R.dimen.biometric_dialog_icon_padding);
            this.mIconView.setY(((getHeight() - this.mIconView.getHeight()) - this.mIconView.getPaddingTop()) / 2);
            this.mPanelController.updateForContentDimensions(this.mLayoutParams.mMediumWidth, (((((int) dimension) * 2) + this.mIconView.getHeight()) - this.mIconView.getPaddingTop()) - this.mIconView.getPaddingBottom(), 0);
            this.mSize = i;
        } else if (i2 == 1 && i == 2) {
            if (this.mDialogSizeAnimating) {
                return;
            }
            this.mDialogSizeAnimating = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mIconView.getY(), this.mIconOriginalY);
            OplusAuthBiometricView$$ExternalSyntheticLambda12 oplusAuthBiometricView$$ExternalSyntheticLambda12 = new OplusAuthBiometricView$$ExternalSyntheticLambda12(1);
            oplusAuthBiometricView$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(oplusAuthBiometricView$$ExternalSyntheticLambda12);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            OplusAuthBiometricView$$ExternalSyntheticLambda12 oplusAuthBiometricView$$ExternalSyntheticLambda122 = new OplusAuthBiometricView$$ExternalSyntheticLambda12(0);
            oplusAuthBiometricView$$ExternalSyntheticLambda122.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(oplusAuthBiometricView$$ExternalSyntheticLambda122);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(this.mAnimationDurationShort);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.biometrics.OplusAuthBiometricView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    OplusAuthBiometricView oplusAuthBiometricView = OplusAuthBiometricView.this;
                    oplusAuthBiometricView.mSize = i;
                    oplusAuthBiometricView.mDialogSizeAnimating = false;
                    Utils.notifyAccessibilityContentChanged(oplusAuthBiometricView.mAccessibilityManager, oplusAuthBiometricView);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    OplusAuthBiometricView.this.mTitleView.setVisibility(0);
                    PromptInfo promptInfo = OplusAuthBiometricView.this.mPromptInfo;
                    boolean zIsDeviceCredentialAllowed = promptInfo == null ? false : Utils.isDeviceCredentialAllowed(promptInfo);
                    OplusAuthBiometricView oplusAuthBiometricView = OplusAuthBiometricView.this;
                    if (zIsDeviceCredentialAllowed) {
                        oplusAuthBiometricView.mUseCredentialButton.setVisibility(0);
                    } else {
                        PromptInfo promptInfo2 = oplusAuthBiometricView.mPromptInfo;
                        if (!(promptInfo2 == null ? false : Utils.isDeviceCredentialAllowed(promptInfo2))) {
                            OplusAuthBiometricView.this.mNegativeButton.setVisibility(0);
                        }
                    }
                    if (OplusAuthBiometricView.this.supportsSmallDialog()) {
                        OplusAuthBiometricView.this.mTryAgainButton.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(OplusAuthBiometricView.this.mSubtitleView.getText())) {
                        OplusAuthBiometricView.this.mSubtitleView.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(OplusAuthBiometricView.this.mDescriptionView.getText())) {
                        OplusAuthBiometricView.this.mDescriptionView.setVisibility(0);
                    }
                    OplusAuthBiometricView oplusAuthBiometricView2 = OplusAuthBiometricView.this;
                    oplusAuthBiometricView2.measure(oplusAuthBiometricView2.getMeasuredWidth(), Math.max(OplusAuthBiometricView.this.getMeasuredWidth(), OplusAuthBiometricView.this.getMeasuredHeight()));
                }
            });
            animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
            animatorSet.start();
            AuthPanelController authPanelController = this.mPanelController;
            AuthContainerView.LayoutParams layoutParams = this.mLayoutParams;
            authPanelController.updateForContentDimensions(layoutParams.mMediumWidth, layoutParams.mMediumHeight, 150);
        } else if (i == 2) {
            AuthPanelController authPanelController2 = this.mPanelController;
            AuthContainerView.LayoutParams layoutParams2 = this.mLayoutParams;
            authPanelController2.updateForContentDimensions(layoutParams2.mMediumWidth, layoutParams2.mMediumHeight, 0);
            this.mSize = i;
        } else if (i == 3) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(getY(), getY() - getResources().getDimension(R.dimen.biometric_dialog_medium_to_large_translation_offset));
            valueAnimatorOfFloat3.setDuration(this.mAnimationDurationLong);
            OplusAuthBiometricView$$ExternalSyntheticLambda12 oplusAuthBiometricView$$ExternalSyntheticLambda123 = new OplusAuthBiometricView$$ExternalSyntheticLambda12(2);
            oplusAuthBiometricView$$ExternalSyntheticLambda123.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat3.addUpdateListener(oplusAuthBiometricView$$ExternalSyntheticLambda123);
            valueAnimatorOfFloat3.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.biometrics.OplusAuthBiometricView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (this.getParent() != null) {
                        ((ViewGroup) this.getParent()).removeView(this);
                    }
                    OplusAuthBiometricView.this.mSize = i;
                }
            });
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat4.setDuration(this.mAnimationDurationLong / 2);
            OplusAuthBiometricView$$ExternalSyntheticLambda12 oplusAuthBiometricView$$ExternalSyntheticLambda124 = new OplusAuthBiometricView$$ExternalSyntheticLambda12(3);
            oplusAuthBiometricView$$ExternalSyntheticLambda124.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat4.addUpdateListener(oplusAuthBiometricView$$ExternalSyntheticLambda124);
            this.mPanelController.setUseFullScreen(true);
            AuthPanelController authPanelController3 = this.mPanelController;
            authPanelController3.updateForContentDimensions(authPanelController3.getContainerWidth(), this.mPanelController.getContainerHeight(), this.mAnimationDurationLong);
            AnimatorSet animatorSet2 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(valueAnimatorOfFloat3);
            arrayList.add(valueAnimatorOfFloat4);
            animatorSet2.playTogether(arrayList);
            animatorSet2.setDuration(300L);
            animatorSet2.start();
        } else {
            Log.e("OplusAuthBiometricView", "Unknown transition from: " + this.mSize + " to: " + i);
        }
        Utils.notifyAccessibilityContentChanged(this.mAccessibilityManager, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateState(int r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            android.hardware.biometrics.PromptInfo r0 = r6.mPromptInfo
            if (r0 != 0) goto L5
            goto L8
        L5:
            com.android.systemui.biometrics.Utils.isDeviceCredentialAllowed(r0)
        L8:
            r0 = 0
            r1 = 1
            if (r7 == r1) goto Lb7
            r2 = 2
            if (r7 == r2) goto Lb7
            r3 = 4
            if (r7 == r3) goto Laf
            r3 = 5
            r4 = 8
            if (r7 == r3) goto L76
            r5 = 6
            if (r7 == r5) goto L23
            java.lang.String r0 = "OplusAuthBiometricView"
            java.lang.String r1 = "Unhandled state: "
            androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0.m(r7, r1, r0)
            goto Ld3
        L23:
            int r5 = r6.mSize
            if (r5 == r1) goto L3b
            android.widget.TextView r1 = r6.mNegativeButton
            r1.setVisibility(r4)
            android.widget.TextView r1 = r6.mConfirmButton
            r1.setVisibility(r4)
            android.widget.TextView r1 = r6.mUseCredentialButton
            r1.setVisibility(r4)
            android.widget.TextView r1 = r6.mCancelButton
            r1.setVisibility(r4)
        L3b:
            android.content.res.Resources r1 = r6.getResources()
            r4 = 2131952264(0x7f130288, float:1.9540966E38)
            java.lang.String r1 = r1.getString(r4)
            r6.announceForAccessibility(r1)
            int r1 = r6.mState
            android.os.Handler r4 = r6.mHandler
            if (r1 != r3) goto L63
            com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0 r1 = new com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0
            r1.<init>(r0)
            r1.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            int r0 = r6.getDelayAfterAuthenticatedDurationMs()
            long r2 = (long) r0
            r4.postDelayed(r1, r2)
            goto Ld3
        L63:
            com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0
            r0.<init>(r2)
            r0.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            int r1 = r6.getDelayAfterAuthenticatedDurationMs()
            long r1 = (long) r1
            r4.postDelayed(r0, r1)
            goto Ld3
        L76:
            android.os.Handler r1 = r6.mHandler
            com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0 r2 = r6.mResetHelpRunnable
            r1.removeCallbacks(r2)
            android.os.Handler r1 = r6.mHandler
            com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0 r2 = r6.mResetErrorRunnable
            r1.removeCallbacks(r2)
            android.widget.TextView r1 = r6.mNegativeButton
            r1.setVisibility(r4)
            android.widget.TextView r1 = r6.mCancelButton
            r1.setVisibility(r0)
            android.widget.TextView r1 = r6.mUseCredentialButton
            r1.setVisibility(r4)
            com.oplus.systemui.biometrics.OplusBiometricFailedTextView r1 = r6.mTitleView
            int r2 = r6.getConfirmationPrompt()
            r1.setText(r2)
            android.widget.TextView r1 = r6.mConfirmButton
            boolean r2 = r6.mRequireConfirmation
            r1.setEnabled(r2)
            android.widget.TextView r1 = r6.mConfirmButton
            boolean r2 = r6.mRequireConfirmation
            if (r2 == 0) goto Laa
            goto Lab
        Laa:
            r0 = r4
        Lab:
            r1.setVisibility(r0)
            goto Ld3
        Laf:
            int r0 = r6.mSize
            if (r0 != r1) goto Ld3
            r6.updateSize(r2)
            goto Ld3
        Lb7:
            android.os.Handler r1 = r6.mHandler
            com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0 r2 = r6.mResetHelpRunnable
            r1.removeCallbacks(r2)
            android.os.Handler r1 = r6.mHandler
            com.oplus.systemui.biometrics.OplusAuthBiometricView$$ExternalSyntheticLambda0 r2 = r6.mResetErrorRunnable
            r1.removeCallbacks(r2)
            boolean r1 = r6.mRequireConfirmation
            if (r1 == 0) goto Ld3
            android.widget.TextView r1 = r6.mConfirmButton
            r1.setEnabled(r0)
            android.widget.TextView r1 = r6.mConfirmButton
            r1.setVisibility(r0)
        Ld3:
            android.view.accessibility.AccessibilityManager r0 = r6.mAccessibilityManager
            com.android.systemui.biometrics.Utils.notifyAccessibilityContentChanged(r0, r6)
            r6.mState = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.OplusAuthBiometricView.updateState(int):void");
    }

    public OplusAuthBiometricView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OplusAuthBiometricView(Context context) {
        this(context, null);
    }
}
