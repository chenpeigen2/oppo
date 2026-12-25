package com.android.keyguard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import com.android.internal.widget.LockscreenCredential;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyguardAbsKeyInputView extends KeyguardInputView {
    public View mEcaView;
    public KeyDownListener mKeyDownListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface KeyDownListener {
    }

    public KeyguardAbsKeyInputView(Context context) {
        this(context, null);
    }

    public abstract LockscreenCredential getEnteredCredential();

    public abstract int getPasswordTextViewId();

    public abstract int getPromptReasonStringRes(int i);

    public int getWrongPasswordStringId(boolean z) {
        return z ? R.string.kg_primary_auth_duplicate_guess_password : R.string.kg_wrong_password;
    }

    @Override // com.android.keyguard.KeyguardInputView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mEcaView = findViewById(R.id.keyguard_selector_fade_container);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        KeyDownListener keyDownListener = this.mKeyDownListener;
        if (keyDownListener == null) {
            return false;
        }
        KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = ((KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda1) keyDownListener).f$0;
        if (i == 0) {
            return false;
        }
        keyguardAbsKeyInputViewController.onUserInput();
        return false;
    }

    public abstract void resetPasswordText(boolean z, boolean z2);

    public void setKeyDownListener(KeyDownListener keyDownListener) {
        this.mKeyDownListener = keyDownListener;
    }

    public abstract void setPasswordEntryEnabled(boolean z);

    public abstract void setPasswordEntryInputEnabled(boolean z);

    public KeyguardAbsKeyInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
