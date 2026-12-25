package com.oplus.keyguard.security.verify;

import android.text.TextUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.verify.RpmbChecker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardVerifyManagerExImpl$checkRpmbWhenReboot$1$1 implements RpmbChecker.OnCheckPasswordCallback {
    public /* synthetic */ OplusKeyguardVerifyManagerExImpl this$0;

    @Override // com.oplus.keyguard.security.verify.RpmbChecker.OnCheckPasswordCallback
    public void onChecked(String str, boolean z) {
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkRpmbWhenReboot(), onCheck, matched=", "KeyguardVerifyManager", z);
        if (!z || TextUtils.isEmpty(str)) {
            oplusKeyguardVerifyManagerExImpl.mRetryHandler.sendEmptyMessageDelayed(100, oplusKeyguardVerifyManagerExImpl.mRebootGetPassRetryTimes * 500);
        } else {
            OplusKeyguardVerifyManagerExImpl.access$checkFromLockPatternChecker(oplusKeyguardVerifyManagerExImpl, str);
        }
    }

    public void onChecked(boolean z, byte[] bArr) {
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkRpmbWhenRebootWithSP(), onCheck, matched=", "KeyguardVerifyManager", z);
        if (z && bArr != null) {
            OplusKeyguardVerifyManagerExImpl.access$checkFormSyntheticPasswordManager(oplusKeyguardVerifyManagerExImpl, bArr);
        } else {
            oplusKeyguardVerifyManagerExImpl.mRetryHandler.sendEmptyMessageDelayed(100, oplusKeyguardVerifyManagerExImpl.mRebootGetPassRetryTimes * 500);
        }
    }
}
