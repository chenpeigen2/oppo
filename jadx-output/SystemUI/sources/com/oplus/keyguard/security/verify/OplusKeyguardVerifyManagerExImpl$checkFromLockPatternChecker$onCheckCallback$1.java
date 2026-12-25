package com.oplus.keyguard.security.verify;

import android.os.Message;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.VerifyCredentialResponse;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1 implements LockPatternChecker.OnCheckCallback {
    public /* synthetic */ String $password;
    public /* synthetic */ OplusKeyguardVerifyManagerExImpl this$0;

    public final void onCancelled() {
        KgdLogUtil.w("KeyguardVerifyManager", "onCancelled()");
    }

    public final void onChecked(VerifyCredentialResponse verifyCredentialResponse) {
        boolean zIsMatched = verifyCredentialResponse.isMatched();
        KgdLogUtil.i("KeyguardVerifyManager", "checkFromLockPatternChecker()--onChecked(), matched=" + zIsMatched + ", timeoutMs=" + verifyCredentialResponse.getTimeoutAsDuration().toMillis());
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = this.this$0;
        if (zIsMatched) {
            oplusKeyguardVerifyManagerExImpl.checkLockPatternSuccess();
        } else {
            Message messageObtainMessage = oplusKeyguardVerifyManagerExImpl.mRetryHandler.obtainMessage(102);
            messageObtainMessage.obj = this.$password;
            this.this$0.mRetryHandler.sendMessageDelayed(messageObtainMessage, this.this$0.mRebootPattenCheckRetryTimes * 500);
        }
        this.this$0.mPendingLockCheck = null;
    }

    public final void onEarlyMatched() {
    }
}
