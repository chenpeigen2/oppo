package com.coui.appcompat.input;

import android.text.Editable;
import com.coui.appcompat.edittext.COUIInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUILockScreenPwdInputLayout$$ExternalSyntheticLambda2 implements COUIInputView.OnEditTextChangeListener {
    public /* synthetic */ COUILockScreenPwdInputLayout f$0;

    public final void afterTextChange(Editable editable) {
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.f$0;
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.mInputView;
        if (cOUILockScreenPwdInputView.mEnableInputCount) {
            if (cOUILockScreenPwdInputView.getMinInputCount() <= editable.length()) {
                cOUILockScreenPwdInputLayout.changeNextTransparentImageResource(true);
            } else {
                cOUILockScreenPwdInputLayout.changeNextTransparentImageResource(false);
            }
            if (editable.length() > cOUILockScreenPwdInputLayout.mInputView.getMaxCount()) {
                cOUILockScreenPwdInputLayout.mInputView.getEditText().setText(editable.subSequence(0, cOUILockScreenPwdInputLayout.mInputView.getMaxCount()));
            }
        }
        COUIInputView.OnEditTextChangeListener onEditTextChangeListener = cOUILockScreenPwdInputLayout.mOnEditTextChangeListener;
        if (onEditTextChangeListener != null) {
            ((COUILockScreenPwdInputLayout$$ExternalSyntheticLambda2) onEditTextChangeListener).afterTextChange(editable);
        }
    }
}
