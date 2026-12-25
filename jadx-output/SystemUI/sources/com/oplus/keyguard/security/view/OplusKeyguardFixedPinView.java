package com.oplus.keyguard.security.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.PinSimpleLockInputWidget;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusKeyguardFixedPinView extends OplusKeyguardPinBaseInputView {
    private PinSimpleLockInputWidget pinSimpleLockInputWidget;

    public OplusKeyguardFixedPinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView
    public int getKeyboardWidgetId() {
        return R.id.pinColorNumericKeyboard;
    }

    public final PinSimpleLockInputWidget getPinSimpleLockInputWidget() {
        return this.pinSimpleLockInputWidget;
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsBaseSwitchable(this, findViewById(R.id.keyguardMessageWidget), this.pinSimpleLockInputWidget, (View) null, findViewById(R.id.pinColorNumericKeyboard), findViewById(R.id.kgd_normal_navigation_widget), findViewById(R.id.forgetPasswordButton), findViewById(R.id.showPasswordButton), findViewById(R.id.resetPasswordButton), getBackView(), getOlockView(), getOlockInputTpisView(), findViewById(R.id.olockForgetPasswordButton), findViewById(R.id.secure_lock_device_tips), 512);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.pinSimpleLockInputWidget = (PinSimpleLockInputWidget) findViewById(R.id.colorSimpleLock);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        PinSimpleLockInputWidget pinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
        if (pinSimpleLockInputWidget != null) {
            return pinSimpleLockInputWidget.requestFocus(i, rect);
        }
        return false;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        super.resetPasswordText(z, z2, wrongAnimationType);
        PinSimpleLockInputWidget pinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
        if (pinSimpleLockInputWidget != null) {
            pinSimpleLockInputWidget.resetPasswordText(z, z2, wrongAnimationType);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        PinSimpleLockInputWidget pinSimpleLockInputWidget;
        if (z2 || z) {
            super.setPasswordEntryEnabled(z, z2);
        }
        PinSimpleLockInputWidget pinSimpleLockInputWidget2 = this.pinSimpleLockInputWidget;
        if (pinSimpleLockInputWidget2 != null) {
            pinSimpleLockInputWidget2.setEnabled(z);
            pinSimpleLockInputWidget2.setFocusable(z);
            pinSimpleLockInputWidget2.setFocusableInTouchMode(z);
            if (z) {
                OplusKeyguardFixedPinView$setPasswordEntryEnabled$1$1 oplusKeyguardFixedPinView$setPasswordEntryEnabled$1$1 = new OplusKeyguardFixedPinView$setPasswordEntryEnabled$1$1();
                oplusKeyguardFixedPinView$setPasswordEntryEnabled$1$1.$it = pinSimpleLockInputWidget2;
                VarHandle.storeStoreFence();
                post(oplusKeyguardFixedPinView$setPasswordEntryEnabled$1$1);
            } else {
                pinSimpleLockInputWidget2.clearFocus();
            }
        }
        if (!z2 || (pinSimpleLockInputWidget = this.pinSimpleLockInputWidget) == null) {
            return;
        }
        if (pinSimpleLockInputWidget.getFailedAnimator().isStarted()) {
            KgdLogUtil.w("PinSimpleLockInputWidget", "clearAllInput(), failedAnimator running.");
        } else {
            pinSimpleLockInputWidget.setClearAll(true);
        }
        if (pinSimpleLockInputWidget.getFailedAnimator().isRunning()) {
            pinSimpleLockInputWidget.getFailedAnimator().end();
        }
    }

    public final void setPinSimpleLockInputWidget(PinSimpleLockInputWidget pinSimpleLockInputWidget) {
        this.pinSimpleLockInputWidget = pinSimpleLockInputWidget;
    }
}
