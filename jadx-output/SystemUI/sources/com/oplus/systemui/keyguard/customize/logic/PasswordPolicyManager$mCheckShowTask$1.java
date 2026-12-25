package com.oplus.systemui.keyguard.customize.logic;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PasswordPolicyManager$mCheckShowTask$1 implements Runnable {
    public /* synthetic */ PasswordPolicyManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        PasswordPolicyManager passwordPolicyManager = this.this$0;
        passwordPolicyManager.checkNeedShow(passwordPolicyManager.mAllowFingerprint);
    }
}
