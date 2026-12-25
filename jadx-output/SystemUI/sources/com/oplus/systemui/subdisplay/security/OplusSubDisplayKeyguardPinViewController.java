package com.oplus.systemui.subdisplay.security;

import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.systemui.subdisplay.SubDisplayUiController;
import com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPinViewController extends OplusSubDisplayKeyguardPinBaseInputViewController {
    private final Lazy editInputWidget$delegate;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final ImageView kgdSecurityOk;
    private final TextWatcher textWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusSubDisplayKeyguardPinViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.verifyPasswordAndUnlock();
        }
    }

    public OplusSubDisplayKeyguardPinViewController(OplusSubDisplayKeyguardPinView oplusSubDisplayKeyguardPinView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, SubDisplayUiController subDisplayUiController, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusSubDisplayKeyguardPinView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, subDisplayUiController, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        OplusSubDisplayKeyguardPinViewController$$ExternalSyntheticLambda0 oplusSubDisplayKeyguardPinViewController$$ExternalSyntheticLambda0 = new OplusSubDisplayKeyguardPinViewController$$ExternalSyntheticLambda0();
        oplusSubDisplayKeyguardPinViewController$$ExternalSyntheticLambda0.f$0 = oplusSubDisplayKeyguardPinView;
        VarHandle.storeStoreFence();
        this.editInputWidget$delegate = LazyKt__LazyJVMKt.lazy(oplusSubDisplayKeyguardPinViewController$$ExternalSyntheticLambda0);
        this.kgdSecurityOk = (ImageView) oplusSubDisplayKeyguardPinView.findViewById(R.id.kgd_security_numeric_ok);
        OplusSubDisplayKeyguardPinViewController$textWatcher$1 oplusSubDisplayKeyguardPinViewController$textWatcher$1 = new OplusSubDisplayKeyguardPinViewController$textWatcher$1();
        oplusSubDisplayKeyguardPinViewController$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = oplusSubDisplayKeyguardPinViewController$textWatcher$1;
    }

    private final SubEditInputWidget getEditInputWidget() {
        return (SubEditInputWidget) this.editInputWidget$delegate.getValue();
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public LockscreenCredential getEnteredCredential() {
        String string;
        CharSequence entry;
        OplusLockPatternChecker checker = getChecker();
        SubEditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget == null || (entry = editInputWidget.getEntry()) == null || (string = entry.toString()) == null) {
            string = "";
        }
        checker.setEntry(string);
        SubEditInputWidget editInputWidget2 = getEditInputWidget();
        return LockscreenCredential.createPinOrNone(editInputWidget2 != null ? editInputWidget2.getEntry() : null);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public String inputEntry() {
        SubEditInputWidget editInputWidget = getEditInputWidget();
        return String.valueOf(editInputWidget != null ? editInputWidget.getEntry() : null);
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public final void onDeleteClick() {
        SubEditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.sendKeyEvent(67);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public final void onNumberClick(int i) {
        super.onNumberClick(i);
        SubEditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.sendNumKeyEvent(i);
        }
        SubEditInputWidget editInputWidget2 = getEditInputWidget();
        if (editInputWidget2 != null) {
            editInputWidget2.setVisibility(0);
        }
        SubEditInputWidget editInputWidget3 = getEditInputWidget();
        if (editInputWidget3 != null) {
            editInputWidget3.inputRequestFocus();
        }
    }

    public final void onUserInput() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        CharSequence entry;
        getKeyguardSecurityCallback().userActivity();
        getKeyguardSecurityCallback().onUserInput();
        int systemIntValue = MultiUserContentHelper.Companion.getSystemIntValue(getContext(), "keyguard_quick_unlock", 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(systemIntValue, "onEntryChanged, autoConfirm=", "OplusSubDisplayKeyguardAbsKeyInputViewController-->", "SystemUi--Keyguard");
        }
        if (systemIntValue != 0) {
            int numericPwdLength = KeyguardPasswordUtils.getNumericPwdLength(getContext(), KeyguardUpdateMonitor.getCurrentUser());
            OplusLockIconView$$ExternalSyntheticOutline0.m(numericPwdLength, "startCheckPassword, passwordLength=", OplusSubDisplayKeyguardPinBaseInputViewController.TAG);
            SubEditInputWidget editInputWidget = getEditInputWidget();
            if (editInputWidget == null || (entry = editInputWidget.getEntry()) == null || entry.length() != numericPwdLength) {
                return;
            }
            verifyPasswordAndUnlock();
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        SubEditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.addTextChangedListener(this.textWatcher);
        }
        ImageView imageView = this.kgdSecurityOk;
        if (imageView != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(anonymousClass1);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        SubEditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.removeTextChangedListener(this.textWatcher);
        }
    }

    @Override // com.oplus.systemui.subdisplay.security.OplusSubDisplayKeyguardPinBaseInputViewController
    public final void updateInputWidget(boolean z) {
        if (z) {
            SubEditInputWidget editInputWidget = getEditInputWidget();
            if (editInputWidget != null) {
                editInputWidget.setVisibility(4);
                return;
            }
            return;
        }
        SubEditInputWidget editInputWidget2 = getEditInputWidget();
        if (editInputWidget2 != null) {
            editInputWidget2.setVisibility(0);
        }
        SubEditInputWidget editInputWidget3 = getEditInputWidget();
        if (editInputWidget3 != null) {
            editInputWidget3.inputRequestFocus();
        }
    }
}
