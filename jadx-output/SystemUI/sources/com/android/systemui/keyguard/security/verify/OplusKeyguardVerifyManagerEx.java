package com.android.systemui.keyguard.security.verify;

import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardSecurityModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardVerifyManagerEx {
    public volatile boolean needRetryRpmbCheckWhenUnlock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface SystemRebootedStateChangedCallback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface VerifyResultCallback {
    }

    public LockscreenCredential getCredential(KeyguardSecurityModel.SecurityMode securityMode, String str) {
        return LockscreenCredential.createNone();
    }

    public boolean getNeedRetryRpmbCheckWhenUnlock() {
        return this.needRetryRpmbCheckWhenUnlock;
    }

    public boolean hasDisableFbeMode() {
        return false;
    }

    public boolean isStrongAuthTimeOut(int i) {
        return false;
    }

    public boolean isSystemReboot() {
        return false;
    }

    public boolean needVerify() {
        return false;
    }

    public boolean needVerifyPwdWhenSysRebooted() {
        return false;
    }

    public void registerCallback(VerifyResultCallback verifyResultCallback) {
    }

    public void registerSystemRebootedStateChangedCallback(SystemRebootedStateChangedCallback systemRebootedStateChangedCallback) {
    }

    public void setNeedRetryRpmbCheckWhenUnlock(boolean z) {
        this.needRetryRpmbCheckWhenUnlock = z;
    }

    public void setNeedVerifyPwdWhenSysRebooted(boolean z) {
    }

    public void unregisterCallback(VerifyResultCallback verifyResultCallback) {
    }
}
