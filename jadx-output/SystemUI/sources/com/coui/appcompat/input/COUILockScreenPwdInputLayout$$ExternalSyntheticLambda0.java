package com.coui.appcompat.input;

import android.view.View;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUILockScreenPwdInputLayout$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ COUILockScreenPwdInputLayout f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        COUILockScreenPwdInputLayout.NextIconCheckListener nextIconCheckListener;
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.f$0;
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.mInputView;
        if ((!cOUILockScreenPwdInputView.mEnableInputCount || cOUILockScreenPwdInputView.getMinInputCount() <= cOUILockScreenPwdInputLayout.mInputView.getInputCount()) && (nextIconCheckListener = cOUILockScreenPwdInputLayout.mNextIconCheckListener) != null) {
            cOUILockScreenPwdInputLayout.mInputView.getEditText().getCouiEditTexttNoEllipsisText();
            nextIconCheckListener.checkedPwd();
        }
    }
}
