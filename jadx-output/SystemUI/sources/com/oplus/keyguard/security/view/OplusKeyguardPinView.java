package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsBaseSwitchable;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusKeyguardPinView extends OplusKeyguardPinBaseInputView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusKeyguardPinView";
    private EditInputWidget editInputWidget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusKeyguardPinView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final EditInputWidget getEditInputWidget() {
        return this.editInputWidget;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView
    public int getKeyboardWidgetId() {
        return R.id.numericKeygoard;
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsBaseSwitchable(this, findViewById(R.id.keyguardMessageWidget), this.editInputWidget, (View) null, findViewById(R.id.numericKeygoard), findViewById(R.id.kgd_normal_navigation_widget), findViewById(R.id.forgetPasswordButton), findViewById(R.id.showPasswordButton), findViewById(R.id.resetPasswordButton), getBackView(), getOlockView(), getOlockInputTpisView(), findViewById(R.id.olockForgetPasswordButton), findViewById(R.id.secure_lock_device_tips), 512);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        EditInputWidget editInputWidget = (EditInputWidget) findViewById(R.id.securityEditInputWidget);
        this.editInputWidget = editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.showSecurityEditCheckBox();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView
    public void onStateChangeFinish(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        super.onStateChangeFinish(oplusKsState, oplusKsState2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardPinView-->".concat("onStateChangeStart toState" + oplusKsState2));
        }
        if (oplusKsState2 == OplusKsState.STATE_NORMAL) {
            setPasswordEntryEnabled(true, false);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        super.resetPasswordText(z, z2, wrongAnimationType);
        EditInputWidget editInputWidget = this.editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.resetPasswordText(z);
        }
    }

    public final void setEditInputWidget(EditInputWidget editInputWidget) {
        this.editInputWidget = editInputWidget;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputView, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        if (z2 || z) {
            super.setPasswordEntryEnabled(z, z2);
        }
        EditInputWidget editInputWidget = this.editInputWidget;
        if (editInputWidget != null) {
            editInputWidget.setPasswordEntryEnabled(z, z2);
        }
    }
}
