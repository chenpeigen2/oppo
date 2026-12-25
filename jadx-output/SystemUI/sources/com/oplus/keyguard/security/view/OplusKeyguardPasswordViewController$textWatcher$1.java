package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.android.keyguard.KeyguardSecurityCallback;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPasswordViewController$textWatcher$1 implements TextWatcher {
    public /* synthetic */ KeyguardSecurityCallback $keyguardSecurityCallback;
    public /* synthetic */ OplusKeyguardPasswordViewController this$0;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) throws IllegalAccessException, Resources.NotFoundException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (!TextUtils.isEmpty(editable)) {
            this.this$0.onUserInput();
        }
        if (KeyguardUtils.Companion.isSystemFbeMode(this.this$0.getContext())) {
            OplusKeyguardPasswordViewController.updateKeyboardOkKey$default(this.this$0, 2);
            return;
        }
        if (editable.length() == 0) {
            OplusKeyguardPasswordViewController oplusKeyguardPasswordViewController = this.this$0;
            if (!(oplusKeyguardPasswordViewController instanceof OplusKeyguardLockDeadPasswordViewController)) {
                oplusKeyguardPasswordViewController.updateKeyboardOkKey(2, false);
                return;
            }
        }
        this.this$0.updateKeyboardOkKey(1, false);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$keyguardSecurityCallback.userActivity();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        if (!TextUtils.isEmpty(charSequence) && i2 == 0 && i3 == 1) {
            this.this$0.displayDefaultSecurityMessage(false);
            if (i == 0) {
                this.this$0.setUserInputStartTime(System.currentTimeMillis());
                KeyguardPasswordUtils.triggerPasswordChannelOpen();
            }
        }
    }
}
