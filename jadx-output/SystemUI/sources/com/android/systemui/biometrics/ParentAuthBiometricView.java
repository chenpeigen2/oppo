package com.android.systemui.biometrics;

import android.animation.Animator;
import android.content.Context;
import android.hardware.biometrics.PromptInfo;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ParentAuthBiometricView extends LinearLayout implements AuthBiometricViewAdapter {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    public ParentAuthBiometricView(Context context) {
        super(context);
    }

    @Override // com.android.systemui.biometrics.AuthBiometricViewAdapter
    public final View asView() {
        return this;
    }

    @Override // com.android.systemui.biometrics.AuthBiometricViewAdapter
    public abstract /* synthetic */ void onAuthenticationFailed(int i, String str);

    @Override // com.android.systemui.biometrics.AuthBiometricViewAdapter
    public abstract /* synthetic */ void onError(int i, String str);

    @Override // com.android.systemui.biometrics.AuthBiometricViewAdapter
    public abstract /* synthetic */ void onHelp(int i, String str);

    @Override // com.android.systemui.biometrics.AuthBiometricViewAdapter
    public abstract /* synthetic */ void onSaveState(Bundle bundle);

    @Override // com.android.systemui.biometrics.AuthBiometricViewAdapter
    public abstract /* synthetic */ void restoreState(Bundle bundle);

    public void setBackgroundView(View view) {
    }

    public void setCallback(Callback callback) {
    }

    public void setEffectiveUserId(int i) {
    }

    public void setJankListener(Animator.AnimatorListener animatorListener) {
    }

    public void setPanelController(AuthPanelController authPanelController) {
    }

    public void setPromptInfo(PromptInfo promptInfo) {
    }

    public void setRequireConfirmation(boolean z) {
    }

    public void setUserId(int i) {
    }

    public void subAnimationEnter(Runnable runnable) {
    }

    public void subAnimationExit(boolean z, boolean z2, Runnable runnable) {
    }

    public ParentAuthBiometricView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ParentAuthBiometricView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ParentAuthBiometricView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
