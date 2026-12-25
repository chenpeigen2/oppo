package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputView;
import com.oplus.keyguard.security.widget.AlphabetKeyboardWidget;
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.securitykeyboardui.SecurityKeyboardView;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusKeyguardPasswordViewController extends OplusKeyguardAbsKeyInputViewController {
    private final FalsingCollector falsingCollector;
    private final EmergencyButtonController navigationEmergencyButtonController;
    private final TextView.OnEditorActionListener onEditorActionListener;
    private final View.OnKeyListener onKeyListener;
    private final SecurityKeyboardView.OnKeyboardCharListener onKeyboardCharListener;
    private final AlphabetKeyboardWidget passwordKeyboard;
    private final TextWatcher textWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardPasswordViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ OplusKeyguardPasswordViewController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 0) {
                return false;
            }
            this.this$0.falsingCollector.avoidGesture();
            return false;
        }
    }

    public OplusKeyguardPasswordViewController(OplusKeyguardPasswordView oplusKeyguardPasswordView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, EmergencyButtonController emergencyButtonController2, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardPasswordView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.falsingCollector = falsingCollector;
        this.navigationEmergencyButtonController = emergencyButtonController2;
        this.passwordKeyboard = (AlphabetKeyboardWidget) oplusKeyguardPasswordView.findViewById(R.id.passwordKeyboard);
        OplusKeyguardPasswordViewController$textWatcher$1 oplusKeyguardPasswordViewController$textWatcher$1 = new OplusKeyguardPasswordViewController$textWatcher$1();
        oplusKeyguardPasswordViewController$textWatcher$1.$keyguardSecurityCallback = keyguardSecurityCallback;
        oplusKeyguardPasswordViewController$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = oplusKeyguardPasswordViewController$textWatcher$1;
        OplusKeyguardPasswordViewController$onEditorActionListener$1 oplusKeyguardPasswordViewController$onEditorActionListener$1 = new OplusKeyguardPasswordViewController$onEditorActionListener$1();
        oplusKeyguardPasswordViewController$onEditorActionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onEditorActionListener = oplusKeyguardPasswordViewController$onEditorActionListener$1;
        OplusKeyguardPasswordViewController$onKeyListener$1 oplusKeyguardPasswordViewController$onKeyListener$1 = new OplusKeyguardPasswordViewController$onKeyListener$1();
        oplusKeyguardPasswordViewController$onKeyListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onKeyListener = oplusKeyguardPasswordViewController$onKeyListener$1;
        OplusKeyguardPasswordViewController$onKeyboardCharListener$1 oplusKeyguardPasswordViewController$onKeyboardCharListener$1 = new OplusKeyguardPasswordViewController$onKeyboardCharListener$1();
        oplusKeyguardPasswordViewController$onKeyboardCharListener$1.this$0 = this;
        oplusKeyguardPasswordViewController$onKeyboardCharListener$1.$keyguardSecurityCallback = keyguardSecurityCallback;
        VarHandle.storeStoreFence();
        this.onKeyboardCharListener = oplusKeyguardPasswordViewController$onKeyboardCharListener$1;
    }

    private final int getDefaultOkKeyState() {
        CharSequence entry;
        boolean zIsSystemFbeMode = KeyguardUtils.Companion.isSystemFbeMode(getContext());
        if (zIsSystemFbeMode) {
            return 1;
        }
        EditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget == null || (entry = editInputWidget.getEntry()) == null || entry.length() <= 0) {
            return (!(this instanceof OplusKeyguardLockDeadPasswordViewController) || zIsSystemFbeMode) ? 2 : 1;
        }
        return 1;
    }

    public static /* synthetic */ void updateKeyboardOkKey$default(OplusKeyguardPasswordViewController oplusKeyguardPasswordViewController, int i) throws Resources.NotFoundException {
        oplusKeyguardPasswordViewController.updateKeyboardOkKey((i & 1) != 0 ? oplusKeyguardPasswordViewController.getDefaultOkKeyState() : 1, true);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public LockscreenCredential getEnteredCredential() {
        String string;
        CharSequence entry;
        OplusLockPatternChecker checker = getChecker();
        EditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget == null || (entry = editInputWidget.getEntry()) == null || (string = entry.toString()) == null) {
            string = "";
        }
        checker.setEntry(string);
        EditInputWidget editInputWidget2 = getEditInputWidget();
        return LockscreenCredential.createPasswordOrNone(editInputWidget2 != null ? editInputWidget2.getEntry() : null);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((OplusKeyguardPasswordView) this.mView).getSwitchable();
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        EmergencyButtonController emergencyButtonController = this.navigationEmergencyButtonController;
        if (emergencyButtonController != null) {
            emergencyButtonController.init();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public void onResume(int i) throws Resources.NotFoundException {
        super.onResume(i);
        if (i == 1) {
            updateKeyboardOkKey$default(this, 3);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() throws Resources.NotFoundException {
        SecurityKeyboardView keyboardView;
        SecurityKeyboardView keyboardView2;
        super.onViewAttached();
        EditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.addTextChangedListener(this.textWatcher);
        }
        EditInputWidget editInputWidget2 = getEditInputWidget();
        if (editInputWidget2 != null) {
            editInputWidget2.setOnEditorActionListener(this.onEditorActionListener);
        }
        EditInputWidget editInputWidget3 = getEditInputWidget();
        if (editInputWidget3 != null) {
            editInputWidget3.setOnKeyListener(this.onKeyListener);
        }
        AlphabetKeyboardWidget alphabetKeyboardWidget = this.passwordKeyboard;
        if (alphabetKeyboardWidget != null && (keyboardView2 = alphabetKeyboardWidget.getKeyboardView()) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            keyboardView2.setOnTouchListener(anonymousClass1);
        }
        AlphabetKeyboardWidget alphabetKeyboardWidget2 = this.passwordKeyboard;
        if (alphabetKeyboardWidget2 != null && (keyboardView = alphabetKeyboardWidget2.getKeyboardView()) != null) {
            keyboardView.setOnKeyboardCharListener(this.onKeyboardCharListener);
        }
        updateKeyboardOkKey$default(this, 3);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        SecurityKeyboardView keyboardView;
        SecurityKeyboardView keyboardView2;
        super.onViewDetached();
        EditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.removeTextChangedListener(this.textWatcher);
        }
        EditInputWidget editInputWidget2 = getEditInputWidget();
        if (editInputWidget2 != null) {
            editInputWidget2.setOnEditorActionListener(null);
        }
        AlphabetKeyboardWidget alphabetKeyboardWidget = this.passwordKeyboard;
        if (alphabetKeyboardWidget != null && (keyboardView2 = alphabetKeyboardWidget.getKeyboardView()) != null) {
            keyboardView2.setOnTouchListener(null);
        }
        AlphabetKeyboardWidget alphabetKeyboardWidget2 = this.passwordKeyboard;
        if (alphabetKeyboardWidget2 == null || (keyboardView = alphabetKeyboardWidget2.getKeyboardView()) == null) {
            return;
        }
        keyboardView.setOnKeyboardCharListener(null);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final void resetState$1() {
        OplusKeyguardAbsKeyInputView oplusKeyguardAbsKeyInputView = (OplusKeyguardAbsKeyInputView) this.mView;
        OplusKeyguardAbsKeyInputView.Companion companion = OplusKeyguardAbsKeyInputView.Companion;
        oplusKeyguardAbsKeyInputView.setPasswordEntryEnabled(true, false);
    }

    public final void updateKeyboardOkKey(int i, boolean z) throws Resources.NotFoundException {
        AlphabetKeyboardWidget alphabetKeyboardWidget = this.passwordKeyboard;
        if (alphabetKeyboardWidget != null) {
            alphabetKeyboardWidget.updateEndKey(i, z);
        }
    }
}
