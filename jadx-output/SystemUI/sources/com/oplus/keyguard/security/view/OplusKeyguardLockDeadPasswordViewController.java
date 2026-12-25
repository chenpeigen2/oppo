package com.oplus.keyguard.security.view;

import android.content.Intent;
import android.content.res.Resources;
import android.widget.LinearLayout;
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
import com.oplus.keyguard.security.widget.EditInputWidget;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardLockDeadPasswordViewController extends OplusKeyguardPasswordViewController {
    private final LinearLayout contactMeLayout;
    private final EmergencyButtonController emergencyButtonController;
    private final FalsingCollector falsingCollector;
    private final TextView leavePhoneNumber;
    private final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
    private final Lazy mode$delegate;

    public OplusKeyguardLockDeadPasswordViewController(OplusKeyguardLockDeadPasswordView oplusKeyguardLockDeadPasswordView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardLockDeadPasswordView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, null, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.falsingCollector = falsingCollector;
        this.emergencyButtonController = emergencyButtonController;
        this.messageAreaControllerFactory = factory;
        this.leavePhoneNumber = (TextView) oplusKeyguardLockDeadPasswordView.findViewById(R.id.tv_phone_num);
        this.contactMeLayout = (LinearLayout) oplusKeyguardLockDeadPasswordView.findViewById(R.id.ll_contact);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        OplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0 oplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0 = new OplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0();
        oplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0.f$0 = this;
        oplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0.f$1 = lockPatternUtils;
        VarHandle.storeStoreFence();
        this.mode$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) oplusKeyguardLockDeadPasswordViewController$$ExternalSyntheticLambda0);
    }

    private final KeyguardSecurityModel.SecurityMode getMode() {
        return (KeyguardSecurityModel.SecurityMode) this.mode$delegate.getValue();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPasswordViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController
    public LockscreenCredential getEnteredCredential() {
        String string;
        CharSequence entry;
        CharSequence entry2;
        OplusLockPatternChecker checker = getChecker();
        EditInputWidget editInputWidget = getEditInputWidget();
        if (editInputWidget == null || (entry2 = editInputWidget.getEntry()) == null || (string = entry2.toString()) == null) {
            string = "";
        }
        checker.setEntry(string);
        KeyguardSecurityModel.SecurityMode mode = getMode();
        EditInputWidget editInputWidget2 = getEditInputWidget();
        return KeyguardPasswordUtils.getCredential(mode, (editInputWidget2 == null || (entry = editInputWidget2.getEntry()) == null) ? null : entry.toString());
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.kgd_security_lockdead_password_unlock;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPasswordViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return null;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        super.onPasswordChecked(z, z2, z3, i, i2);
        if (z) {
            LockDeadUtil.closeLockDeadState(getContext());
            Intent intent = new Intent(getContext().getString(R.string.findphone_unlock_keyguard_action));
            intent.setPackage(getContext().getString(R.string.findphone_package));
            getContext().sendBroadcast(intent);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPasswordViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) throws Resources.NotFoundException {
        super.onResume(i);
        updatePhoneNumber();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPasswordViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() throws Resources.NotFoundException {
        super.onViewAttached();
        updatePhoneNumber();
    }

    public final void updatePhoneNumber() {
        String lockDeadPhoneMsg = LockDeadUtil.getLockDeadPhoneMsg(getContext());
        TextView textView = this.leavePhoneNumber;
        if (textView != null) {
            if (lockDeadPhoneMsg != null && lockDeadPhoneMsg.length() > 0) {
                int i = 0;
                for (int i2 = 0; i2 < lockDeadPhoneMsg.length(); i2++) {
                    if (lockDeadPhoneMsg.charAt(i2) == ' ') {
                        i++;
                    }
                }
                if (i != lockDeadPhoneMsg.length()) {
                    textView.setVisibility(0);
                    textView.setText(LockDeadUtil.getPhoneNumber(lockDeadPhoneMsg));
                    return;
                }
            }
            LinearLayout linearLayout = this.contactMeLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
        }
    }
}
