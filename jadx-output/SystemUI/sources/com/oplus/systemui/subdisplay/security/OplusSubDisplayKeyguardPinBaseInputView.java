package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusSubDisplayKeyguardPinBaseInputView extends OplusSubDisplayKeyguardInputView {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusSubDisplayKeyguardPinBaseInputView";
    private SubNumericKeyboardWidget keyboardWidget;
    private ImageView kgdSecurityOk;
    private AutoConfigTextView tipTextView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusSubDisplayKeyguardPinBaseInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 66) {
            KgdLogUtil.i(TAG, "startCheckPassword, when KEYCODE_ENTER.");
            ImageView imageView = this.kgdSecurityOk;
            if (imageView != null) {
                imageView.performClick();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final SubNumericKeyboardWidget getKeyboardWidget() {
        return this.keyboardWidget;
    }

    public abstract int getKeyboardWidgetId();

    public final AutoConfigTextView getTipTextView() {
        return this.tipTextView;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputView, com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.kgdSecurityOk = (ImageView) findViewById(R.id.kgd_security_numeric_ok);
        this.keyboardWidget = (SubNumericKeyboardWidget) findViewById(getKeyboardWidgetId());
        this.tipTextView = (AutoConfigTextView) findViewById(R.id.tv_info);
    }

    public abstract void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType);

    public final void setKeyboardWidget(SubNumericKeyboardWidget subNumericKeyboardWidget) {
        this.keyboardWidget = subNumericKeyboardWidget;
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardInputView
    public void setPasswordEntryEnabled(boolean z, boolean z2) {
        SubNumericKeyboardWidget subNumericKeyboardWidget = this.keyboardWidget;
        if (subNumericKeyboardWidget != null) {
            subNumericKeyboardWidget.setEnabled(z);
        }
    }

    public final void setTipTextView(AutoConfigTextView autoConfigTextView) {
        this.tipTextView = autoConfigTextView;
    }
}
