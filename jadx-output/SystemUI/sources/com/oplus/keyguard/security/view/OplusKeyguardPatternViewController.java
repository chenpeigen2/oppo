package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.coui.appcompat.lockview.COUILockPatternUtils;
import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardVibratorHelper;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.view.helper.OplusKeyguardPatternViewHelper;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.keyguard.presentation.wrapper.PresentationLockoutManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OplusKeyguardPatternViewController extends OplusKeyguardInputViewController implements OplusLockPatternChecker.OnCheckCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardPatternViewController";
    private final Runnable cancelPatternRunnable;
    private final COUILockPatternView colorLockPatternView;
    private CountDownTimer countdownTimer;
    private final EmergencyButtonController.EmergencyButtonCallback emergencyButtonCallback;
    private final EmergencyButtonController emergencyButtonController;
    private final FalsingCollector falsingCollector;
    private final Lazy keyboardKeyUpListener$delegate;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final dagger.Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    public boolean mIsStealMode;
    private final dagger.Lazy oplusBiometricAuthControllerLazy;
    private final dagger.Lazy oplusKeyguardVibratorHelperLazy;
    private final OplusKeyguardPatternViewController$patternViewStealModeCallback$1 patternViewStealModeCallback;
    private final List<COUILockPatternView.Cell> patternsFromKeyboard;
    private View.OnTouchListener touchListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UnlockPatternListener implements COUILockPatternView.OnPatternListener {
        public /* synthetic */ OplusKeyguardPatternViewController this$0;

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public void onPatternCellAdded(List<COUILockPatternView.Cell> list) {
            OplusKeyguardPatternViewController oplusKeyguardPatternViewController = this.this$0;
            oplusKeyguardPatternViewController.getKeyguardSecurityCallback().userActivity();
            oplusKeyguardPatternViewController.getKeyguardSecurityCallback().onUserInput();
        }

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public final void onPatternCleared() {
        }

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public void onPatternDetected(List<COUILockPatternView.Cell> list) {
            OplusKeyguardPatternViewController oplusKeyguardPatternViewController = this.this$0;
            oplusKeyguardPatternViewController.sendInputTotalTimeWhenCheckCredential(System.currentTimeMillis());
            COUILockPatternView colorLockPatternView = oplusKeyguardPatternViewController.getColorLockPatternView();
            if (colorLockPatternView != null) {
                colorLockPatternView.disableInput();
            }
            OplusLockPatternChecker checker = oplusKeyguardPatternViewController.getChecker();
            String strPatternToString = COUILockPatternUtils.patternToString(list);
            if (strPatternToString == null) {
                strPatternToString = "";
            }
            checker.setEntry(strPatternToString);
            oplusKeyguardPatternViewController.getChecker().checkPattern(oplusKeyguardPatternViewController.lockPatternUtils, COUILockPatternUtils.patternToString(list), oplusKeyguardPatternViewController.getContext(), oplusKeyguardPatternViewController);
        }

        @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
        public final void onPatternStart() throws Resources.NotFoundException {
            OplusKeyguardPatternViewController oplusKeyguardPatternViewController = this.this$0;
            oplusKeyguardPatternViewController.mView.removeCallbacks(oplusKeyguardPatternViewController.getCancelPatternRunnable());
            oplusKeyguardPatternViewController.displayDefaultSecurityMessage(false);
            oplusKeyguardPatternViewController.setUserInputStartTime(System.currentTimeMillis());
            KeyguardPasswordUtils.triggerPasswordChannelOpen();
        }
    }

    public OplusKeyguardPatternViewController(OplusKeyguardPatternView oplusKeyguardPatternView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(oplusKeyguardPatternView, securityMode, keyguardSecurityCallback, lockPatternUtils, keyguardUpdateMonitor, emergencyButtonController, factory, lazy, lazy2, lazy3, lazy5, featureFlags, selectedUserInteractor, bouncerHapticPlayer);
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.falsingCollector = falsingCollector;
        this.emergencyButtonController = emergencyButtonController;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.oplusKeyguardVibratorHelperLazy = lazy4;
        this.colorLockPatternView = (COUILockPatternView) oplusKeyguardPatternView.findViewById(R.id.colorLockPatternView);
        OplusKeyguardPatternViewController$cancelPatternRunnable$1 oplusKeyguardPatternViewController$cancelPatternRunnable$1 = new OplusKeyguardPatternViewController$cancelPatternRunnable$1(0);
        oplusKeyguardPatternViewController$cancelPatternRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.cancelPatternRunnable = oplusKeyguardPatternViewController$cancelPatternRunnable$1;
        this.patternsFromKeyboard = new ArrayList();
        OplusKeyguardPatternViewController$emergencyButtonCallback$1 oplusKeyguardPatternViewController$emergencyButtonCallback$1 = new OplusKeyguardPatternViewController$emergencyButtonCallback$1();
        oplusKeyguardPatternViewController$emergencyButtonCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.emergencyButtonCallback = oplusKeyguardPatternViewController$emergencyButtonCallback$1;
        OplusKeyguardPatternViewController$$ExternalSyntheticLambda0 oplusKeyguardPatternViewController$$ExternalSyntheticLambda0 = new OplusKeyguardPatternViewController$$ExternalSyntheticLambda0();
        oplusKeyguardPatternViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyboardKeyUpListener$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardPatternViewController$$ExternalSyntheticLambda0);
        OplusKeyguardPatternViewController$touchListener$1 oplusKeyguardPatternViewController$touchListener$1 = new OplusKeyguardPatternViewController$touchListener$1();
        oplusKeyguardPatternViewController$touchListener$1.$statusBarKeyguardViewManagerLazy = lazy5;
        oplusKeyguardPatternViewController$touchListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.touchListener = oplusKeyguardPatternViewController$touchListener$1;
        OplusKeyguardPatternViewController$patternViewStealModeCallback$1 oplusKeyguardPatternViewController$patternViewStealModeCallback$1 = new OplusKeyguardPatternViewController$patternViewStealModeCallback$1();
        oplusKeyguardPatternViewController$patternViewStealModeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.patternViewStealModeCallback = oplusKeyguardPatternViewController$patternViewStealModeCallback$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean access$onKeyUp(com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r4, int r5) {
        /*
            r0 = 66
            r1 = 0
            if (r5 == r0) goto L5b
            r0 = 160(0xa0, float:2.24E-43)
            if (r5 == r0) goto L5b
            r0 = 2
            r2 = 1
            switch(r5) {
                case 8: goto L53;
                case 9: goto L4b;
                case 10: goto L43;
                case 11: goto L3b;
                case 12: goto L33;
                case 13: goto L2b;
                case 14: goto L23;
                case 15: goto L1b;
                case 16: goto L13;
                default: goto Le;
            }
        Le:
            switch(r5) {
                case 145: goto L53;
                case 146: goto L4b;
                case 147: goto L43;
                case 148: goto L3b;
                case 149: goto L33;
                case 150: goto L2b;
                case 151: goto L23;
                case 152: goto L1b;
                case 153: goto L13;
                default: goto L11;
            }
        L11:
            goto La1
        L13:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r1, r0)
            r4.addCellFromKeyboard(r5)
            return r2
        L1b:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r1, r2)
            r4.addCellFromKeyboard(r5)
            return r2
        L23:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r1, r1)
            r4.addCellFromKeyboard(r5)
            return r2
        L2b:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r2, r0)
            r4.addCellFromKeyboard(r5)
            return r2
        L33:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r2, r2)
            r4.addCellFromKeyboard(r5)
            return r2
        L3b:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r2, r1)
            r4.addCellFromKeyboard(r5)
            return r2
        L43:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r0, r0)
            r4.addCellFromKeyboard(r5)
            return r2
        L4b:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r0, r2)
            r4.addCellFromKeyboard(r5)
            return r2
        L53:
            com.coui.appcompat.lockview.COUILockPatternView$Cell r5 = com.coui.appcompat.lockview.COUILockPatternView.Cell.of(r0, r1)
            r4.addCellFromKeyboard(r5)
            return r2
        L5b:
            java.util.List<com.coui.appcompat.lockview.COUILockPatternView$Cell> r5 = r4.patternsFromKeyboard
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto La1
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L7b
            java.lang.String r0 = "Keyguard"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L7b
            java.lang.String r0 = "SystemUi--Keyguard"
            java.lang.String r2 = "OplusKeyguardPatternViewController-->start check pattern for keyboard"
            android.util.Log.d(r0, r2)
        L7b:
            java.lang.String r5 = com.coui.appcompat.lockview.COUILockPatternUtils.patternToString(r5)
            com.oplus.keyguard.security.OplusLockPatternChecker r0 = r4.getChecker()
            if (r5 != 0) goto L88
            java.lang.String r2 = ""
            goto L89
        L88:
            r2 = r5
        L89:
            r0.setEntry(r2)
            com.oplus.keyguard.security.OplusLockPatternChecker r0 = r4.getChecker()
            com.android.internal.widget.LockPatternUtils r2 = r4.lockPatternUtils
            r5.getClass()
            android.content.Context r3 = r4.getContext()
            r0.checkPattern(r2, r5, r3, r4)
            java.util.List<com.coui.appcompat.lockview.COUILockPatternView$Cell> r4 = r4.patternsFromKeyboard
            r4.clear()
        La1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardPatternViewController.access$onKeyUp(com.oplus.keyguard.security.view.OplusKeyguardPatternViewController, int):boolean");
    }

    private final OplusKeyguardPatternViewController$keyboardKeyUpListener$2$1 getKeyboardKeyUpListener() {
        return (OplusKeyguardPatternViewController$keyboardKeyUpListener$2$1) this.keyboardKeyUpListener$delegate.getValue();
    }

    public final void addCellFromKeyboard(COUILockPatternView.Cell cell) {
        this.patternsFromKeyboard.add(cell);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardPatternViewController-->".concat("pattern view addCell " + cell + ", patterns = " + CollectionsKt___CollectionsKt.joinToString$default(this.patternsFromKeyboard, null, null, null, null, 63)));
        }
    }

    public final Runnable getCancelPatternRunnable() {
        return this.cancelPatternRunnable;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public final int getChildSpecialMessageResId(int i) {
        if (i == R.string.keyguard_unlock_face_forbidden_password) {
            return R.string.keyguard_unlock_face_forbidden_pattern;
        }
        if (i == R.string.keyguard_unlock_face_forbidden_password_slide_up_fingerprint) {
            return R.string.keyguard_unlock_face_forbidden_pattern_slide_up_fingerprint;
        }
        if (i == R.string.keyguard_unlock_face_forbidden_password_fingerprint) {
            return R.string.keyguard_unlock_face_forbidden_pattern_fingerprint;
        }
        if (i == R.string.keyguard_unlock_use_finger_password) {
            return R.string.keyguard_unlock_use_finger_pattern;
        }
        if (i == R.string.keyguard_unlock_with_password_user_security) {
            return R.string.keyguard_unlock_with_pattern_user_security;
        }
        if (i == R.string.keyguard_unlock_with_password) {
            return R.string.keyguard_unlock_with_pattern;
        }
        if (i == R.string.keyguard_unlock_face_palm_forbidden_password_slide_up_fingerprint) {
            return R.string.keyguard_unlock_face_palm_forbidden_pattern_slide_up_fingerprint;
        }
        if (i == R.string.keyguard_unlock_palm_forbidden_password_slide_up_fingerprint) {
            return R.string.keyguard_unlock_palm_forbidden_pattern_slide_up_fingerprint;
        }
        if (i == R.string.keyguard_unlock_palm_forbidden_password) {
            return R.string.keyguard_unlock_palm_forbidden_pattern;
        }
        if (i == R.string.keyguard_unlock_face_palm_forbidden_password) {
            return R.string.keyguard_unlock_face_palm_forbidden_pattern;
        }
        return 0;
    }

    public COUILockPatternView getColorLockPatternView() {
        return this.colorLockPatternView;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public int getInitialMessageResId() {
        int initialMessageResId = super.getInitialMessageResId();
        return initialMessageResId == 0 ? R.string.keyguard_unlock_with_pattern : initialMessageResId;
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public KeyguardSecurityCallback getKeyguardSecurityCallback() {
        return super.getKeyguardSecurityCallback();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public OplusKsSwitchable getSwitchable() {
        return ((OplusKeyguardPatternView) this.mView).getSwitchable();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void handleAttemptLockout(final int i, Duration duration, boolean z, boolean z2) {
        if (i == 1 || ((i == 3 || i == 2) && OlockStateUtil.INSTANCE.getSafeModeEnable())) {
            COUILockPatternView colorLockPatternView = getColorLockPatternView();
            if (colorLockPatternView != null) {
                colorLockPatternView.clearPattern();
            }
            COUILockPatternView colorLockPatternView2 = getColorLockPatternView();
            if (colorLockPatternView2 != null) {
                colorLockPatternView2.setEnabled(false);
            }
            if (z2 && OlockStateUtil.INSTANCE.getSafeModeEnable()) {
                OplusKsSwitcher switcher = getSwitcher();
                if (switcher != null) {
                    switcher.enterState(OplusKsState.STATE_OLOCK, z);
                }
            } else {
                OplusKsSwitcher switcher2 = getSwitcher();
                if (switcher2 != null) {
                    switcher2.enterState(OplusKsState.STATE_LOCKOUT, z);
                }
            }
        }
        PresentationLockoutManager.INSTANCE.getClass();
        PresentationLockoutManager.handleAttemptLockout();
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = null;
        final TextView textView = (TextView) this.mView.findViewById(R.id.secure_lock_device_tips);
        if (i == 1 && textView != null) {
            textView.setVisibility(8);
        }
        this.countdownTimer = new CountDownTimer((((long) Math.ceil((duration.toMillis() - SystemClock.elapsedRealtime()) / 1000.0d)) * 1000) + 150) { // from class: com.oplus.keyguard.security.view.OplusKeyguardPatternViewController.handleAttemptLockout.1
            @Override // android.os.CountDownTimer
            public final void onFinish() throws Resources.NotFoundException {
                OplusKsSwitcher switcher3;
                Log.d(OplusKeyguardPatternViewController.TAG, "mCountdownTimer onFinish");
                this.countdownTimer = null;
                OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
                olockStateUtil.setLockoutMode(0);
                if (olockStateUtil.getSafeModeEnable()) {
                    COUILockPatternView colorLockPatternView3 = this.getColorLockPatternView();
                    if (colorLockPatternView3 != null) {
                        colorLockPatternView3.setEnabled(true);
                    }
                    OplusKsSwitcher switcher4 = this.getSwitcher();
                    if (switcher4 != null && switcher4.isStateLockout() && (switcher3 = this.getSwitcher()) != null) {
                        switcher3.enterState(OplusKsState.STATE_NORMAL, true);
                    }
                    this.lockPatternUtils.requireStrongAuth(1, this.mSelectedUserInteractor.getSelectedUserId());
                } else if (i == 1) {
                    COUILockPatternView colorLockPatternView4 = this.getColorLockPatternView();
                    if (colorLockPatternView4 != null) {
                        colorLockPatternView4.setEnabled(true);
                    }
                    OplusKsSwitcher switcher5 = this.getSwitcher();
                    if (switcher5 != null) {
                        switcher5.enterState(OplusKsState.STATE_NORMAL, true);
                    }
                }
                TextView textView2 = textView;
                if (textView2 != null) {
                    textView2.setVisibility((!this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled() || olockStateUtil.getSafeModeEnable()) ? 8 : 0);
                }
                this.displayDefaultSecurityMessage(true);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
            @Override // android.os.CountDownTimer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onTick(long r5) {
                /*
                    r4 = this;
                    double r5 = (double) r5
                    r0 = 4652007308841189376(0x408f400000000000, double:1000.0)
                    double r5 = r5 / r0
                    int r5 = kotlin.math.MathKt.roundToInt(r5)
                    if (r5 > 0) goto Lf
                    goto Lb3
                Lf:
                    com.android.systemui.statusbar.OlockStateUtil r6 = com.android.systemui.statusbar.OlockStateUtil.INSTANCE
                    int r0 = r1
                    r6.setLockoutMode(r0)
                    boolean r6 = r6.getSafeModeEnable()
                    r0 = 1
                    if (r6 == 0) goto L21
                    r6 = 2131820558(0x7f11000e, float:1.9273834E38)
                    goto L73
                L21:
                    int r6 = r1
                    if (r6 == r0) goto L70
                    com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r1 = r2
                    r2 = 2131820554(0x7f11000a, float:1.9273826E38)
                    r3 = 2
                    if (r6 == r3) goto L53
                    com.android.keyguard.KeyguardUpdateMonitor r6 = com.oplus.keyguard.security.view.OplusKeyguardPatternViewController.access$getKeyguardUpdateMonitor$p(r1)
                    int r1 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
                    boolean r6 = r6.isUnlockWithFingerprintPossible(r1)
                    if (r6 == 0) goto L4f
                    com.oplus.systemui.biometrics.finger.FingerSwitchHelper$Companion r6 = com.oplus.systemui.biometrics.finger.FingerSwitchHelper.Companion
                    com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r1 = r2
                    android.content.Context r1 = r1.getContext()
                    com.oplus.systemui.biometrics.finger.FingerSwitchHelper r6 = r6.getInstance(r1)
                    boolean r6 = r6.isFingerprintUnlockEnable()
                    if (r6 == 0) goto L4f
                L4d:
                    r6 = r2
                    goto L73
                L4f:
                    r6 = 2131820553(0x7f110009, float:1.9273824E38)
                    goto L73
                L53:
                    boolean r6 = r1.isFaceUnlockPossible()
                    boolean r1 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.isPalmUnlockPossible()
                    if (r6 == 0) goto L63
                    if (r1 == 0) goto L63
                    r6 = 2131820555(0x7f11000b, float:1.9273828E38)
                    goto L73
                L63:
                    if (r6 == 0) goto L66
                    goto L4d
                L66:
                    if (r1 == 0) goto L6c
                    r6 = 2131820557(0x7f11000d, float:1.9273832E38)
                    goto L73
                L6c:
                    r6 = 2131820556(0x7f11000c, float:1.927383E38)
                    goto L73
                L70:
                    r6 = 2131820559(0x7f11000f, float:1.9273836E38)
                L73:
                    com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r1 = r2
                    com.android.keyguard.KeyguardMessageAreaController r1 = r1.getMessageAreaController()
                    if (r1 == 0) goto Lb3
                    com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r2 = r2
                    com.android.keyguard.KeyguardUpdateMonitor r2 = com.oplus.keyguard.security.view.OplusKeyguardPatternViewController.access$getKeyguardUpdateMonitor$p(r2)
                    boolean r2 = r2.getIsSecureLockDeviceEnabled()
                    if (r2 == 0) goto L9b
                    int r2 = r1
                    if (r2 == r0) goto L9b
                    com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r4 = r2
                    android.view.View r4 = r4.mView
                    android.content.res.Resources r4 = r4.getResources()
                    r5 = 2131955276(0x7f130e4c, float:1.9547075E38)
                    java.lang.String r4 = r4.getString(r5)
                    goto Laf
                L9b:
                    com.oplus.keyguard.security.view.OplusKeyguardPatternViewController r4 = r2
                    android.view.View r4 = r4.mView
                    android.content.res.Resources r4 = r4.getResources()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                    java.lang.Object[] r0 = new java.lang.Object[]{r0}
                    java.lang.String r4 = r4.getQuantityString(r6, r5, r0)
                Laf:
                    r5 = 0
                    r1.setOplusBouncerMessage(r5, r4, r5)
                Lb3:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardPatternViewController.AnonymousClass1.onTick(long):void");
            }
        }.start();
    }

    public void onPasswordChecked(boolean z, boolean z2, boolean z3, int i, int i2) {
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, OplusLockIconView$$ExternalSyntheticOutline0.m("onPatternChecked matched:", i2, " timeoutMs:", " isValidPassword:", z), z2);
        KeyguardSecurityStatistic.INSTANCE.sendOnPasswordChecked(getContext(), z, getSecurityMode());
        COUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.enableInput();
        }
        if (!z) {
            ((OplusKeyguardVibratorHelper) this.oplusKeyguardVibratorHelperLazy.get()).vibrateLongWhenVerifyFail();
            setDisplayMode(COUILockPatternView.DisplayMode.Wrong, false);
            if (z2) {
                getKeyguardSecurityCallback().reportUnlockAttempt(i, Duration.ofMillis(i2), false, false);
                if (i2 > 0) {
                    Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(i);
                    lockoutEndTime.getClass();
                    OplusKeyguardInputViewController.handleAttemptLockout$default(this, 1, lockoutEndTime, 12);
                    OplusFindPhoneBroadcastMediator.Companion.getInstance(getContext()).onPasswordLocked(this.lockPatternUtils.getCurrentFailedPasswordAttempts(i), i2);
                } else {
                    KeyguardMessageAreaController messageAreaController = getMessageAreaController();
                    if (messageAreaController != null) {
                        messageAreaController.setOplusBouncerMessage(2, getFailMessage(z3 ? R.string.keyguard_security_duplicate_tips_pattern : R.string.keyguard_pattern_security_wrong_tips), false);
                    }
                }
            }
            if (i2 == 0) {
                this.mView.postDelayed(this.cancelPatternRunnable, 1200L);
                return;
            }
            return;
        }
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).setKeyguardDoneType(2, i);
        OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
        if (olockStateUtil.getSafeModeEnable()) {
            olockStateUtil.setNeedShowFingerprint(true);
            if (i2 == 0) {
                this.mView.postDelayed(this.cancelPatternRunnable, 1200L);
            }
            this.lockPatternUtils.requireStrongAuth(0, i);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardVerifyManager().setNeedVerifyPwdWhenSysRebooted(false);
            return;
        }
        getKeyguardSecurityCallback().reportUnlockAttempt(i, Duration.ZERO, true, false);
        boolean z4 = KeyguardUpdateMonitor.getCurrentUser() == 0 && i == OplusMultiUserManager.getInstance().getMultiSystemUserId();
        boolean z5 = KeyguardUpdateMonitor.getCurrentUser() == OplusMultiUserManager.getInstance().getMultiSystemUserId() && i == 0;
        if (KeyguardUpdateMonitor.getCurrentUser() == i || z4 || z5) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().upgradeGraffitiThemeIfNeeded();
            getKeyguardSecurityCallback().dismiss(i, getSecurityMode());
            getChecker().postRpmbCheckTask();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController
    public final void onPause() throws Resources.NotFoundException {
        super.onPause();
        KgdLogUtil.i(TAG, "clearFocus");
        this.mView.setFocusable(false);
        this.mView.setFocusableInTouchMode(false);
        ((ViewGroup) this.mView).clearFocus();
        CountDownTimer countDownTimer = this.countdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.countdownTimer = null;
        getChecker().clearCheckCredentialTask();
        displayDefaultSecurityMessage(false);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onResume(int i) throws Resources.NotFoundException {
        int i2;
        OplusKsSwitcher switcher;
        this.mPaused = false;
        requestFocus$1();
        COUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.enableInput();
        }
        COUILockPatternView colorLockPatternView2 = getColorLockPatternView();
        if (colorLockPatternView2 != null) {
            colorLockPatternView2.clearPattern();
        }
        Duration lockoutEndTime = this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser());
        if (lockoutEndTime.isPositive()) {
            i2 = 1;
        } else {
            lockoutEndTime = Duration.ofMillis(((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFpLockoutAttemptDeadline());
            i2 = 2;
        }
        if (!lockoutEndTime.isPositive()) {
            this.keyguardUpdateMonitor.getClass();
            lockoutEndTime = !this.keyguardUpdateMonitor.isFaceClass3() ? Duration.ZERO : Duration.ofMillis(((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFaceLockoutAttemptDeadline());
            i2 = 3;
        }
        if (!lockoutEndTime.isZero()) {
            OplusKeyguardInputViewController.handleAttemptLockout$default(this, i2, lockoutEndTime, 8);
            return;
        }
        OlockStateUtil.INSTANCE.setLockoutMode(0);
        displayDefaultSecurityMessage(false);
        COUILockPatternView colorLockPatternView3 = getColorLockPatternView();
        if (colorLockPatternView3 != null) {
            colorLockPatternView3.setEnabled(true);
        }
        OplusKsSwitcher switcher2 = getSwitcher();
        if (switcher2 == null || !switcher2.isStateLockout() || (switcher = getSwitcher()) == null) {
            return;
        }
        switcher.enterState(OplusKsState.STATE_NORMAL, false);
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        OplusKeyguardPatternViewHelper oplusKeyguardPatternViewHelper = OplusKeyguardPatternViewHelper.INSTANCE;
        this.mIsStealMode = oplusKeyguardPatternViewHelper.getPatternStealMode().get();
        COUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView == null || colorLockPatternView.isInStealthMode() != this.mIsStealMode) {
            COUILockPatternView colorLockPatternView2 = getColorLockPatternView();
            if (colorLockPatternView2 != null) {
                colorLockPatternView2.setInStealthMode(this.mIsStealMode);
            }
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("checkPatternViewStealMode, mIsStealMode=", TAG, this.mIsStealMode);
        }
        oplusKeyguardPatternViewHelper.addStealModeCallback(this.patternViewStealModeCallback);
        UnlockPatternListener unlockPatternListener = new UnlockPatternListener();
        unlockPatternListener.this$0 = this;
        VarHandle.storeStoreFence();
        setOnPatternListener(unlockPatternListener);
        COUILockPatternView colorLockPatternView3 = getColorLockPatternView();
        if (colorLockPatternView3 != null) {
            colorLockPatternView3.setSaveEnabled(false);
        }
        setOnTouchListener(this.touchListener);
        ((OplusKeyguardPatternView) this.mView).setKeyboardKeyUpListener(getKeyboardKeyUpListener());
        this.emergencyButtonController.setEmergencyButtonCallback(this.emergencyButtonCallback);
        requestFocus$1();
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewDetached() {
        super.onViewDetached();
        KgdLogUtil.i(TAG, "onViewDetached");
        OplusKeyguardPatternViewHelper.INSTANCE.removeStealModeCallback(this.patternViewStealModeCallback);
        setOnPatternListener(null);
        setOnTouchListener(null);
        this.emergencyButtonController.setEmergencyButtonCallback(null);
        this.patternsFromKeyboard.clear();
        if (((OplusKeyguardPatternView) this.mView).getKeyboardKeyUpListener() != null) {
            ((OplusKeyguardPatternView) this.mView).setKeyboardKeyUpListener(null);
        }
        KgdLogUtil.i(TAG, "clearFocus");
        this.mView.setFocusable(false);
        this.mView.setFocusableInTouchMode(false);
        ((ViewGroup) this.mView).clearFocus();
    }

    public final void requestFocus$1() {
        KgdLogUtil.i(TAG, "requestFocus");
        if (this.mView.isEnabled() && this.mView.isShown()) {
            this.mView.setFocusable(true);
            this.mView.setFocusableInTouchMode(true);
            this.mView.requestFocus();
        }
    }

    @Override // com.oplus.keyguard.security.view.OplusKeyguardInputViewController
    public void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType) {
        if (biometricSourceType == BiometricSourceType.FACE) {
            COUILockPatternView colorLockPatternView = getColorLockPatternView();
            if (colorLockPatternView != null) {
                colorLockPatternView.disableInput();
            }
            setDisplayMode(COUILockPatternView.DisplayMode.FingerprintNoMatch, true);
            View view = this.mView;
            OplusKeyguardPatternViewController$cancelPatternRunnable$1 oplusKeyguardPatternViewController$cancelPatternRunnable$1 = new OplusKeyguardPatternViewController$cancelPatternRunnable$1(1);
            oplusKeyguardPatternViewController$cancelPatternRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            view.postDelayed(oplusKeyguardPatternViewController$cancelPatternRunnable$1, 1000L);
        }
    }

    public void setDisplayMode(COUILockPatternView.DisplayMode displayMode, boolean z) {
        COUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.setDisplayMode(displayMode, z);
        }
    }

    public void setOnPatternListener(COUILockPatternView.OnPatternListener onPatternListener) {
        COUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.setOnPatternListener(onPatternListener);
        }
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        COUILockPatternView colorLockPatternView = getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.setOnTouchListener(onTouchListener);
        }
    }
}
