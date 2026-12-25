package com.oplus.systemui.keyguard.presentation.controller;

import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.coui.appcompat.lockview.COUILockPatternUtils;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.view.PresentationPatternView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationPatternViewController extends PresentationInputViewController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PresentationPatternViewController";
    private final Runnable cancelPatternRunnable;
    private COUILockPatternView colorLockPatternView;
    private String passwordEntry;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnlockPatternListener implements COUILockPatternView.OnPatternListener {
        public /* synthetic */ PresentationPatternViewController this$0;

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public void onPatternCellAdded(List<COUILockPatternView.Cell> list) {
        }

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public final void onPatternCleared() {
        }

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public void onPatternDetected(List<COUILockPatternView.Cell> list) {
            PresentationPatternViewController presentationPatternViewController = this.this$0;
            presentationPatternViewController.disableInput();
            String strPatternToString = COUILockPatternUtils.patternToString(list);
            if (strPatternToString == null) {
                strPatternToString = "";
            }
            presentationPatternViewController.setPasswordEntry(strPatternToString);
            presentationPatternViewController.verifyPasswordAndUnlock();
        }

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public final void onPatternStart() {
            PresentationPatternViewController presentationPatternViewController = this.this$0;
            presentationPatternViewController.mView.removeCallbacks(presentationPatternViewController.getCancelPatternRunnable());
            presentationPatternViewController.displayDefaultSecurityMessage(false);
        }
    }

    public PresentationPatternViewController(PresentationPatternView presentationPatternView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationPatternView, presentationSecurityMode, lazy, lazy2, keyguardUpdateMonitor, lockPatternUtils, viewMediatorCallback, factory, oplusExtPromptController, presentationLockIconView);
        PresentationPatternViewController$cancelPatternRunnable$1 presentationPatternViewController$cancelPatternRunnable$1 = new PresentationPatternViewController$cancelPatternRunnable$1();
        presentationPatternViewController$cancelPatternRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelPatternRunnable = presentationPatternViewController$cancelPatternRunnable$1;
        this.passwordEntry = "";
    }

    public final void clearPattern() {
        COUILockPatternView cOUILockPatternView = this.colorLockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.clearPattern();
        }
    }

    public final void disableInput() {
        COUILockPatternView cOUILockPatternView = this.colorLockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.disableInput();
        }
    }

    public final Runnable getCancelPatternRunnable() {
        return this.cancelPatternRunnable;
    }

    public final COUILockPatternView getColorLockPatternView() {
        return this.colorLockPatternView;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public LockscreenCredential getEnteredCredential() {
        getChecker().setEntry(this.passwordEntry);
        return KeyguardPasswordUtils.getCredential(KeyguardSecurityModel.SecurityMode.Pattern, this.passwordEntry);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public int getInitialMessageResId() {
        int initialMessageResId = super.getInitialMessageResId();
        return initialMessageResId == 0 ? R.string.keyguard_unlock_with_pattern : initialMessageResId;
    }

    public final String getPasswordEntry() {
        return this.passwordEntry;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((PresentationPatternView) this.mView).getSwitchable();
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        KgdLogUtil.i(TAG, "PresentationPatternViewController onInit");
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("PresentationPatternViewController onPasswordChecked: userId=", i, ", matched=", ", timeoutMs: ", z);
        sbM.append(i2);
        sbM.append(", isValidPassword: ");
        sbM.append(z2);
        KgdLogUtil.i(TAG, sbM.toString());
        COUILockPatternView cOUILockPatternView = this.colorLockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.enableInput();
        }
        if (z) {
            SynergyUnLockUtils.notifyUnLockScreenStateToOp(getContext(), true);
            ((KeyguardViewMediator.AnonymousClass5) getViewMediatorCallback()).keyguardDone(i);
            startUnlockAnimation();
            return;
        }
        SynergyUnLockUtils.notifyUnLockScreenStateToOp(getContext(), false);
        setDisplayMode(COUILockPatternView.DisplayMode.Wrong, false);
        if (z2) {
            if (i2 > 0) {
                Duration lockoutEndTime = getLockPatternUtils().getLockoutEndTime(i);
                lockoutEndTime.getClass();
                handleAttemptLockout(lockoutEndTime, true);
                KgdLogUtil.i(TAG, "PresentationPatternViewController onPasswordChecked: failCount=" + getLockPatternUtils().getCurrentFailedPasswordAttempts(i) + ", deadline=" + lockoutEndTime);
            } else {
                KeyguardMessageAreaController messageAreaController = getMessageAreaController();
                if (messageAreaController != null) {
                    messageAreaController.setOplusBouncerMessage(2, getFailMessage(R.string.keyguard_pattern_security_wrong_tips), false);
                }
            }
        }
        if (i2 == 0) {
            PresentationInputView presentationInputView = (PresentationInputView) this.mView;
            int i3 = PresentationInputView.$r8$clinit;
            presentationInputView.setPasswordEntryEnabled(true, false);
            this.mView.postDelayed(this.cancelPatternRunnable, 1200L);
        }
        ((PresentationPatternView) this.mView).getClass();
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        KgdLogUtil.i(TAG, "PresentationPatternViewController onViewAttached");
        PresentationPatternView presentationPatternView = (PresentationPatternView) this.mView;
        this.colorLockPatternView = presentationPatternView != null ? (COUILockPatternView) presentationPatternView.findViewById(R.id.colorLockPatternView) : null;
        UnlockPatternListener unlockPatternListener = new UnlockPatternListener();
        unlockPatternListener.this$0 = this;
        VarHandle.storeStoreFence();
        setOnPatternListener(unlockPatternListener);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        setOnPatternListener(null);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public final void resetState$1() {
        PresentationInputView presentationInputView = (PresentationInputView) this.mView;
        int i = PresentationInputView.$r8$clinit;
        presentationInputView.setPasswordEntryEnabled(true, false);
    }

    public final void setColorLockPatternView(COUILockPatternView cOUILockPatternView) {
        this.colorLockPatternView = cOUILockPatternView;
    }

    public void setDisplayMode(COUILockPatternView.DisplayMode displayMode, boolean z) {
        COUILockPatternView cOUILockPatternView = this.colorLockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.setDisplayMode(displayMode, z);
        }
    }

    public void setOnPatternListener(COUILockPatternView.OnPatternListener onPatternListener) {
        COUILockPatternView cOUILockPatternView = this.colorLockPatternView;
        if (cOUILockPatternView != null) {
            cOUILockPatternView.setOnPatternListener(onPatternListener);
        }
    }

    public final void setPasswordEntry(String str) {
        this.passwordEntry = str;
    }
}
