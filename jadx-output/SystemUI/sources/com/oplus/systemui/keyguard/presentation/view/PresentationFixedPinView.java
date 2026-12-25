package com.oplus.systemui.keyguard.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.keyguard.security.widget.PinSimpleLockInputWidget;
import com.oplus.systemui.keyguard.presentation.anim.OplusKsPresentationSwitchable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationFixedPinView extends PresentationInputView {
    private NumericKeyboardWidget keyboardWidget;
    private PinSimpleLockInputWidget pinSimpleLockInputWidget;

    public /* synthetic */ PresentationFixedPinView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsPresentationSwitchable(this, findViewById(R.id.keyguardMessageWidget), this.pinSimpleLockInputWidget, this.keyboardWidget, null);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.pinSimpleLockInputWidget = (PinSimpleLockInputWidget) findViewById(R.id.colorSimpleLock);
        this.keyboardWidget = (NumericKeyboardWidget) findViewById(R.id.pinColorNumericKeyboard);
    }

    @Override // com.oplus.systemui.keyguard.presentation.view.PresentationInputView
    public final void resetPasswordText(boolean z) {
        NumericKeyboardWidget numericKeyboardWidget = this.keyboardWidget;
        if (numericKeyboardWidget != null) {
            numericKeyboardWidget.setRightStyle(null);
        }
        PinSimpleLockInputWidget pinSimpleLockInputWidget = this.pinSimpleLockInputWidget;
        if (pinSimpleLockInputWidget != null) {
            pinSimpleLockInputWidget.resetPasswordText(z, false, WrongAnimationType.PASSWORD);
        }
    }

    @Override // com.oplus.systemui.keyguard.presentation.view.PresentationInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        NumericKeyboardWidget numericKeyboardWidget;
        PinSimpleLockInputWidget pinSimpleLockInputWidget;
        if ((z2 || z) && (numericKeyboardWidget = this.keyboardWidget) != null) {
            numericKeyboardWidget.setEnabled(z);
        }
        PinSimpleLockInputWidget pinSimpleLockInputWidget2 = this.pinSimpleLockInputWidget;
        if (pinSimpleLockInputWidget2 != null) {
            pinSimpleLockInputWidget2.setEnabled(z);
            pinSimpleLockInputWidget2.setFocusable(z);
            pinSimpleLockInputWidget2.setFocusableInTouchMode(z);
            if (z) {
                PresentationFixedPinView$setPasswordEntryEnabled$1$1 presentationFixedPinView$setPasswordEntryEnabled$1$1 = new PresentationFixedPinView$setPasswordEntryEnabled$1$1();
                presentationFixedPinView$setPasswordEntryEnabled$1$1.$it = pinSimpleLockInputWidget2;
                VarHandle.storeStoreFence();
                post(presentationFixedPinView$setPasswordEntryEnabled$1$1);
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

    public PresentationFixedPinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public PresentationFixedPinView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public PresentationFixedPinView(Context context) {
        this(context, null, 0, 14, 0);
    }

    public PresentationFixedPinView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
