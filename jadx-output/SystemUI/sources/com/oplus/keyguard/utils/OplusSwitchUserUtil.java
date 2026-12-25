package com.oplus.keyguard.utils;

import android.app.ActivityTaskManager;
import android.content.Context;
import android.hardware.fingerprint.OplusFingerprint;
import android.hardware.fingerprint.OplusMultiUserFingerprintManager;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserManager;
import android.telephony.SubscriptionManager;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.utils.OplusSwitchUserUtilEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.OplusQuickLaunchHelper;
import com.oplus.systemui.notification.avater.SystemAvaterNotificationHelper;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSwitchUserUtil extends OplusSwitchUserUtilEx {
    public static final Companion Companion = new Companion();
    private static final String EVENT_ID = "system_avatar_lock_screen";
    private static final String FIELD_ID = "switch_mode";
    private static final String TAG = "SwitchUserUtil";
    private final Lazy keyguardStateController;
    private final Lazy keyguardUpdateMonitorLazy;
    private final Lazy keyguardVerifyManagerLazy;
    private final LockPatternUtils lockPatternUtils;
    public boolean mKeyguardDoneDelay;
    public volatile boolean mMultiUserBeginSwitch;
    public volatile boolean mMultiUserDifferentFinger;
    private final Runnable mNotifyKeyguardShowing;
    public boolean mStopDoKeyguard;
    public volatile int mSwitchMode;
    private final Runnable mUserSwitchCompletedTask;
    private final ScreenLifecycle screenLifecycle;
    private final Lazy statusBarStateController;
    public volatile int targetUserId;
    public volatile long mSwitchUserStartTime = -1;
    public volatile long mSwitchUserStartTimeForWallpaper = -1;
    private List<OplusFingerprint> mEnrolledFingerLists = new ArrayList();
    private final OplusMultiUserManager mMultiUserMgr = OplusMultiUserManager.getInstance();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.utils.OplusSwitchUserUtil$switchToUser$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusSwitchUserUtil this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 2;
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).cancelFaceAuth();
                    break;
                case 1:
                    try {
                        if (OplusSwitchUserUtil.access$isUpdateMonitorLockScreenDisabledCondition(this.this$0)) {
                            Log.d(OplusSwitchUserUtil.TAG, "mNotifyKeyguardShowing isUpdateMonitorLockScreenDisabledCondition should not setLockScreenShown");
                        } else {
                            Log.d(OplusSwitchUserUtil.TAG, "mNotifyKeyguardShowing setLockScreenShown");
                            ActivityTaskManager.getService().setLockScreenShown(true, ((StatusBarStateController) this.this$0.statusBarStateController.get()).isDozing());
                        }
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                case 2:
                    ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).updateFingerprintListeningState(2);
                    break;
                case 3:
                    this.this$0.mMultiUserBeginSwitch = false;
                    this.this$0.mSwitchMode = 0;
                    OplusSwitchUserUtil oplusSwitchUserUtil = this.this$0;
                    oplusSwitchUserUtil.mStopDoKeyguard = false;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                    anonymousClass1.this$0 = oplusSwitchUserUtil;
                    VarHandle.storeStoreFence();
                    SystemUIThreadUtil.runOnUiThread(anonymousClass1);
                    break;
                default:
                    if (this.this$0.mSwitchUserStartTimeForWallpaper != -1) {
                        this.this$0.mSwitchUserStartTimeForWallpaper = -1L;
                        KgdLogUtil.w(OplusSwitchUserUtil.TAG, "switchToUser, reset mSwitchUserStartTimeForWallpaper after " + (SystemClock.elapsedRealtime() - this.this$0.mSwitchUserStartTimeForWallpaper) + "ms");
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.utils.OplusSwitchUserUtil$switchToUser$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ int $switchMode;
        public /* synthetic */ int $userId;
        public /* synthetic */ OplusSwitchUserUtil this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.keyguard.utils.OplusSwitchUserUtil$switchToUser$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ int $userId;

            @Override // java.lang.Runnable
            public final void run() {
                OplusMultiUserManager.getInstance().switchUserForSystemClone(this.$userId);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (this.$switchMode == 1) {
                    OnScreenBrightnessUtils.Companion.getInstance(this.$context).stopPressedAnimation();
                    Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
                    if (opticalUiUpdateHandler != null) {
                        int i = this.$userId;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                        anonymousClass1.$userId = i;
                        VarHandle.storeStoreFence();
                        opticalUiUpdateHandler.post(anonymousClass1);
                        return;
                    }
                    return;
                }
                this.this$0.mSwitchUserStartTime = SystemClock.elapsedRealtime();
                OplusSwitchUserUtil oplusSwitchUserUtil = this.this$0;
                oplusSwitchUserUtil.mSwitchUserStartTimeForWallpaper = oplusSwitchUserUtil.mSwitchUserStartTime;
                KgdLogUtil.w(OplusSwitchUserUtil.TAG, "switchToUser, set mSwitchUserStartTime to " + this.this$0.mSwitchUserStartTime);
                OplusMultiUserManager.getInstance().switchUserForSystemClone(this.$userId);
                if (this.this$0.mSwitchUserStartTimeForWallpaper != -1) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime - this.this$0.mSwitchUserStartTimeForWallpaper > 100) {
                        KgdLogUtil.w(OplusSwitchUserUtil.TAG, "switchToUser, reset mSwitchUserStartTimeForWallpaper after switchUserForSystemClone");
                        this.this$0.mSwitchUserStartTimeForWallpaper = -1L;
                        return;
                    }
                    Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
                    OplusSwitchUserUtil oplusSwitchUserUtil2 = this.this$0;
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(4);
                    anonymousClass12.this$0 = oplusSwitchUserUtil2;
                    VarHandle.storeStoreFence();
                    workHandler.postDelayed(anonymousClass12, 100 - (jElapsedRealtime - oplusSwitchUserUtil2.mSwitchUserStartTimeForWallpaper));
                }
            } catch (Exception e) {
                Log.e(OplusSwitchUserUtil.TAG, "switchUser exception:" + e.getMessage());
            }
        }
    }

    public OplusSwitchUserUtil(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, LockPatternUtils lockPatternUtils, ScreenLifecycle screenLifecycle) {
        this.keyguardUpdateMonitorLazy = lazy;
        this.statusBarStateController = lazy2;
        this.keyguardVerifyManagerLazy = lazy3;
        this.keyguardStateController = lazy4;
        this.lockPatternUtils = lockPatternUtils;
        this.screenLifecycle = screenLifecycle;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSwitchCompletedTask = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotifyKeyguardShowing = anonymousClass12;
    }

    public static final boolean access$isUpdateMonitorLockScreenDisabledCondition(OplusSwitchUserUtil oplusSwitchUserUtil) {
        return oplusSwitchUserUtil.lockPatternUtils.isLockScreenDisabled(((KeyguardUpdateMonitor) oplusSwitchUserUtil.keyguardUpdateMonitorLazy.get()).getUserId()) && !((((KeyguardUpdateMonitor) oplusSwitchUserUtil.keyguardUpdateMonitorLazy.get()).isSimPinSecure() || SubscriptionManager.isValidSubscriptionId(((KeyguardUpdateMonitor) oplusSwitchUserUtil.keyguardUpdateMonitorLazy.get()).getNextSubIdForState(1)) || SubscriptionManager.isValidSubscriptionId(((KeyguardUpdateMonitor) oplusSwitchUserUtil.keyguardUpdateMonitorLazy.get()).getNextSubIdForState(7))) && !SystemProperties.getBoolean("keyguard.no_require_sim", true));
    }

    private static /* synthetic */ void getMNotifyKeyguardShowing$annotations() {
    }

    public final List<OplusFingerprint> getMEnrolledFingerLists$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic() {
        return this.mEnrolledFingerLists;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public boolean getMMultiUserDifferentFinger() {
        return this.mMultiUserDifferentFinger;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public long getSwitchUserStartTime() {
        return this.mSwitchUserStartTime;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public int getTargetUserId() {
        return this.targetUserId;
    }

    public final boolean hasMultiSystemUser() {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("hasMultiSystemUser  = ", TAG, this.mMultiUserMgr.hasMultiSystemUser());
        if (this.mMultiUserMgr.hasMultiSystemUser()) {
            return ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId() == 0 || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId() == this.mMultiUserMgr.getMultiSystemUserId();
        }
        return false;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public final boolean isMultiUserBeginSwitch() {
        return this.mMultiUserBeginSwitch;
    }

    public final boolean isSubUserFingerprint$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(List<OplusFingerprint> list, int i) {
        boolean z;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, " fingerprintId: ", "SwitchUserUtil-->", "SystemUi--Keyguard");
        }
        Iterator<OplusFingerprint> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            OplusFingerprint next = it.next();
            if ((next.getFingerFlags() & 268435456) != 0 && next.getBiometricId() == i) {
                z = true;
                break;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("[isSubUserFingerprint] res:", "SwitchUserUtil-->", "SystemUi--Keyguard", z);
        }
        return z;
    }

    public final boolean isSystemCloneUnlockWithBiometricAllowed(int i) {
        return !((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManagerLazy.get()).isStrongAuthTimeOut(i) && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isUnlockingWithBiometricAllowed();
    }

    public final boolean isUnlockingWithBiometricAllowed() {
        int userId = ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId();
        if (this.mMultiUserMgr.hasMultiSystemUser() && this.mMultiUserMgr.isMultiSystemUserId(userId)) {
            return isSystemCloneUnlockWithBiometricAllowed(userId);
        }
        return true;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public int numOfMainUserFingerprints(List<OplusFingerprint> list) {
        int i = 0;
        for (OplusFingerprint oplusFingerprint : list) {
            if (oplusFingerprint != null && (oplusFingerprint.getFingerFlags() & 268435456) == 0) {
                i++;
            }
        }
        return i;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public int numOfSubUserFingerprints(List<OplusFingerprint> list) {
        int i = 0;
        for (OplusFingerprint oplusFingerprint : list) {
            if (oplusFingerprint != null && (oplusFingerprint.getFingerFlags() & 268435456) != 0) {
                i++;
            }
        }
        return i;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public final boolean onUserSwitchingByFp() {
        return this.mMultiUserBeginSwitch && this.mSwitchMode == 1;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public final boolean onUserSwitchingByQuick() {
        if (this.mMultiUserBeginSwitch) {
            return this.mSwitchMode == 2 || this.mSwitchMode == 1;
        }
        return false;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public final void setFingerprintLists() {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "SwitchUserUtil-->".concat("[setFingerprintLists] getCurrentUser(): " + ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId()));
            }
            this.mEnrolledFingerLists = OplusMultiUserFingerprintManager.getInstance().getEnrolledFingerprints(((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId(), -1);
        } catch (Exception unused) {
        }
    }

    public final void setMEnrolledFingerLists$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(List<OplusFingerprint> list) {
        this.mEnrolledFingerLists = list;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public void setMMultiUserDifferentFinger(boolean z) {
        this.mMultiUserDifferentFinger = z;
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public void setMultiUserBeginSwitch(boolean z) {
        if (this.mMultiUserBeginSwitch == z) {
            return;
        }
        Log.d(TAG, z ? "Multi-user switching begin" : "Multi-user switching completed");
        if (z) {
            this.mMultiUserBeginSwitch = true;
            KeyguardThreadUtil.Companion.getWorkHandler().removeCallbacks(this.mUserSwitchCompletedTask);
            return;
        }
        this.mSwitchUserStartTime = -1L;
        this.mKeyguardDoneDelay = false;
        Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
        workHandler.removeCallbacks(this.mNotifyKeyguardShowing);
        if (workHandler.hasCallbacks(this.mUserSwitchCompletedTask)) {
            return;
        }
        workHandler.postDelayed(this.mUserSwitchCompletedTask, 500L);
    }

    public final void setTargetUerIdByPw(int i) {
        if (getTargetUserId() != i) {
            setTargetUserId(i);
        }
    }

    @Override // com.android.keyguard.utils.OplusSwitchUserUtilEx
    public void setTargetUserId(int i) {
        this.targetUserId = i;
    }

    public final boolean shouldStopKeyguardDone(Context context) {
        if (this.mMultiUserBeginSwitch && this.mSwitchMode == 1 && hasMultiSystemUser()) {
            return (isSystemCloneUnlockWithBiometricAllowed(getTargetUserId()) && ((UserManager) context.getSystemService("user")).isUserUnlocked(getTargetUserId())) ? false : true;
        }
        return false;
    }

    public final boolean switchToUser(int i, int i2, Context context) {
        int i3 = 0;
        if (!Process.myUserHandle().isSystem()) {
            return false;
        }
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getIsSecureLockDeviceEnabled()) {
            KgdLogUtil.w(TAG, "switchToUser : SecureLockDeviceEnabled");
            return false;
        }
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId() == i) {
            setMMultiUserDifferentFinger(false);
            KgdLogUtil.w(TAG, "switchToUser : the same user");
            return false;
        }
        if (!hasMultiSystemUser()) {
            KgdLogUtil.w(TAG, "switchToUser : no multi system user");
            return false;
        }
        if (!((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mShowing) {
            KgdLogUtil.w(TAG, "switchToUser : kgd not showing");
            return false;
        }
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getIsFaceAuthenticated() || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isFingerprintAuthenticated()) {
            KgdLogUtil.w(TAG, "switchToUser : biometric authentication succeeded");
            return false;
        }
        setTargetUserId(i);
        Log.d(TAG, "switchToUser=" + i);
        setMultiUserBeginSwitch(true);
        this.mStopDoKeyguard = true;
        this.mKeyguardDoneDelay = true;
        SystemAvaterNotificationHelper.getInstance(context).setCurrentUserId(i);
        Trace.traceBegin(8L, "switchToUser " + i);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i3);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$switchMode = i2;
        anonymousClass2.$context = context;
        anonymousClass2.this$0 = this;
        anonymousClass2.$userId = i;
        VarHandle.storeStoreFence();
        workHandler.postAtFrontOfQueue(anonymousClass2);
        Trace.traceEnd(8L);
        return true;
    }

    public final boolean switchToUserByFp(Context context, int i) {
        int multiSystemUserId = isSubUserFingerprint$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(this.mEnrolledFingerLists, i) ? this.mMultiUserMgr.getMultiSystemUserId() : 0;
        SuperPowerSaveRepositoryImpl.Companion.getClass();
        if (SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel() && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId() != multiSystemUserId) {
            KgdLogUtil.w(TAG, "switchToUserByFp : super power save mode");
            return true;
        }
        if (switchToUser(multiSystemUserId, 1, context)) {
            setMMultiUserDifferentFinger(true);
            OplusQuickLaunchHelper.Companion.getInstance(context).qlmUnregisterInputEvent();
            this.mSwitchMode = 1;
            if (this.screenLifecycle.getScreenState() == 2) {
                KeyguardRapidUnlockUtils.Companion.getInstance().composeKeyguard(true, "SystemCloneSwitch_ScreenOn");
            }
            HashMap map = new HashMap();
            map.put(FIELD_ID, "2");
            OplusTrackProxyUtil.onCommon(context, "20082003", EVENT_ID, map);
        }
        return false;
    }

    public final void switchUserByPw(Context context, int i) {
        if (switchToUser(i, 2, context)) {
            this.mSwitchMode = 2;
            if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).getUserId() == 0) {
                HashMap map = new HashMap();
                map.put(FIELD_ID, "1");
                OplusTrackProxyUtil.onCommon(context, "20082003", EVENT_ID, map);
            }
        }
    }
}
