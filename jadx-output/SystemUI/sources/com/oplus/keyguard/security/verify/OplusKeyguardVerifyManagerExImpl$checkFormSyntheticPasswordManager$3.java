package com.oplus.keyguard.security.verify;

import android.os.Message;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardVerifyManagerExImpl$checkFormSyntheticPasswordManager$3 implements Runnable {
    public /* synthetic */ byte[] $decryptedSP;
    public /* synthetic */ byte[] $encryptedBlob;
    public /* synthetic */ byte $version;
    public /* synthetic */ OplusKeyguardVerifyManagerExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusKeyguardVerifyManagerExImpl.access$clearPendingLockCheck(this.this$0);
        boolean zUnlockCeStorageWithSyntheticPassword = this.this$0.syntheticPasswordManager.unlockCeStorageWithSyntheticPassword(this.$version, this.$decryptedSP);
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkFormSyntheticPasswordManager() after unlock ce return ", "KeyguardVerifyManager", zUnlockCeStorageWithSyntheticPassword);
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = this.this$0;
        if (zUnlockCeStorageWithSyntheticPassword) {
            oplusKeyguardVerifyManagerExImpl.checkLockPatternSuccess();
            return;
        }
        Message messageObtainMessage = oplusKeyguardVerifyManagerExImpl.mRetryHandler.obtainMessage(102);
        byte[] bArr = this.$encryptedBlob;
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl2 = this.this$0;
        messageObtainMessage.obj = bArr;
        oplusKeyguardVerifyManagerExImpl2.mRetryHandler.sendMessageDelayed(messageObtainMessage, oplusKeyguardVerifyManagerExImpl2.mRebootPattenCheckRetryTimes * 500);
    }
}
