package com.android.systemui.statusbar;

import android.animation.Animator;
import android.app.AlarmManager;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.IBatteryStats;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.TrustGrantFlags;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.settingslib.Utils;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.DejankUtils;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.FaceHelpMessageDeferral;
import com.android.systemui.biometrics.FaceHelpMessageDeferralFactory;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.keyguard.KeyguardIndication;
import com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.keyguard.util.IndicationHelper;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.wakelock.SettableWakeLock;
import com.android.systemui.util.wakelock.WakeLock;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardIndicationController {
    public final AccessibilityManager mAccessibilityManager;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final AuthController mAuthController;
    public AuthenticationFlags mAuthenticationFlags;
    public final DelayableExecutor mBackgroundExecutor;
    public boolean mBatteryDead;
    public boolean mBatteryDefender;
    public final IBatteryStats mBatteryInfo;
    public int mBatteryLevel = -1;
    public boolean mBatteryPresent = true;
    public final Handler mBgHandler;
    public Pair mBiometricErrorMessageToShowOnScreenOn;
    public CharSequence mBiometricMessage;
    public CharSequence mBiometricMessageFollowUp;
    public final BiometricMessageInteractor mBiometricMessageInteractor;
    public BiometricSourceType mBiometricMessageSource;
    public final BouncerMessageInteractor mBouncerMessageInteractor;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public AnonymousClass3 mBroadcastReceiver;
    public int mChargingSpeed;
    public int mChargingStatus;
    public long mChargingTimeRemaining;
    public int mChargingWattage;

    @VisibleForTesting
    final Consumer<Set<Integer>> mCoExAcquisitionMsgIdsToShowCallback;
    public Set mCoExFaceAcquisitionMsgIdsToShow;
    public final Context mContext;
    public final DeviceEntryBiometricSettingsInteractor mDeviceEntryBiometricSettingsInteractor;

    @VisibleForTesting
    final Consumer<AuthenticationFlags> mDeviceEntryBiometricSettingsInteractorCallback;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final DeviceEntryFingerprintAuthInteractor mDeviceEntryFingerprintAuthInteractor;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DockManager mDockManager;
    public boolean mDozing;
    public boolean mDreaming;
    public boolean mEnableBatteryDefender;
    public final DelayableExecutor mExecutor;
    public final FaceHelpMessageDeferral mFaceAcquiredMessageDeferral;
    public boolean mFaceLockedOutThisAuthSession;
    public final FalsingManager mFalsingManager;
    public boolean mForceIsDismissible;
    public final AnonymousClass2 mHandler;
    public final AlarmTimeout mHideBiometricMessageHandler;
    public final AlarmTimeout mHideTransientMessageHandler;
    public boolean mIncompatibleCharger;
    public ViewGroup mIndicationArea;
    public final IndicationHelper mIndicationHelper;
    public boolean mInited;
    public ColorStateList mInitialTextColorState;

    @VisibleForTesting
    final Consumer<Boolean> mIsFingerprintEngagedCallback;

    @VisibleForTesting
    final Consumer<Boolean> mIsPolicyManagerLogoutEnabledCallback;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardLogger mKeyguardLogger;
    public final AnonymousClass5 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LockPatternUtils mLockPatternUtils;
    public KeyguardIndicationTextView mLockScreenIndicationView;
    public boolean mOrganizationOwnedDevice;
    public String mPersistentUnlockMessage;
    public boolean mPowerCharged;
    public boolean mPowerPluggedIn;
    public boolean mPowerPluggedInDock;
    public boolean mPowerPluggedInWired;
    public boolean mPowerPluggedInWireless;

    @VisibleForTesting
    public KeyguardIndicationRotateTextViewController mRotateTextViewController;
    public final ScreenLifecycle mScreenLifecycle;
    public final AnonymousClass1 mScreenObserver;
    public final Lazy mSecureLockDeviceInteractor;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateListener;
    public KeyguardIndicationTextView mTopIndicationView;
    public CharSequence mTransientIndication;
    public CharSequence mTrustAgentErrorMessage;
    public CharSequence mTrustGrantedIndication;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public final UserLogoutInteractor mUserLogoutInteractor;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public boolean mVisible;
    public final SettableWakeLock mWakeLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.KeyguardIndicationController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements ScreenLifecycle.Observer {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            String string;
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mHandler.removeMessages(2);
            if (keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn != null) {
                if (keyguardIndicationController.mFaceLockedOutThisAuthSession) {
                    string = keyguardIndicationController.mContext.getString(keyguardIndicationController.canUnlockWithFingerprint() ? R.string.keyguard_suggest_fingerprint : R.string.keyguard_unlock);
                } else {
                    string = null;
                }
                Pair pair = keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn;
                keyguardIndicationController.showBiometricMessage((CharSequence) pair.first, string, (BiometricSourceType) pair.second, false);
                keyguardIndicationController.mHideBiometricMessageHandler.schedule(2, 2, 4500L);
                keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.KeyguardIndicationController$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mDozing == z) {
                return;
            }
            keyguardIndicationController.mDozing = z;
            if (z) {
                keyguardIndicationController.hideBiometricMessage();
            }
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDreamingChanged(boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mDreaming == z) {
                return;
            }
            keyguardIndicationController.mDreaming = z;
            if (z) {
                keyguardIndicationController.hideBiometricMessage();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.KeyguardIndicationController$5, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass5 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (((KeyguardStateControllerImpl) keyguardIndicationController.mKeyguardStateController).mShowing) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
                return;
            }
            keyguardIndicationController.mKeyguardLogger.log("KeyguardIndication", LogLevel.DEBUG, "clear messages");
            KeyguardIndicationTextView keyguardIndicationTextView = keyguardIndicationController.mTopIndicationView;
            Animator animator = keyguardIndicationTextView.mLastAnimator;
            if (animator != null) {
                animator.cancel();
            }
            keyguardIndicationTextView.mMessage = "";
            keyguardIndicationTextView.setText("");
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = keyguardIndicationController.mRotateTextViewController;
            keyguardIndicationRotateTextViewController.mCurrIndicationType = -1;
            keyguardIndicationRotateTextViewController.mIndicationQueue.clear();
            keyguardIndicationRotateTextViewController.mIndicationMessages.clear();
            KeyguardIndicationTextView keyguardIndicationTextView2 = (KeyguardIndicationTextView) keyguardIndicationRotateTextViewController.mView;
            Animator animator2 = keyguardIndicationTextView2.mLastAnimator;
            if (animator2 != null) {
                animator2.cancel();
            }
            keyguardIndicationTextView2.mMessage = "";
            keyguardIndicationTextView2.setText("");
            keyguardIndicationController.mTrustAgentErrorMessage = null;
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mTrustAgentErrorMessage = null;
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class BaseKeyguardCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType == biometricSourceType2) {
                if (keyguardIndicationController.mBiometricMessageSource == biometricSourceType2 && i == 20) {
                    keyguardIndicationController.hideBiometricMessage();
                    keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = null;
                }
                keyguardIndicationController.mFaceAcquiredMessageDeferral.processFrame(i);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
            if (biometricSourceType == BiometricSourceType.FACE) {
                this.this$0.mFaceAcquiredMessageDeferral.reset();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.hideBiometricMessage();
            if (biometricSourceType == BiometricSourceType.FACE) {
                keyguardIndicationController.mFaceAcquiredMessageDeferral.reset();
                if (keyguardIndicationController.mKeyguardBypassController.canBypass()) {
                    return;
                }
                keyguardIndicationController.showActionToUnlock();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            IndicationHelper indicationHelper = keyguardIndicationController.mIndicationHelper;
            KeyguardLogger keyguardLogger = keyguardIndicationController.mKeyguardLogger;
            FaceHelpMessageDeferral faceHelpMessageDeferral = keyguardIndicationController.mFaceAcquiredMessageDeferral;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType != biometricSourceType2) {
                BiometricSourceType biometricSourceType3 = BiometricSourceType.FINGERPRINT;
                if (biometricSourceType == biometricSourceType3) {
                    if (indicationHelper.shouldSuppressErrorMsg(biometricSourceType3, i)) {
                        keyguardLogger.logBiometricMessage("KIC suppressingFingerprintError", Integer.valueOf(i), str);
                        return;
                    } else {
                        keyguardIndicationController.showErrorMessageNowOrLater(str, null, biometricSourceType3);
                        return;
                    }
                }
                return;
            }
            CharSequence deferredMessage = faceHelpMessageDeferral.getDeferredMessage();
            faceHelpMessageDeferral.reset();
            if (indicationHelper.shouldSuppressErrorMsg(biometricSourceType2, i)) {
                keyguardLogger.logBiometricMessage("KIC suppressingFaceError", Integer.valueOf(i), str);
                return;
            }
            int i2 = R.string.keyguard_unlock;
            if (i == 3) {
                keyguardLogger.logBiometricMessage("deferred message after face auth timeout", null, String.valueOf(deferredMessage));
                if (keyguardIndicationController.canUnlockWithFingerprint()) {
                    if (deferredMessage == null || keyguardIndicationController.mStatusBarKeyguardViewManager.isBouncerShowing()) {
                        keyguardLogger.logBiometricMessage("skip showing FACE_ERROR_TIMEOUT due to co-ex logic");
                        return;
                    } else {
                        keyguardIndicationController.showBiometricMessage(deferredMessage, keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint), biometricSourceType2, false);
                        return;
                    }
                }
                if (deferredMessage == null) {
                    keyguardIndicationController.showActionToUnlock();
                    return;
                } else {
                    keyguardIndicationController.mBouncerMessageInteractor.setFaceAcquisitionMessage(deferredMessage.toString());
                    keyguardIndicationController.showBiometricMessage(deferredMessage, keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), biometricSourceType2, false);
                    return;
                }
            }
            if (i != 7 && i != 9) {
                keyguardIndicationController.showErrorMessageNowOrLater(str, null, biometricSourceType2);
                return;
            }
            if (keyguardIndicationController.canUnlockWithFingerprint()) {
                i2 = R.string.keyguard_suggest_fingerprint;
            }
            String string = keyguardIndicationController.mContext.getString(i2);
            if (!keyguardIndicationController.mFaceLockedOutThisAuthSession) {
                keyguardIndicationController.mFaceLockedOutThisAuthSession = true;
                keyguardIndicationController.showErrorMessageNowOrLater(str, string, biometricSourceType2);
            } else {
                UdfpsController udfpsController = keyguardIndicationController.mAuthController.mUdfpsController;
                if (udfpsController != null ? udfpsController.mOnFingerDown : false) {
                    return;
                }
                keyguardIndicationController.showErrorMessageNowOrLater(keyguardIndicationController.mContext.getString(R.string.keyguard_face_unlock_unavailable), string, biometricSourceType2);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
            Set set;
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            AnonymousClass2 anonymousClass2 = keyguardIndicationController.mHandler;
            BouncerMessageInteractor bouncerMessageInteractor = keyguardIndicationController.mBouncerMessageInteractor;
            KeyguardLogger keyguardLogger = keyguardIndicationController.mKeyguardLogger;
            FaceHelpMessageDeferral faceHelpMessageDeferral = keyguardIndicationController.mFaceAcquiredMessageDeferral;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardIndicationController.mKeyguardUpdateMonitor;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType == biometricSourceType2) {
                faceHelpMessageDeferral.updateMessage(i, str);
                if (faceHelpMessageDeferral.shouldDefer(i)) {
                    return;
                }
            }
            boolean z = biometricSourceType == biometricSourceType2 && i == -3;
            if (keyguardUpdateMonitor.isUnlockingWithBiometricAllowed() || z) {
                boolean z2 = (biometricSourceType != biometricSourceType2 || i == -2 || i == -3) ? false : true;
                boolean z3 = biometricSourceType == biometricSourceType2 && i == -2;
                if (z3 && keyguardIndicationController.mFaceLockedOutThisAuthSession) {
                    keyguardLogger.logBiometricMessage("skipped showing faceAuthFailed message due to lockout", Integer.valueOf(i), str);
                    return;
                }
                BiometricSourceType biometricSourceType3 = BiometricSourceType.FINGERPRINT;
                boolean z4 = biometricSourceType == biometricSourceType3 && i == -1;
                boolean zCanUnlockWithFingerprint = keyguardIndicationController.canUnlockWithFingerprint();
                boolean z5 = z2 && zCanUnlockWithFingerprint;
                if (z5 && (set = keyguardIndicationController.mCoExFaceAcquisitionMsgIdsToShow) != null && !set.contains(Integer.valueOf(i))) {
                    keyguardLogger.logBiometricMessage("skipped showing help message due to co-ex logic", Integer.valueOf(i), str);
                    return;
                }
                if (keyguardIndicationController.mStatusBarKeyguardViewManager.isBouncerShowing()) {
                    if (biometricSourceType == biometricSourceType3 && !z4) {
                        bouncerMessageInteractor.setFingerprintAcquisitionMessage(str);
                    } else if (z2) {
                        bouncerMessageInteractor.setFaceAcquisitionMessage(str);
                    }
                    keyguardIndicationController.mStatusBarKeyguardViewManager.setKeyguardMessage(str, keyguardIndicationController.getInitialTextColorState());
                    return;
                }
                if (keyguardIndicationController.mScreenLifecycle.getScreenState() != 2) {
                    if (z3) {
                        anonymousClass2.sendMessageDelayed(anonymousClass2.obtainMessage(1), 1300L);
                        return;
                    } else {
                        keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = new Pair(str, biometricSourceType);
                        anonymousClass2.sendMessageDelayed(anonymousClass2.obtainMessage(2), 1000L);
                        return;
                    }
                }
                if (z5 && i == 3) {
                    keyguardIndicationController.showBiometricMessage(str, keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint), biometricSourceType, false);
                    return;
                }
                if (z3 && zCanUnlockWithFingerprint) {
                    keyguardIndicationController.showBiometricMessage(keyguardIndicationController.mContext.getString(R.string.keyguard_face_failed), keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint), biometricSourceType, false);
                    return;
                }
                if (z4 && keyguardUpdateMonitor.isCurrentUserUnlockedWithFace()) {
                    keyguardIndicationController.showBiometricMessage(keyguardIndicationController.mContext.getString(R.string.keyguard_face_successful_unlock), keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), null, true);
                    return;
                }
                if (z4 && keyguardUpdateMonitor.getUserHasTrust(keyguardIndicationController.getCurrentUser())) {
                    keyguardIndicationController.showBiometricMessage(keyguardIndicationController.getTrustGrantedIndication(), keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), null, true);
                } else if (!z) {
                    keyguardIndicationController.showBiometricMessage(str, null, biometricSourceType, false);
                } else {
                    Context context = keyguardIndicationController.mContext;
                    keyguardIndicationController.showBiometricMessage(str, zCanUnlockWithFingerprint ? context.getString(R.string.keyguard_suggest_fingerprint) : context.getString(R.string.keyguard_unlock), biometricSourceType, false);
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
            if (z || biometricSourceType != BiometricSourceType.FACE) {
                return;
            }
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.showTrustAgentErrorMessage(keyguardIndicationController.mTrustAgentErrorMessage);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onForceIsDismissibleChanged(boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mForceIsDismissible = z;
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardIndicationController.mKeyguardUpdateMonitor;
            if (biometricSourceType == BiometricSourceType.FACE && !keyguardUpdateMonitor.isFaceLockedOut()) {
                keyguardIndicationController.mFaceLockedOutThisAuthSession = false;
            } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
                keyguardIndicationController.setPersistentUnlockMessage(keyguardUpdateMonitor.isFingerprintLockedOut() ? keyguardIndicationController.mContext.getString(R.string.keyguard_unlock) : "");
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshBatteryInfo(BatteryStatus batteryStatus) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            int i = batteryStatus.status;
            int i2 = batteryStatus.plugged;
            boolean z = false;
            final boolean z2 = i == 2 || batteryStatus.isCharged();
            final boolean z3 = keyguardIndicationController.mPowerPluggedIn;
            keyguardIndicationController.mPowerPluggedInWired = (i2 == 1 || i2 == 2) && z2;
            keyguardIndicationController.mPowerPluggedInWireless = i2 == 4 && z2;
            keyguardIndicationController.mPowerPluggedInDock = i2 == 8 && z2;
            keyguardIndicationController.mPowerPluggedIn = batteryStatus.isPluggedIn() && z2;
            keyguardIndicationController.mPowerCharged = batteryStatus.isCharged();
            keyguardIndicationController.mChargingWattage = batteryStatus.maxChargingWattage;
            keyguardIndicationController.mChargingSpeed = batteryStatus.getChargingSpeed(keyguardIndicationController.mContext);
            int i3 = batteryStatus.chargingStatus;
            keyguardIndicationController.mChargingStatus = i3;
            keyguardIndicationController.mBatteryLevel = batteryStatus.level;
            keyguardIndicationController.mBatteryPresent = batteryStatus.present;
            boolean z4 = i3 == 4;
            keyguardIndicationController.mBatteryDefender = z4;
            keyguardIndicationController.mBatteryDead = batteryStatus.health == 4;
            if (z4 && batteryStatus.isPluggedIn()) {
                z = true;
            }
            keyguardIndicationController.mEnableBatteryDefender = z;
            keyguardIndicationController.mIncompatibleCharger = ((Boolean) batteryStatus.incompatibleCharger.orElse(Boolean.FALSE)).booleanValue();
            keyguardIndicationController.mBgHandler.post(new Runnable() { // from class: com.android.systemui.statusbar.KeyguardIndicationController.BaseKeyguardCallback.1

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.android.systemui.statusbar.KeyguardIndicationController$BaseKeyguardCallback$1$1, reason: invalid class name and collision with other inner class name */
                public final class RunnableC04431 implements Runnable {
                    public /* synthetic */ AnonymousClass1 this$2;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1 anonymousClass1 = this.this$2;
                        KeyguardIndicationController keyguardIndicationController = BaseKeyguardCallback.this.this$0;
                        keyguardIndicationController.mKeyguardLogger.logRefreshBatteryInfo(keyguardIndicationController.mBatteryLevel, z2, keyguardIndicationController.mPowerPluggedIn, keyguardIndicationController.mBatteryDefender);
                        AnonymousClass1 anonymousClass12 = this.this$2;
                        KeyguardIndicationController keyguardIndicationController2 = BaseKeyguardCallback.this.this$0;
                        keyguardIndicationController2.updateDeviceEntryIndication(!z3 && keyguardIndicationController2.mPowerPluggedInWired);
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        KeyguardIndicationController keyguardIndicationController2 = BaseKeyguardCallback.this.this$0;
                        keyguardIndicationController2.mChargingTimeRemaining = keyguardIndicationController2.mPowerPluggedIn ? keyguardIndicationController2.mBatteryInfo.computeChargeTimeRemaining() : -1L;
                    } catch (RemoteException e) {
                        BaseKeyguardCallback.this.this$0.mKeyguardLogger.log("KeyguardIndication", LogLevel.ERROR, "Error calling IBatteryStats", (Throwable) e);
                        BaseKeyguardCallback.this.this$0.mChargingTimeRemaining = -1L;
                    }
                    AnonymousClass2 anonymousClass2 = BaseKeyguardCallback.this.this$0.mHandler;
                    RunnableC04431 runnableC04431 = new RunnableC04431();
                    runnableC04431.this$2 = this;
                    VarHandle.storeStoreFence();
                    anonymousClass2.post(runnableC04431);
                }
            });
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRequireUnlockForNfc() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            AlarmTimeout alarmTimeout = keyguardIndicationController.mHideTransientMessageHandler;
            String string = keyguardIndicationController.mContext.getString(R.string.require_unlock_for_nfc);
            if (!keyguardIndicationController.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
                keyguardIndicationController.mTransientIndication = string;
                alarmTimeout.schedule(2, 2, 4500L);
                keyguardIndicationController.updateTransient();
            }
            alarmTimeout.schedule(2, 2, 4500L);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mVisible) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustAgentErrorMessage(CharSequence charSequence) {
            this.this$0.showTrustAgentErrorMessage(charSequence);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustChanged(int i) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (KeyguardIndicationController.m6700$$Nest$misCurrentUser(keyguardIndicationController, i)) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mTrustGrantedIndication = str;
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mVisible) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mVisible) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$cSBiUbzIkKt7HlVCslOg7m2DSO4(KeyguardIndicationController keyguardIndicationController) {
        CharSequence disclosureText = keyguardIndicationController.getDisclosureText(keyguardIndicationController.getOrganizationOwnedDeviceOrganizationName());
        DelayableExecutor delayableExecutor = keyguardIndicationController.mExecutor;
        KeyguardIndicationController$$ExternalSyntheticLambda13 keyguardIndicationController$$ExternalSyntheticLambda13 = new KeyguardIndicationController$$ExternalSyntheticLambda13(0);
        keyguardIndicationController$$ExternalSyntheticLambda13.f$0 = keyguardIndicationController;
        keyguardIndicationController$$ExternalSyntheticLambda13.f$1 = disclosureText;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(keyguardIndicationController$$ExternalSyntheticLambda13);
    }

    public static /* synthetic */ void $r8$lambda$kY_OJMg0P0YPe8jtRliPLFlWn_w(KeyguardIndicationController keyguardIndicationController) {
        String deviceOwnerInfo = keyguardIndicationController.mLockPatternUtils.getDeviceOwnerInfo();
        if (deviceOwnerInfo == null && keyguardIndicationController.mLockPatternUtils.isOwnerInfoEnabled(keyguardIndicationController.getCurrentUser())) {
            deviceOwnerInfo = keyguardIndicationController.mLockPatternUtils.getOwnerInfo(keyguardIndicationController.getCurrentUser());
        }
        DelayableExecutor delayableExecutor = keyguardIndicationController.mExecutor;
        KeyguardIndicationController$$ExternalSyntheticLambda13 keyguardIndicationController$$ExternalSyntheticLambda13 = new KeyguardIndicationController$$ExternalSyntheticLambda13(1);
        keyguardIndicationController$$ExternalSyntheticLambda13.f$0 = keyguardIndicationController;
        keyguardIndicationController$$ExternalSyntheticLambda13.f$1 = deviceOwnerInfo;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(keyguardIndicationController$$ExternalSyntheticLambda13);
    }

    /* renamed from: -$$Nest$misCurrentUser, reason: not valid java name */
    public static boolean m6700$$Nest$misCurrentUser(KeyguardIndicationController keyguardIndicationController, int i) {
        return keyguardIndicationController.getCurrentUser() == i;
    }

    /* JADX WARN: Type inference failed for: r7v24, types: [android.os.Handler, com.android.systemui.statusbar.KeyguardIndicationController$2] */
    public KeyguardIndicationController(Context context, Looper looper, WakeLock.Builder builder, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, DockManager dockManager, BroadcastDispatcher broadcastDispatcher, DevicePolicyManager devicePolicyManager, IBatteryStats iBatteryStats, UserManager userManager, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, FalsingManager falsingManager, AuthController authController, LockPatternUtils lockPatternUtils, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle, KeyguardBypassController keyguardBypassController, AccessibilityManager accessibilityManager, FaceHelpMessageDeferralFactory faceHelpMessageDeferralFactory, KeyguardLogger keyguardLogger, AlternateBouncerInteractor alternateBouncerInteractor, BouncerInteractor bouncerInteractor, AlarmManager alarmManager, UserTracker userTracker, BouncerMessageInteractor bouncerMessageInteractor, IndicationHelper indicationHelper, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, KeyguardInteractor keyguardInteractor, BiometricMessageInteractor biometricMessageInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, UserLogoutInteractor userLogoutInteractor, Lazy lazy) {
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda0 = new KeyguardIndicationController$$ExternalSyntheticLambda0(0);
        keyguardIndicationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCoExAcquisitionMsgIdsToShowCallback = keyguardIndicationController$$ExternalSyntheticLambda0;
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda02 = new KeyguardIndicationController$$ExternalSyntheticLambda0(1);
        keyguardIndicationController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsFingerprintEngagedCallback = keyguardIndicationController$$ExternalSyntheticLambda02;
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda03 = new KeyguardIndicationController$$ExternalSyntheticLambda0(2);
        keyguardIndicationController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsPolicyManagerLogoutEnabledCallback = keyguardIndicationController$$ExternalSyntheticLambda03;
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda04 = new KeyguardIndicationController$$ExternalSyntheticLambda0(3);
        keyguardIndicationController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceEntryBiometricSettingsInteractorCallback = keyguardIndicationController$$ExternalSyntheticLambda04;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass5;
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mKeyguardStateController = keyguardStateController;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mDockManager = dockManager;
        this.mWakeLock = new SettableWakeLock(builder.setTag("Doze:KeyguardIndication").build(), "KeyguardIndication");
        this.mBatteryInfo = iBatteryStats;
        this.mUserManager = userManager;
        this.mExecutor = delayableExecutor;
        this.mBackgroundExecutor = delayableExecutor2;
        this.mLockPatternUtils = lockPatternUtils;
        this.mAuthController = authController;
        this.mFalsingManager = falsingManager;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mAccessibilityManager = accessibilityManager;
        this.mScreenLifecycle = screenLifecycle;
        this.mKeyguardLogger = keyguardLogger;
        screenLifecycle.mObservers.add(anonymousClass1);
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mUserTracker = userTracker;
        this.mBouncerMessageInteractor = bouncerMessageInteractor;
        this.mIndicationHelper = indicationHelper;
        this.mDeviceEntryBiometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.mBiometricMessageInteractor = biometricMessageInteractor;
        this.mDeviceEntryFingerprintAuthInteractor = deviceEntryFingerprintAuthInteractor;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.mUserLogoutInteractor = userLogoutInteractor;
        this.mSecureLockDeviceInteractor = lazy;
        this.mFaceAcquiredMessageDeferral = faceHelpMessageDeferralFactory.create();
        ?? r7 = new Handler(looper) { // from class: com.android.systemui.statusbar.KeyguardIndicationController.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                KeyguardIndicationController keyguardIndicationController = KeyguardIndicationController.this;
                if (i == 1) {
                    keyguardIndicationController.showActionToUnlock();
                } else if (i == 2) {
                    keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = null;
                }
            }
        };
        this.mHandler = r7;
        HandlerThread handlerThread = new HandlerThread("keyguardController.background");
        handlerThread.start();
        this.mBgHandler = new Handler(handlerThread.getLooper());
        KeyguardIndicationController$$ExternalSyntheticLambda4 keyguardIndicationController$$ExternalSyntheticLambda4 = new KeyguardIndicationController$$ExternalSyntheticLambda4(0);
        keyguardIndicationController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideTransientMessageHandler = new AlarmTimeout(alarmManager, keyguardIndicationController$$ExternalSyntheticLambda4, "KeyguardIndication", r7);
        KeyguardIndicationController$$ExternalSyntheticLambda4 keyguardIndicationController$$ExternalSyntheticLambda42 = new KeyguardIndicationController$$ExternalSyntheticLambda4(1);
        keyguardIndicationController$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideBiometricMessageHandler = new AlarmTimeout(alarmManager, keyguardIndicationController$$ExternalSyntheticLambda42, "KeyguardIndication", r7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentUser() {
        return this.mUserTracker.getUserId();
    }

    private CharSequence getOrganizationOwnedDeviceOrganizationName() {
        boolean zIsDeviceManaged = this.mDevicePolicyManager.isDeviceManaged();
        DevicePolicyManager devicePolicyManager = this.mDevicePolicyManager;
        if (zIsDeviceManaged) {
            return devicePolicyManager.getDeviceOwnerOrganizationName();
        }
        if (devicePolicyManager.isOrganizationOwnedDeviceWithManagedProfile()) {
            return getWorkProfileOrganizationName();
        }
        return null;
    }

    private String getTrustManagedIndication() {
        return null;
    }

    private CharSequence getWorkProfileOrganizationName() {
        int i;
        Iterator it = this.mUserManager.getProfiles(UserHandle.myUserId()).iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -10000;
                break;
            }
            UserInfo userInfo = (UserInfo) it.next();
            if (userInfo.isManagedProfile()) {
                i = userInfo.id;
                break;
            }
        }
        if (i == -10000) {
            return null;
        }
        return this.mDevicePolicyManager.getOrganizationNameForUser(i);
    }

    @Deprecated
    private void setIndicationTextColor(ColorStateList colorStateList) {
        this.mInitialTextColorState = colorStateList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPersistentUnlockMessage(String str) {
        this.mPersistentUnlockMessage = str;
        updateDeviceEntryIndication(false);
    }

    public final boolean canUnlockWithFingerprint() {
        int currentUser = getCurrentUser();
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (!keyguardUpdateMonitor.isUnlockWithFingerprintPossible(currentUser)) {
            return false;
        }
        keyguardUpdateMonitor.getClass();
        return keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String computePowerChargingStringIndication() {
        /*
            r8 = this;
            boolean r0 = r8.mPowerCharged
            if (r0 == 0) goto L12
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131953784(0x7f130878, float:1.9544049E38)
            java.lang.String r8 = r8.getString(r0)
            return r8
        L12:
            java.text.NumberFormat r0 = java.text.NumberFormat.getPercentInstance()
            int r1 = r8.mBatteryLevel
            float r1 = (float) r1
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r2
            double r1 = (double) r1
            java.lang.String r0 = r0.format(r1)
            boolean r1 = r8.mBatteryDead
            r2 = 2131953895(0x7f1308e7, float:1.9544274E38)
            if (r1 == 0) goto L37
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r8 = r8.getString(r2, r0)
            return r8
        L37:
            long r3 = r8.mChargingTimeRemaining
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L41
            r1 = 1
            goto L42
        L41:
            r1 = 0
        L42:
            boolean r5 = r8.mPowerPluggedInWired
            r6 = 2131953845(0x7f1308b5, float:1.9544172E38)
            if (r5 == 0) goto L68
            int r5 = r8.mChargingSpeed
            if (r5 == 0) goto L5e
            r7 = 2
            if (r5 == r7) goto L54
            if (r1 == 0) goto L87
        L52:
            r2 = r6
            goto L87
        L54:
            if (r1 == 0) goto L5a
            r2 = 2131953847(0x7f1308b7, float:1.9544177E38)
            goto L87
        L5a:
            r2 = 2131953896(0x7f1308e8, float:1.9544276E38)
            goto L87
        L5e:
            if (r1 == 0) goto L64
            r2 = 2131953848(0x7f1308b8, float:1.9544179E38)
            goto L87
        L64:
            r2 = 2131953898(0x7f1308ea, float:1.954428E38)
            goto L87
        L68:
            boolean r5 = r8.mPowerPluggedInWireless
            if (r5 == 0) goto L76
            if (r1 == 0) goto L72
            r2 = 2131953849(0x7f1308b9, float:1.954418E38)
            goto L87
        L72:
            r2 = 2131953901(0x7f1308ed, float:1.9544286E38)
            goto L87
        L76:
            boolean r5 = r8.mPowerPluggedInDock
            if (r5 == 0) goto L84
            if (r1 == 0) goto L80
            r2 = 2131953846(0x7f1308b6, float:1.9544175E38)
            goto L87
        L80:
            r2 = 2131953899(0x7f1308eb, float:1.9544282E38)
            goto L87
        L84:
            if (r1 == 0) goto L87
            goto L52
        L87:
            android.content.Context r5 = r8.mContext
            if (r1 == 0) goto L9e
            java.lang.String r1 = android.text.format.Formatter.formatShortElapsedTimeRoundingUpToMinutes(r5, r3)
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            java.lang.String r8 = r8.getString(r2, r0)
            return r8
        L9e:
            android.content.res.Resources r8 = r5.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r8 = r8.getString(r2, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.KeyguardIndicationController.computePowerChargingStringIndication():java.lang.String");
    }

    public final String computePowerIndication() {
        if (this.mBatteryDefender) {
            return this.mContext.getResources().getString(R.string.keyguard_plugged_in_charging_limited, NumberFormat.getPercentInstance().format(this.mBatteryLevel / 100.0f));
        }
        if (!this.mPowerPluggedIn || !this.mIncompatibleCharger) {
            return computePowerChargingStringIndication();
        }
        return this.mContext.getResources().getString(R.string.keyguard_plugged_in_incompatible_charger, NumberFormat.getPercentInstance().format(this.mBatteryLevel / 100.0f));
    }

    public CharSequence getDisclosureInfo() {
        if (this.mOrganizationOwnedDevice) {
            return getDisclosureText(getOrganizationOwnedDeviceOrganizationName());
        }
        return null;
    }

    public final CharSequence getDisclosureText(CharSequence charSequence) {
        Resources resources = this.mContext.getResources();
        DevicePolicyManager devicePolicyManager = this.mDevicePolicyManager;
        if (charSequence == null) {
            DevicePolicyResourcesManager resources2 = devicePolicyManager.getResources();
            KeyguardIndicationController$$ExternalSyntheticLambda6 keyguardIndicationController$$ExternalSyntheticLambda6 = new KeyguardIndicationController$$ExternalSyntheticLambda6(0);
            keyguardIndicationController$$ExternalSyntheticLambda6.f$0 = resources;
            VarHandle.storeStoreFence();
            return resources2.getString("SystemUi.KEYGUARD_MANAGEMENT_DISCLOSURE", keyguardIndicationController$$ExternalSyntheticLambda6);
        }
        if (devicePolicyManager.isFinancedDevice()) {
            return resources.getString(R.string.do_financed_disclosure_with_name, charSequence);
        }
        DevicePolicyResourcesManager resources3 = this.mDevicePolicyManager.getResources();
        KeyguardIndicationController$$ExternalSyntheticLambda7 keyguardIndicationController$$ExternalSyntheticLambda7 = new KeyguardIndicationController$$ExternalSyntheticLambda7();
        keyguardIndicationController$$ExternalSyntheticLambda7.f$0 = resources;
        keyguardIndicationController$$ExternalSyntheticLambda7.f$1 = charSequence;
        VarHandle.storeStoreFence();
        return resources3.getString("SystemUi.KEYGUARD_NAMED_MANAGEMENT_DISCLOSURE", keyguardIndicationController$$ExternalSyntheticLambda7, charSequence);
    }

    public ViewGroup getIndicationArea() {
        return this.mIndicationArea;
    }

    public ColorStateList getInitialTextColorState() {
        return this.mInitialTextColorState;
    }

    public KeyguardUpdateMonitorCallback getKeyguardCallback() {
        if (this.mUpdateMonitorCallback == null) {
            BaseKeyguardCallback baseKeyguardCallback = new BaseKeyguardCallback();
            baseKeyguardCallback.this$0 = this;
            VarHandle.storeStoreFence();
            this.mUpdateMonitorCallback = baseKeyguardCallback;
        }
        return this.mUpdateMonitorCallback;
    }

    public String getPowerChargingString() {
        return computePowerChargingStringIndication();
    }

    @VisibleForTesting
    public String getTrustGrantedIndication() {
        CharSequence charSequence = this.mTrustGrantedIndication;
        return charSequence == null ? this.mContext.getString(R.string.keyguard_indication_trust_unlocked) : ((String) charSequence).toString();
    }

    public final void hideBiometricMessage() {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        if (this.mBiometricMessage == null && this.mBiometricMessageFollowUp == null) {
            return;
        }
        this.mBiometricMessage = null;
        this.mBiometricMessageFollowUp = null;
        this.mBiometricMessageSource = null;
        this.mHideBiometricMessageHandler.cancel();
        updateBiometricMessage();
    }

    public final void hideTransientIndication() {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock() || this.mTransientIndication == null) {
            return;
        }
        this.mTransientIndication = null;
        this.mHideTransientMessageHandler.cancel();
        updateTransient();
    }

    public final void init() {
        if (this.mInited) {
            return;
        }
        this.mInited = true;
        this.mDockManager.getClass();
        this.mKeyguardUpdateMonitor.registerCallback(getKeyguardCallback());
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        AnonymousClass4 anonymousClass4 = this.mStatusBarStateListener;
        statusBarStateController.addCallback(anonymousClass4);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) this.mKeyguardStateCallback);
        anonymousClass4.onDozingChanged(statusBarStateController.isDozing());
        anonymousClass4.onDreamingChanged(statusBarStateController.isDreaming());
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [com.android.systemui.statusbar.KeyguardIndicationController$3] */
    public void setIndicationArea(ViewGroup viewGroup) {
        this.mIndicationArea = viewGroup;
        this.mTopIndicationView = (KeyguardIndicationTextView) viewGroup.findViewById(R.id.keyguard_indication_text);
        this.mLockScreenIndicationView = (KeyguardIndicationTextView) viewGroup.findViewById(R.id.keyguard_indication_text_bottom);
        this.mInitialTextColorState = ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, this.mContext));
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.mRotateTextViewController;
        if (keyguardIndicationRotateTextViewController != null) {
            keyguardIndicationRotateTextViewController.destroy();
        }
        KeyguardIndicationTextView keyguardIndicationTextView = this.mLockScreenIndicationView;
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController2 = new KeyguardIndicationRotateTextViewController(keyguardIndicationTextView);
        keyguardIndicationRotateTextViewController2.mIndicationMessages = new HashMap();
        keyguardIndicationRotateTextViewController2.mIndicationQueue = new ArrayList();
        keyguardIndicationRotateTextViewController2.mCurrIndicationType = -1;
        KeyguardIndicationRotateTextViewController.AnonymousClass1 anonymousClass1 = new KeyguardIndicationRotateTextViewController.AnonymousClass1();
        anonymousClass1.this$0 = keyguardIndicationRotateTextViewController2;
        VarHandle.storeStoreFence();
        keyguardIndicationRotateTextViewController2.mStatusBarStateListener = anonymousClass1;
        keyguardIndicationRotateTextViewController2.mMaxAlpha = keyguardIndicationTextView.getAlpha();
        keyguardIndicationRotateTextViewController2.mExecutor = this.mExecutor;
        keyguardIndicationRotateTextViewController2.mInitialTextColorState = keyguardIndicationTextView.getTextColors();
        keyguardIndicationRotateTextViewController2.mStatusBarStateController = this.mStatusBarStateController;
        keyguardIndicationRotateTextViewController2.mLogger = this.mKeyguardLogger;
        keyguardIndicationRotateTextViewController2.init();
        VarHandle.storeStoreFence();
        this.mRotateTextViewController = keyguardIndicationRotateTextViewController2;
        updateDeviceEntryIndication(false);
        updateOrganizedOwnedDevice();
        if (this.mBroadcastReceiver == null) {
            this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.KeyguardIndicationController.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    KeyguardIndicationController.this.updateOrganizedOwnedDevice();
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
            intentFilter.addAction("android.intent.action.USER_REMOVED");
            this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter);
        }
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mBiometricMessageInteractor.getCoExFaceAcquisitionMsgIdsToShow(), this.mCoExAcquisitionMsgIdsToShowCallback);
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mDeviceEntryFingerprintAuthInteractor.isEngaged(), this.mIsFingerprintEngagedCallback);
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mUserLogoutInteractor.isPolicyManagerLogoutEnabled(), this.mIsPolicyManagerLogoutEnabledCallback);
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mDeviceEntryBiometricSettingsInteractor.getAuthenticationFlags(), this.mDeviceEntryBiometricSettingsInteractorCallback);
    }

    @VisibleForTesting
    public void setPowerPluggedIn(boolean z) {
        this.mPowerPluggedIn = z;
    }

    public void setStatusBarKeyguardViewManager(StatusBarKeyguardViewManager statusBarKeyguardViewManager) {
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
    }

    public void setVisible(boolean z) {
        this.mVisible = z;
        this.mIndicationArea.setVisibility(z ? 0 : 8);
        if (!z) {
            hideTransientIndication();
            return;
        }
        if (!this.mHideTransientMessageHandler.mScheduled) {
            hideTransientIndication();
        }
        updateDeviceEntryIndication(false);
    }

    public final void showActionToUnlock() {
        boolean z = this.mDozing;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (!z || keyguardUpdateMonitor.getUserCanSkipBouncer(getCurrentUser())) {
            if (this.mStatusBarKeyguardViewManager.isBouncerShowing()) {
                if (this.mAlternateBouncerInteractor.isVisibleState() || !keyguardUpdateMonitor.isFaceEnabledAndEnrolled() || keyguardUpdateMonitor.getIsFaceAuthenticated()) {
                    return;
                }
                this.mStatusBarKeyguardViewManager.setKeyguardMessage((this.mAccessibilityManager.isEnabled() || this.mAccessibilityManager.isTouchExplorationEnabled()) ? this.mContext.getString(R.string.accesssibility_keyguard_retry) : this.mContext.getString(R.string.keyguard_retry), getInitialTextColorState());
                return;
            }
            if (!keyguardUpdateMonitor.getUserCanSkipBouncer(getCurrentUser())) {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_unlock), null, null, false);
                return;
            }
            boolean isFaceAuthenticated = keyguardUpdateMonitor.getIsFaceAuthenticated();
            boolean zIsUdfpsSupported = keyguardUpdateMonitor.mAuthController.isUdfpsSupported();
            boolean z2 = this.mAccessibilityManager.isEnabled() || this.mAccessibilityManager.isTouchExplorationEnabled();
            if (zIsUdfpsSupported && isFaceAuthenticated) {
                Context context = this.mContext;
                if (z2) {
                    showBiometricMessage(context.getString(R.string.keyguard_face_successful_unlock), this.mContext.getString(R.string.keyguard_unlock), BiometricSourceType.FACE, true);
                    return;
                } else {
                    showBiometricMessage(context.getString(R.string.keyguard_face_successful_unlock), this.mContext.getString(R.string.keyguard_unlock_press), BiometricSourceType.FACE, true);
                    return;
                }
            }
            if (isFaceAuthenticated) {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_face_successful_unlock), this.mContext.getString(R.string.keyguard_unlock), BiometricSourceType.FACE, true);
                return;
            }
            Context context2 = this.mContext;
            if (!zIsUdfpsSupported) {
                showBiometricMessage(context2.getString(R.string.keyguard_unlock), null, null, true);
            } else if (z2) {
                showBiometricMessage(context2.getString(R.string.keyguard_unlock), null, null, true);
            } else {
                showBiometricMessage(context2.getString(R.string.keyguard_unlock_press), null, null, true);
            }
        }
    }

    public final void showBiometricMessage(CharSequence charSequence, CharSequence charSequence2, BiometricSourceType biometricSourceType, boolean z) {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        if (TextUtils.equals(charSequence, this.mBiometricMessage) && biometricSourceType == this.mBiometricMessageSource && TextUtils.equals(charSequence2, this.mBiometricMessageFollowUp)) {
            return;
        }
        if (!z && this.mBiometricMessageSource == BiometricSourceType.FINGERPRINT && biometricSourceType == BiometricSourceType.FACE) {
            this.mKeyguardLogger.logDropFaceMessage(charSequence, charSequence2);
            return;
        }
        if (this.mBiometricMessageSource == null || biometricSourceType != null) {
            this.mBiometricMessage = charSequence;
            this.mBiometricMessageFollowUp = charSequence2;
            this.mBiometricMessageSource = biometricSourceType;
        } else {
            this.mBiometricMessageFollowUp = charSequence;
        }
        removeMessages(1);
        this.mHideBiometricMessageHandler.schedule(2, 2, (TextUtils.isEmpty(this.mBiometricMessage) || TextUtils.isEmpty(this.mBiometricMessageFollowUp)) ? 4500L : 6000L);
        updateBiometricMessage();
    }

    public final void showErrorMessageNowOrLater(String str, String str2, BiometricSourceType biometricSourceType) {
        if (this.mStatusBarKeyguardViewManager.isBouncerShowing()) {
            this.mStatusBarKeyguardViewManager.setKeyguardMessage(str, getInitialTextColorState());
        } else if (this.mScreenLifecycle.getScreenState() == 2) {
            showBiometricMessage(str, str2, biometricSourceType, false);
        } else {
            this.mBiometricErrorMessageToShowOnScreenOn = new Pair(str, biometricSourceType);
        }
    }

    public final void showTransientIndication(int i) throws Resources.NotFoundException {
        String string = this.mContext.getResources().getString(i);
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        this.mTransientIndication = string;
        this.mHideTransientMessageHandler.schedule(2, 2, 4500L);
        updateTransient();
    }

    public final void showTrustAgentErrorMessage(CharSequence charSequence) {
        if (charSequence == null) {
            this.mTrustAgentErrorMessage = null;
            return;
        }
        boolean zBooleanValue = ((Boolean) this.mDeviceEntryFingerprintAuthInteractor.isEngaged().getValue()).booleanValue();
        boolean zIsAuthRunning = this.mDeviceEntryFaceAuthInteractor.isAuthRunning();
        if (zBooleanValue || zIsAuthRunning) {
            this.mKeyguardLogger.delayShowingTrustAgentError(charSequence, zBooleanValue, zIsAuthRunning);
            this.mTrustAgentErrorMessage = charSequence;
        } else {
            this.mTrustAgentErrorMessage = null;
            showBiometricMessage(charSequence, null, null, false);
        }
    }

    public final void updateBiometricMessage() {
        if (this.mDozing) {
            updateDeviceEntryIndication(false);
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.mBiometricMessage);
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.mRotateTextViewController;
        if (zIsEmpty) {
            keyguardIndicationRotateTextViewController.hideIndication(11);
        } else {
            KeyguardIndication.Builder message = new KeyguardIndication.Builder().setMessage(this.mBiometricMessage);
            message.mForceAccessibilityLiveRegionAssertive = true;
            keyguardIndicationRotateTextViewController.updateIndication(11, message.setMinVisibilityMillis(3000L).setTextColor(getInitialTextColorState()).build(), true);
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(this.mBiometricMessageFollowUp);
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController2 = this.mRotateTextViewController;
        if (zIsEmpty2) {
            keyguardIndicationRotateTextViewController2.hideIndication(12);
            return;
        }
        KeyguardIndication.Builder message2 = new KeyguardIndication.Builder().setMessage(this.mBiometricMessageFollowUp);
        message2.mForceAccessibilityLiveRegionAssertive = true;
        keyguardIndicationRotateTextViewController2.updateIndication(12, message2.setMinVisibilityMillis(3000L).setTextColor(getInitialTextColorState()).build(), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDeviceEntryIndication(boolean r15) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.KeyguardIndicationController.updateDeviceEntryIndication(boolean):void");
    }

    public final void updateOrganizedOwnedDevice() {
        KeyguardIndicationController$$ExternalSyntheticLambda6 keyguardIndicationController$$ExternalSyntheticLambda6 = new KeyguardIndicationController$$ExternalSyntheticLambda6(1);
        keyguardIndicationController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrganizationOwnedDevice = ((Boolean) DejankUtils.whitelistIpcs(keyguardIndicationController$$ExternalSyntheticLambda6)).booleanValue() && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isHiddenOrganizationMsg();
        updateDeviceEntryIndication(false);
    }

    public final void updateTransient() {
        if (this.mDozing) {
            updateDeviceEntryIndication(false);
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.mTransientIndication);
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.mRotateTextViewController;
        if (zIsEmpty) {
            keyguardIndicationRotateTextViewController.hideIndication(5);
            return;
        }
        CharSequence charSequence = this.mTransientIndication;
        keyguardIndicationRotateTextViewController.getClass();
        keyguardIndicationRotateTextViewController.updateIndication(5, new KeyguardIndication.Builder().setMessage(charSequence).setMinVisibilityMillis(3000L).setTextColor(keyguardIndicationRotateTextViewController.mInitialTextColorState).build(), true);
    }
}
