package com.oplus.keyguard.security.view;

import android.content.Intent;
import android.content.res.Resources;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.internal.widget.LockPatternUtils;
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
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardLockDeadPatternViewController extends OplusKeyguardPatternViewController {
    private final LinearLayout contactMeLayout;
    private final TextView leavePhoneNumber;

    public OplusKeyguardLockDeadPatternViewController(OplusKeyguardLockDeadPatternView oplusKeyguardLockDeadPatternView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardLockDeadPatternView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.leavePhoneNumber = (TextView) oplusKeyguardLockDeadPatternView.findViewById(R.id.tv_phone_num);
        this.contactMeLayout = (LinearLayout) oplusKeyguardLockDeadPatternView.findViewById(R.id.ll_contact);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPatternViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.kgd_security_lockdead_pattern_unlock;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPatternViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return null;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPatternViewController, com.oplus.keyguard.security.OplusLockPatternChecker.OnCheckCallback
    public final void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        super.onPasswordChecked(z, z2, z3, i, i2);
        if (z) {
            LockDeadUtil.closeLockDeadState(getContext());
            Intent intent = new Intent(getContext().getString(R.string.findphone_unlock_keyguard_action));
            intent.setPackage(getContext().getString(R.string.findphone_package));
            getContext().sendBroadcast(intent);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPatternViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) throws Resources.NotFoundException {
        super.onResume(i);
        updatePhoneNumber$1();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPatternViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        updatePhoneNumber$1();
    }

    public final void updatePhoneNumber$1() {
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
