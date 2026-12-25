package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.WrongAnimationType;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardFixedPinView extends OplusSubDisplayKeyguardPinBaseInputView implements IAnimation {
    private SubPinSimpleLockInputWidget pinSimpleLockInputWidget;

    public OplusSubDisplayKeyguardFixedPinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationEnter() {
        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
        if (subPinSimpleLockInputWidget != null) {
            subPinSimpleLockInputWidget.setVisibility(4);
        }
        AutoConfigTextView tipTextView = getTipTextView();
        if (tipTextView != null) {
            tipTextView.setVisibility(0);
        }
        AutoConfigTextView tipTextView2 = getTipTextView();
        if (tipTextView2 != null) {
            tipTextView2.setText(SubKeyboardTipController.Companion.getInstance(getContext()).getDefaultTipTitle());
        }
        if (getKeyboardWidget() != null && getTipTextView() != null && this.pinSimpleLockInputWidget != null) {
            SubNumericKeyboardWidget keyboardWidget = getKeyboardWidget();
            keyboardWidget.getClass();
            AutoConfigTextView tipTextView3 = getTipTextView();
            tipTextView3.getClass();
            SubPinSimpleLockInputWidget subPinSimpleLockInputWidget2 = this.pinSimpleLockInputWidget;
            subPinSimpleLockInputWidget2.getClass();
            return SubAnimationUtils.keyguardNumViewEnterAnim(this, keyboardWidget, tipTextView3, subPinSimpleLockInputWidget2, null);
        }
        return new AnimatorSet();
    }

    @Override // com.oplus.systemui.subdisplay.security.IAnimation
    public Animator animationExit() {
        boolean zIsUnlock = SubBiometricHelper.getInstance(getContext()).isUnlock();
        if (getKeyboardWidget() != null && getTipTextView() != null && this.pinSimpleLockInputWidget != null) {
            SubNumericKeyboardWidget keyboardWidget = getKeyboardWidget();
            keyboardWidget.getClass();
            AutoConfigTextView tipTextView = getTipTextView();
            tipTextView.getClass();
            SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
            subPinSimpleLockInputWidget.getClass();
            return SubAnimationUtils.keyguardNumViewExitAnim(zIsUnlock, this, keyboardWidget, tipTextView, subPinSimpleLockInputWidget);
        }
        return new AnimatorSet();
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView
    public int getKeyboardWidgetId() {
        return R.id.pinNumericKeyboard;
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setPadding(0, 0, 0, 0);
        this.pinSimpleLockInputWidget = (SubPinSimpleLockInputWidget) findViewById(R.id.pinSixSimpleLockInput);
        setDefaultFocusHighlightEnabled(false);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
        if (subPinSimpleLockInputWidget != null) {
            subPinSimpleLockInputWidget.resetPasswordText(z, z2, wrongAnimationType);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputView, com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget;
        if (z2 || z) {
            super.setPasswordEntryEnabled(z, z2);
        }
        SubPinSimpleLockInputWidget subPinSimpleLockInputWidget2 = this.pinSimpleLockInputWidget;
        if (subPinSimpleLockInputWidget2 != null) {
            subPinSimpleLockInputWidget2.setEnabled(z);
            subPinSimpleLockInputWidget2.setFocusable(z);
            subPinSimpleLockInputWidget2.setFocusableInTouchMode(z);
            if (z) {
                OplusSubDisplayKeyguardFixedPinView$setPasswordEntryEnabled$1$1 oplusSubDisplayKeyguardFixedPinView$setPasswordEntryEnabled$1$1 = new OplusSubDisplayKeyguardFixedPinView$setPasswordEntryEnabled$1$1();
                oplusSubDisplayKeyguardFixedPinView$setPasswordEntryEnabled$1$1.$it = subPinSimpleLockInputWidget2;
                VarHandle.storeStoreFence();
                post(oplusSubDisplayKeyguardFixedPinView$setPasswordEntryEnabled$1$1);
            } else {
                subPinSimpleLockInputWidget2.clearFocus();
            }
        }
        if (!z2 || (subPinSimpleLockInputWidget = this.pinSimpleLockInputWidget) == null) {
            return;
        }
        subPinSimpleLockInputWidget.clearAllInput(false);
        subPinSimpleLockInputWidget.getFailedAnimator().end();
    }
}
