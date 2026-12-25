package com.oplus.systemui.keyguard.presentation.controller;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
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
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.input.COUILockScreenPwdInputLayout;
import com.coui.appcompat.input.COUILockScreenPwdInputView;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.presentation.view.PresentationEditInputWidget;
import com.oplus.systemui.keyguard.presentation.view.PresentationInputView;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import com.oplus.systemui.keyguard.presentation.view.PresentationPinView;
import com.oplus.systemui.keyguard.presentation.wrapper.KeyguardSecurityModelWrapper;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import com.oplusos.keyguard.utils.KgdLogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.text.Regex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class PresentationPinViewController extends PresentationInputViewController {
    public static final Companion Companion = new Companion();
    private static final String NUMBER_PATTERN = "[0-9]*";
    private static final String TAG = "PresentationPinViewController";
    private PresentationEditInputWidget editInputWidget;
    private final PresentationPinViewController$keyboardClickItemListener$1 keyboardClickItemListener;
    private NumericKeyboardWidget keyboardWidget;
    private final View.OnKeyListener onKeyListener;
    private final PresentationPinViewController$textWatcher$1 textWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.controller.PresentationPinViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements COUILockScreenPwdInputLayout.NextIconCheckListener {
        public /* synthetic */ PresentationPinViewController this$0;

        @Override // com.coui.appcompat.input.COUILockScreenPwdInputLayout.NextIconCheckListener
        public final void checkedPwd() {
            this.this$0.checkInputText$1();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.presentation.controller.PresentationPinViewController$onViewAttached$2, reason: invalid class name */
    public final class AnonymousClass2 implements InputFilter {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            return new Regex(PresentationPinViewController.NUMBER_PATTERN).matches(charSequence.toString()) ? charSequence : "";
        }
    }

    public PresentationPinViewController(PresentationPinView presentationPinView, KeyguardSecurityModelWrapper.PresentationSecurityMode presentationSecurityMode, Lazy lazy, Lazy lazy2, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, ViewMediatorCallback viewMediatorCallback, KeyguardMessageAreaController.Factory factory, OplusExtPromptController oplusExtPromptController, PresentationLockIconView presentationLockIconView) {
        super(presentationPinView, presentationSecurityMode, lazy, lazy2, keyguardUpdateMonitor, lockPatternUtils, viewMediatorCallback, factory, oplusExtPromptController, presentationLockIconView);
        PresentationPinViewController$keyboardClickItemListener$1 presentationPinViewController$keyboardClickItemListener$1 = new PresentationPinViewController$keyboardClickItemListener$1();
        presentationPinViewController$keyboardClickItemListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardClickItemListener = presentationPinViewController$keyboardClickItemListener$1;
        PresentationPinViewController$textWatcher$1 presentationPinViewController$textWatcher$1 = new PresentationPinViewController$textWatcher$1();
        presentationPinViewController$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = presentationPinViewController$textWatcher$1;
        PresentationPinViewController$onKeyListener$1 presentationPinViewController$onKeyListener$1 = new PresentationPinViewController$onKeyListener$1();
        presentationPinViewController$onKeyListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onKeyListener = presentationPinViewController$onKeyListener$1;
    }

    public final void checkInputText$1() {
        String string;
        CharSequence entry;
        KgdLogUtil.i(TAG, "PresentationPinViewController checkInputText");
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
        return LockscreenCredential.createPinOrNone(presentationEditInputWidget2 != null ? presentationEditInputWidget2.getEntry() : null);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public int getInitialMessageResId() {
        int initialMessageResId = super.getInitialMessageResId();
        return initialMessageResId == 0 ? R.string.keyguard_unlock_with_password : initialMessageResId;
    }

    public final NumericKeyboardWidget getKeyboardWidget() {
        return this.keyboardWidget;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((PresentationPinView) this.mView).getSwitchable();
    }

    public final void onDeleteClick() {
        CharSequence entry;
        String string;
        NumericKeyboardWidget numericKeyboardWidget;
        COUILockScreenPwdInputLayout pwdInputLayout;
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget != null && (pwdInputLayout = presentationEditInputWidget.getPwdInputLayout()) != null) {
            COUILockScreenPwdInputView cOUILockScreenPwdInputView = pwdInputLayout.mInputView;
            String couiEditTexttNoEllipsisText = cOUILockScreenPwdInputView.mEditText.getCouiEditTexttNoEllipsisText();
            if (cOUILockScreenPwdInputView.mEditText.getText() != null && couiEditTexttNoEllipsisText.length() > 0) {
                cOUILockScreenPwdInputView.mEditText.setText(couiEditTexttNoEllipsisText.subSequence(0, couiEditTexttNoEllipsisText.length() - 1));
            }
        }
        PresentationEditInputWidget presentationEditInputWidget2 = this.editInputWidget;
        if (presentationEditInputWidget2 == null || (entry = presentationEditInputWidget2.getEntry()) == null || (string = entry.toString()) == null || string.length() != 0 || (numericKeyboardWidget = this.keyboardWidget) == null) {
            return;
        }
        numericKeyboardWidget.setRightStyle(null);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        KgdLogUtil.i(TAG, "PresentationPinViewController onInit");
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67) {
            this.keyboardClickItemListener.onClickRight();
            return true;
        }
        if (i >= 7 && i <= 16) {
            this.keyboardClickItemListener.onClickNumber(i - 7);
            return true;
        }
        if (i >= 144 && i <= 153) {
            this.keyboardClickItemListener.onClickNumber(i - SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
            return true;
        }
        if (i != 66 && i != 160) {
            return this.mView.onKeyDown(i, keyEvent);
        }
        checkInputText$1();
        return true;
    }

    public final void onNumberClick(int i) {
        COUILockScreenPwdInputLayout pwdInputLayout;
        NumericKeyboardWidget numericKeyboardWidget = this.keyboardWidget;
        if (numericKeyboardWidget != null) {
            numericKeyboardWidget.setRightStyle(numericKeyboardWidget != null ? numericKeyboardWidget.mDeleteStyle : null);
        }
        PresentationEditInputWidget presentationEditInputWidget = this.editInputWidget;
        if (presentationEditInputWidget == null || (pwdInputLayout = presentationEditInputWidget.getPwdInputLayout()) == null) {
            return;
        }
        String strValueOf = String.valueOf(i);
        if (TextUtils.isEmpty(strValueOf)) {
            return;
        }
        pwdInputLayout.mInputView.mEditText.append(strValueOf);
    }

    @Override // com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("PresentationPinViewController onPasswordChecked: userId=", i, ", matched=", ", timeoutMs: ", z);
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
                KgdLogUtil.i(TAG, "PresentationPinViewController onPasswordChecked: failCount=" + getLockPatternUtils().getCurrentFailedPasswordAttempts(i) + ", deadline=" + lockoutEndTime);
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
        ((PresentationPinView) this.mView).resetPasswordText(true);
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        COUILockScreenPwdInputLayout pwdInputLayout;
        COUILockScreenPwdInputView inputView;
        COUIEditText editText;
        COUILockScreenPwdInputLayout pwdInputLayout2;
        KgdLogUtil.i(TAG, "PresentationPinViewController onViewAttached");
        PresentationPinView presentationPinView = (PresentationPinView) this.mView;
        NumericKeyboardWidget numericKeyboardWidget = presentationPinView != null ? (NumericKeyboardWidget) presentationPinView.findViewById(R.id.pinColorNumericKeyboard) : null;
        this.keyboardWidget = numericKeyboardWidget;
        if (numericKeyboardWidget != null) {
            numericKeyboardWidget.setOnClickItemListener(this.keyboardClickItemListener);
        }
        NumericKeyboardWidget numericKeyboardWidget2 = this.keyboardWidget;
        if (numericKeyboardWidget2 != null) {
            numericKeyboardWidget2.setFocusable(false);
        }
        NumericKeyboardWidget numericKeyboardWidget3 = this.keyboardWidget;
        if (numericKeyboardWidget3 != null) {
            numericKeyboardWidget3.setFocusableInTouchMode(false);
        }
        PresentationPinView presentationPinView2 = (PresentationPinView) this.mView;
        PresentationEditInputWidget presentationEditInputWidget = presentationPinView2 != null ? (PresentationEditInputWidget) presentationPinView2.findViewById(R.id.securityEditInputWidget) : null;
        this.editInputWidget = presentationEditInputWidget;
        if (presentationEditInputWidget != null) {
            presentationEditInputWidget.addTextChangedListener(this.textWatcher);
        }
        PresentationEditInputWidget presentationEditInputWidget2 = this.editInputWidget;
        if (presentationEditInputWidget2 != null) {
            presentationEditInputWidget2.setOnKeyListener(this.onKeyListener);
        }
        PresentationEditInputWidget presentationEditInputWidget3 = this.editInputWidget;
        if (presentationEditInputWidget3 != null && (pwdInputLayout2 = presentationEditInputWidget3.getPwdInputLayout()) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            pwdInputLayout2.setNextIcOnClickListener(anonymousClass1);
        }
        PresentationEditInputWidget presentationEditInputWidget4 = this.editInputWidget;
        if (presentationEditInputWidget4 == null || (pwdInputLayout = presentationEditInputWidget4.getPwdInputLayout()) == null || (inputView = pwdInputLayout.getInputView()) == null || (editText = inputView.getEditText()) == null) {
            return;
        }
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(16), AnonymousClass2.INSTANCE});
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        KgdLogUtil.i(TAG, "PresentationPinViewController onViewDetached");
        NumericKeyboardWidget numericKeyboardWidget = this.keyboardWidget;
        if (numericKeyboardWidget != null) {
            numericKeyboardWidget.setOnClickItemListener(null);
        }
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

    public final void setKeyboardWidget(NumericKeyboardWidget numericKeyboardWidget) {
        this.keyboardWidget = numericKeyboardWidget;
    }

    @Override // com.oplus.systemui.keyguard.presentation.controller.PresentationInputViewController
    public final void verifyPasswordAndUnlock() {
        super.verifyPasswordAndUnlock();
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
    }
}
