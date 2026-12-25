package com.oplus.keyguard.security;

import android.content.Context;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLockPatternChecker$checkMultiUserCredential$1 implements OplusLockPatternChecker.OplusOnCheckCallback {
    public /* synthetic */ OplusLockPatternChecker.OnCheckCallback $callback;
    public /* synthetic */ Context $context;
    public /* synthetic */ LockscreenCredential $credential;
    public /* synthetic */ int $currentId;
    public /* synthetic */ int $currentTimeoutMs;
    public /* synthetic */ boolean $isAnotherUserDuplicate;
    public /* synthetic */ int $userId;
    public /* synthetic */ LockPatternUtils $utils;
    public boolean canceled;
    public boolean familyOpen;
    public boolean minorsModeEnabled;
    public /* synthetic */ OplusLockPatternChecker this$0;

    public final boolean getCanceled() {
        return this.canceled;
    }

    public final boolean getFamilyOpen() {
        return this.familyOpen;
    }

    public final boolean getMinorsModeEnabled() {
        return this.minorsModeEnabled;
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OplusOnCheckCallback
    public final void onCancelled() {
        OplusLockIconView$$ExternalSyntheticOutline0.m(this.$userId, "checkMultiUserCredential(), onCancelled uId=", "OplusLockPatternChecker");
        this.canceled = true;
        this.$credential.zeroize();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OplusOnCheckCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChecked(com.android.internal.widget.VerifyCredentialResponse r13, int r14, boolean r15) {
        /*
            r12 = this;
            int r14 = r12.$userId
            com.oplus.keyguard.security.OplusLockPatternChecker r0 = r12.this$0
            r1 = 0
            if (r13 == 0) goto Lf
            boolean r2 = r13.isMatched()
            r3 = 1
            if (r2 != r3) goto Lf
            goto L10
        Lf:
            r3 = r1
        L10:
            if (r3 == 0) goto L5d
            boolean r2 = r12.familyOpen
            if (r2 != 0) goto L5d
            boolean r2 = r12.minorsModeEnabled
            if (r2 != 0) goto L5d
            boolean r2 = r12.canceled
            r4 = 0
            if (r2 != 0) goto L52
            dagger.Lazy r2 = com.oplus.keyguard.security.OplusLockPatternChecker.access$getKeyguardVerifyManagerLazy$p(r0)
            java.lang.Object r2 = r2.get()
            com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl r2 = (com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl) r2
            boolean r2 = r2.getNeedRetryRpmbCheckWhenUnlock()
            if (r2 == 0) goto L33
            com.oplus.keyguard.security.OplusLockPatternChecker$rpmbCallback$1 r4 = com.oplus.keyguard.security.OplusLockPatternChecker.access$getRpmbCallback$p(r0)
        L33:
            r11 = r4
            com.oplus.keyguard.security.verify.RpmbCheckTask r5 = new com.oplus.keyguard.security.verify.RpmbCheckTask
            java.lang.String r6 = r0.getEntry()
            com.android.keyguard.KeyguardSecurityModel$SecurityMode r2 = com.oplus.keyguard.security.OplusLockPatternChecker.access$getSecurityMode$p(r0)
            int r7 = com.oplus.keyguard.utils.KeyguardPasswordUtils.getPasswordTypeQuality(r2)
            com.android.internal.widget.LockscreenCredential r2 = r12.$credential
            com.android.internal.widget.LockscreenCredential r8 = r2.duplicate()
            int r9 = r12.$userId
            r10 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)
            com.oplus.keyguard.security.OplusLockPatternChecker.access$setMRpmbCheckTask$p(r0, r5)
            goto L55
        L52:
            com.oplus.keyguard.security.OplusLockPatternChecker.access$setMRpmbCheckTask$p(r0, r4)
        L55:
            r0.postRpmbCheckTask()
            com.android.internal.widget.LockscreenCredential r13 = r12.$credential
            r13.zeroize()
        L5d:
            r0.cannotCancel = r1
            com.oplus.keyguard.security.OplusLockPatternChecker.access$setMCheckCredentialTask$p(r0)
            if (r3 != 0) goto Lc7
            int r13 = r12.$currentTimeoutMs
            java.lang.String r1 = " failed. timeout="
            java.lang.String r2 = "  isDuplicate = "
            java.lang.String r3 = "checkMultiUserCredential--onChecked(), uId="
            java.lang.StringBuilder r13 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r3, r14, r13, r1, r2)
            java.lang.String r1 = "OplusLockPatternChecker"
            com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0.m(r1, r13, r15)
            r13 = -1
            if (r14 == r13) goto Lb6
            com.android.keyguard.KeyguardUpdateMonitor r13 = com.oplus.keyguard.security.OplusLockPatternChecker.access$getKeyguardUpdateMonitor$p(r0)
            com.android.keyguard.KeyguardUpdateMonitor$StrongAuthTracker r13 = r13.getStrongAuthTracker()
            int r13 = r13.getStrongAuthForUser(r14)
            r13 = r13 & 8
            if (r13 == 0) goto Lb6
            boolean r13 = r12.$isAnotherUserDuplicate
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r0 = "CheckMultiUser target user "
            r15.<init>(r0)
            r15.append(r14)
            java.lang.String r14 = " is in password penalty state, isAnotherUserDuplicate = "
            r15.append(r14)
            r15.append(r13)
            java.lang.String r13 = r15.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r13)
            com.oplus.keyguard.security.OplusLockPatternChecker$OnCheckCallback r2 = r12.$callback
            int r6 = r12.$currentId
            int r7 = r12.$currentTimeoutMs
            r4 = 1
            boolean r5 = r12.$isAnotherUserDuplicate
            r3 = 0
            r2.onPasswordChecked(r3, r4, r5, r6, r7)
            com.android.internal.widget.LockscreenCredential r12 = r12.$credential
            r12.zeroize()
            return
        Lb6:
            com.oplus.keyguard.security.OplusLockPatternChecker$OnCheckCallback r0 = r12.$callback
            int r4 = r12.$currentId
            int r5 = r12.$currentTimeoutMs
            r2 = 1
            r1 = 0
            r3 = r15
            r0.onPasswordChecked(r1, r2, r3, r4, r5)
            com.android.internal.widget.LockscreenCredential r12 = r12.$credential
            r12.zeroize()
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.OplusLockPatternChecker$checkMultiUserCredential$1.onChecked(com.android.internal.widget.VerifyCredentialResponse, int, boolean):void");
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OplusOnCheckCallback
    public final void onEarlyMatched() {
        int i = this.$userId;
        boolean z = this.familyOpen;
        KgdLogUtil.i("OplusLockPatternChecker", "checkMultiUserCredential(), onEarlyMatched try check another uId=" + i + " matched, switch user. familyOpen=" + z);
        OplusLockPatternChecker oplusLockPatternChecker = this.this$0;
        oplusLockPatternChecker.cannotCancel = true;
        if (z) {
            ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).setShowFamilyOpenTip(true);
            onChecked(null, 0, false);
        } else if (this.minorsModeEnabled) {
            ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).setShowUnderageTip(true);
            onChecked(null, 0, false);
        } else {
            KeyguardUtils.Companion.getKeyguardUtils(this.$context).setStartTime(KeyguardUtils.UNLOCK_BY_PW);
            ((OplusSwitchUserUtil) oplusLockPatternChecker.switchUserUtilLazy.get()).switchUserByPw(this.$context, i);
            this.$callback.onPasswordChecked(true, true, false, this.$userId, 0);
            LockDeadUtil.sendUnlockBroadcast(this.$context);
        }
    }

    public final void setCanceled(boolean z) {
        this.canceled = z;
    }
}
