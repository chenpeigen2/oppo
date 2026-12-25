package com.oplus.systemui.keyguard.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.keyguard.security.widget.EditInputWidget;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationEditInputWidget extends EditInputWidget {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PresentationEditInputWidget";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.view.PresentationEditInputWidget$onFinishInflate$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PresentationEditInputWidget this$0;

        @Override // java.lang.Runnable
        public final void run() {
            COUILockScreenPwdInputView inputView;
            COUILockScreenPwdInputLayout pwdInputLayout = this.this$0.getPwdInputLayout();
            if (pwdInputLayout != null) {
                pwdInputLayout.setCOUIInputType(129);
            }
            COUILockScreenPwdInputLayout pwdInputLayout2 = this.this$0.getPwdInputLayout();
            if (pwdInputLayout2 == null || (inputView = pwdInputLayout2.getInputView()) == null) {
                return;
            }
            inputView.setPasswordType(1);
        }
    }

    public PresentationEditInputWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.oplus.keyguard.security.widget.EditInputWidget, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        COUILockScreenPwdInputLayout pwdInputLayout = getPwdInputLayout();
        if (pwdInputLayout != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            pwdInputLayout.post(anonymousClass1);
        }
        COUIEditText securityEditText = getSecurityEditText();
        if (securityEditText != null) {
            securityEditText.setInputType(1);
        }
        ImageView kgdSecurityNumericOk = getKgdSecurityNumericOk();
        if (kgdSecurityNumericOk != null) {
            kgdSecurityNumericOk.setFocusable(false);
        }
        ImageView kgdSecurityNumericOk2 = getKgdSecurityNumericOk();
        if (kgdSecurityNumericOk2 != null) {
            kgdSecurityNumericOk2.setFocusableInTouchMode(false);
        }
    }
}
