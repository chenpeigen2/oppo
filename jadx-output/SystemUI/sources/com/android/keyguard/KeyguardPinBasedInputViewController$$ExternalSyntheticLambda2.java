package com.android.keyguard;

import android.view.View;
import com.android.keyguard.BasePasswordTextView;
import com.android.keyguard.PasswordTextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    public /* synthetic */ KeyguardPinBasedInputViewController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        switch (i) {
            case 0:
                if (keyguardPinBasedInputViewController.mPasswordEntry.isEnabled()) {
                    PasswordTextView passwordTextView = keyguardPinBasedInputViewController.mPasswordEntry;
                    int length = passwordTextView.mText.length();
                    if (length > 0) {
                        CharSequence transformedText = passwordTextView.getTransformedText();
                        int i2 = length - 1;
                        passwordTextView.mText = passwordTextView.mText.substring(0, i2);
                        if (i2 >= passwordTextView.mTextChars.size()) {
                            passwordTextView.reset(false, false);
                        } else {
                            ((PasswordTextView.CharState) passwordTextView.mTextChars.get(i2)).startRemoveAnimation(0L, 0L);
                        }
                        PinShapeInput pinShapeInput = passwordTextView.mPinShapeInput;
                        if (pinShapeInput != null) {
                            pinShapeInput.delete();
                        }
                        passwordTextView.sendAccessibilityEventTypeViewTextChanged(transformedText.length() - 1, 1, 0, transformedText);
                    }
                    BasePasswordTextView.UserActivityListener userActivityListener = passwordTextView.mUserActivityListener;
                    if (userActivityListener != null) {
                        userActivityListener.onUserActivity();
                        break;
                    }
                }
                break;
            default:
                if (keyguardPinBasedInputViewController.mPasswordEntry.isEnabled()) {
                    keyguardPinBasedInputViewController.verifyPasswordAndUnlock();
                    break;
                }
                break;
        }
    }
}
