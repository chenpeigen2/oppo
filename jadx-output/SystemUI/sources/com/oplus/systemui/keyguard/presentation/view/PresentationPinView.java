package com.oplus.systemui.keyguard.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import com.android.systemui.R;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.systemui.keyguard.presentation.anim.OplusKsPresentationSwitchable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationPinView extends PresentationInputView {
    private PresentationEditInputWidget editInputWidget;
    private NumericKeyboardWidget keyboardWidget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.view.PresentationPinView$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PresentationPinView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUILockScreenPwdInputLayout pwdInputLayout;
            COUILockScreenPwdInputView inputView;
            COUILockScreenPwdInputLayout pwdInputLayout2;
            PresentationEditInputWidget presentationEditInputWidget = this.this$0.editInputWidget;
            if (presentationEditInputWidget != null && (pwdInputLayout2 = presentationEditInputWidget.getPwdInputLayout()) != null) {
                pwdInputLayout2.setCOUIInputType(1);
            }
            PresentationEditInputWidget presentationEditInputWidget2 = this.this$0.editInputWidget;
            if (presentationEditInputWidget2 == null || (pwdInputLayout = presentationEditInputWidget2.getPwdInputLayout()) == null || (inputView = pwdInputLayout.getInputView()) == null) {
                return;
            }
            inputView.setPasswordType(1);
        }
    }

    public /* synthetic */ PresentationPinView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public OplusKsSwitchable getSwitchable() {
        return new OplusKsPresentationSwitchable(this, findViewById(R.id.keyguardMessageWidget), this.editInputWidget, this.keyboardWidget, null);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.keyboardWidget = (NumericKeyboardWidget) findViewById(R.id.pinColorNumericKeyboard);
        PresentationEditInputWidget presentationEditInputWidget = (PresentationEditInputWidget) findViewById(R.id.securityEditInputWidget);
        this.editInputWidget = presentationEditInputWidget;
        if (presentationEditInputWidget != null) {
            presentationEditInputWidget.showSecurityEditCheckBox();
        }
        PresentationEditInputWidget presentationEditInputWidget2 = this.editInputWidget;
        if (presentationEditInputWidget2 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            presentationEditInputWidget2.post(anonymousClass1);
        }
    }

    @Override // com.oplus.systemui.keyguard.presentation.view.PresentationInputView
    public final void resetPasswordText(boolean z) {
        NumericKeyboardWidget numericKeyboardWidget = this.keyboardWidget;
        if (numericKeyboardWidget != null) {
            numericKeyboardWidget.setRightStyle(null);
        }
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget != null) {
            presentationEditInputWidget.resetPasswordText(z);
        }
    }

    @Override // com.oplus.systemui.keyguard.presentation.view.PresentationInputView
    public final void setPasswordEntryEnabled(boolean z, boolean z2) {
        NumericKeyboardWidget numericKeyboardWidget;
        if ((z2 || z) && (numericKeyboardWidget = this.keyboardWidget) != null) {
            numericKeyboardWidget.setEnabled(z);
        }
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget != null) {
            presentationEditInputWidget.setPasswordEntryEnabled(z, z2);
        }
    }

    public PresentationPinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public PresentationPinView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public PresentationPinView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public PresentationPinView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
