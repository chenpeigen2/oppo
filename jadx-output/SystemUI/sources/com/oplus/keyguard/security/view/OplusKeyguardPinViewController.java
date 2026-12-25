package com.oplus.keyguard.security.view;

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
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.widget.EditInputWidget;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusKeyguardPinViewController extends OplusKeyguardPinBaseInputViewController {
    private final EmergencyButtonController emergencyButtonController;
    private final ImageView kgdSecurityOk;
    private final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
    private final TextWatcher textWatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardPinViewController$onViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ OplusKeyguardPinViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
            this.this$0.verifyPasswordAndUnlock();
        }
    }

    public OplusKeyguardPinViewController(OplusKeyguardPinView oplusKeyguardPinView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardPinView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.emergencyButtonController = emergencyButtonController;
        this.messageAreaControllerFactory = factory;
        this.kgdSecurityOk = oplusKeyguardPinView.getKgdSecurityOk();
        OplusKeyguardPinViewController$textWatcher$1 oplusKeyguardPinViewController$textWatcher$1 = new OplusKeyguardPinViewController$textWatcher$1();
        oplusKeyguardPinViewController$textWatcher$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.textWatcher = oplusKeyguardPinViewController$textWatcher$1;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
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
        return LockscreenCredential.createPinOrNone(editInputWidget2 != null ? editInputWidget2.getEntry() : null);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((OplusKeyguardPinView) this.mView).getSwitchable();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public final void onNumberClick(int i) {
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        EditInputWidget editInputWidget = getEditInputWidget();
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

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        EditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.removeTextChangedListener(this.textWatcher);
        }
    }
}
