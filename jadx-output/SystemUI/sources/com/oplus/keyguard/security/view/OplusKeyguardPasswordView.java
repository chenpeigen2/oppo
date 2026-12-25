package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.AlphabetKeyboardWidget;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.securitykeyboardui.SecurityKeyboardView;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardPasswordView extends OplusKeyguardAbsKeyInputView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardPasswordView";
    private EditInputWidget editInputWidget;
    private View navigationWidget;
    private AlphabetKeyboardWidget passwordKeyboard;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusKeyguardPasswordView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final OplusKsSwitchable getSwitchable() {
        return new OplusKsBaseSwitchable(this, findViewById(R.id.keyguardMessageWidget), this.editInputWidget, findViewById(R.id.password_emergency_button), this.passwordKeyboard, (View) null, findViewById(R.id.forgetPasswordButton), findViewById(R.id.showPasswordButton), findViewById(R.id.resetPasswordButton), getBackView(), getOlockView(), getOlockInputTpisView(), findViewById(R.id.olockForgetPasswordButton), findViewById(R.id.secure_lock_device_tips), 512);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        EditInputWidget editInputWidget = (EditInputWidget) findViewById(R.id.securityEditInputWidget);
        this.editInputWidget = editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.showSecurityEditCheckBox();
        }
        EditInputWidget editInputWidget2 = this.editInputWidget;
        if (editInputWidget2 != null) {
            editInputWidget2.hideSecurityOkButton();
        }
        this.passwordKeyboard = (AlphabetKeyboardWidget) findViewById(R.id.passwordKeyboard);
        this.navigationWidget = findViewById(R.id.kgd_password_navigation_widget);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView
    public void onStateChangeFinish(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        View view;
        super.onStateChangeFinish(oplusKsState, oplusKsState2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardPasswordView-->".concat("onStateChangeFinish toState: " + oplusKsState2));
        }
        if (oplusKsState2 == OplusKsState.STATE_NORMAL) {
            setPasswordEntryEnabled(true, false);
        }
        if ((oplusKsState2 == OplusKsState.STATE_LOCKOUT || oplusKsState2 == OplusKsState.STATE_OLOCK) && (view = this.navigationWidget) != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView
    public void onStateChangedStart(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        View view;
        super.onStateChangedStart(oplusKsState, oplusKsState2);
        if (oplusKsState2 == OplusKsState.STATE_LOCKOUT || oplusKsState2 == OplusKsState.STATE_OLOCK || (view = this.navigationWidget) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        EditInputWidget editInputWidget = this.editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.resetPasswordText(z);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        EditInputWidget editInputWidget = this.editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.setPasswordEntryEnabled(z, z2);
        }
        AlphabetKeyboardWidget alphabetKeyboardWidget = this.passwordKeyboard;
        if (alphabetKeyboardWidget != null) {
            SecurityKeyboardView keyboardView = alphabetKeyboardWidget.getKeyboardView();
            keyboardView.setKeyboardViewEnabled(z);
            if (z) {
                keyboardView.removeMessages();
                keyboardView.showPreview(-1);
            }
        }
    }
}
