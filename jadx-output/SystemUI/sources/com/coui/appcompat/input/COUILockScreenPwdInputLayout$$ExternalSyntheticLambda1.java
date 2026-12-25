package com.coui.appcompat.input;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUILockScreenPwdInputLayout$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public /* synthetic */ COUILockScreenPwdInputLayout f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        COUILockScreenPwdInputLayout cOUILockScreenPwdInputLayout = this.f$0;
        COUILockScreenPwdInputView cOUILockScreenPwdInputView = cOUILockScreenPwdInputLayout.mInputView;
        if (!cOUILockScreenPwdInputView.mEnableInputCount || cOUILockScreenPwdInputView.getMinInputCount() <= cOUILockScreenPwdInputLayout.mInputView.getInputCount()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                cOUILockScreenPwdInputLayout.executeLightEffectAnimator(true);
                return false;
            }
            if (action == 1) {
                cOUILockScreenPwdInputLayout.executeLightEffectAnimator(false);
                return false;
            }
            if (action == 3) {
                cOUILockScreenPwdInputLayout.executeLightEffectAnimator(false);
                return false;
            }
        }
        return false;
    }
}
