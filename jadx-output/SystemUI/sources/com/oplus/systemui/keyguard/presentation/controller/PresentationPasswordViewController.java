package com.oplus.systemui.keyguard.presentation.controller;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationEditInputWidget;
import com.oplus.systemui.keyguard.presentation.view.PresentationInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.view.PresentationPasswordView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationPasswordViewController extends PresentationInputViewController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PresentationPasswordViewController";
    private PresentationEditInputWidget editInputWidget;
    private final View.OnKeyListener onKeyListener;
    private final PresentationPasswordViewController$textWatcher$1 textWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.controller.PresentationPasswordViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUILockScreenPwdInputLayout.NextIconCheckListener {
        public /* synthetic */ PresentationPasswordViewController this$0;

        @Override // com.coui.appcompat.input.COUILockScreenPwdInputLayout.NextIconCheckListener
        public final void checkedPwd() {
            this.this$0.checkInputText();
        }
    }

    public PresentationPasswordViewController(PresentationPasswordView presentationPasswordView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationPasswordView, presentationSecurityMode, lazy, lazy2, keyguardUpdateMonitor, lockPatternUtils, viewMediatorCallback, factory, oplusExtPromptController, presentationLockIconView);
        PresentationPasswordViewController$textWatcher$1 presentationPasswordViewController$textWatcher$1 = new PresentationPasswordViewController$textWatcher$1();
        presentationPasswordViewController$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = presentationPasswordViewController$textWatcher$1;
        PresentationPasswordViewController$onKeyListener$1 presentationPasswordViewController$onKeyListener$1 = new PresentationPasswordViewController$onKeyListener$1();
        presentationPasswordViewController$onKeyListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onKeyListener = presentationPasswordViewController$onKeyListener$1;
    }

    public final void checkInputText() {
        String string;
        CharSequence entry;
        KgdLogUtil.i(TAG, "PresentationPasswordViewController checkInputText");
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget == null || (entry = presentationEditInputWidget.getEntry()) == null || (string = entry.toString()) == null) {
            string = "";
        }
        if (string.length() < 4) {
            return;
        }
        verifyPasswordAndUnlock();
    }

    public final PresentationEditInputWidget getEditInputWidget() {
        return this.editInputWidget;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public LockscreenCredential getEnteredCredential() {
        String string;
        CharSequence entry;
        OplusLockPatternChecker checker = getChecker();
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget == null || (entry = presentationEditInputWidget.getEntry()) == null || (string = entry.toString()) == null) {
            string = "";
        }
        checker.setEntry(string);
        PresentationEditInputWidget presentationEditInputWidget2 = this.editInputWidget;
        return LockscreenCredential.createPasswordOrNone(presentationEditInputWidget2 != null ? presentationEditInputWidget2.getEntry() : null);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public int getInitialMessageResId() {
        int initialMessageResId = super.getInitialMessageResId();
        return initialMessageResId == 0 ? R.string.keyguard_unlock_with_password : initialMessageResId;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((PresentationPasswordView) this.mView).getSwitchable();
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        KgdLogUtil.i(TAG, "PresentationPasswordViewController onInit");
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 66 && i != 160) {
            return this.mView.onKeyDown(i, keyEvent);
        }
        checkInputText();
        return true;
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("PresentationPasswordViewController onPasswordChecked: userId=", i, ", matched=", ", timeoutMs: ", z);
        sbM.append(i2);
        sbM.append(", isValidPassword: ");
        sbM.append(z2);
        KgdLogUtil.i(TAG, sbM.toString());
        if (z) {
            SynergyUnLockUtils.notifyUnLockScreenStateToOp(getContext(), true);
            ((KeyguardViewMediator.AnonymousClass5) getViewMediatorCallback()).keyguardDone(i);
            startUnlockAnimation();
            return;
        }
        SynergyUnLockUtils.notifyUnLockScreenStateToOp(getContext(), false);
        if (z2) {
            if (i2 > 0) {
                Duration lockoutEndTime = getLockPatternUtils().getLockoutEndTime(i);
                lockoutEndTime.getClass();
                handleAttemptLockout(lockoutEndTime, true);
                KgdLogUtil.i(TAG, "PresentationPasswordViewController onPasswordChecked: failCount=" + getLockPatternUtils().getCurrentFailedPasswordAttempts(i) + ", deadline=" + lockoutEndTime);
            } else {
                KeyguardMessageAreaController messageAreaController = getMessageAreaController();
                if (messageAreaController != null) {
                    messageAreaController.setOplusBouncerMessage(2, getFailMessage(R.string.keyguard_security_wrong_tips), false);
                }
            }
        }
        if (i2 == 0) {
            PresentationInputView presentationInputView = (PresentationInputView) this.mView;
            int i3 = PresentationInputView.$r8$clinit;
            presentationInputView.setPasswordEntryEnabled(true, false);
        }
        ((PresentationPasswordView) this.mView).resetPasswordText(true);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        COUILockScreenPwdInputLayout pwdInputLayout;
        KgdLogUtil.i(TAG, "PresentationPasswordViewController onViewAttached");
        PresentationPasswordView presentationPasswordView = (PresentationPasswordView) this.mView;
        PresentationEditInputWidget presentationEditInputWidget = presentationPasswordView != null ? (PresentationEditInputWidget) presentationPasswordView.findViewById(R.id.securityEditInputWidget) : null;
        this.editInputWidget = presentationEditInputWidget;
        if (presentationEditInputWidget != null) {
            presentationEditInputWidget.addTextChangedListener(this.textWatcher);
        }
        PresentationEditInputWidget presentationEditInputWidget2 = this.editInputWidget;
        if (presentationEditInputWidget2 != null) {
            presentationEditInputWidget2.setOnKeyListener(this.onKeyListener);
        }
        PresentationEditInputWidget presentationEditInputWidget3 = this.editInputWidget;
        if (presentationEditInputWidget3 == null || (pwdInputLayout = presentationEditInputWidget3.getPwdInputLayout()) == null) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        pwdInputLayout.setNextIcOnClickListener(anonymousClass1);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        KgdLogUtil.i(TAG, "PresentationPasswordViewController onViewDetached");
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget != null) {
            presentationEditInputWidget.removeTextChangedListener(this.textWatcher);
        }
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public final void resetState$1() {
        PresentationInputView presentationInputView = (PresentationInputView) this.mView;
        int i = PresentationInputView.$r8$clinit;
        presentationInputView.setPasswordEntryEnabled(true, false);
    }

    public final void setEditInputWidget(PresentationEditInputWidget presentationEditInputWidget) {
        this.editInputWidget = presentationEditInputWidget;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public final void verifyPasswordAndUnlock() {
        super.verifyPasswordAndUnlock();
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
    }
}
