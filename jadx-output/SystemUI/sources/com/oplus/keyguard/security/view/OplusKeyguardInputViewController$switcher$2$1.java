package com.oplus.keyguard.security.view;

import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.OlockStateUtil;
import com.oplus.keyguard.security.anim.OnStateChangedListener;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardInputViewController$switcher$2$1 implements OnStateChangedListener {
    public /* synthetic */ KeyguardSecurityCallback $keyguardSecurityCallback;
    public /* synthetic */ OplusKeyguardInputViewController this$0;

    @Override // com.oplus.keyguard.security.anim.OnStateChangedListener
    public final void onStateChangeFinish(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        KgdLogUtil.i(OplusKeyguardInputViewController.TAG, "onStateChangeFinish toState" + oplusKsState2);
        this.this$0.setResetButtonVisible();
        if (oplusKsState2 != OplusKsState.STATE_LOCKOUT) {
            this.this$0.displayDefaultSecurityMessage(false);
        }
        OplusKsSwitcher switcher = this.this$0.getSwitcher();
        if (switcher != null && switcher.isStateBiometric()) {
            ((OplusBiometricAuthController) this.this$0.oplusBiometricAuthControllerLazy.get()).updateIsShowFpWhenBouncer(true);
            this.this$0.keyguardUpdateMonitor.requestFaceAuth("Face auth start because enter into security container");
            OlockStateUtil.INSTANCE.getClass();
            if (!(OlockStateUtil.safeModeEnable ? OlockStateUtil.isNeedResetLockOut : false)) {
                KgdLogUtil.i(OplusKeyguardInputViewController.TAG, "switcher onStateChangeFinish updateFingerprintListeningState");
                this.this$0.keyguardUpdateMonitor.updateFingerprintListeningState(2);
            }
        }
        ((OplusKeyguardInputView) this.this$0.mView).onStateChangeFinish(oplusKsState, oplusKsState2);
    }

    @Override // com.oplus.keyguard.security.anim.OnStateChangedListener
    public final void onStateChangeStart(OplusKsState oplusKsState, OplusKsState oplusKsState2) {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
        KgdLogUtil.i(OplusKeyguardInputViewController.TAG, "onStateChangeStart toState" + oplusKsState2);
        this.$keyguardSecurityCallback.updateBouncerState(oplusKsState2 != OplusKsState.STATE_NORMAL);
        OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
        if (olockStateUtil.getSafeModeEnable()) {
            int iOrdinal = oplusKsState2.ordinal();
            if (iOrdinal == 2) {
                olockStateUtil.setInOlockHomePage(false);
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController().updateVisibility$2();
            } else if (iOrdinal == 3) {
                olockStateUtil.setInOlockHomePage(true);
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController().updateVisibility$2();
            }
        }
        OplusKsSwitcher switcher = oplusKeyguardInputViewController.getSwitcher();
        if (switcher != null && !switcher.isStateBiometric()) {
            ((OplusBiometricAuthController) oplusKeyguardInputViewController.oplusBiometricAuthControllerLazy.get()).updateIsShowFpWhenBouncer(false);
            oplusKeyguardInputViewController.keyguardUpdateMonitor.updateFingerprintListeningState(2);
        }
        ((OplusKeyguardInputView) oplusKeyguardInputViewController.mView).onStateChangedStart(oplusKsState, oplusKsState2);
    }
}
