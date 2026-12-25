package com.oplus.systemui.keyguard;

import android.content.Context;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.OplusKeyguardBouncerEx;
import com.android.systemui.statusbar.OlockStateUtil;
import com.oplus.keyguard.security.OplusKeyguardSecurityModel;
import com.oplus.keyguard.utils.KeyguardUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardBouncerExImpl extends OplusKeyguardBouncerEx {
    public static final Companion Companion = new Companion();
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusKeyguardBouncerExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBouncerEx
    public KeyguardSecurityModel.SecurityMode getSecurityMode(LockPatternUtils lockPatternUtils) {
        return OplusKeyguardSecurityModel.INSTANCE.getSecurityMode(this.context, lockPatternUtils);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBouncerEx
    public boolean isFullScreenBouncer(KeyguardSecurityModel.SecurityMode securityMode) {
        if (securityMode != KeyguardSecurityModel.SecurityMode.SimPin && securityMode != KeyguardSecurityModel.SecurityMode.SimPuk && securityMode != KeyguardSecurityModel.SecurityMode.LOCK_DEAD && !KeyguardUtils.Companion.isSystemFbeMode(this.context) && ((!((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mIsSystemRebooting || securityMode == KeyguardSecurityModel.SecurityMode.None) && !OlockStateUtil.INSTANCE.getSafeModeEnable())) {
            return false;
        }
        Companion.getClass();
        return KeyguardUpdateMonitor.getCurrentUser() != 888;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBouncerEx
    public final boolean isRepairModeWhenReboot() {
        Companion.getClass();
        return KeyguardUpdateMonitor.getCurrentUser() == 888 && KeyguardUtils.Companion.isSystemFbeMode(this.context);
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBouncerEx
    public boolean isSimPinMode(KeyguardSecurityModel.SecurityMode securityMode) {
        return securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBouncerEx
    public boolean maybeStudySpace(KeyguardSecurityModel.SecurityMode securityMode) {
        return securityMode == KeyguardSecurityModel.SecurityMode.STUDY_SPACE || OplusKeyguardStudySpace.Companion.getInstance().isClickStudySpace;
    }

    @Override // com.android.systemui.keyguard.OplusKeyguardBouncerEx
    public final void resetStudySpaceClick() {
        OplusKeyguardStudySpace.Companion.getInstance().setClickStudySpace(false);
    }
}
