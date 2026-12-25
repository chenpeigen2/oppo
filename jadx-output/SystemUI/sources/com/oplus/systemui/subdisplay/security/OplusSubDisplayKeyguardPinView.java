package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPinView extends OplusSubDisplayKeyguardPinBaseInputView implements IAnimation {
    private SubEditInputWidget editInputWidget;

    public OplusSubDisplayKeyguardPinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationEnter() {
        SubEditInputWidget subEditInputWidget = this.editInputWidget;
        if (subEditInputWidget != null) {
            subEditInputWidget.setVisibility(4);
        }
        AutoConfigTextView tipTextView = getTipTextView();
        if (tipTextView != null) {
            tipTextView.setVisibility(0);
        }
        AutoConfigTextView tipTextView2 = getTipTextView();
        if (tipTextView2 != null) {
            tipTextView2.setText(SubKeyboardTipController.Companion.getInstance(getContext()).getDefaultTipTitle());
        }
        if (getKeyboardWidget() != null && getTipTextView() != null && this.editInputWidget != null) {
            SubNumericKeyboardWidget keyboardWidget = getKeyboardWidget();
            keyboardWidget.getClass();
            AutoConfigTextView tipTextView3 = getTipTextView();
            tipTextView3.getClass();
            SubEditInputWidget subEditInputWidget2 = this.editInputWidget;
            subEditInputWidget2.getClass();
            return SubAnimationUtils.keyguardNumViewEnterAnim(this, keyboardWidget, tipTextView3, subEditInputWidget2, null);
        }
        return new AnimatorSet();
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationExit() {
        boolean zIsUnlock = SubBiometricHelper.getInstance(getContext()).isUnlock();
        if (getKeyboardWidget() != null && getTipTextView() != null && this.editInputWidget != null) {
            SubNumericKeyboardWidget keyboardWidget = getKeyboardWidget();
            keyboardWidget.getClass();
            AutoConfigTextView tipTextView = getTipTextView();
            tipTextView.getClass();
            SubEditInputWidget subEditInputWidget = this.editInputWidget;
            subEditInputWidget.getClass();
            return SubAnimationUtils.keyguardNumViewExitAnim(zIsUnlock, this, keyboardWidget, tipTextView, subEditInputWidget);
        }
        return new AnimatorSet();
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView
    public int getKeyboardWidgetId() {
        return R.id.passwordNumericKeyboard;
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.editInputWidget = (SubEditInputWidget) findViewById(R.id.securityEditInputWidget);
        setPadding(0, 0, 0, 0);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        SubEditInputWidget subEditInputWidget = this.editInputWidget;
        if (subEditInputWidget != null) {
            subEditInputWidget.resetPasswordText(z);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView, com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        if (z2 || z) {
            super.setPasswordEntryEnabled(z, z2);
        }
        SubEditInputWidget subEditInputWidget = this.editInputWidget;
        if (subEditInputWidget != null) {
            subEditInputWidget.setPasswordEntryEnabled(z, z2);
        }
    }
}
