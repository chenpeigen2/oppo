package com.oplus.keyguard.security.view;

import com.android.keyguard.KeyguardSecurityCallback;
import com.oplus.keyguard.security.widget.AlphabetKeyboardWidget;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.securitykeyboardui.SecurityKeyboardView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPasswordViewController$onKeyboardCharListener$1 implements SecurityKeyboardView.OnKeyboardCharListener {
    public /* synthetic */ KeyguardSecurityCallback $keyguardSecurityCallback;
    public /* synthetic */ OplusKeyguardPasswordViewController this$0;

    public final void onCharacter(int i, String str) {
        KeyguardSecurityCallback keyguardSecurityCallback = this.$keyguardSecurityCallback;
        OplusKeyguardPasswordViewController oplusKeyguardPasswordViewController = this.this$0;
        if (i == 0) {
            EditInputWidget editInputWidget = oplusKeyguardPasswordViewController.getEditInputWidget();
            if (editInputWidget != null) {
                editInputWidget.appendOrInsert(str);
                return;
            }
            return;
        }
        if (i == 1) {
            EditInputWidget editInputWidget2 = oplusKeyguardPasswordViewController.getEditInputWidget();
            if (editInputWidget2 != null) {
                editInputWidget2.sendKeyEvent(67);
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        AlphabetKeyboardWidget alphabetKeyboardWidget = oplusKeyguardPasswordViewController.passwordKeyboard;
        if (alphabetKeyboardWidget == null || alphabetKeyboardWidget.getEndKeyState() != 2 || (oplusKeyguardPasswordViewController instanceof OplusKeyguardLockDeadPasswordViewController)) {
            oplusKeyguardPasswordViewController.sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
            oplusKeyguardPasswordViewController.verifyPasswordAndUnlock();
        } else {
            keyguardSecurityCallback.onUserInput();
            keyguardSecurityCallback.onCancelClicked();
        }
    }
}
