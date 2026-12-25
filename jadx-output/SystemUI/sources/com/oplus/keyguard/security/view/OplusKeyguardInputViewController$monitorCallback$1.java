package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.OlockStateUtil;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardInputViewController$monitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardSecurityCallback $keyguardSecurityCallback;
    public /* synthetic */ KeyguardSecurityModel.SecurityMode $securityMode;
    public /* synthetic */ OplusKeyguardInputViewController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[KeyguardSecurityModel.SecurityMode.values().length];
            try {
                iArr2[5] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[6] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) throws Resources.NotFoundException {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            if (i == 1) {
                OplusKeyguardInputViewController.access$displayKeyguardTips(oplusKeyguardInputViewController, 1);
            } else if (i == 5) {
                OplusKeyguardInputViewController.access$displayKeyguardTips(oplusKeyguardInputViewController, 0);
            } else {
                if (i != 103) {
                    return;
                }
                OplusKeyguardInputViewController.access$displayKeyguardTips(oplusKeyguardInputViewController, 103);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) throws Resources.NotFoundException {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
        if (oplusKeyguardInputViewController.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isPositive()) {
            return;
        }
        oplusKeyguardInputViewController.onBiometricNoMatch(biometricSourceType, 0L);
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && oplusKeyguardInputViewController.tipsState != 1) {
            boolean showUnderageTip = ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).getShowUnderageTip();
            boolean subDisplayShow = OplusSubDisplayUtils.Companion.getInstance(oplusKeyguardInputViewController.getContext()).getSubDisplayShow();
            if (showUnderageTip && !subDisplayShow) {
                OplusKeyguardInputViewController.access$displayKeyguardTips(oplusKeyguardInputViewController, 14);
            } else if (oplusKeyguardInputViewController.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() || oplusKeyguardInputViewController.keyguardUpdateMonitor.getSecureLockDeviceListeningForBiometrics()) {
                OplusKeyguardInputViewController.access$displayKeyguardTips(oplusKeyguardInputViewController, 16);
            }
        }
        if (biometricSourceType == BiometricSourceType.FACE) {
            OplusKeyguardInputViewController.access$displayKeyguardTips(oplusKeyguardInputViewController, 15);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBiometricError(int r8, java.lang.String r9, android.hardware.biometrics.BiometricSourceType r10) {
        /*
            r7 = this;
            com.oplus.keyguard.security.view.OplusKeyguardInputViewController r7 = r7.this$0
            com.android.internal.widget.LockPatternUtils r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$getLockPatternUtils$p(r7)
            int r0 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
            java.time.Duration r9 = r9.getLockoutEndTime(r0)
            boolean r9 = r9.isPositive()
            if (r9 == 0) goto L16
            goto Lbb
        L16:
            int[] r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController$monitorCallback$1.WhenMappings.$EnumSwitchMapping$0
            int r0 = r10.ordinal()
            r9 = r9[r0]
            r0 = 2
            r1 = 0
            r3 = 1
            if (r9 == r3) goto L49
            if (r9 == r0) goto L28
        L26:
            r4 = r1
            goto L57
        L28:
            com.android.keyguard.KeyguardUpdateMonitor r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$getKeyguardUpdateMonitor$p(r7)
            r9.getClass()
            com.android.keyguard.KeyguardUpdateMonitor r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$getKeyguardUpdateMonitor$p(r7)
            boolean r9 = r9.isFaceClass3()
            if (r9 != 0) goto L3a
            goto L26
        L3a:
            dagger.Lazy r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$getOplusBiometricAuthControllerLazy$p(r7)
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.biometrics.OplusBiometricAuthController r9 = (com.oplus.systemui.biometrics.OplusBiometricAuthController) r9
            long r4 = r9.getFaceLockoutAttemptDeadline()
            goto L57
        L49:
            dagger.Lazy r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$getOplusBiometricAuthControllerLazy$p(r7)
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.biometrics.OplusBiometricAuthController r9 = (com.oplus.systemui.biometrics.OplusBiometricAuthController) r9
            long r4 = r9.getFpLockoutAttemptDeadline()
        L57:
            dagger.Lazy r9 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$getOplusBiometricAuthControllerLazy$p(r7)
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.biometrics.OplusBiometricAuthController r9 = (com.oplus.systemui.biometrics.OplusBiometricAuthController) r9
            boolean r9 = r9.isCancelFaceByTimeout()
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 == 0) goto L6d
            r7.onBiometricNoMatch(r10, r4)
            return
        L6d:
            android.hardware.biometrics.BiometricSourceType r4 = android.hardware.biometrics.BiometricSourceType.FINGERPRINT
            if (r10 != r4) goto L7d
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r8 == r4) goto L79
            r4 = 2001(0x7d1, float:2.804E-42)
            if (r8 != r4) goto L7d
        L79:
            r7.onBiometricNoMatch(r10, r1)
            return
        L7d:
            android.hardware.biometrics.BiometricSourceType r1 = android.hardware.biometrics.BiometricSourceType.FACE
            if (r10 != r1) goto La9
            r2 = 5
            if (r8 == r2) goto L89
            r4 = 3
            if (r8 == r4) goto L89
            if (r8 != r0) goto La9
        L89:
            if (r8 != r2) goto La3
            if (r9 != 0) goto La3
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto Lbb
            java.lang.String r7 = "Keyguard"
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r7)
            if (r7 == 0) goto Lbb
            java.lang.String r7 = "SystemUi--Keyguard"
            java.lang.String r8 = "OplusKeyguardInputViewController-->onBiometricError, FACE_ERROR_CANCELED && not cancel face by timeout, return"
            android.util.Log.d(r7, r8)
            return
        La3:
            r8 = 15
            com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$displayKeyguardTips(r7, r8)
            return
        La9:
            if (r10 != r1) goto Lbb
            r9 = 17
            if (r8 == r3) goto Lb8
            if (r8 == r9) goto Lb2
            goto Lbb
        Lb2:
            r8 = 18
            com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$displayKeyguardTips(r7, r8)
            return
        Lb8:
            com.oplus.keyguard.security.view.OplusKeyguardInputViewController.access$displayKeyguardTips(r7, r9)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardInputViewController$monitorCallback$1.onBiometricError(int, java.lang.String, android.hardware.biometrics.BiometricSourceType):void");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) throws Resources.NotFoundException {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
        if (biometricSourceType == BiometricSourceType.FACE) {
            if (z) {
                KeyguardMessageAreaController messageAreaController = oplusKeyguardInputViewController.getMessageAreaController();
                if (messageAreaController != null) {
                    messageAreaController.setOplusBouncerMessage(2, oplusKeyguardInputViewController.getContext().getResources().getString(R.string.keyguard_faceunlock_note_none), false);
                    return;
                }
                return;
            }
            if (oplusKeyguardInputViewController.getCurrentState() == OplusKsState.STATE_NORMAL && oplusKeyguardInputViewController.mView.isShown() && !oplusKeyguardInputViewController.keyguardUpdateMonitor.getIsFaceAuthenticated()) {
                oplusKeyguardInputViewController.displayDefaultSecurityMessage(false);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) throws Resources.NotFoundException {
        this.this$0.displayDefaultSecurityMessage(false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSimStateChanged(int i, int i2, int i3) {
        KeyguardSecurityModel.SecurityMode securityMode = this.$securityMode;
        int iOrdinal = securityMode.ordinal();
        if (iOrdinal == 5 || iOrdinal == 6) {
            if (i3 == 1 || i3 == 5) {
                this.$keyguardSecurityCallback.dismiss(KeyguardUpdateMonitor.getCurrentUser(), securityMode);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) throws Resources.NotFoundException {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
        oplusKeyguardInputViewController.displayDefaultSecurityMessage(false);
        OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
        if (olockStateUtil.getSafeModeEnable()) {
            int strongAuthForUser = oplusKeyguardInputViewController.keyguardUpdateMonitor.getStrongAuthTracker().getStrongAuthForUser(KeyguardUpdateMonitor.getCurrentUser());
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("onStrongAuthStateChanged, userId=", i, strongAuthForUser, " strongAuth=", OplusKeyguardInputViewController.TAG);
            if (strongAuthForUser != 0) {
                olockStateUtil.setNeedResetLockOut(true);
                return;
            }
            OplusKsSwitcher switcher = oplusKeyguardInputViewController.getSwitcher();
            if (switcher != null) {
                switcher.enterState(OplusKsState.STATE_BIOMETRIC, true);
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) throws Resources.NotFoundException {
        this.this$0.displayDefaultSecurityMessage(false);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUdfpsPointerDownOrUp(boolean z) {
        this.this$0.onFingerDown = z;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) throws Resources.NotFoundException {
        this.this$0.displayDefaultSecurityMessage(false);
    }
}
