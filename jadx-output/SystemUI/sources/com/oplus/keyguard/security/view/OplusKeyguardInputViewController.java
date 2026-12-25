package com.oplus.keyguard.security.view;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardInputView;
import com.android.keyguard.KeyguardInputViewController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityCallback;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.OplusLockPatternChecker;
import com.oplus.keyguard.security.anim.OplusKsState;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.verify.RpmbChecker;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.OplusExtPromptController;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.time.Duration;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OplusKeyguardInputViewController extends KeyguardInputViewController {
    public static final Companion Companion = new Companion();
    private static final String DEBUG_PROP_RESET_PASS = "debug.reset.old.pass";
    private static final String SETTINGS_KEY_CONFIRM_ONLY_PASS = "confirm_only_password";
    private static final String SETTINGS_KEY_IS_VERIFY_OLD_PASS = "is_verify_old_password";
    private static final String SETTINGS_KEY_RESET_PASS_SOURCE = "reset_password_source";
    private static final String SETTINGS_VALUE_RESET_PASS_SOURCE = "keyguard";
    public static final String TAG = "OplusKeyguardInputViewController";
    private final OplusLockPatternChecker checker;
    private OplusKsState currentState;
    private final Handler handler;
    public boolean hasDismissAction;
    public boolean isDetachToPause;
    public boolean isSettingResetButtonVisible;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardVerifyManagerLazy;
    public long lastShowTime;
    private final LockPatternUtils lockPatternUtils;
    private OplusExtPromptController mExtAppPromptController;
    private KeyguardMessageAreaController messageAreaController;
    private final OplusKeyguardInputViewController$monitorCallback$1 monitorCallback;
    public boolean onFingerDown;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final View.OnClickListener resetClickListener;
    private Button resetPassButton;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final Lazy switchUserUtilLazy;
    private final kotlin.Lazy switcher$delegate;
    private final ArrayDeque tipsQueue;
    public final int tipsState;
    private Runnable updateRun;
    public long userInputStartTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputViewController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements View.OnClickListener {
        public /* synthetic */ SelectedUserInteractor $selectedUserInteractor;
        public /* synthetic */ OplusKeyguardInputViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            KgdLogUtil.i(OplusKeyguardInputViewController.TAG, "olock_systemui unlock");
            this.this$0.keyguardUpdateMonitor.clearFaceRecognized();
            this.this$0.keyguardUpdateMonitor.clearFingerprintRecognized();
            OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
            olockStateUtil.setInOlockHomePage(false);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController().updateVisibility$2();
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController().checkUpdateStateAndVisibility(true);
            LockPatternUtils lockPatternUtils = this.this$0.lockPatternUtils;
            if (lockPatternUtils != null) {
                lockPatternUtils.requireStrongAuth(1, this.$selectedUserInteractor.getSelectedUserId());
            }
            int lockoutMode = olockStateUtil.getLockoutMode();
            OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
            if (lockoutMode != 0) {
                OplusKsSwitcher switcher = oplusKeyguardInputViewController.getSwitcher();
                if (switcher != null) {
                    switcher.enterState(OplusKsState.STATE_LOCKOUT, true);
                    return;
                }
                return;
            }
            OplusKsSwitcher switcher2 = oplusKeyguardInputViewController.getSwitcher();
            if (switcher2 != null) {
                switcher2.enterState(OplusKsState.STATE_NORMAL, true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputViewController$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardInputViewController this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object objM10817constructorimpl;
            switch (this.$r8$classId) {
                case 0:
                    KgdLogUtil.i(OplusKeyguardInputViewController.TAG, "olock_systemui back");
                    OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
                    olockStateUtil.setInOlockHomePage(true);
                    olockStateUtil.setNeedShowFingerprint(false);
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockIconViewController().updateVisibility$2();
                    this.this$0.lockPatternUtils.requireStrongAuth(1, this.this$0.mSelectedUserInteractor.getSelectedUserId());
                    OplusKsSwitcher switcher = this.this$0.getSwitcher();
                    if (switcher != null) {
                        switcher.enterState(OplusKsState.STATE_OLOCK, true);
                    }
                    this.this$0.resetPasswordInputState();
                    break;
                case 1:
                    OlockStateUtil.startOlockAppealActivity(this.this$0.getContext());
                    break;
                case 2:
                    View olockHelperViewContainer = ((OplusKeyguardInputView) this.this$0.mView).getOlockHelperViewContainer();
                    if (olockHelperViewContainer != null) {
                        olockHelperViewContainer.setVisibility(4);
                        break;
                    }
                    break;
                default:
                    Context context = this.this$0.getContext();
                    KeyguardPasswordUtils.clearPwdLengthCache("startConfirmPassword");
                    int currentUser = KeyguardUpdateMonitor.getCurrentUser();
                    KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
                    Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager != null ? keyguardManager.createConfirmDeviceCredentialIntent("Confirm Password", null, currentUser) : null;
                    if (intentCreateConfirmDeviceCredentialIntent != null) {
                        intentCreateConfirmDeviceCredentialIntent.addFlags(268435456);
                        intentCreateConfirmDeviceCredentialIntent.addFlags(8388608);
                        intentCreateConfirmDeviceCredentialIntent.putExtra(OplusKeyguardInputViewController.SETTINGS_KEY_CONFIRM_ONLY_PASS, true);
                        intentCreateConfirmDeviceCredentialIntent.putExtra(OplusKeyguardInputViewController.SETTINGS_KEY_IS_VERIFY_OLD_PASS, true);
                        intentCreateConfirmDeviceCredentialIntent.putExtra(OplusKeyguardInputViewController.SETTINGS_KEY_RESET_PASS_SOURCE, "keyguard");
                        try {
                            context.startActivityAsUser(intentCreateConfirmDeviceCredentialIntent, UserHandle.CURRENT);
                            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().setResetButtonNotCheckFailAttemp(true);
                            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                        if (thM10818exceptionOrNullimpl != null) {
                            KgdLogUtil.e(OplusKeyguardInputViewController.TAG, "startConfirmPassword. Fail to start intent = " + intentCreateConfirmDeviceCredentialIntent + ",e:" + thM10818exceptionOrNullimpl.getMessage());
                            break;
                        }
                    } else {
                        KgdLogUtil.e(OplusKeyguardInputViewController.TAG, "createConfirmDeviceCredentialIntent. intent = null, userId=" + currentUser);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OplusKsState.values().length];
            try {
                OplusKsState oplusKsState = OplusKsState.STATE_NORMAL;
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OplusKsState oplusKsState2 = OplusKsState.STATE_NORMAL;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputViewController$sendInputTotalTimeWhenCheckCredential$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ long $endTime;
        public /* synthetic */ OplusKeyguardInputViewController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardSecurityStatistic.INSTANCE.sendTotalTimeForInputPassword(this.this$0.getContext(), this.this$0.getUserInputStartTime(), this.$endTime, this.this$0.getSecurityMode());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardInputViewController$setTipsMessage$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC19832 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardInputViewController this$0;

        public /* synthetic */ RunnableC19832(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.displayDefaultSecurityMessage(false);
                    break;
                case 1:
                    OplusKsSwitcher switcher = this.this$0.getSwitcher();
                    if (switcher != null) {
                        switcher.enterState(OplusKsState.STATE_NORMAL, true);
                        break;
                    }
                    break;
                default:
                    OplusKeyguardInputViewController oplusKeyguardInputViewController = this.this$0;
                    OplusKeyguardInputViewController$setResetButtonVisible$1$1 oplusKeyguardInputViewController$setResetButtonVisible$1$1 = new OplusKeyguardInputViewController$setResetButtonVisible$1$1();
                    oplusKeyguardInputViewController$setResetButtonVisible$1$1.this$0 = oplusKeyguardInputViewController;
                    VarHandle.storeStoreFence();
                    RpmbChecker.checkOldPassword(oplusKeyguardInputViewController$setResetButtonVisible$1$1);
                    break;
            }
        }
    }

    public OplusKeyguardInputViewController(OplusKeyguardInputView oplusKeyguardInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, FeatureFlags featureFlags, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        OplusKsSwitcher switcher;
        super(oplusKeyguardInputView, securityMode, keyguardSecurityCallback, emergencyButtonController, factory, selectedUserInteractor, bouncerHapticPlayer);
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardVerifyManagerLazy = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.switchUserUtilLazy = lazy3;
        this.statusBarKeyguardViewManagerLazy = lazy4;
        this.checker = new OplusLockPatternChecker(securityMode, lazy, lazy3, keyguardUpdateMonitor);
        this.currentState = OplusKsState.STATE_NORMAL;
        this.tipsState = -1;
        this.handler = new Handler(Looper.getMainLooper());
        this.tipsQueue = new ArrayDeque();
        OplusKeyguardInputViewController$$ExternalSyntheticLambda1 oplusKeyguardInputViewController$$ExternalSyntheticLambda1 = new OplusKeyguardInputViewController$$ExternalSyntheticLambda1();
        oplusKeyguardInputViewController$$ExternalSyntheticLambda1.f$0 = this;
        oplusKeyguardInputViewController$$ExternalSyntheticLambda1.f$1 = keyguardSecurityCallback;
        VarHandle.storeStoreFence();
        this.switcher$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardInputViewController$$ExternalSyntheticLambda1);
        OplusBouncerKeyguardMessageArea oplusBouncerKeyguardMessageArea = (OplusBouncerKeyguardMessageArea) oplusKeyguardInputView.findViewById(R.id.keyguardMessageWidget);
        int i = 1;
        if (oplusBouncerKeyguardMessageArea != null) {
            oplusBouncerKeyguardMessageArea.setMovementMethod(ScrollingMovementMethod.getInstance());
            KeyguardMessageAreaController keyguardMessageAreaControllerCreate = factory.create(oplusBouncerKeyguardMessageArea);
            this.messageAreaController = keyguardMessageAreaControllerCreate;
            keyguardMessageAreaControllerCreate.init();
            KeyguardMessageAreaController keyguardMessageAreaController = this.messageAreaController;
            if (keyguardMessageAreaController != null) {
                keyguardMessageAreaController.setIsVisible(true);
            }
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$selectedUserInteractor = selectedUserInteractor;
        VarHandle.storeStoreFence();
        oplusKeyguardInputView.setOlockUnlockClick(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        oplusKeyguardInputView.setBackClick(anonymousClass3);
        AnonymousClass3 anonymousClass32 = new AnonymousClass3(i);
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        oplusKeyguardInputView.setOlockHelperViewListener(anonymousClass32);
        AnonymousClass3 anonymousClass33 = new AnonymousClass3(2);
        anonymousClass33.this$0 = this;
        VarHandle.storeStoreFence();
        oplusKeyguardInputView.setOlockhelperBackButtonListener(anonymousClass33);
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && (switcher = getSwitcher()) != null) {
            switcher.enterState(OplusKsState.STATE_OLOCK, false);
        }
        OplusKeyguardInputViewController$monitorCallback$1 oplusKeyguardInputViewController$monitorCallback$1 = new OplusKeyguardInputViewController$monitorCallback$1();
        oplusKeyguardInputViewController$monitorCallback$1.this$0 = this;
        oplusKeyguardInputViewController$monitorCallback$1.$securityMode = securityMode;
        oplusKeyguardInputViewController$monitorCallback$1.$keyguardSecurityCallback = keyguardSecurityCallback;
        VarHandle.storeStoreFence();
        this.monitorCallback = oplusKeyguardInputViewController$monitorCallback$1;
        AnonymousClass3 anonymousClass34 = new AnonymousClass3(3);
        anonymousClass34.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetClickListener = anonymousClass34;
    }

    public static final void access$displayKeyguardTips(OplusKeyguardInputViewController oplusKeyguardInputViewController, int i) throws Resources.NotFoundException {
        int i2;
        boolean zIsFaceUnlockPossible = oplusKeyguardInputViewController.isFaceUnlockPossible();
        boolean zIsPalmUnlockPossible = isPalmUnlockPossible();
        if (i == 0) {
            i2 = R.string.keyguard_fingerprint_tips_moving_too_fast;
        } else if (i == 1) {
            i2 = R.string.keyguard_fingerprint_tips_partial_shift;
        } else if (i == 2) {
            i2 = R.string.fingerprint_ql_tip_icon;
        } else if (i == 3) {
            i2 = R.string.fingerprint_ql_tip_point;
        } else if (i != 4) {
            if (i == 5) {
                oplusKeyguardInputViewController.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isZero();
            } else if (i == 7) {
                i2 = R.string.camera_hint;
            } else if (i == 8) {
                i2 = R.string.voice_hint;
            } else if (i == 9) {
                i2 = R.string.phone_hint;
            } else if (i != 103) {
                switch (i) {
                    case 12:
                        i2 = R.string.face_unlock_camera_error;
                        break;
                    case 13:
                        ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).setShowFamilyOpenTip(false);
                        i2 = R.string.keyguard_family_open_tip;
                        break;
                    case 14:
                        ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).setShowUnderageTip(false);
                        i2 = R.string.keyguard_underage_switch_system_tip;
                        break;
                    case 15:
                        if (!zIsFaceUnlockPossible || !zIsPalmUnlockPossible) {
                            if (!zIsPalmUnlockPossible) {
                                i2 = R.string.keyguard_tips_face_verify_fail_and_face_try_icon_again;
                                break;
                            } else {
                                i2 = R.string.keyguard_tips_palm_verify_fail_and_palm_try_icon_again;
                                break;
                            }
                        } else {
                            i2 = R.string.keyguard_tips_face_palm_verify_fail_and_face_palm_try_icon_again;
                            break;
                        }
                    case 16:
                        i2 = R.string.keyguard_fingerprint_verify_fail;
                        break;
                    case 17:
                        if (!zIsFaceUnlockPossible || !zIsPalmUnlockPossible) {
                            if (!zIsPalmUnlockPossible) {
                                i2 = R.string.keyguard_faceunlock_tips_camera_permission_disabled_faceunlock_not_available;
                                break;
                            } else {
                                i2 = R.string.keyguard_faceunlock_tips_palmunlock_not_available;
                                break;
                            }
                        } else {
                            i2 = R.string.keyguard_faceunlock_tips_commonunlock_not_available;
                            break;
                        }
                    case 18:
                        oplusKeyguardInputViewController.keyguardUpdateMonitor.getClass();
                        i2 = R.string.keyguard_faceunlock_tips_camera_occupied;
                        break;
                }
            } else {
                i2 = R.string.keyguard_fingerprint_tips_incompat_film_detected;
            }
            i2 = 0;
        } else {
            i2 = R.string.kg_fingerprint_not_recognized;
        }
        if (oplusKeyguardInputViewController.tipsQueue.getSize() <= 0 || i2 != ((Number) oplusKeyguardInputViewController.tipsQueue.last()).intValue()) {
            oplusKeyguardInputViewController.tipsQueue.addLast(Integer.valueOf(i2));
        } else {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(i2, "addToQueue, same as tipsQueue.last(), ignore ", "OplusKeyguardInputViewController-->", "SystemUi--Keyguard");
            }
            oplusKeyguardInputViewController.lastShowTime = System.currentTimeMillis();
            oplusKeyguardInputViewController.setTipsMessage(2000L);
        }
        oplusKeyguardInputViewController.displayDefaultSecurityMessage(false);
        if (oplusKeyguardInputViewController.keyguardUpdateMonitor.getSecureLockDeviceListeningForBiometrics()) {
            oplusKeyguardInputViewController.showSecureLockDeviceFailedMessage(i2);
        }
    }

    private final int getFacePossibleMessageResId() {
        return this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() ? R.string.keyguard_faceunlock_note_none : R.string.keyguard_unlock_with_face_by_slide_up;
    }

    private final int getPalmPossibleMessageResId() {
        return this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() ? R.string.keyguard_faceunlock_note_none : R.string.keyguard_unlock_with_palm_by_slide_up;
    }

    private final int getStrongAuthTimeOutMessageResId() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).hasMultiSystemUser() ? OplusMultiUserManager.getInstance().isMultiSystemUserId(KeyguardUpdateMonitor.getCurrentUser()) ? R.string.keyguard_sub_strong_auth_timeout_title : R.string.keyguard_main_strong_auth_timeout_title : R.string.keyguard_security_strong_auth_timeout_title;
    }

    public static /* synthetic */ void handleAttemptLockout$default(OplusKeyguardInputViewController oplusKeyguardInputViewController, int i, Duration duration, int i2) {
        oplusKeyguardInputViewController.handleAttemptLockout(i, duration, (i2 & 4) != 0, false);
    }

    public static boolean isPalmUnlockPossible() {
        return ((OplusFlavorManager) DependencyEx.sDependency.getDependency(OplusFlavorManager.class)).getPalmUnlockController().isPalmUnlockValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTipsMessage(long j) {
        Runnable runnable = this.updateRun;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        RunnableC19832 runnableC19832 = new RunnableC19832(0);
        runnableC19832.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateRun = runnableC19832;
        this.handler.postDelayed(runnableC19832, j);
    }

    public final boolean canSwitchToBiometric() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
            if (keyguardUpdateMonitor.mOplusKeyguardUpdateMonitor.isFingerprintUnlockPossible(KeyguardUpdateMonitor.getCurrentUser()) && FingerSwitchHelper.Companion.getInstance(getContext()).isFingerprintUnlockEnable()) {
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.keyguardUpdateMonitor;
                keyguardUpdateMonitor2.getClass();
                if (keyguardUpdateMonitor2.isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT)) {
                    if (KeyguardUtils.Companion.isSystemFbeMode(this.mView.getContext())) {
                        KgdLogUtil.w(TAG, "switch to biometric? -- isSystemFbeMode");
                        return false;
                    }
                    if (!((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).needVerify()) {
                        return true;
                    }
                    KgdLogUtil.w(TAG, "switch to biometric? -- needVerify");
                    return false;
                }
            }
        }
        KgdLogUtil.w(TAG, "switch to biometric? -- !screenFpUnlockPossible");
        return false;
    }

    public boolean disallowInterceptTouch(MotionEvent motionEvent) {
        OplusKsSwitcher switcher = getSwitcher();
        return switcher != null && switcher.isStateNormal() && ((KeyguardInputView) this.mView).disallowInterceptTouch(motionEvent);
    }

    public final void displayDefaultSecurityMessage(boolean z) throws Resources.NotFoundException {
        if (this.keyguardUpdateMonitor.mGoingToSleep && SmoothTransitionController.Companion.isPanoramicAodEnable(getContext())) {
            KgdLogUtil.w(TAG, "abort message show in panoramic screen off");
            return;
        }
        KeyguardMessageAreaController keyguardMessageAreaController = this.messageAreaController;
        if (keyguardMessageAreaController != null) {
            if (getInitialMessageResId() != 0) {
                OplusExtPromptController oplusExtPromptController = this.mExtAppPromptController;
                promptMsg = oplusExtPromptController != null ? oplusExtPromptController.getPromptMsg(getInitialMessageResId()) : null;
                if (TextUtils.isEmpty(promptMsg)) {
                    promptMsg = this.mView.getResources().getString(getInitialMessageResId());
                }
            }
            keyguardMessageAreaController.setOplusBouncerMessage(2, promptMsg, z);
        }
    }

    public final OplusLockPatternChecker getChecker() {
        return this.checker;
    }

    public int getChildSpecialMessageResId(int i) {
        return 0;
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public Context getContext() {
        return super.getContext();
    }

    public final OplusKsState getCurrentState() {
        OplusKsState state;
        OplusKsSwitcher switcher = getSwitcher();
        return (switcher == null || (state = switcher.getState()) == null) ? OplusKsState.STATE_NORMAL : state;
    }

    public final String getFailMessage(int i) {
        boolean showFamilyOpenTip = ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).getShowFamilyOpenTip();
        boolean showUnderageTip = ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).getShowUnderageTip();
        boolean subDisplayShow = OplusSubDisplayUtils.Companion.getInstance(getContext()).getSubDisplayShow();
        if (showFamilyOpenTip && !subDisplayShow) {
            ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).setShowFamilyOpenTip(false);
            return ((OplusFamilyModeHelper) DependencyEx.sDependency.getDependency(OplusFamilyModeHelper.class)).getKeyguardFamilyOpenMsg(getContext());
        }
        if (!showUnderageTip || subDisplayShow) {
            return this.mView.getResources().getString(i);
        }
        ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).setShowUnderageTip(false);
        return ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).getKeyguardUnderageOpenMsg(getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0181  */
    @Override // com.android.keyguard.KeyguardInputViewController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getInitialMessageResId() {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardInputViewController.getInitialMessageResId():int");
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public KeyguardSecurityCallback getKeyguardSecurityCallback() {
        return super.getKeyguardSecurityCallback();
    }

    public final KeyguardMessageAreaController getMessageAreaController() {
        return this.messageAreaController;
    }

    public final Lazy getStatusBarKeyguardViewManagerLazy() {
        return this.statusBarKeyguardViewManagerLazy;
    }

    public OplusKsSwitchable getSwitchable() {
        return null;
    }

    public final OplusKsSwitcher getSwitcher() {
        return (OplusKsSwitcher) this.switcher$delegate.getValue();
    }

    public final long getUserInputStartTime() {
        return this.userInputStartTime;
    }

    public abstract void handleAttemptLockout(int i, Duration duration, boolean z, boolean z2);

    public final boolean isFaceUnlockPossible() {
        return FaceSwitchHelper.getInstance(getContext()).mFaceUnlockEnable && this.keyguardUpdateMonitor.isFaceEnrolled();
    }

    public boolean needPauseOnViewDetached() {
        return true;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final boolean needsInput() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        if (((com.oplus.systemui.keyguard.underagemode.UnderageModeHelper) com.android.systemui.DependencyEx.sDependency.getDependency(com.oplus.systemui.keyguard.underagemode.UnderageModeHelper.class)).getCurFailUdfps() != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBiometricNoMatch(android.hardware.biometrics.BiometricSourceType r9, long r10) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onBiometricNoMatch(), type="
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = ", deadline="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "OplusKeyguardInputViewController"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r0)
            int[] r0 = com.oplus.keyguard.security.view.OplusKeyguardInputViewController.WhenMappings.$EnumSwitchMapping$0
            int r1 = r9.ordinal()
            r0 = r0[r1]
            r1 = 0
            r3 = 2
            r4 = 0
            r5 = 1
            if (r0 == r5) goto L34
            if (r0 == r3) goto L2f
            goto Le0
        L2f:
            boolean r0 = r8.onFingerDown
            if (r0 != 0) goto L3d
            goto L41
        L34:
            com.android.keyguard.KeyguardUpdateMonitor r0 = r8.keyguardUpdateMonitor
            boolean r0 = r0.isFaceAuthOrDetectionRunning()
            if (r0 != 0) goto L3d
            goto L41
        L3d:
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 == 0) goto Lc2
        L41:
            java.lang.Class<com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper> r0 = com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper.class
            com.android.systemui.DependencyEx r6 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r6.getDependency(r0)
            com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper r0 = (com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper) r0
            android.hardware.biometrics.BiometricSourceType r6 = android.hardware.biometrics.BiometricSourceType.FINGERPRINT
            if (r9 != r6) goto L99
            com.oplus.keyguard.security.anim.OplusKsSwitcher r6 = r8.getSwitcher()
            if (r6 == 0) goto L99
            boolean r6 = r6.isStateBiometric()
            if (r6 != r5) goto L99
            boolean r6 = r0.curFailUdfps
            java.lang.Class<com.oplus.systemui.keyguard.underagemode.UnderageModeHelper> r7 = com.oplus.systemui.keyguard.underagemode.UnderageModeHelper.class
            if (r6 == 0) goto L6d
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r6 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r6.getClass()
            boolean r6 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isSupportUdfps()
            if (r6 == 0) goto L6d
            goto L7b
        L6d:
            com.android.systemui.DependencyEx r6 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r6 = r6.getDependency(r7)
            com.oplus.systemui.keyguard.underagemode.UnderageModeHelper r6 = (com.oplus.systemui.keyguard.underagemode.UnderageModeHelper) r6
            boolean r6 = r6.getCurFailUdfps()
            if (r6 == 0) goto L99
        L7b:
            r0.setCurFailUdfps(r4)
            com.android.systemui.DependencyEx r9 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r9 = r9.getDependency(r7)
            com.oplus.systemui.keyguard.underagemode.UnderageModeHelper r9 = (com.oplus.systemui.keyguard.underagemode.UnderageModeHelper) r9
            r9.setCurFailUdfps(r4)
            com.oplus.keyguard.security.view.OplusKeyguardInputViewController$setTipsMessage$2 r9 = new com.oplus.keyguard.security.view.OplusKeyguardInputViewController$setTipsMessage$2
            r9.<init>(r5)
            r9.this$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r10 = 3000(0xbb8, double:1.482E-320)
            com.oplusos.systemui.common.util.SystemUIThreadUtil.runOnUiThreadDelay(r9, r10)
            return
        L99:
            com.android.systemui.statusbar.OlockStateUtil r0 = com.android.systemui.statusbar.OlockStateUtil.INSTANCE
            boolean r0 = r0.getSafeModeEnable()
            if (r0 != 0) goto Lc2
            com.android.keyguard.KeyguardUpdateMonitor r0 = r8.keyguardUpdateMonitor
            boolean r0 = r0.getIsSecureLockDeviceEnabled()
            if (r0 != 0) goto Lc2
            dagger.Lazy r0 = r8.oplusBiometricAuthControllerLazy
            java.lang.Object r0 = r0.get()
            com.oplus.systemui.biometrics.OplusBiometricAuthController r0 = (com.oplus.systemui.biometrics.OplusBiometricAuthController) r0
            boolean r0 = r0.getPrimaryBouncerShowing()
            if (r0 == 0) goto Lc2
            com.oplus.keyguard.security.anim.OplusKsSwitcher r0 = r8.getSwitcher()
            if (r0 == 0) goto Lc2
            com.oplus.keyguard.security.anim.OplusKsState r6 = com.oplus.keyguard.security.anim.OplusKsState.STATE_NORMAL
            r0.enterState(r6, r5)
        Lc2:
            int r0 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r0 == 0) goto Ld5
            android.hardware.biometrics.BiometricSourceType r0 = android.hardware.biometrics.BiometricSourceType.FACE
            if (r9 != r0) goto Lcb
            r3 = 3
        Lcb:
            java.time.Duration r9 = java.time.Duration.ofMillis(r10)
            r10 = 12
            handleAttemptLockout$default(r8, r3, r9, r10)
            return
        Ld5:
            com.oplus.keyguard.security.anim.OplusKsState r9 = r8.getCurrentState()
            com.oplus.keyguard.security.anim.OplusKsState r10 = com.oplus.keyguard.security.anim.OplusKsState.STATE_NORMAL
            if (r9 != r10) goto Le0
            r8.displayDefaultSecurityMessage(r4)
        Le0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardInputViewController.onBiometricNoMatch(android.hardware.biometrics.BiometricSourceType, long):void");
    }

    public void onClickEvent(MotionEvent motionEvent) {
        getKeyguardSecurityCallback().onCancelClicked();
    }

    public final void onFling(float f, float f2) {
        OplusKsSwitcher switcher;
        if (OlockStateUtil.INSTANCE.getSafeModeEnable()) {
            return;
        }
        if (f2 > 0.0f) {
            if (getSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPin || getSecurityMode() == KeyguardSecurityModel.SecurityMode.SimPuk || getSecurityMode() == KeyguardSecurityModel.SecurityMode.LOCK_DEAD || KeyguardUtils.Companion.isSystemFbeMode(getContext()) || !((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).primaryBouncerNeedsScrimming()) {
                return;
            }
            getKeyguardSecurityCallback().onCancelClicked();
            return;
        }
        if (this.keyguardUpdateMonitor.getIsSecureLockDeviceEnabled()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("isSecureLockDeviceEnabled onFling: velocityY=", f2, "OplusKeyguardInputViewController-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onFling: velocityX=", f, " velocityY=", f2, "OplusKeyguardInputViewController-->"));
        }
        OplusKsSwitcher switcher2 = getSwitcher();
        OplusKsState state = switcher2 != null ? switcher2.getState() : null;
        int i = state == null ? -1 : WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
        if (i != 1) {
            if (i == 2 && (switcher = getSwitcher()) != null) {
                switcher.enterState(OplusKsState.STATE_NORMAL, true);
                return;
            }
            return;
        }
        if (!canSwitchToBiometric()) {
            this.keyguardUpdateMonitor.requestFaceAuth("Face auth due to swipe up on bouncer");
            return;
        }
        OplusKsSwitcher switcher3 = getSwitcher();
        if (switcher3 != null) {
            switcher3.enterState(OplusKsState.STATE_BIOMETRIC, true);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onPause() {
        OplusExtPromptController oplusExtPromptController;
        View view = this.mView;
        OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView = view instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view : null;
        if (oplusKeyguardPinBaseInputView != null) {
            oplusKeyguardPinBaseInputView.cancelPendingFbePasswordDialFadeIn();
        }
        this.mPaused = true;
        if (!this.isDetachToPause && (oplusExtPromptController = this.mExtAppPromptController) != null) {
            oplusExtPromptController.removePromptMsg();
        }
        this.isDetachToPause = false;
        ((OplusKeyguardInputView) this.mView).onPause();
        OplusKsSwitcher switcher = getSwitcher();
        boolean z = switcher != null && switcher.isStateLockout() && this.lockPatternUtils.getLockoutEndTime(KeyguardUpdateMonitor.getCurrentUser()).isPositive();
        OlockStateUtil olockStateUtil = OlockStateUtil.INSTANCE;
        if (olockStateUtil.getSafeModeEnable()) {
            OplusKsSwitcher switcher2 = getSwitcher();
            if (switcher2 != null) {
                switcher2.enterState(OplusKsState.STATE_OLOCK, false);
            }
            olockStateUtil.setNeedShowFingerprint(false);
            return;
        }
        if (z) {
            return;
        }
        OplusKsSwitcher switcher3 = getSwitcher();
        if (switcher3 != null) {
            switcher3.enterState(OplusKsState.STATE_NORMAL, false);
        }
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).updateIsShowFpWhenBouncer(false);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor2;
        super.onViewAttached();
        this.keyguardUpdateMonitor.registerCallback(this.monitorCallback);
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor3 = this.keyguardUpdateMonitor.mFaceAuthInteractor;
        if (deviceEntryFaceAuthInteractor3 != null && !deviceEntryFaceAuthInteractor3.isFaceAuthRunning() && (deviceEntryFaceAuthInteractor = this.keyguardUpdateMonitor.mFaceAuthInteractor) != null && !deviceEntryFaceAuthInteractor.getAuthenticatedValue() && this.keyguardUpdateMonitor.isFaceEnrolled() && FaceSwitchHelper.getInstance(getContext()).mFaceUnlockEnable && (deviceEntryFaceAuthInteractor2 = this.keyguardUpdateMonitor.mFaceAuthInteractor) != null && deviceEntryFaceAuthInteractor2.getAuthenticationStatus() == 1) {
            this.monitorCallback.onBiometricError(1, "", BiometricSourceType.FACE);
        }
        OplusKeyguardInputView oplusKeyguardInputView = (OplusKeyguardInputView) this.mView;
        if (oplusKeyguardInputView != null) {
            OplusKeyguardInputViewController$$ExternalSyntheticLambda0 oplusKeyguardInputViewController$$ExternalSyntheticLambda0 = new OplusKeyguardInputViewController$$ExternalSyntheticLambda0();
            oplusKeyguardInputViewController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            oplusKeyguardInputView.setOnShowPwdClickListener(oplusKeyguardInputViewController$$ExternalSyntheticLambda0);
        }
        OplusKeyguardInputView oplusKeyguardInputView2 = (OplusKeyguardInputView) this.mView;
        Button button = oplusKeyguardInputView2 != null ? (Button) oplusKeyguardInputView2.findViewById(R.id.resetPasswordButton) : null;
        this.resetPassButton = button;
        if (button != null) {
            button.setOnClickListener(this.resetClickListener);
        }
        setResetButtonVisible();
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewDetached() {
        if (needPauseOnViewDetached()) {
            this.isDetachToPause = true;
            onPause();
        }
        this.keyguardUpdateMonitor.removeCallback(this.monitorCallback);
        OplusKsSwitcher switcher = getSwitcher();
        if (switcher != null) {
            switcher.cancelAnimate();
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void reset() throws Resources.NotFoundException {
        displayDefaultSecurityMessage(false);
    }

    public abstract void resetPasswordForBiometricFail(BiometricSourceType biometricSourceType);

    public void resetPasswordInputState() {
    }

    public final void sendInputTotalTimeWhenCheckCredential(long j) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$endTime = j;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public final void setCurrentState(OplusKsState oplusKsState) {
        this.currentState = oplusKsState;
    }

    public final void setExtPromptController(OplusExtPromptController oplusExtPromptController) {
        this.mExtAppPromptController = oplusExtPromptController;
    }

    public void setHasDismissAction(boolean z) {
        this.hasDismissAction = z;
    }

    public final void setMessageAreaController(KeyguardMessageAreaController keyguardMessageAreaController) {
        this.messageAreaController = keyguardMessageAreaController;
    }

    public final void setResetButtonVisible() {
        Class<?> cls;
        Method method;
        int iIntValue;
        this.isSettingResetButtonVisible = true;
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded) {
            Button button = this.resetPassButton;
            if (button != null) {
                button.setVisibility(8);
            }
            this.isSettingResetButtonVisible = false;
            return;
        }
        if (getCurrentState() == OplusKsState.STATE_LOCKOUT) {
            Button button2 = this.resetPassButton;
            if (button2 != null) {
                button2.setVisibility(8);
            }
            this.isSettingResetButtonVisible = false;
            return;
        }
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        if (this.lockPatternUtils.isSecure(currentUser)) {
            try {
                cls = Class.forName("com.oplus.os.OplusLockPatternUtils");
                method = cls.getMethod("getFailedAttempts", Integer.TYPE);
            } catch (Throwable th) {
                Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
                if (thM != null) {
                    OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getFailedAttempts: exception:", thM.getMessage(), TAG);
                }
            }
            if (method == null) {
                KgdLogUtil.w(TAG, "getFailedAttempts: method not found");
            } else {
                Object objInvoke = method.invoke(cls.newInstance(), Integer.valueOf(currentUser));
                Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                if (num != null) {
                    iIntValue = num.intValue();
                    if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().isResetButtonNotCheckFailAttemp && iIntValue < 5) {
                        Button button3 = this.resetPassButton;
                        if (button3 != null) {
                            button3.setVisibility(8);
                        }
                        this.isSettingResetButtonVisible = false;
                        return;
                    }
                    OplusUiOffloadThread companion = OplusUiOffloadThread.Companion.getInstance();
                    RunnableC19832 runnableC19832 = new RunnableC19832(2);
                    runnableC19832.this$0 = this;
                    VarHandle.storeStoreFence();
                    companion.submitOnThreadExecutor(runnableC19832);
                }
                KgdLogUtil.w(TAG, "getFailedAttempts: result is null");
            }
        } else {
            KgdLogUtil.i(TAG, "getFailedAttempts: no pass");
        }
        iIntValue = 0;
        if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).getEx().isResetButtonNotCheckFailAttemp) {
        }
        OplusUiOffloadThread companion2 = OplusUiOffloadThread.Companion.getInstance();
        RunnableC19832 runnableC198322 = new RunnableC19832(2);
        runnableC198322.this$0 = this;
        VarHandle.storeStoreFence();
        companion2.submitOnThreadExecutor(runnableC198322);
    }

    public final void setUserInputStartTime(long j) {
        this.userInputStartTime = j;
    }

    public void showSecureLockDeviceFailedMessage(int i) {
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void startAppearAnimation() throws Resources.NotFoundException {
        OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView;
        OplusKsSwitcher switcher = getSwitcher();
        KgdLogUtil.i(TAG, "startAppearAnimation current state: " + (switcher != null ? switcher.getState() : null));
        KeyguardMessageAreaController keyguardMessageAreaController = this.messageAreaController;
        if (TextUtils.isEmpty(keyguardMessageAreaController != null ? keyguardMessageAreaController.getMessage() : null) && getInitialMessageResId() != 0) {
            displayDefaultSecurityMessage(false);
        }
        if (OplusSubDisplayUtils.Companion.getInstance(getContext()).getSubDisplayShow()) {
            KgdLogUtil.i(TAG, "startAppearAnimation subDisplayShow");
            return;
        }
        if (OlockStateUtil.INSTANCE.getSafeModeEnable()) {
            OplusKsSwitcher switcher2 = getSwitcher();
            if (switcher2 != null) {
                switcher2.startSafeModeAppearAnimator();
                return;
            }
            return;
        }
        OplusKsSwitcher switcher3 = getSwitcher();
        if (switcher3 != null && switcher3.isStateLockout()) {
            KgdLogUtil.i(TAG, "startAppearAnimation lockout state, expand header for message");
            View view = this.mView;
            oplusKeyguardPinBaseInputView = view instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view : null;
            if (oplusKeyguardPinBaseInputView != null) {
                oplusKeyguardPinBaseInputView.showPasswordDialExpandedImmediately();
                return;
            }
            return;
        }
        if (((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).isSystemReboot()) {
            boolean zIsSystemFbeMode = KeyguardUtils.Companion.isSystemFbeMode(getContext());
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("startAppearAnimation system reboot, isFbe=", TAG, zIsSystemFbeMode);
            View view2 = this.mView;
            if (zIsSystemFbeMode) {
                oplusKeyguardPinBaseInputView = view2 instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view2 : null;
                if (oplusKeyguardPinBaseInputView != null) {
                    oplusKeyguardPinBaseInputView.showPasswordDialExpandedWithFadeIn();
                    return;
                }
                return;
            }
            oplusKeyguardPinBaseInputView = view2 instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view2 : null;
            if (oplusKeyguardPinBaseInputView != null) {
                oplusKeyguardPinBaseInputView.playPasswordDialEnterAnim();
                return;
            }
            return;
        }
        if (this.keyguardUpdateMonitor.getIsFaceAuthenticated()) {
            KgdLogUtil.i(TAG, "startAppearAnimation face is authenticated.");
            return;
        }
        if ((this.hasDismissAction || (((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class)).getExtStateEvent().getValue()).getNewState() == 2 && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricUnlockController().getWakeupBouncerImmersive())) && canSwitchToBiometric()) {
            OplusKsSwitcher switcher4 = getSwitcher();
            if (switcher4 != null) {
                switcher4.startAppearAnimatorForBiometric();
            }
            KgdLogUtil.i(TAG, "startAppearAnimation enter STATE_BIOMETRIC");
            return;
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricUnlockController().setWakeupBouncerImmersive(false);
        OplusKsSwitcher switcher5 = getSwitcher();
        if (switcher5 == null || !switcher5.isStateNormal()) {
            return;
        }
        OplusKsSwitcher switcher6 = getSwitcher();
        if (switcher6 != null) {
            switcher6.startAppearAnimator();
        }
        if (this.keyguardUpdateMonitor.isFingerprintAuthenticated()) {
            return;
        }
        View view3 = this.mView;
        oplusKeyguardPinBaseInputView = view3 instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view3 : null;
        if (oplusKeyguardPinBaseInputView != null) {
            oplusKeyguardPinBaseInputView.playPasswordDialEnterAnim();
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void startBouncerRetractAnimation(Runnable runnable) {
        View view = this.mView;
        OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView = view instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view : null;
        if (oplusKeyguardPinBaseInputView != null) {
            oplusKeyguardPinBaseInputView.cancelPendingFbePasswordDialFadeIn();
        }
        OplusKsSwitcher switcher = getSwitcher();
        if (switcher != null) {
            switcher.startBouncerRetractAnimation(runnable);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public boolean startDisappearAnimation(Runnable runnable) {
        OplusKsSwitcher switcher;
        OplusKsSwitcher switcher2;
        View view = this.mView;
        OplusKeyguardPinBaseInputView oplusKeyguardPinBaseInputView = view instanceof OplusKeyguardPinBaseInputView ? (OplusKeyguardPinBaseInputView) view : null;
        if (oplusKeyguardPinBaseInputView != null) {
            oplusKeyguardPinBaseInputView.cancelPendingFbePasswordDialFadeIn();
        }
        if (OplusSubDisplayUtils.Companion.getInstance(getContext()).getSubDisplayShow() || ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).isSystemReboot() || this.keyguardUpdateMonitor.getIsFaceAuthenticated() || this.keyguardUpdateMonitor.isFingerprintAuthenticated() || (((switcher = getSwitcher()) != null && !switcher.isStateNormal()) || (switcher2 = getSwitcher()) == null)) {
            return false;
        }
        switcher2.startDisappearAnimation(runnable);
        return true;
    }
}
