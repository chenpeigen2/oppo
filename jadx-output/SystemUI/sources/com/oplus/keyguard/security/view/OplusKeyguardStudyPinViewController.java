package com.oplus.keyguard.security.view;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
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
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.keyguard.security.widget.NormalSwitchWidget;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusKeyguardStudyPinViewController extends OplusKeyguardFixedPinViewController {
    public static final Companion Companion = new Companion();
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private ObjectAnimator objectAnimator;
    private View parentView;
    private final Lazy securitySwitchWidget$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusKeyguardStudyPinViewController(OplusKeyguardStudyPinView oplusKeyguardStudyPinView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardStudyPinView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, falsingCollector, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy4, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        OplusKeyguardStudyPinViewController$$ExternalSyntheticLambda0 oplusKeyguardStudyPinViewController$$ExternalSyntheticLambda0 = new OplusKeyguardStudyPinViewController$$ExternalSyntheticLambda0();
        oplusKeyguardStudyPinViewController$$ExternalSyntheticLambda0.f$0 = oplusKeyguardStudyPinView;
        VarHandle.storeStoreFence();
        this.securitySwitchWidget$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardStudyPinViewController$$ExternalSyntheticLambda0);
    }

    private final NormalSwitchWidget getSecuritySwitchWidget() {
        return (NormalSwitchWidget) this.securitySwitchWidget$delegate.getValue();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        return R.string.keyguard_unlock_with_studyspace_password;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardFixedPinViewController
    public int getMaxEntryLength() {
        return 6;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardFixedPinViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        OplusKeyguardStudyPinView oplusKeyguardStudyPinView = (OplusKeyguardStudyPinView) this.mView;
        if (oplusKeyguardStudyPinView != null) {
            return oplusKeyguardStudyPinView.getSwitchable();
        }
        return null;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() {
        super.onPause();
        View view = this.parentView;
        if (view != null) {
            view.setBackground(null);
        }
        View view2 = this.parentView;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "onPause");
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onResume(int i) throws Resources.NotFoundException {
        OplusKsSwitcher switcher;
        super.onResume(i);
        Duration lockoutEndTime = getLockPatternUtils().getLockoutEndTime(OsBinderCacheUtils.getStudySpaceUserId());
        KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "onResume deadline: " + lockoutEndTime);
        if (shouldLockout(lockoutEndTime.toMillis())) {
            OplusKeyguardInputViewController.handleAttemptLockout$default(this, 1, lockoutEndTime, 8);
        } else {
            displayDefaultSecurityMessage(false);
            resetState$1();
            OplusKsSwitcher switcher2 = getSwitcher();
            if (switcher2 != null && switcher2.isStateLockout() && (switcher = getSwitcher()) != null) {
                switcher.enterState(OplusKsState.STATE_NORMAL, false);
            }
        }
        View view = this.parentView;
        if (view != null) {
            view.setBackgroundResource(R.drawable.study_space_bg);
        }
        View keyboardWidget = getKeyboardWidget();
        COUIPasswordDial cOUIPasswordDial = keyboardWidget instanceof COUIPasswordDial ? (COUIPasswordDial) keyboardWidget : null;
        if (cOUIPasswordDial != null) {
            cOUIPasswordDial.setKeyShaderBlendColor(-9548059);
        }
        this.keyguardUpdateMonitor.cancelFaceAuth();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardFixedPinViewController, com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardAbsKeyInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        Object parent;
        COUIToolTips forgetTipsView;
        super.onViewAttached();
        KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "onViewAttached");
        NormalSwitchWidget securitySwitchWidget = getSecuritySwitchWidget();
        if (securitySwitchWidget != null && (forgetTipsView = securitySwitchWidget.getForgetTipsView()) != null) {
            forgetTipsView.setContent(getContext().getResources().getString(R.string.keyguard_forget_studyspace_password_resume_tip));
        }
        OplusKeyguardStudyPinView oplusKeyguardStudyPinView = (OplusKeyguardStudyPinView) this.mView;
        if (oplusKeyguardStudyPinView == null || (parent = oplusKeyguardStudyPinView.getParent()) == null || !(parent instanceof View)) {
            return;
        }
        View view = (View) parent;
        this.parentView = view;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        this.objectAnimator = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(500L);
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardPinBaseInputViewController, com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        KgdLogUtil.i(OplusKeyguardAbsKeyInputViewController.TAG, "onViewDetached");
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void startAppearAnimation() throws Resources.NotFoundException {
        super.startAppearAnimation();
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public boolean startDisappearAnimation(Runnable runnable) {
        ObjectAnimator objectAnimator = this.objectAnimator;
        if (objectAnimator != null) {
            objectAnimator.reverse();
        }
        return super.startDisappearAnimation(runnable);
    }
}
