package com.oplus.keyguard.security.verify;

import com.android.internal.widget.LockPatternChecker;
import com.android.keyguard.KeyguardSecurityModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$1 implements Runnable {
    public /* synthetic */ OplusKeyguardVerifyManagerExImpl$checkFromLockPatternChecker$onCheckCallback$1 $onCheckCallback;
    public /* synthetic */ String $password;
    public /* synthetic */ KeyguardSecurityModel.SecurityMode $securityMode;
    public /* synthetic */ int $userId;
    public /* synthetic */ OplusKeyguardVerifyManagerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusKeyguardVerifyManagerExImpl.access$clearPendingLockCheck(this.this$0);
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = this.this$0;
        oplusKeyguardVerifyManagerExImpl.mPendingLockCheck = LockPatternChecker.checkCredential(oplusKeyguardVerifyManagerExImpl.lockPatternUtils, this.this$0.getCredential(this.$securityMode, this.$password), this.$userId, this.$onCheckCallback);
    }
}
