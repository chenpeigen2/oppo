package com.oplus.systemui.biometrics.finger;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseBooleanArray;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FingerSwitchHelper {
    private static final String ACTION_NOTIFY_SETTING_OPEN_FINGERPRINT_UNLOCK = "oplus.intent.action.settings.OPEN_FINGERPRINT_UNLOCK";
    public static final Companion Companion = new Companion();
    private static final String FINGERPRINT_QUICK_LAUNCH_SWITCH = "oplus_fingerprint_quick_launch_switch";
    private static final String FINGERPRINT_UNLOCK_ENTER_DESKTOP = "oplus_customize_fingerprint_unlock_enter_desktop";
    public static final String FINGERPRINT_UNLOCK_SWITCH = "oplus_customize_fingerprint_unlock_switch";
    private static final String PACKAGE_SETTINGS = "com.android.settings";
    private static final String PERMISSION_NOTIFY_SETTING_OPEN_FINGERPRINT_UNLOCK = "oplus.permission.settings.DELETE_FINGERPRINT";
    private static final String SIDE_FINGERPRINT_SCREENOFF_UNLOCK_MODE = "way_to_unlock_when_screen_off";
    private static final String SKIP_SPEED_UNLOCK = "skip_speed_unlock";
    public static final String WAKE_UP_GESTURE_SWITCH = "oplus_customize_gesture_wake_up_arouse";
    private static FingerSwitchHelper instance;
    public boolean isQuickLaunchEnable;
    private final Set<FingerSwitchChangeCallback> mCallbacks;
    private final Context mContext;
    private final ContentObserver mEnterDesktopSwitchObserver;
    private final ContentObserver mFingerprintSwitchObserver;
    private final SparseBooleanArray mFingerprintUnlockEnabled;
    public boolean mFingerprintUnlockEnterDesktop;
    private final Handler mHandler;
    private final ContentObserver mQuickLaunchSwitchObserver;
    public int mSideFpUnlockMode;
    private final ContentObserver mSideFpUnlockModeObserver;
    private final ContentObserver mSkipSpeedUnlockObserver;
    private final SparseBooleanArray mWakeUpGestureEnable;
    private final ContentObserver mWakeUpGestureSwitchObserver;
    public volatile boolean skipSpeedUnlock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FingerSwitchHelper getInstance(Context context) {
            FingerSwitchHelper fingerSwitchHelper;
            FingerSwitchHelper fingerSwitchHelper2 = FingerSwitchHelper.instance;
            if (fingerSwitchHelper2 != null) {
                return fingerSwitchHelper2;
            }
            synchronized (FingerSwitchHelper.class) {
                fingerSwitchHelper = FingerSwitchHelper.instance;
                if (fingerSwitchHelper == null) {
                    fingerSwitchHelper = new FingerSwitchHelper(context);
                    FingerSwitchHelper.instance = fingerSwitchHelper;
                }
            }
            return fingerSwitchHelper;
        }

        public final boolean isFingerprintSwitchOn(Context context) {
            if (context == null) {
                KgdLogUtil.w("FingerSwitchHelper", "isFingerprintSwitchOn context is null");
                return false;
            }
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isSupportFpUnlock()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FingerSwitchHelper-->isFingerprintSwitchOn fp unlock is not support");
                }
                return false;
            }
            int secureIntValue = MultiUserContentHelper.Companion.getSecureIntValue(context, "oplus_customize_fingerprint_unlock_switch", -1);
            boolean z = secureIntValue == 1;
            KgdLogUtil.i("FingerSwitchHelper", "isFingerprintSwitchOn = " + z + " , state = " + secureIntValue);
            return z;
        }

        public final boolean isWakeUpGestureSwitchOn(Context context) {
            if (context == null) {
                KgdLogUtil.w("FingerSwitchHelper", "isWakeUpGestureSwitchOn context is null");
                return false;
            }
            int secureIntValue = MultiUserContentHelper.Companion.getSecureIntValue(context, FingerSwitchHelper.WAKE_UP_GESTURE_SWITCH, 0);
            boolean z = secureIntValue == 1;
            KgdLogUtil.i("FingerSwitchHelper", "isWakeUpGestureSwitchOn = " + z + " , state = " + secureIntValue);
            return z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface FingerSwitchChangeCallback {
        void onFingerprintSwitchChange(boolean z);

        default void onQuickLaunchSwitchChange(boolean z) {
        }
    }

    public FingerSwitchHelper(Context context) {
        Looper looperMyLooper = Looper.myLooper();
        final Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        this.mHandler = handler;
        final int i = 1;
        this.mFingerprintUnlockEnterDesktop = true;
        this.mFingerprintUnlockEnabled = new SparseBooleanArray();
        this.mWakeUpGestureEnable = new SparseBooleanArray();
        this.mCallbacks = ConcurrentHashMap.newKeySet();
        final int i2 = 2;
        ContentObserver contentObserver = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.FingerSwitchHelper$mSkipSpeedUnlockObserver$1
            public final /* synthetic */ FingerSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i2) {
                    case 0:
                        super.onChange(z);
                        this.this$0.handleSkipSpeedUnlockChange();
                        break;
                    case 1:
                        super.onChange(z);
                        this.this$0.handleEnterDesktopSwitchChange();
                        break;
                    case 2:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mFingerprintSwitchObserver onChange");
                        this.this$0.handleFingerprintSwitchChange();
                        break;
                    case 3:
                        super.onChange(z);
                        this.this$0.handleQuickLaunchSwitchChange();
                        break;
                    case 4:
                        super.onChange(z);
                        this.this$0.handleSideFpUnlockModeChange();
                        break;
                    default:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mWakeUpGestureSwitchObserver onChange");
                        this.this$0.handleWakeUpGestureSwitchChange();
                        break;
                }
            }
        };
        this.mFingerprintSwitchObserver = contentObserver;
        final int i3 = 5;
        ContentObserver contentObserver2 = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.FingerSwitchHelper$mSkipSpeedUnlockObserver$1
            public final /* synthetic */ FingerSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i3) {
                    case 0:
                        super.onChange(z);
                        this.this$0.handleSkipSpeedUnlockChange();
                        break;
                    case 1:
                        super.onChange(z);
                        this.this$0.handleEnterDesktopSwitchChange();
                        break;
                    case 2:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mFingerprintSwitchObserver onChange");
                        this.this$0.handleFingerprintSwitchChange();
                        break;
                    case 3:
                        super.onChange(z);
                        this.this$0.handleQuickLaunchSwitchChange();
                        break;
                    case 4:
                        super.onChange(z);
                        this.this$0.handleSideFpUnlockModeChange();
                        break;
                    default:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mWakeUpGestureSwitchObserver onChange");
                        this.this$0.handleWakeUpGestureSwitchChange();
                        break;
                }
            }
        };
        this.mWakeUpGestureSwitchObserver = contentObserver2;
        final int i4 = 4;
        ContentObserver contentObserver3 = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.FingerSwitchHelper$mSkipSpeedUnlockObserver$1
            public final /* synthetic */ FingerSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i4) {
                    case 0:
                        super.onChange(z);
                        this.this$0.handleSkipSpeedUnlockChange();
                        break;
                    case 1:
                        super.onChange(z);
                        this.this$0.handleEnterDesktopSwitchChange();
                        break;
                    case 2:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mFingerprintSwitchObserver onChange");
                        this.this$0.handleFingerprintSwitchChange();
                        break;
                    case 3:
                        super.onChange(z);
                        this.this$0.handleQuickLaunchSwitchChange();
                        break;
                    case 4:
                        super.onChange(z);
                        this.this$0.handleSideFpUnlockModeChange();
                        break;
                    default:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mWakeUpGestureSwitchObserver onChange");
                        this.this$0.handleWakeUpGestureSwitchChange();
                        break;
                }
            }
        };
        this.mSideFpUnlockModeObserver = contentObserver3;
        final int i5 = 3;
        ContentObserver contentObserver4 = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.FingerSwitchHelper$mSkipSpeedUnlockObserver$1
            public final /* synthetic */ FingerSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i5) {
                    case 0:
                        super.onChange(z);
                        this.this$0.handleSkipSpeedUnlockChange();
                        break;
                    case 1:
                        super.onChange(z);
                        this.this$0.handleEnterDesktopSwitchChange();
                        break;
                    case 2:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mFingerprintSwitchObserver onChange");
                        this.this$0.handleFingerprintSwitchChange();
                        break;
                    case 3:
                        super.onChange(z);
                        this.this$0.handleQuickLaunchSwitchChange();
                        break;
                    case 4:
                        super.onChange(z);
                        this.this$0.handleSideFpUnlockModeChange();
                        break;
                    default:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mWakeUpGestureSwitchObserver onChange");
                        this.this$0.handleWakeUpGestureSwitchChange();
                        break;
                }
            }
        };
        this.mQuickLaunchSwitchObserver = contentObserver4;
        ContentObserver contentObserver5 = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.FingerSwitchHelper$mSkipSpeedUnlockObserver$1
            public final /* synthetic */ FingerSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i) {
                    case 0:
                        super.onChange(z);
                        this.this$0.handleSkipSpeedUnlockChange();
                        break;
                    case 1:
                        super.onChange(z);
                        this.this$0.handleEnterDesktopSwitchChange();
                        break;
                    case 2:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mFingerprintSwitchObserver onChange");
                        this.this$0.handleFingerprintSwitchChange();
                        break;
                    case 3:
                        super.onChange(z);
                        this.this$0.handleQuickLaunchSwitchChange();
                        break;
                    case 4:
                        super.onChange(z);
                        this.this$0.handleSideFpUnlockModeChange();
                        break;
                    default:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mWakeUpGestureSwitchObserver onChange");
                        this.this$0.handleWakeUpGestureSwitchChange();
                        break;
                }
            }
        };
        this.mEnterDesktopSwitchObserver = contentObserver5;
        final int i6 = 0;
        ContentObserver contentObserver6 = new ContentObserver(this, handler) { // from class: com.oplus.systemui.biometrics.finger.FingerSwitchHelper$mSkipSpeedUnlockObserver$1
            public final /* synthetic */ FingerSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                switch (i6) {
                    case 0:
                        super.onChange(z);
                        this.this$0.handleSkipSpeedUnlockChange();
                        break;
                    case 1:
                        super.onChange(z);
                        this.this$0.handleEnterDesktopSwitchChange();
                        break;
                    case 2:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mFingerprintSwitchObserver onChange");
                        this.this$0.handleFingerprintSwitchChange();
                        break;
                    case 3:
                        super.onChange(z);
                        this.this$0.handleQuickLaunchSwitchChange();
                        break;
                    case 4:
                        super.onChange(z);
                        this.this$0.handleSideFpUnlockModeChange();
                        break;
                    default:
                        super.onChange(z);
                        KgdLogUtil.i("FingerSwitchHelper", "mWakeUpGestureSwitchObserver onChange");
                        this.this$0.handleWakeUpGestureSwitchChange();
                        break;
                }
            }
        };
        this.mSkipSpeedUnlockObserver = contentObserver6;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
        companion.registerForUserSwitch(applicationContext, Settings.Secure.getUriFor("oplus_customize_fingerprint_unlock_switch"), false, contentObserver, -2);
        handleFingerprintSwitchChange();
        companion.registerForUserSwitch(applicationContext, Settings.Secure.getUriFor(WAKE_UP_GESTURE_SWITCH), false, contentObserver2, -2);
        handleWakeUpGestureSwitchChange();
        companion.registerForUserSwitch(applicationContext, Settings.Secure.getUriFor(FINGERPRINT_QUICK_LAUNCH_SWITCH), false, contentObserver4, -2);
        handleQuickLaunchSwitchChange();
        companion.registerForUserSwitch(applicationContext, Settings.Secure.getUriFor(SIDE_FINGERPRINT_SCREENOFF_UNLOCK_MODE), false, contentObserver3, -2);
        handleSideFpUnlockModeChange();
        companion.registerForUserSwitch(applicationContext, Settings.Secure.getUriFor(FINGERPRINT_UNLOCK_ENTER_DESKTOP), false, contentObserver5, -2);
        handleEnterDesktopSwitchChange();
        companion.registerForUserSwitch(applicationContext, Settings.Secure.getUriFor(SKIP_SPEED_UNLOCK), false, contentObserver6, -2);
        handleSkipSpeedUnlockChange();
    }

    public final void addCallback(FingerSwitchChangeCallback fingerSwitchChangeCallback) {
        this.mCallbacks.add(fingerSwitchChangeCallback);
        fingerSwitchChangeCallback.onFingerprintSwitchChange(isFingerprintUnlockEnable());
        fingerSwitchChangeCallback.onQuickLaunchSwitchChange(this.isQuickLaunchEnable);
    }

    public final boolean getSkipSpeedUnlock() {
        return this.skipSpeedUnlock;
    }

    public final void handleEnterDesktopSwitchChange() {
        this.mFingerprintUnlockEnterDesktop = MultiUserContentHelper.Companion.getSecureIntValue(this.mContext, FINGERPRINT_UNLOCK_ENTER_DESKTOP, 1) == 1;
    }

    public final void handleFingerprintSwitchChange() {
        boolean zIsFingerprintSwitchOn = Companion.isFingerprintSwitchOn(this.mContext);
        int userId = ((UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class)).getUserId();
        KgdLogUtil.i("FingerSwitchHelper", "handleFingerprintSwitchChange user from UserTracker: " + userId + ", state: " + zIsFingerprintSwitchOn);
        this.mFingerprintUnlockEnabled.put(userId, zIsFingerprintSwitchOn);
        Iterator it = CollectionsKt___CollectionsKt.toList(this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((FingerSwitchChangeCallback) it.next()).onFingerprintSwitchChange(zIsFingerprintSwitchOn);
        }
    }

    public final void handleQuickLaunchSwitchChange() {
        this.isQuickLaunchEnable = MultiUserContentHelper.Companion.getSecureIntValue(this.mContext, FINGERPRINT_QUICK_LAUNCH_SWITCH, -1) == 1;
        Iterator it = CollectionsKt___CollectionsKt.toList(this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((FingerSwitchChangeCallback) it.next()).onQuickLaunchSwitchChange(this.isQuickLaunchEnable);
        }
    }

    public final void handleSideFpUnlockModeChange() {
        this.mSideFpUnlockMode = MultiUserContentHelper.Companion.getSecureIntValue(this.mContext, SIDE_FINGERPRINT_SCREENOFF_UNLOCK_MODE, 0);
    }

    public final void handleSkipSpeedUnlockChange() {
        this.skipSpeedUnlock = MultiUserContentHelper.Companion.getSecureIntValue(this.mContext, SKIP_SPEED_UNLOCK, 0) != 0;
    }

    public final void handleWakeUpGestureSwitchChange() {
        boolean zIsWakeUpGestureSwitchOn = Companion.isWakeUpGestureSwitchOn(this.mContext);
        int userId = ((UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class)).getUserId();
        KgdLogUtil.i("FingerSwitchHelper", "handleWakeUpGestureSwitchChange user from UserTracker: " + userId + ", state: " + zIsWakeUpGestureSwitchOn);
        this.mWakeUpGestureEnable.put(userId, zIsWakeUpGestureSwitchOn);
    }

    public final boolean isFingerprintUnlockEnable() {
        return this.mFingerprintUnlockEnabled.get(KeyguardUpdateMonitor.getCurrentUser());
    }

    public final boolean isFingerprintUnlockEnterDesktop() {
        return (this.mFingerprintUnlockEnterDesktop || OplusSubDisplayUtils.Companion.getInstance(this.mContext).getSubDisplayShow()) && !((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class))).mKeepStayOnKeyguard;
    }

    public final boolean isWakeUpGestureEnable() {
        return this.mWakeUpGestureEnable.get(KeyguardUpdateMonitor.getCurrentUser());
    }

    public final void removeCallback(FingerSwitchChangeCallback fingerSwitchChangeCallback) {
        this.mCallbacks.remove(fingerSwitchChangeCallback);
    }

    public final void setFingerprintUnlockSwitch(boolean z) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportFpUnlock()) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("setFingerprintUnlockSwitch,enabled:", "FingerSwitchHelper", z);
            if (z) {
                this.mContext.sendBroadcast(UtilsKt$$ExternalSyntheticOutline0.m(ACTION_NOTIFY_SETTING_OPEN_FINGERPRINT_UNLOCK, "com.android.settings"), PERMISSION_NOTIFY_SETTING_OPEN_FINGERPRINT_UNLOCK);
            }
            MultiUserContentHelper.Companion.setSecureIntValue(this.mContext, "oplus_customize_fingerprint_unlock_switch", z ? 1 : 0);
            handleFingerprintSwitchChange();
        }
    }
}
