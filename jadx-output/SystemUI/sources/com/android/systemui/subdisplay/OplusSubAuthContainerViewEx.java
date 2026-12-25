package com.android.systemui.subdisplay;

import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.ParentAuthBiometricView;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.CredentialView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusSubAuthContainerViewEx {
    public boolean actionUseDeviceCredential(ParentAuthBiometricView parentAuthBiometricView, View view, LockPatternUtils lockPatternUtils, int i, Function0 function0) {
        return false;
    }

    public boolean addBiometricView(FrameLayout frameLayout, ParentAuthBiometricView parentAuthBiometricView) {
        return false;
    }

    public void addCredentialView(CredentialView credentialView, CredentialViewModel credentialViewModel, List<? extends FingerprintSensorPropertiesInternal> list, List<? extends FaceSensorPropertiesInternal> list2, int[] iArr) {
    }

    public ParentAuthBiometricView createSubAuthBiometricView(LayoutInflater layoutInflater, FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal, FaceSensorPropertiesInternal faceSensorPropertiesInternal) {
        return null;
    }

    public View createSubCredentialView(PromptKind promptKind, LayoutInflater layoutInflater) {
        return null;
    }

    public WindowManager createSubWindowManager(WindowManager windowManager, String str) {
        return windowManager;
    }

    public int getWindowType(String str) {
        return 2009;
    }

    public boolean isShowInSub() {
        return false;
    }

    public void onAttachedToWindow(AuthContainerView authContainerView) {
    }

    public void onCreate(View view, ImageView imageView, ViewGroup viewGroup, LockPatternUtils lockPatternUtils, int i) {
    }

    public boolean startSubEnterAnimation(ParentAuthBiometricView parentAuthBiometricView, View view, LockPatternUtils lockPatternUtils, int i, Runnable runnable) {
        return false;
    }

    public boolean subAnimateAway(ParentAuthBiometricView parentAuthBiometricView, View view, int i, LockPatternUtils lockPatternUtils, int i2, AuthContainerView authContainerView, Runnable runnable) {
        return false;
    }
}
