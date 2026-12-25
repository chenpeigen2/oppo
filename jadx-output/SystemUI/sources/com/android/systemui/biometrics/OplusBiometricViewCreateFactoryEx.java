package com.android.systemui.biometrics;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Outline;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.subdisplay.OplusSubAuthContainerViewEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusBiometricViewCreateFactoryEx {
    public OplusBiometricViewCreateFactoryEx(Context context) {
    }

    public void adjustUxFlag(Context context, boolean z) {
    }

    public ConstraintLayout createAuthContainerView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (ConstraintLayout) layoutInflater.inflate(R.layout.biometric_prompt_constraint_layout, viewGroup, false);
    }

    public ParentAuthBiometricView createBiometricFaceView(LayoutInflater layoutInflater, FaceSensorPropertiesInternal faceSensorPropertiesInternal, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        return null;
    }

    public void createBiometricFallbackView(LayoutInflater layoutInflater, ViewGroup viewGroup, PromptViewModel promptViewModel, Spaghetti.Callback callback) {
    }

    public ParentAuthBiometricView createBiometricFingerAndFaceView(LayoutInflater layoutInflater, FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal, AuthContainerView.Config config, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        return null;
    }

    public ParentAuthBiometricView createBiometricFingerprintView(LayoutInflater layoutInflater, FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, AuthContainerView.Config config, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        return null;
    }

    public LinearLayout createContentViewWithMoreOptionsButton(LayoutInflater layoutInflater) {
        return (LinearLayout) layoutInflater.inflate(R.layout.biometric_prompt_content_with_button_layout, (ViewGroup) null, false);
    }

    public View createCredentialPasswordView(LayoutInflater layoutInflater, PromptKind promptKind, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx, int i) {
        return layoutInflater.inflate(R.layout.auth_credential_password_view, (ViewGroup) null, false);
    }

    public View createCredentialPatternView(LayoutInflater layoutInflater, OplusSubAuthContainerViewEx oplusSubAuthContainerViewEx) {
        return layoutInflater.inflate(R.layout.auth_credential_pattern_view, (ViewGroup) null, false);
    }

    public FrameLayout createSubAuthContainerView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (FrameLayout) layoutInflater.inflate(R.layout.auth_container_view, viewGroup, false);
    }

    public ViewGroup createSubBiometricAuthContainerView(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (FrameLayout) layoutInflater.inflate(R.layout.auth_container_view, viewGroup, false);
    }

    public LinearLayout createVerticalListContentView(LayoutInflater layoutInflater) {
        return (LinearLayout) layoutInflater.inflate(R.layout.biometric_prompt_vertical_list_content_layout, (ViewGroup) null, false);
    }

    public boolean getOplusAuthPanelOutline(Outline outline, int i, int i2, int i3, int i4, int i5, float f) {
        return false;
    }

    public void setAuthContainerViewLayout(WindowManager.LayoutParams layoutParams) {
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setTitle("BiometricPrompt");
    }

    public void startScaleAnimate(View view, long j, Runnable runnable, TimeInterpolator timeInterpolator) {
    }
}
