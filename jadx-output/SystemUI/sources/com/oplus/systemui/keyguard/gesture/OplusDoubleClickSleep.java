package com.oplus.systemui.keyguard.gesture;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusDoubleClickSleepEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusCommonSensorEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.model.SysUiState;
import com.oplus.keyguard.utils.QuickPaintUtil;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import com.oplus.systemui.notification.lockscreen.config.CapsuleFoldableDimen;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.common.multiuser.MultiUserManager;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusDoubleClickSleep extends OplusDoubleClickSleepEx {
    public final ContentResolver mCR;
    public final Context mContext;
    public final GestureDetector mGestureDetector;
    public volatile boolean mHasRegistered;
    public int mLastSingleTapX;
    public int mLastSingleTapY;
    public final Lazy mLockScreenNotificationExtStateManager;
    public final AnonymousClass1 mMultiUserListener;
    public int mNotificationState;
    public final PowerManager mPowerManager;
    public final AnonymousClass3 mProxSensorListener;
    public volatile boolean mProximityNear;
    public final AnonymousClass4 mScreenLifecycleListener;
    public final SensorManager mSensorManager;
    public final AnonymousClass2 mSettingsObserver;
    public volatile boolean mSupportDoubleClickSleep;
    public volatile boolean mSupportDoubleClickWake;
    public volatile boolean mSupportNewDoubleClick;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements IMultiUserListener {
        public /* synthetic */ OplusDoubleClickSleep this$0;

        @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
        public final void onSwitched(int i) {
            OplusDoubleClickSleep oplusDoubleClickSleep = this.this$0;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5();
            anonymousClass5.this$0 = oplusDoubleClickSleep;
            anonymousClass5.val$userId = i;
            VarHandle.storeStoreFence();
            KeyguardThreadUtil.runOnWorkThread(anonymousClass5);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements SensorEventListener {
        public /* synthetic */ OplusDoubleClickSleep this$0;

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr;
            if (sensorEvent == null || (fArr = sensorEvent.values) == null || fArr.length <= 0) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "onSensorChanged prox-val=" + sensorEvent.values[0]);
            }
            this.this$0.mProximityNear = sensorEvent.values[0] == 0.0f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep$4, reason: invalid class name */
    public final class AnonymousClass4 implements ScreenLifecycle.Observer {
        public /* synthetic */ OplusDoubleClickSleep this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            OplusDoubleClickSleep$$ExternalSyntheticLambda0 oplusDoubleClickSleep$$ExternalSyntheticLambda0 = new OplusDoubleClickSleep$$ExternalSyntheticLambda0(1);
            oplusDoubleClickSleep$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(oplusDoubleClickSleep$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ OplusDoubleClickSleep this$0;
        public /* synthetic */ int val$userId;

        @Override // java.lang.Runnable
        public final void run() {
            OplusDoubleClickSleep oplusDoubleClickSleep = this.this$0;
            ContentResolver contentResolver = oplusDoubleClickSleep.mCR;
            if (contentResolver != null) {
                contentResolver.unregisterContentObserver(oplusDoubleClickSleep.mSettingsObserver);
            }
            OplusDoubleClickSleep oplusDoubleClickSleep2 = this.this$0;
            int i = this.val$userId;
            ContentResolver contentResolver2 = oplusDoubleClickSleep2.mCR;
            if (contentResolver2 != null) {
                contentResolver2.registerContentObserver(Settings.Secure.getUriFor("oplus_customize_gesture_open_type"), false, oplusDoubleClickSleep2.mSettingsObserver, i);
                oplusDoubleClickSleep2.mCR.registerContentObserver(Settings.System.getUriFor("open_type"), false, oplusDoubleClickSleep2.mSettingsObserver, i);
                oplusDoubleClickSleep2.mCR.registerContentObserver(Settings.Secure.getUriFor("oplus_customize_gesture_double_touch"), false, oplusDoubleClickSleep2.mSettingsObserver, i);
                oplusDoubleClickSleep2.mCR.registerContentObserver(Settings.Global.getUriFor(BlackScreenGestureUtil.GESTURE_NEWDOUBLETAP_SUPPORT), false, oplusDoubleClickSleep2.mSettingsObserver, i);
                oplusDoubleClickSleep2.mCR.registerContentObserver(Settings.Secure.getUriFor("oplus_customize_gesture_double_touch_off"), false, oplusDoubleClickSleep2.mSettingsObserver, i);
                oplusDoubleClickSleep2.mCR.registerContentObserver(Settings.Secure.getUriFor("oplus_customize_gesture_double_touch_on"), false, oplusDoubleClickSleep2.mSettingsObserver, i);
                oplusDoubleClickSleep2.mCR.registerContentObserver(Settings.System.getUriFor("double_touch"), false, oplusDoubleClickSleep2.mSettingsObserver, i);
            }
            OplusDoubleClickSleep oplusDoubleClickSleep3 = this.this$0;
            oplusDoubleClickSleep3.mSupportNewDoubleClick = BlackScreenGestureUtil.isSupportNewDoubleTap(oplusDoubleClickSleep3.mContext);
            OplusDoubleClickSleep oplusDoubleClickSleep4 = this.this$0;
            oplusDoubleClickSleep4.mSupportDoubleClickSleep = OplusDoubleClickSleep.m10247$$Nest$misDoubleClickSleepEnabled(oplusDoubleClickSleep4);
            OplusDoubleClickSleep oplusDoubleClickSleep5 = this.this$0;
            oplusDoubleClickSleep5.mSupportDoubleClickWake = OplusDoubleClickSleep.m10248$$Nest$misDoubleClickWakeEnabled(oplusDoubleClickSleep5);
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "adjustDoubleClickEnabled, mSupportDoubleClick = " + this.this$0.mSupportDoubleClickSleep);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OnDoubleClickListener extends GestureDetector.SimpleOnGestureListener {
        public OnDoubleClickListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            if (OplusDoubleClickSleep.this.mHasRegistered && OplusDoubleClickSleep.this.mProximityNear) {
                KgdLogUtil.i("DoubleClickSleep", "onDoubleTap, proximity near no need wakeup!");
                return false;
            }
            if (OplusDoubleClickSleep.this.mSupportDoubleClickSleep || OplusDoubleClickSleep.this.mSupportDoubleClickWake) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                if (OplusDoubleClickSleep.this.mSupportDoubleClickWake && (keyguardUpdateMonitor.mGoingToSleep || !keyguardUpdateMonitor.mDeviceInteractive)) {
                    KgdLogUtil.i("DoubleClickSleep", "wakeup in onDoubleTap");
                    OplusDoubleClickSleep.this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 2, OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_DOUBLE_TAP_SCREEN);
                    return true;
                }
                if (OplusDoubleClickSleep.this.mSupportDoubleClickSleep && !SuperPowerSaveSettingsObserver.getInstance().isSuperPowerSaveState) {
                    KgdLogUtil.i("DoubleClickSleep", "goToSleep in onDoubleTap");
                    OplusDoubleClickSleep.this.mPowerManager.goToSleep(SystemClock.uptimeMillis());
                    return true;
                }
            } else if (AODDisplayUtil.getInstance(OplusDoubleClickSleep.this.mContext).isPanoramicProcessType()) {
                return OplusDoubleClickSleep.m10249$$Nest$mprocessPanoramicWakeup(OplusDoubleClickSleep.this);
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            OplusDoubleClickSleep oplusDoubleClickSleep = OplusDoubleClickSleep.this;
            oplusDoubleClickSleep.mLastSingleTapX = -1;
            oplusDoubleClickSleep.mLastSingleTapY = -1;
            oplusDoubleClickSleep.mNotificationState = -1;
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "onSingleTapConfirmed");
            }
            if (OplusDoubleClickSleep.m10249$$Nest$mprocessPanoramicWakeup(OplusDoubleClickSleep.this)) {
                return true;
            }
            if (!OplusDoubleClickSleep.this.mSupportDoubleClickSleep && !OplusDoubleClickSleep.this.mSupportDoubleClickWake && !AODDisplayUtil.getInstance(OplusDoubleClickSleep.this.mContext).isPanoramicProcessType()) {
                return false;
            }
            OplusDoubleClickSleep.m10250$$Nest$mtryQuickPaintByStylus(OplusDoubleClickSleep.this, motionEvent);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            OplusDoubleClickSleep.this.mLastSingleTapX = (int) motionEvent.getX();
            OplusDoubleClickSleep.this.mLastSingleTapY = (int) motionEvent.getY();
            OplusDoubleClickSleep oplusDoubleClickSleep = OplusDoubleClickSleep.this;
            oplusDoubleClickSleep.mNotificationState = ((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) oplusDoubleClickSleep.mLockScreenNotificationExtStateManager.get()).getExtStateEvent().getValue()).getNewState();
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "onSingleTapUp, x=" + OplusDoubleClickSleep.this.mLastSingleTapX + ", y=" + OplusDoubleClickSleep.this.mLastSingleTapY + ", notificationState=" + OplusDoubleClickSleep.this.mNotificationState);
            }
            if (OplusDoubleClickSleep.this.mSupportDoubleClickSleep || OplusDoubleClickSleep.this.mSupportDoubleClickWake || AODDisplayUtil.getInstance(OplusDoubleClickSleep.this.mContext).isPanoramicProcessType()) {
                return false;
            }
            OplusDoubleClickSleep.m10250$$Nest$mtryQuickPaintByStylus(OplusDoubleClickSleep.this, motionEvent);
            return true;
        }
    }

    /* renamed from: -$$Nest$misDoubleClickSleepEnabled, reason: not valid java name */
    public static boolean m10247$$Nest$misDoubleClickSleepEnabled(OplusDoubleClickSleep oplusDoubleClickSleep) {
        int intForUser;
        if (!oplusDoubleClickSleep.mSupportNewDoubleClick) {
            return oplusDoubleClickSleep.isGestureSwitchOn() && oplusDoubleClickSleep.isDoubleClickSwitchOn();
        }
        try {
            intForUser = Settings.Secure.getIntForUser(oplusDoubleClickSleep.mContext.getContentResolver(), "oplus_customize_gesture_double_touch_off", -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("DoubleClickSleep", "SettingNotFoundException GESTURE_DOUBLE_TOUCH_OFF not Found");
            intForUser = 0;
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isDoubleClickSleepSwitchOn = ", "DoubleClickSleep");
        return intForUser == 1;
    }

    /* renamed from: -$$Nest$misDoubleClickWakeEnabled, reason: not valid java name */
    public static boolean m10248$$Nest$misDoubleClickWakeEnabled(OplusDoubleClickSleep oplusDoubleClickSleep) {
        int intForUser;
        if (!oplusDoubleClickSleep.mSupportNewDoubleClick) {
            return oplusDoubleClickSleep.isGestureSwitchOn() && oplusDoubleClickSleep.isDoubleClickSwitchOn();
        }
        try {
            intForUser = Settings.Secure.getIntForUser(oplusDoubleClickSleep.mContext.getContentResolver(), "oplus_customize_gesture_double_touch_on", -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("DoubleClickSleep", "SettingNotFoundException GESTURE_DOUBLE_TOUCH_ON not Found");
            intForUser = 0;
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isDoubleClickWakeSwitchOn = ", "DoubleClickSleep");
        return intForUser == 1;
    }

    /* renamed from: -$$Nest$mprocessPanoramicWakeup, reason: not valid java name */
    public static boolean m10249$$Nest$mprocessPanoramicWakeup(OplusDoubleClickSleep oplusDoubleClickSleep) {
        if (AODDisplayUtil.getInstance(oplusDoubleClickSleep.mContext).getOriginalSleepReason() == 6) {
            KgdLogUtil.i("DoubleClickSleep", "processPanoramicWakeup, sleep button no need wakeup!");
            return false;
        }
        if (oplusDoubleClickSleep.mHasRegistered && oplusDoubleClickSleep.mProximityNear) {
            KgdLogUtil.i("DoubleClickSleep", "processPanoramicWakeup, proximity near no need wakeup!");
            return false;
        }
        if (!AODDisplayUtil.getInstance(oplusDoubleClickSleep.mContext).isPanoramicProcessType() || !isNoninteractive()) {
            return false;
        }
        KgdLogUtil.i("DoubleClickSleep", "processPanoramicWakeup, wakeup when panoramic aod is showing!");
        OplusDoubleClickSleep$$ExternalSyntheticLambda0 oplusDoubleClickSleep$$ExternalSyntheticLambda0 = new OplusDoubleClickSleep$$ExternalSyntheticLambda0(0);
        oplusDoubleClickSleep$$ExternalSyntheticLambda0.f$0 = oplusDoubleClickSleep;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(oplusDoubleClickSleep$$ExternalSyntheticLambda0);
        oplusDoubleClickSleep.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 2, OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_DOUBLE_TAP_SCREEN);
        return true;
    }

    /* renamed from: -$$Nest$mtryQuickPaintByStylus, reason: not valid java name */
    public static void m10250$$Nest$mtryQuickPaintByStylus(OplusDoubleClickSleep oplusDoubleClickSleep, MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 2) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if ((FeatureOption.isTablet() || FeatureOption.isLargeScreenFolding()) && !isNoninteractive()) {
            if ((((SysUiState) Dependency.sDependency.getDependencyInner(SysUiState.class)).getFlags() & 4398046511104L) != 0) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "tryQuickPaintByStylus, skip: keyguard immersive showing");
                    return;
                }
                return;
            }
            if (oplusDoubleClickSleep.mNotificationState == 2) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "tryQuickPaintByStylus, skip: notification state is immersive");
                    return;
                }
                return;
            }
            int wallpaperType = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().getWallpaperType();
            if (wallpaperType == 2) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "tryQuickPaintByStylus, skip: wallpaperType is ENGINE");
                    return;
                }
                return;
            }
            OplusNotificationCapsuleInteractor.CapsulePosition capsulePosition = (OplusNotificationCapsuleInteractor.CapsulePosition) ((OplusNotificationCapsuleInteractor) DependencyEx.sDependency.getDependency(OplusNotificationCapsuleInteractor.class)).getCapsulePositionFlow().getValue();
            int initY = capsulePosition.getInitY();
            int value = CapsuleFoldableDimen.ITEM_HEIGHT.getValue() + initY;
            if (oplusDoubleClickSleep.mNotificationState == 1 && capsulePosition.getTranslationY() == 0 && motionEvent.getY() > initY && motionEvent.getY() < value) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "tryQuickPaintByStylus, skip: touch in capsule area");
                }
            } else {
                if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().getIconAtPosition(motionEvent.getX(), motionEvent.getY()) != null) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("DoubleClickSleep", "tryQuickPaintByStylus, skip: touch on bottom area icon");
                        return;
                    }
                    return;
                }
                Context context = oplusDoubleClickSleep.mContext;
                OplusDoubleClickSleep$$ExternalSyntheticLambda1 oplusDoubleClickSleep$$ExternalSyntheticLambda1 = new OplusDoubleClickSleep$$ExternalSyntheticLambda1();
                oplusDoubleClickSleep$$ExternalSyntheticLambda1.f$0 = oplusDoubleClickSleep;
                oplusDoubleClickSleep$$ExternalSyntheticLambda1.f$1 = wallpaperType;
                oplusDoubleClickSleep$$ExternalSyntheticLambda1.f$2 = initY;
                oplusDoubleClickSleep$$ExternalSyntheticLambda1.f$3 = value;
                VarHandle.storeStoreFence();
                QuickPaintUtil.setOnQuickPaintStateQueryFinished(context, oplusDoubleClickSleep$$ExternalSyntheticLambda1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep$2] */
    public OplusDoubleClickSleep(Context context, Lazy lazy) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMultiUserListener = anonymousClass1;
        this.mSettingsObserver = new ContentObserver(new Handler()) { // from class: com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep.2

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.gesture.OplusDoubleClickSleep$2$1, reason: invalid class name */
            public final class AnonymousClass1 implements Runnable {
                public /* synthetic */ AnonymousClass2 this$1;

                @Override // java.lang.Runnable
                public final void run() {
                    OplusDoubleClickSleep oplusDoubleClickSleep = OplusDoubleClickSleep.this;
                    oplusDoubleClickSleep.mSupportNewDoubleClick = BlackScreenGestureUtil.isSupportNewDoubleTap(oplusDoubleClickSleep.mContext);
                    OplusDoubleClickSleep oplusDoubleClickSleep2 = OplusDoubleClickSleep.this;
                    oplusDoubleClickSleep2.mSupportDoubleClickSleep = OplusDoubleClickSleep.m10247$$Nest$misDoubleClickSleepEnabled(oplusDoubleClickSleep2);
                    OplusDoubleClickSleep oplusDoubleClickSleep3 = OplusDoubleClickSleep.this;
                    oplusDoubleClickSleep3.mSupportDoubleClickWake = OplusDoubleClickSleep.m10248$$Nest$misDoubleClickWakeEnabled(oplusDoubleClickSleep3);
                }
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "onChange in doubleClickSleep settings");
                }
                AnonymousClass1 anonymousClass12 = new AnonymousClass1();
                anonymousClass12.this$1 = this;
                VarHandle.storeStoreFence();
                KeyguardThreadUtil.runOnWorkThread(anonymousClass12);
            }
        };
        this.mHasRegistered = false;
        this.mProximityNear = false;
        this.mSupportNewDoubleClick = false;
        this.mSupportDoubleClickSleep = false;
        this.mSupportDoubleClickWake = false;
        this.mLastSingleTapX = -1;
        this.mLastSingleTapY = -1;
        this.mNotificationState = -1;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mProxSensorListener = anonymousClass3;
        this.mContext = context;
        this.mLockScreenNotificationExtStateManager = lazy;
        this.mPowerManager = (PowerManager) context.getSystemService(PowerManager.class);
        this.mSensorManager = (SensorManager) context.getSystemService("sensor");
        this.mGestureDetector = new GestureDetector(context, new OnDoubleClickListener());
        this.mCR = context.getContentResolver();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenLifecycleListener = anonymousClass4;
    }

    public static boolean isNoninteractive() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        boolean z = keyguardUpdateMonitor.mGoingToSleep;
        boolean z2 = keyguardUpdateMonitor.mDeviceInteractive;
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("DoubleClickSleep", "isGoingToSleep: " + z + ", isDeviceInteractive: " + z2);
        }
        return z || !z2;
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public final void create() {
        MultiUserManager.getInstance().addListener(this.mMultiUserListener);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.val$userId = -2;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnWorkThread(anonymousClass5);
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.mScreenLifecycleListener);
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public final void destroy() {
        MultiUserManager.getInstance().removeListener(this.mMultiUserListener);
        ContentResolver contentResolver = this.mCR;
        if (contentResolver != null) {
            contentResolver.unregisterContentObserver(this.mSettingsObserver);
        }
    }

    public int getLastSingleTapX() {
        return this.mLastSingleTapX;
    }

    public int getLastSingleTapY() {
        return this.mLastSingleTapY;
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public boolean getSupportDoubleClickSleep() {
        return this.mSupportDoubleClickSleep;
    }

    public final boolean isDoubleClickSwitchOn() {
        int intForUser;
        try {
            intForUser = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "oplus_customize_gesture_double_touch", -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("DoubleClickSleep", "SettingNotFoundException GESTURE_DOUBLE_TOUCH not Found, try get DOUBLE_TOUCH");
            try {
                intForUser = Settings.System.getIntForUser(this.mContext.getContentResolver(), "double_touch", -2);
            } catch (Settings.SettingNotFoundException unused2) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "isGestureSwitchOn SettingNotFoundException return DOUBLE_TOUCH = 0");
                }
                intForUser = 0;
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isDoubleClickSwitchOn = ", "DoubleClickSleep");
        return intForUser == 1;
    }

    public final boolean isGestureSwitchOn() {
        int intForUser;
        try {
            intForUser = Settings.Secure.getIntForUser(this.mContext.getContentResolver(), "oplus_customize_gesture_open_type", -2);
        } catch (Settings.SettingNotFoundException unused) {
            KgdLogUtil.w("DoubleClickSleep", "isGestureSwitchOn SettingNotFoundException GESTURE_OPEN not Found,and try get OPEN_TYPE");
            try {
                intForUser = Settings.System.getIntForUser(this.mContext.getContentResolver(), "open_type", -2);
            } catch (Settings.SettingNotFoundException unused2) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "isGestureSwitchOn SettingNotFoundException return OPEN_TYPE = 0");
                }
                intForUser = 0;
            }
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m(intForUser, "isGestureSwitchOn = ", "DoubleClickSleep");
        return intForUser == 1;
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public final boolean isProximityNear() {
        return this.mHasRegistered && this.mProximityNear;
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public final void onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null || this.mGestureDetector == null) {
            return;
        }
        if (!this.mSupportDoubleClickSleep && !this.mSupportDoubleClickWake && !AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType()) {
            if (motionEvent.getToolType(0) != 2) {
                return;
            }
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet() && !FeatureOption.isLargeScreenFolding()) {
                return;
            }
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public final void registerProximitySensor() {
        if (!this.mSupportDoubleClickSleep && !AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType()) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "registerProximitySensor, no need register");
                return;
            }
            return;
        }
        if (this.mSensorManager == null) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "registerProximitySensor, mSensorManager = null");
            }
        } else {
            if (this.mHasRegistered) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d("DoubleClickSleep", "registerProximitySensor, has registered!");
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "registerProximitySensor");
            }
            Sensor gestureProximityTypeSensor = ((OplusCommonSensorEx) DependencyEx.sDependency.getDependency(OplusCommonSensorEx.class)).getGestureProximityTypeSensor();
            if (gestureProximityTypeSensor == null) {
                gestureProximityTypeSensor = this.mSensorManager.getDefaultSensor(8);
            }
            this.mSensorManager.registerListener(this.mProxSensorListener, gestureProximityTypeSensor, 3);
            this.mHasRegistered = true;
        }
    }

    @Override // com.android.keyguard.OplusDoubleClickSleepEx
    public final void unregisterProximitySensor() {
        if (this.mSensorManager == null) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "unregisterProximitySensor, mSensorManager = null");
            }
        } else if (!this.mHasRegistered) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "unregisterProximitySensor, has registered!");
            }
        } else {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("DoubleClickSleep", "unregisterProximitySensor");
            }
            this.mSensorManager.unregisterListener(this.mProxSensorListener);
            this.mProximityNear = false;
            this.mHasRegistered = false;
        }
    }
}
