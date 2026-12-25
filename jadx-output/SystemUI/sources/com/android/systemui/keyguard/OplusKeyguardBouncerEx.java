package com.android.systemui.keyguard;

import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardSecurityModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusKeyguardBouncerEx {
    public KeyguardSecurityModel.SecurityMode getSecurityMode(LockPatternUtils lockPatternUtils) {
        return null;
    }

    public boolean isFullScreenBouncer(KeyguardSecurityModel.SecurityMode securityMode) {
        return securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk;
    }

    public boolean isRepairModeWhenReboot() {
        return false;
    }

    public boolean isSimPinMode(KeyguardSecurityModel.SecurityMode securityMode) {
        return false;
    }

    public boolean maybeStudySpace(KeyguardSecurityModel.SecurityMode securityMode) {
        return false;
    }

    public void resetStudySpaceClick() {
    }
}
