package com.oplus.systemui.aod.display;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.transition.Transitions;
import com.oplus.dispatch.OCDHandler;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.aod.OplusDozeServiceExImpl;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController$onDreamingStop$1;
import com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController;
import com.oplus.systemui.aod.utils.AodRefreshRateTextViewController;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl;
import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AODDisplayUtil extends RamlessAODDisplayUtil {
    public static final List DELAY_SET_KEYGUARD_SHOWN_TOPACTIVITY = List.of("com.ss.android.ugc.aweme.main.MainActivity", "com.google.android.apps.chromecast.app.systemcontrol.panel.GoogleHomePanelActivity");
    public static volatile AODDisplayUtil sInstance;
    public volatile int mAODProcessType;
    public final BatteryStatus mBatteryStatus;
    public int mCarConnectionType;
    public final ArrayList mClients;
    public int mCurrentRotationOfConfig;
    public int mCurrentTemperature;
    public final AnonymousClass1 mDozeStuckWatchdog;
    public volatile int mDozeWithOffPolicy;
    public Runnable mEnableDozeWithOffRunnable;
    public boolean mFPDelayAuth;
    public boolean mFirstGSByTimeout;
    public volatile boolean mForceLogDisplayState;
    public final int mFrameDuration;
    public boolean mHasReleasedKgdGoSleepUXResource;
    public volatile boolean mHasTurnedOffWhenWorkshop;
    public final AnonymousClass5 mIAodMaskAnimatorListener;
    public volatile boolean mIsAodPerformTypeInit;
    public volatile boolean mIsAodProcessTypeInit;
    public volatile Boolean mIsDeviceUpgradingCache;
    public volatile boolean mIsResetTriggerWhenWorkshop;
    public int mKeepAodOn;
    public boolean mKgShowingWhileGoingToSleep;
    public final AnonymousClass6 mNoneLocalHBMPanoramicAodMaskAnimatorListener;
    public final OplusAODMaskAnimController mOplusAODMaskAnimController;
    public int mOriginalSleepReason;
    public volatile boolean mPendingWakingUpAnimForNoneLocalHbmDevice;
    public volatile int mPerformAodType;
    public int mPmWakeReason;
    public boolean mRealPowerBlock;
    public final AodRefreshRateTextViewController mRefreshRateTextViewController;
    public final SmoothTransitionController mSmoothTransitionController;
    public boolean mStartedGoingToSleep;
    public int mStatusBarState;
    public volatile int mThermalLevel;
    public final AnonymousClass3 mThermalLevelReceiver;
    public AnonymousClass10 mUpdateTask;
    public final Object mUpgradeLock;
    public KeyguardUpdateMonitorCallback mUserMonitorCallback;
    public volatile boolean mUserUnlocked;
    public final AnonymousClass1 mWakeLockReleaseRunnable;
    public boolean mWindowAlreadyShown;
    public volatile boolean reshowDreamWhileDreaming;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AODDisplayUtil this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 0;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.releaseWakeLock(0);
                    return;
                default:
                    AODDisplayUtil aODDisplayUtil = this.this$0;
                    if (aODDisplayUtil.mBlockRequestState || aODDisplayUtil.mFpBlockRequestState) {
                        return;
                    }
                    if (aODDisplayUtil.mDeviceDisplayState == 3 || aODDisplayUtil.mRequestedDisplayState == 3) {
                        synchronized (aODDisplayUtil.mClients) {
                            while (true) {
                                if (i < aODDisplayUtil.mClients.size()) {
                                    AODClient aODClient = (AODClient) aODDisplayUtil.mClients.get(i);
                                    if (aODClient.isVisibleForAod() && aODClient.getVoteState() == 3) {
                                        aODDisplayUtil.scheduleDozeStuckWatchdog(3);
                                    } else {
                                        i++;
                                    }
                                } else {
                                    LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "force DOZE_SUSPEND, reason=doze-stuck-watchdog, mDeviceDisplayState=" + Display.stateToString(aODDisplayUtil.mDeviceDisplayState) + ", mRequestedDisplayState=" + Display.stateToString(aODDisplayUtil.mRequestedDisplayState));
                                    aODDisplayUtil.mRequestedDisplayState = 4;
                                    aODDisplayUtil.mWorkerHandler.removeCallbacks(aODDisplayUtil.mDozeStuckWatchdog);
                                    aODDisplayUtil.setScreenState(4);
                                }
                            }
                        }
                        return;
                    }
                    return;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$10, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass10 implements Runnable {
        public /* synthetic */ AODDisplayUtil this$0;
        public /* synthetic */ View val$clientView;
        public /* synthetic */ int val$state;
        public /* synthetic */ View val$view;

        @Override // java.lang.Runnable
        public final void run() {
            AODClient aODViewClient;
            if (!this.this$0.isDreaming()) {
                LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "requestScreenState mUpdateTask run but not dreaming " + Display.stateToString(this.val$state) + ", view = " + this.val$view);
                return;
            }
            this.this$0.clearUnusedClient();
            AODDisplayUtil aODDisplayUtil = this.this$0;
            View view = this.val$clientView;
            synchronized (aODDisplayUtil.mClients) {
                int i = 0;
                while (true) {
                    try {
                        if (i >= aODDisplayUtil.mClients.size()) {
                            aODViewClient = null;
                            break;
                        }
                        aODViewClient = (AODClient) aODDisplayUtil.mClients.get(i);
                        if ((aODViewClient instanceof AODViewClient) && aODViewClient.isTheSame(view)) {
                            break;
                        } else {
                            i++;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (aODViewClient == null) {
                    aODViewClient = aODDisplayUtil.new AODViewClient(view);
                    aODDisplayUtil.mClients.add(aODViewClient);
                }
            }
            aODViewClient.setScreenState(this.val$state);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$11, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass11 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ AODClient val$client;

        public /* synthetic */ AnonymousClass11(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((AODTransitionClient) this.val$client).setScreenState(2);
                    break;
                default:
                    if (!this.val$client.onResetTrigger()) {
                        int i = this.val$client.mRequestState;
                        AODClient aODClient = this.val$client;
                        if (i == 3) {
                            aODClient.mState = 4;
                        } else {
                            aODClient.mState = 1;
                        }
                        AODDisplayUtil.this.mForceLogDisplayState = true;
                        AODDisplayUtil.this.updateDisplayState();
                        break;
                    } else {
                        LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "onResetTrigger return:" + this);
                        break;
                    }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$12, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass12 implements Runnable {
        public /* synthetic */ AODVirtualDozeClient val$client;
        public /* synthetic */ int val$state;

        @Override // java.lang.Runnable
        public final void run() {
            this.val$client.setScreenState(this.val$state);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$13, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass13 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ AODDisplayUtil this$0;
        public /* synthetic */ NotificationShadeWindowView val$v;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (this.val$v.getVisibility() == 0) {
                this.val$v.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                this.this$0.mOplusAODMaskAnimController.startAodMaskAnim();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements OplusAODMaskAnimController.IAodMaskAnimatorProcessListener {
        public /* synthetic */ AODDisplayUtil this$0;

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onAnimationEnd() {
            AODDisplayUtil.m10151$$Nest$mreleaseKgdGoSleepUXResourceOnMainThread(this.this$0);
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskDimmingInAnimationEnd() {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardAppearAnimController().cancelAppearAnim("maskDimmingEnd");
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskDimmingInAnimationStart() {
            Handler handler = this.this$0.mMainHandler;
            AODDisplayUtil$5$$ExternalSyntheticLambda0 aODDisplayUtil$5$$ExternalSyntheticLambda0 = new AODDisplayUtil$5$$ExternalSyntheticLambda0(0);
            aODDisplayUtil$5$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(aODDisplayUtil$5$$ExternalSyntheticLambda0, 90L);
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskOffForRealAodInAnimationEnd() {
            OplusDozeServiceEx oplusDozeService = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService();
            if (this.this$0.isPanoramicOffWhileDreaming()) {
                oplusDozeService.startShow(false);
                return;
            }
            if (!this.this$0.reshowDreamWhileDreaming && !this.this$0.isCurrentDozeWithOffPolicy() && !AodData.getInstance(this.this$0.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
                this.this$0.updateDisplayStateWithoutAodClientPolicy("onMaskOffForRealAodInAnimationEnd");
            }
            oplusDozeService.startShow(false);
            AODDisplayUtil$5$$ExternalSyntheticLambda0 aODDisplayUtil$5$$ExternalSyntheticLambda0 = new AODDisplayUtil$5$$ExternalSyntheticLambda0(1);
            aODDisplayUtil$5$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(aODDisplayUtil$5$$ExternalSyntheticLambda0);
            AODDisplayUtil$5$$ExternalSyntheticLambda0 aODDisplayUtil$5$$ExternalSyntheticLambda02 = new AODDisplayUtil$5$$ExternalSyntheticLambda0(2);
            aODDisplayUtil$5$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadDelay(aODDisplayUtil$5$$ExternalSyntheticLambda02, 100L);
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskOffForRealAodInAnimationStart() {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardAppearAnimController().cancelAppearAnim("maskOffAnimStart");
            this.this$0.mSmoothTransitionController.setFpIconVisibilityWhileSmt(true);
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskOffForRealAodOutAnimationEnd() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "offForAOD MaskAnimator end");
            }
            this.this$0.setBlockRequestState(false);
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskOffForRealAodOutAnimationResume() {
            this.this$0.mSmoothTransitionController.setFpIconVisibilityWhileSmt(false);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onMaskOffForRealAodOutAnimationStart(long r7) {
            /*
                Method dump skipped, instructions count: 256
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.AODDisplayUtil.AnonymousClass5.onMaskOffForRealAodOutAnimationStart(long):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass6 implements OplusAODMaskAnimController.IAodMaskAnimatorProcessListener {
        public /* synthetic */ AODDisplayUtil this$0;

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onAnimationEnd() {
            AODDisplayUtil.m10151$$Nest$mreleaseKgdGoSleepUXResourceOnMainThread(this.this$0);
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskDimmingInAnimationEnd() {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardAppearAnimController().cancelAppearAnim("maskDimmingEnd");
            this.this$0.removeScreenStateVirtualClient("PROCESS_TYPE_PANORAMIC_AOD_NONE_LOCAL_HBM");
        }

        @Override // com.oplus.systemui.aod.anim.OplusAODMaskAnimController.IAodMaskAnimatorProcessListener
        public final void onMaskDimmingInAnimationStart() {
            ((OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class))).requestNoneLocalHbmPanoramicAodBoost(Transitions.TRANSIT_DESKTOP_MODE_TYPES);
            Handler handler = this.this$0.mMainHandler;
            AODDisplayUtil$8$$ExternalSyntheticLambda0 aODDisplayUtil$8$$ExternalSyntheticLambda0 = new AODDisplayUtil$8$$ExternalSyntheticLambda0(1);
            aODDisplayUtil$8$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(aODDisplayUtil$8$$ExternalSyntheticLambda0, 200L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$7, reason: invalid class name */
    public final class AnonymousClass7 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ AODDisplayUtil this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            this.this$0.mUserUnlocked = ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mUserManager.isUserUnlocked(i);
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_AOD, "AODDisplayUtil", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onUserSwitchComplete, userId = ", " mUserUnlocked = "), this.this$0.mUserUnlocked);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            this.this$0.mUserUnlocked = true;
            LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "onUserUnlocked");
            this.this$0.mSmoothTransitionController.initPwmPulseSupport();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$8, reason: invalid class name */
    class AnonymousClass8 extends KeyguardStyleServiceCallbackImpl {
        private int lastUiState;

        public AnonymousClass8() {
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
            this.lastUiState = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUiStateChanged$0() {
            AODDisplayUtil.this.mOplusAODMaskAnimController.resumeAodMaskAnim();
        }

        @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
        public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPanoramicAODUIDeBurnController().onSmoothTransitionUIStateChanged(smoothTransitionUiState.ordinal());
            int i = this.lastUiState;
            SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState2 = SmoothTransitionController.SmoothTransitionUiState.UNKNOW_STATE;
            if (i == 2 && smoothTransitionUiState == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD && AODDisplayUtil.this.mAODProcessType == 5001) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onUiStateChanged, resume dimming while poweroff form kg");
                }
                Handler handler = AODDisplayUtil.this.mMainHandler;
                AODDisplayUtil$8$$ExternalSyntheticLambda0 aODDisplayUtil$8$$ExternalSyntheticLambda0 = new AODDisplayUtil$8$$ExternalSyntheticLambda0(0);
                aODDisplayUtil$8$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(aODDisplayUtil$8$$ExternalSyntheticLambda0);
            }
            this.lastUiState = smoothTransitionUiState.ordinal();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$9, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass9 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ AODDisplayUtil this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.aod.display.AODDisplayUtil$9$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ AnonymousClass9 this$1;
            public /* synthetic */ Configuration val$newConfig;

            @Override // java.lang.Runnable
            public final void run() {
                AODDisplayUtil aODDisplayUtil = this.this$1.this$0;
                aODDisplayUtil.mCurrentRotationOfConfig = this.val$newConfig.orientation;
                if (AodData.getInstance(aODDisplayUtil.mContext).isAodEnable()) {
                    FeatureOption.INSTANCE.getClass();
                    if (!FeatureOption.isTablet()) {
                        if (!FeatureOption.isWhiteSwanFoldDevice() || DeviceStateController.getInstance().isFolding()) {
                            int i = this.val$newConfig.orientation;
                            if (i == 2) {
                                AODDisplayUtil.m10149$$Nest$monLandscapeSetDozeWithOffPolicy(this.this$1.this$0);
                                return;
                            } else {
                                if (i == 1) {
                                    AODDisplayUtil.m10150$$Nest$monPortraitSetDozeWithOffPolicy(this.this$1.this$0);
                                    return;
                                }
                                return;
                            }
                        }
                        AodManager.getInstance(this.this$1.this$0.mContext).updateRotation(false);
                        boolean zIsPortrait = AodManager.getInstance(this.this$1.this$0.mContext).isPortrait();
                        AODDisplayUtil aODDisplayUtil2 = this.this$1.this$0;
                        if (zIsPortrait) {
                            AODDisplayUtil.m10150$$Nest$monPortraitSetDozeWithOffPolicy(aODDisplayUtil2);
                            return;
                        } else {
                            AODDisplayUtil.m10149$$Nest$monLandscapeSetDozeWithOffPolicy(aODDisplayUtil2);
                            return;
                        }
                    }
                }
                int i2 = this.val$newConfig.orientation;
                if (i2 == 2 || i2 == 1) {
                    this.this$1.this$0.setDozeWithOffPolicy(0);
                }
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            anonymousClass1.val$newConfig = configuration;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(anonymousClass1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class AODClient {
        public final AnonymousClass11 mResetTask;
        public volatile int mState = 1;
        public volatile int mRequestState = 0;
        public volatile long mTimeStamp = 0;
        public String mReason = "";

        public AODClient() {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(1);
            anonymousClass11.val$client = this;
            VarHandle.storeStoreFence();
            this.mResetTask = anonymousClass11;
        }

        public void destroy() {
            AODDisplayUtil.this.mWorkerHandler.removeCallbacks(this.mResetTask);
        }

        public int getFrameDuration() {
            return AODDisplayUtil.this.mFrameDuration;
        }

        public int getVoteState() {
            return this.mState;
        }

        public abstract boolean isTheSame(Object obj);

        public boolean isVisibleForAod() {
            return true;
        }

        public boolean onResetTrigger() {
            return false;
        }

        public void onScreenStateChanged() {
        }

        public void postResetTask() {
            AODDisplayUtil aODDisplayUtil = AODDisplayUtil.this;
            BaseDisplayUtil.AnonymousClass3 anonymousClass3 = aODDisplayUtil.mWorkerHandler;
            AnonymousClass11 anonymousClass11 = this.mResetTask;
            anonymousClass3.removeCallbacks(anonymousClass11);
            aODDisplayUtil.mWorkerHandler.postDelayed(anonymousClass11, getFrameDuration());
        }

        public void setScreenState(int i) {
            if (i == 3 || i == 1) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (Math.abs(jElapsedRealtime - this.mTimeStamp) < 16 && i == 3 && i == this.mRequestState) {
                    return;
                }
                this.mRequestState = i;
                this.mState = 3;
                this.mTimeStamp = jElapsedRealtime;
                AODDisplayUtil.this.updateDisplayState();
                postResetTask();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AODTransitionClient extends AODClient {
        public long mTargetTime;

        public AODTransitionClient(String str, int i) {
            super();
            this.mReason = str;
            this.mTargetTime = SystemClock.elapsedRealtime() + i;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public int getFrameDuration() {
            return (int) Math.max(this.mTargetTime - SystemClock.elapsedRealtime(), 0L);
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final boolean isTheSame(Object obj) {
            return SystemClock.elapsedRealtime() >= this.mTargetTime;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final boolean onResetTrigger() {
            int i = 0;
            int i2 = 2;
            if (this.mRequestState == 2) {
                int i3 = 1;
                if (AODDisplayUtil.this.mPerformAodType == 2) {
                    AODDisplayUtil.this.mIsResetTriggerWhenWorkshop = true;
                }
                if (AODDisplayUtil.this.mAODProcessType == 1001 || AODDisplayUtil.this.mAODProcessType == 2002 || AODDisplayUtil.this.mAODProcessType == -1) {
                    Handler handler = AODDisplayUtil.this.mMainHandler;
                    AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0 aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0 = new AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0(i);
                    aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler.post(aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0);
                    return true;
                }
                int i4 = AODDisplayUtil.this.mAODProcessType;
                AODDisplayUtil aODDisplayUtil = AODDisplayUtil.this;
                if (i4 == 2001) {
                    Handler handler2 = aODDisplayUtil.mMainHandler;
                    AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0 aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda02 = new AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0(i3);
                    aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler2.post(aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda02);
                    return true;
                }
                if (aODDisplayUtil.isPanoramicProcessType()) {
                    if (SmoothTransitionController.getInstance(AODDisplayUtil.this.mContext).isSupportPanoramicAllDay && AodData.getInstance(AODDisplayUtil.this.mContext).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(AODDisplayUtil.this.mContext)) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onResetTrigger, show mask when not in enable time duration");
                        }
                        Handler handler3 = AODDisplayUtil.this.mMainHandler;
                        AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0 aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda03 = new AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0(i2);
                        aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda03.f$0 = this;
                        VarHandle.storeStoreFence();
                        handler3.post(aODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda03);
                    }
                    this.mState = 1;
                    AODDisplayUtil.this.setBlockRequestState(false);
                    AODDisplayUtil.this.mOplusAODRefreshRateController.updateRefreshRateIfNeeded(3, false, "PROCESS_TYPE_PANORAMIC_AOD");
                    return false;
                }
            }
            return false;
        }

        public void setDuration(int i) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() + i;
            if (jElapsedRealtime > this.mTargetTime) {
                this.mTargetTime = jElapsedRealtime;
                postResetTask();
            }
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public void setScreenState(int i) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - this.mTimeStamp) < 16) {
                return;
            }
            if (i == 2 && ((AODDisplayUtil.this.mDeviceDisplayState == 1 || AODDisplayUtil.this.mDeviceDisplayState == 3 || AODDisplayUtil.this.mDeviceDisplayState == 4) && AODDisplayUtil.this.mAODProcessType == 2001)) {
                EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(AODDisplayUtil.this.mDeviceDisplayState, LogUtil.TAG_AOD, "AODDisplayUtil", new StringBuilder("RequestState ON return, Now Display = "));
                return;
            }
            this.mRequestState = i;
            this.mState = i;
            this.mTimeStamp = jElapsedRealtime;
            AODDisplayUtil.this.updateDisplayState();
            postResetTask();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AODTransitionClient{AODTransitionClient Reason=");
            sb.append(this.mReason);
            sb.append(", mRequestState=");
            sb.append(Display.stateToString(this.mRequestState));
            sb.append(", mState=");
            sb.append(Display.stateToString(this.mState));
            sb.append(", mTargetTime=");
            sb.append("in_future_" + (SystemClock.elapsedRealtime() - this.mTargetTime) + "ms");
            sb.append("}");
            return sb.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AODViewClient extends AODClient {
        public WeakReference mView;

        public AODViewClient(View view) {
            super();
            this.mView = new WeakReference(view);
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final void destroy() {
            super.destroy();
            this.mView = new WeakReference(null);
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final boolean isTheSame(Object obj) {
            return this.mView.get() == obj;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final boolean isVisibleForAod() {
            View view = (View) this.mView.get();
            if (view != null) {
                return view.isShown();
            }
            return false;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final void onScreenStateChanged() {
            postResetTask();
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final void postResetTask() {
            if (AODDisplayUtil.this.mDeviceDisplayState == 3 || AODDisplayUtil.this.mDeviceDisplayState == 2) {
                boolean z = false;
                if (this.mRequestState != 3 ? !(this.mRequestState != 1 || (this.mState == 1 && AODDisplayUtil.this.mDeviceDisplayState == 1)) : this.mState != 4) {
                    z = true;
                }
                if (z) {
                    super.postResetTask();
                    return;
                }
                if (SmoothTransitionController.Companion.getSmtDEBUG() && LogUtil.getNormalDebug()) {
                    StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("postResetTask:", ", mRequestState:", z);
                    sbM.append(this.mRequestState);
                    sbM.append(", mState:");
                    ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mState, LogUtil.TAG_AOD, "AODDisplayUtil", sbM);
                }
            }
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public void setScreenState(int i) {
            if (this.mRequestState == 1 && i == 1) {
                return;
            }
            super.setScreenState(i);
        }

        public final String toString() {
            View view = (View) this.mView.get();
            if (view == null) {
                return "Invalidated AODViewClient";
            }
            boolean z = view instanceof ViewGroup;
            AODDisplayUtil aODDisplayUtil = AODDisplayUtil.this;
            if (z) {
                return "AODViewClient{ViewGroup:" + AODDisplayUtil.m10153$$Nest$mviewToString(aODDisplayUtil, view) + ", mRequestState=" + Display.stateToString(this.mRequestState) + ", mState=" + Display.stateToString(this.mState) + "}";
            }
            return "AODViewClient{View:" + AODDisplayUtil.m10153$$Nest$mviewToString(aODDisplayUtil, view) + ", mRequestState=" + Display.stateToString(this.mRequestState) + ", mState=" + Display.stateToString(this.mState) + "}";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class AODVirtualDozeClient extends AODClient {
        public long mTargetTime;
        public long mWindowStartTime;

        public AODVirtualDozeClient(String str, int i) {
            super();
            this.mReason = str;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.mWindowStartTime = jElapsedRealtime;
            this.mTargetTime = jElapsedRealtime + i;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final void destroy() {
            AODDisplayUtil.this.mWorkerHandler.removeCallbacks(this.mResetTask);
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public int getFrameDuration() {
            return (int) Math.max(this.mTargetTime - SystemClock.elapsedRealtime(), 0L);
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public int getVoteState() {
            return SystemClock.elapsedRealtime() >= this.mTargetTime ? this.mRequestState == 3 ? 4 : 1 : this.mState;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final boolean isTheSame(Object obj) {
            return this.mRequestState != 3 && SystemClock.elapsedRealtime() >= this.mTargetTime;
        }

        @Override // com.oplus.systemui.aod.display.AODDisplayUtil.AODClient
        public final void onScreenStateChanged() {
            postResetTask();
        }

        public void setDuration(int i) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.mTargetTime) {
                this.mWindowStartTime = jElapsedRealtime;
                this.mTargetTime = jElapsedRealtime + i;
                postResetTask();
                return;
            }
            long j = jElapsedRealtime + i;
            if (this.mReason.startsWith("SysUIComponent#")) {
                long j2 = this.mWindowStartTime + 1000;
                if (j > j2) {
                    LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "SysUIComponent extend capped, reason=" + this.mReason + ", duration=" + i);
                    j = j2;
                }
                if (j <= this.mTargetTime) {
                    return;
                }
            }
            if (j > this.mTargetTime) {
                this.mTargetTime = j;
                postResetTask();
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AODVirtualDozeClient{reason=");
            sb.append(this.mReason);
            sb.append(", mRequestState=");
            sb.append(Display.stateToString(this.mRequestState));
            sb.append(", mState=");
            sb.append(Display.stateToString(this.mState));
            sb.append(", mTargetTime=");
            sb.append("in_future_" + (SystemClock.elapsedRealtime() - this.mTargetTime) + "ms");
            sb.append("}");
            return sb.toString();
        }
    }

    /* renamed from: $r8$lambda$-vvGJm-c46eONliq1r66pAz_obs, reason: not valid java name */
    public static /* synthetic */ void m10146$r8$lambda$vvGJmc46eONliq1r66pAz_obs(AODDisplayUtil aODDisplayUtil) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "reset dozeWithOff while power off timeout");
        }
        aODDisplayUtil.setDozeWithOffPolicy(0);
    }

    /* renamed from: $r8$lambda$YZgoMb7AW2ZC6bDQqUaKp0E-SNk, reason: not valid java name */
    public static /* synthetic */ void m10147$r8$lambda$YZgoMb7AW2ZC6bDQqUaKp0ESNk(AODDisplayUtil aODDisplayUtil) {
        aODDisplayUtil.setDozeWithOffPolicy(1);
        AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(21);
        aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aODDisplayUtil;
        VarHandle.storeStoreFence();
        aODDisplayUtil.mEnableDozeWithOffRunnable = aODDisplayUtil$$ExternalSyntheticLambda0;
    }

    /* renamed from: $r8$lambda$rY-rHIFp533MbN6_1fSjSddWnTo, reason: not valid java name */
    public static /* synthetic */ void m10148$r8$lambda$rYrHIFp533MbN6_1fSjSddWnTo(AODDisplayUtil aODDisplayUtil) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onConfigChanged:ORIENTATION_PORTRAIT");
        }
        aODDisplayUtil.setDozeWithOffPolicy(0);
    }

    /* renamed from: -$$Nest$monLandscapeSetDozeWithOffPolicy, reason: not valid java name */
    public static void m10149$$Nest$monLandscapeSetDozeWithOffPolicy(AODDisplayUtil aODDisplayUtil) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onConfigChanged:ORIENTATION_LANDSCAPE");
        }
        aODDisplayUtil.mEnableDozeWithOffRunnable = null;
        aODDisplayUtil.setDozeWithOffPolicy(1);
    }

    /* renamed from: -$$Nest$monPortraitSetDozeWithOffPolicy, reason: not valid java name */
    public static void m10150$$Nest$monPortraitSetDozeWithOffPolicy(AODDisplayUtil aODDisplayUtil) {
        aODDisplayUtil.mEnableDozeWithOffRunnable = null;
        if (!SmoothTransitionController.Companion.getPowerBlock() && !SmoothTransitionController.isGoingToSleep) {
            aODDisplayUtil.setDozeWithOffPolicy(0);
            return;
        }
        AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(14);
        aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aODDisplayUtil;
        VarHandle.storeStoreFence();
        aODDisplayUtil.mEnableDozeWithOffRunnable = aODDisplayUtil$$ExternalSyntheticLambda0;
    }

    /* renamed from: -$$Nest$mreleaseKgdGoSleepUXResourceOnMainThread, reason: not valid java name */
    public static void m10151$$Nest$mreleaseKgdGoSleepUXResourceOnMainThread(AODDisplayUtil aODDisplayUtil) {
        if (!aODDisplayUtil.mHasReleasedKgdGoSleepUXResource) {
            OplusSysUiSchedMgr.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.KEYGUARD_GO_SLEEP);
            aODDisplayUtil.mHasReleasedKgdGoSleepUXResource = true;
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "releaseKgdGoSleepUXResourceOnMainThread, return for already released");
        }
    }

    /* renamed from: -$$Nest$mviewToString, reason: not valid java name */
    public static String m10153$$Nest$mviewToString(AODDisplayUtil aODDisplayUtil, View view) {
        aODDisplayUtil.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(view.getClass().getName());
        sb.append("_");
        sb.append(view.hashCode());
        sb.append(view.isShown() ? " Visible" : "  NotVisible");
        sb.append(view.isAttachedToWindow() ? " Attached" : "NotAttached");
        return sb.toString();
    }

    public AODDisplayUtil(Context context) {
        super(context);
        int i = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakeLockReleaseRunnable = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDozeStuckWatchdog = anonymousClass12;
        this.reshowDreamWhileDreaming = false;
        this.mKgShowingWhileGoingToSleep = true;
        this.mClients = new ArrayList();
        this.mFrameDuration = 500;
        this.mCurrentRotationOfConfig = 1;
        this.mKeepAodOn = 0;
        this.mPmWakeReason = 0;
        this.mPerformAodType = 0;
        this.mAODProcessType = 1001;
        this.mOriginalSleepReason = 0;
        this.mRealPowerBlock = false;
        this.mUpgradeLock = new Object();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.aod.display.AODDisplayUtil.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent == null || !"oplus.intent.action.THERMAL_LEVEL_CHANGE".equals(intent.getAction())) {
                    return;
                }
                AODDisplayUtil.this.mThermalLevel = intent.getIntExtra("thermallevel", 0);
                AODDisplayUtil.this.mCurrentTemperature = intent.getIntExtra("currenttemperature", 0);
                StringBuilder sb = new StringBuilder("thermal level changed, level=");
                sb.append(AODDisplayUtil.this.mThermalLevel);
                sb.append(", currentTemperature=");
                EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(AODDisplayUtil.this.mCurrentTemperature, LogUtil.TAG_AOD, "AODDisplayUtil", sb);
            }
        };
        this.mEnableDozeWithOffRunnable = null;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mIAodMaskAnimatorListener = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNoneLocalHBMPanoramicAodMaskAnimatorListener = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserMonitorCallback = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        if (this.mIsRamlessAOD) {
            this.mFrameDuration = 1000;
        }
        this.mSmoothTransitionController = SmoothTransitionController.getInstance(this.mContext);
        this.mOplusAODMaskAnimController = OplusAODMaskAnimController.getInstance(this.mContext);
        this.mBatteryStatus = new BatteryStatus(context);
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isDebugRefreshRate()) {
            this.mRefreshRateTextViewController = new AodRefreshRateTextViewController(this.mContext);
        }
        setDozeWithOffPolicy(0);
        ConfigurationController configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass9);
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.mUserMonitorCallback);
        ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(broadcastReceiver, new IntentFilter("oplus.intent.action.THERMAL_LEVEL_CHANGE"), null, UserHandle.ALL, 2, "oplus.permission.OPLUS_COMPONENT_SAFE");
        SmoothTransitionController.getInstance(this.mContext).registerSmoothTransitionCallback(anonymousClass8, false, true);
        initUserUnlock();
        OCDHandler oCDHandler = AodThreadUtil.getsWorkHandler();
        AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(i);
        aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oCDHandler.post(aODDisplayUtil$$ExternalSyntheticLambda0);
    }

    public static AODDisplayUtil getInstance(Context context) {
        if (sInstance == null) {
            synchronized (AODDisplayUtil.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AODDisplayUtil(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static boolean isNeedNonLocalHBMPanoramicAodAnim(boolean z) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
            return false;
        }
        float limitNitEnterNonLocalHbmPanoramicAod = z ? OplusPanoramicAODLightController.getLimitNitEnterNonLocalHbmPanoramicAod() : OplusPanoramicAODLightController.getLimitNitLeaveNonLocalHbmPanoramicAod();
        if (limitNitEnterNonLocalHbmPanoramicAod <= 0.0f) {
            return true;
        }
        float systemNit = z ? OplusPanoramicAODLightController.getSystemNit() : OplusPanoramicAODLightController.getCurrentBrightnessNit();
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("isNeedNonLocalHBMPanoramicAodAnim, enter =", z, ", limitNit =", limitNitEnterNonLocalHbmPanoramicAod, ", currentNit =");
            sbM.append(systemNit);
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", sbM.toString());
        }
        return systemNit < limitNitEnterNonLocalHbmPanoramicAod;
    }

    private void setDozeWhileScreenOn(int i) {
        if (i != 2) {
            this.mScreenTurningOn = false;
            return;
        }
        if (this.mRequestedDisplayState == 4) {
            getInstance(this.mContext).requestScreenState(1, 200, "OnScreenTurningOn");
        }
        this.mScreenTurningOn = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setDozeWithOffPolicy(int i) {
        try {
            this.mDozeWithOffPolicy = i;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "setDozeWithOffPolicy:" + i);
            }
            Settings.Secure.putIntForUser(this.mContext.getContentResolver(), "Setting_doze_with_policyoff", i, 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void clearAodDisplayClient() {
        synchronized (this.mClients) {
            try {
                AnonymousClass10 anonymousClass10 = this.mUpdateTask;
                if (anonymousClass10 != null) {
                    this.mWorkerHandler.removeCallbacks(anonymousClass10);
                    this.mUpdateTask = null;
                }
                ArrayList arrayList = this.mClients;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((AODClient) obj).destroy();
                }
                this.mClients.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void clearUnusedClient() {
        synchronized (this.mClients) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.mClients.size(); i++) {
                    AODClient aODClient = (AODClient) this.mClients.get(i);
                    if (aODClient instanceof AODViewClient) {
                        View view = (View) ((AODViewClient) aODClient).mView.get();
                        if (!(view == null ? false : view.isAttachedToWindow())) {
                            arrayList.add(aODClient);
                        }
                    } else if (aODClient.isTheSame(null)) {
                        arrayList.add(aODClient);
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.mClients.removeAll(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.aod.display.RamlessAODDisplayUtil, com.oplus.systemui.aod.display.BaseDisplayUtil
    public final void dump(PrintWriter printWriter) {
        try {
            printWriter.println("");
            super.dump(printWriter);
            synchronized (this.mClients) {
                try {
                    printWriter.println("AODDisplayUtil:");
                    printWriter.println("\tscreenRefreshRate: " + this.mOplusAODRefreshRateController.getRefreshRateSet());
                    printWriter.println("\tdozeBrightness: " + AodSensorManager.getInstance(this.mContext).getDozeBrightness());
                    printWriter.println("\trequestedDisplayState: " + Display.stateToString(this.mRequestedDisplayState));
                    printWriter.println("\tdeviceDisplayState: " + Display.stateToString(this.mDeviceDisplayState));
                    printWriter.println("\tblockRequestState: " + this.mBlockRequestState);
                    printWriter.println("\tkeepAodOn: " + this.mKeepAodOn);
                    printWriter.println("\tAODClient:");
                    ArrayList arrayList = this.mClients;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        printWriter.println("\t\t" + ((AODClient) obj).toString());
                    }
                    printWriter.println("\tFrameDuration=" + this.mFrameDuration);
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    public int getAODProcessType() {
        return this.mAODProcessType;
    }

    public boolean getAodRealBlock() {
        return this.mRealPowerBlock;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getDeterminePerformAodType() {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.AODDisplayUtil.getDeterminePerformAodType():int");
    }

    public int getDozeScreenState() {
        OplusDozeServiceExImpl oplusDozeServiceExImpl;
        synchronized (this.mDozeServiceLock) {
            try {
                WeakReference weakReference = this.mDozeService;
                if (weakReference == null || (oplusDozeServiceExImpl = (OplusDozeServiceExImpl) weakReference.get()) == null || !oplusDozeServiceExImpl.isDozing()) {
                    return 0;
                }
                return oplusDozeServiceExImpl.getDozeScreenState();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getDurationForceOFF() {
        if (isCurrentDozeWithOffPolicy()) {
            return 0L;
        }
        return isOffWhileDreaming() ? 500L : 300L;
    }

    public int getKeepAodOn() {
        return this.mKeepAodOn;
    }

    public int getOriginalSleepReason() {
        return this.mOriginalSleepReason;
    }

    public int getPerformAodType() {
        return this.mPerformAodType;
    }

    public int getPmWakeReason() {
        return this.mPmWakeReason;
    }

    public final int getSMTDurationFromDreamingStartToMaskIn(int i) {
        int durationOfSMT = this.mSmoothTransitionController.getDurationOfSMT();
        if (isTimeDisplayModeOpenAndNotInDuration()) {
            return (int) KeyguardVFXController.Companion.getDefaultScreenOffDuration();
        }
        if (i == 2001) {
            PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getPkgForCurrentClock();
            if (Objects.equals(ClockSettingsValueProxy.getKeyguardShouldShowDualClock(this.mContext), "1") || pictorialMediator.isAutoPlaySwitchOn()) {
                return 1700;
            }
        }
        return durationOfSMT;
    }

    public final void hideAodBlackView(String str) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.mMainHandler;
        if (looperMyLooper == handler.getLooper()) {
            this.mOplusAODMaskAnimController.hideAodBlackView(str);
            return;
        }
        AODDisplayUtil$$ExternalSyntheticLambda14 aODDisplayUtil$$ExternalSyntheticLambda14 = new AODDisplayUtil$$ExternalSyntheticLambda14();
        aODDisplayUtil$$ExternalSyntheticLambda14.f$0 = this;
        aODDisplayUtil$$ExternalSyntheticLambda14.f$1 = str;
        VarHandle.storeStoreFence();
        handler.post(aODDisplayUtil$$ExternalSyntheticLambda14);
    }

    public final void initUserUnlock() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        this.mUserUnlocked = keyguardUpdateMonitor.mUserManager.isUserUnlocked(KeyguardUpdateMonitor.getCurrentUser());
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_AOD, "AODDisplayUtil", new StringBuilder("initUserUnlock, mUserUnlocked = "), this.mUserUnlocked);
    }

    public final boolean isClassicProcessType() {
        return this.mAODProcessType == 1001 || this.mAODProcessType == 1002;
    }

    public final boolean isCurrentDozeWithOffPolicy() {
        if (AodManager.getInstance(this.mContext).getPowerOffReason() == 3 && !this.mKgShowingWhileGoingToSleep) {
            return true;
        }
        if (AodManager.getInstance(this.mContext).isPortraitWhilePowerOff()) {
            return false;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        return !KeyguardFeatureOption.isTablet();
    }

    public final boolean isDeviceUpgrading() {
        boolean zBooleanValue;
        Boolean bool = this.mIsDeviceUpgradingCache;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (this.mUpgradeLock) {
            try {
                Boolean boolValueOf = this.mIsDeviceUpgradingCache;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(this.mContext.getPackageManager().isDeviceUpgrading());
                    this.mIsDeviceUpgradingCache = boolValueOf;
                }
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public final boolean isFpDelayUntilDozeAodProcessType() {
        if (this.mAODProcessType == 2001 || this.mAODProcessType == 2002 || this.mAODProcessType == 4001) {
            return isWorkshopProcessType() && isTimeDisplayModeOpenAndNotInDuration();
        }
        return true;
    }

    public final boolean isInPanoramicOffWhileDreamingAnimProcess() {
        return isPanoramicOffWhileDreaming() && this.mOplusAODMaskAnimController.isInAnimatorProcessing();
    }

    public final boolean isLargeScreenInCall() {
        Context context = this.mContext;
        if (context == null || !AodManager.getInstance(context).isInCall()) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isLargeScreenFolding();
    }

    public final boolean isNoneLocalHbmPanoramicTypeHasMask() {
        return this.mAODProcessType == 5001 || this.mAODProcessType == 5003;
    }

    public final boolean isOffWhileDreaming() {
        return this.mAODProcessType == -2 || this.mAODProcessType == 1002 || this.mAODProcessType == 2003 || this.mAODProcessType == 4002 || this.mAODProcessType == 5003;
    }

    public final boolean isPanoramicOffWhileDreaming() {
        return this.mAODProcessType == 4002 || this.mAODProcessType == 5003;
    }

    public final boolean isPanoramicPerformType() {
        return this.mPerformAodType == 3;
    }

    public final boolean isPanoramicProcessType() {
        return this.mAODProcessType == 4001 || this.mAODProcessType == 4002 || this.mAODProcessType == 5001 || this.mAODProcessType == 5002 || this.mAODProcessType == 5003;
    }

    public final boolean isPanoramicProcessTypeInEnergySaveSituation() {
        if (isPanoramicProcessType()) {
            return !SmoothTransitionController.getInstance(this.mContext).isSupportPanoramicAllDay || SmoothTransitionController.getInstance(this.mContext).getLargeFoldDeviceInPanoramicEnergyState();
        }
        return false;
    }

    public final boolean isPanoramicProcessWithBackLightAnimation() {
        return this.mAODProcessType == 4001 || this.mAODProcessType == 5002 || this.mAODProcessType == 5001;
    }

    public final boolean isTimeDisplayModeOpenAndNotInDuration() {
        return AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(this.mContext);
    }

    public final boolean isWorkshopProcessType() {
        return this.mAODProcessType == 2001 || this.mAODProcessType == 2002 || this.mAODProcessType == 2003;
    }

    @Override // com.oplus.systemui.aod.display.BaseDisplayUtil
    public final void onDeviceStateChanged(int i) {
        if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() && this.mSmoothTransitionController.isWorkShopAod()) {
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_AOD, "AODDisplayUtil", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onDeviceStateChanged to ", ", isAodIsInShow:"), AodData.getInstance(this.mContext).mAodIsInShow);
            if (i == 0 && AodData.getInstance(this.mContext).mAodIsInShow) {
                Handler handler = this.mMainHandler;
                AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(20);
                aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(aODDisplayUtil$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void onDreamingStop() {
        synchronized (this.mDozeServiceLock) {
            LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "onDreamingStop BaseDisplayUtil");
            this.mWorkerHandler.removeCallbacks(this.mSetDozeScreenStateRunnable);
            this.mDozeService = new WeakReference(null);
        }
        synchronized (this.mDisplayListener) {
            AodThreadUtil.runOnWorkThread(new BaseDisplayUtil$$ExternalSyntheticLambda2());
            this.mDisplayMgr.unregisterDisplayListener(this.mDisplayListener);
            this.mDisplayListenerRegistered = false;
        }
        OplusAODRefreshRateController oplusAODRefreshRateController = this.mOplusAODRefreshRateController;
        if (oplusAODRefreshRateController != null) {
            oplusAODRefreshRateController.updateRefreshRateIfNeeded(2, false, "onDreamingStop", false);
        }
        this.mHasBeenDreamingFolded = true;
        this.mAODFpShown = false;
        synchronized (super.mClients) {
            super.mClients.clear();
        }
        AodRefreshRateTextViewController aodRefreshRateTextViewController = this.mRefreshRateTextViewController;
        if (aodRefreshRateTextViewController != null) {
            aodRefreshRateTextViewController.updateRefreshRateInfo(false);
        }
        synchronized (this.mClients) {
            try {
                ArrayList arrayList = this.mClients;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((AODClient) obj).destroy();
                }
                this.mClients.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onDreamingStop");
        }
        releaseWakeLock(0);
        setBlockRequestState(false);
        this.reshowDreamWhileDreaming = false;
        this.mIsAodPerformTypeInit = false;
        this.mIsAodProcessTypeInit = false;
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardAppearAnimController().cancelAppearAnim("dreamingStop");
        AodSensorManager aodSensorManager = AodSensorManager.getInstance(this.mContext);
        OplusAODLightController oplusAODLightController = aodSensorManager.mAodLightController;
        if (oplusAODLightController != null) {
            OCDHandler oCDHandler = oplusAODLightController.handler;
            OplusAODLightController$onDreamingStop$1 oplusAODLightController$onDreamingStop$1 = new OplusAODLightController$onDreamingStop$1();
            oplusAODLightController$onDreamingStop$1.this$0 = oplusAODLightController;
            VarHandle.storeStoreFence();
            oCDHandler.post(oplusAODLightController$onDreamingStop$1);
            aodSensorManager.mAodLightController = null;
        }
    }

    @Override // com.oplus.systemui.aod.display.RamlessAODDisplayUtil, com.oplus.systemui.aod.display.BaseDisplayUtil
    public final void onScreenStateChanged(int i) {
        int i2 = 0;
        if (i == 2 || i == 1) {
            this.mFPDelayAuth = false;
            if (i == 1 && isPanoramicProcessType()) {
                refreshRealPowerBlock(Boolean.TRUE, "display-off");
            }
        }
        if (!this.mHasTurnedOffWhenWorkshop && i == 1 && this.mPerformAodType == 2) {
            this.mHasTurnedOffWhenWorkshop = true;
        }
        if (i == 3 && isPanoramicProcessType() && SmoothTransitionController.getInstance(this.mContext).isSupportPanoramicAllDay && AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(this.mContext)) {
            refreshRealPowerBlock(Boolean.TRUE, "display-doze-panoramic-aod-out-time-rang");
        }
        setDozeWhileScreenOn(i);
        AODDisplayUtil$$ExternalSyntheticLambda29 aODDisplayUtil$$ExternalSyntheticLambda29 = new AODDisplayUtil$$ExternalSyntheticLambda29();
        aODDisplayUtil$$ExternalSyntheticLambda29.f$0 = i;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aODDisplayUtil$$ExternalSyntheticLambda29);
        super.onScreenStateChanged(i);
        synchronized (this.mClients) {
            try {
                ArrayList arrayList = this.mClients;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((AODClient) obj).onScreenStateChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Handler handler = this.mMainHandler;
        if (!isDreaming()) {
            AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(18);
            aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(aODDisplayUtil$$ExternalSyntheticLambda0);
        }
        if (this.mOplusAODMaskAnimController.isAnimatorPaused()) {
            AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda02 = new AODDisplayUtil$$ExternalSyntheticLambda0(19);
            aODDisplayUtil$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(aODDisplayUtil$$ExternalSyntheticLambda02, 250L);
        }
    }

    public final void readyToDimmingAnim() {
        if (this.mWindowAlreadyShown || (this.mKgShowingWhileGoingToSleep && isNoneLocalHbmPanoramicTypeHasMask())) {
            this.mOplusAODMaskAnimController.startAodMaskAnim();
            return;
        }
        NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
        if (notificationShadeWindowView != null) {
            ViewTreeObserver viewTreeObserver = notificationShadeWindowView.getViewTreeObserver();
            AnonymousClass13 anonymousClass13 = new AnonymousClass13();
            anonymousClass13.this$0 = this;
            anonymousClass13.val$v = notificationShadeWindowView;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(anonymousClass13);
        }
    }

    public final void refreshRealPowerBlock(Boolean bool, String str) {
        boolean zIsInPanoramicOffWhileDreamingAnimProcess = isInPanoramicOffWhileDreamingAnimProcess();
        if (!zIsInPanoramicOffWhileDreamingAnimProcess && AodData.getInstance(this.mContext).mAodIsInShow && bool.booleanValue()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
                LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "refreshRealPowerBlock, return for aod is in show");
                return;
            }
        }
        SmoothTransitionController smoothTransitionController = this.mSmoothTransitionController;
        KeyguardFeatureOption.INSTANCE.getClass();
        boolean z = false;
        if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp() && smoothTransitionController.getPowerBlockController() != null && smoothTransitionController.getPowerBlockController().isTouchFPInScreenOff()) {
            z = true;
        }
        boolean zBooleanValue = z ? true : bool.booleanValue();
        if (!isPanoramicProcessType()) {
            LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "refreshRealPowerBlock, return for not panoramic process type");
            return;
        }
        Handler handler = this.mMainHandler;
        AODDisplayUtil$$ExternalSyntheticLambda13 aODDisplayUtil$$ExternalSyntheticLambda13 = new AODDisplayUtil$$ExternalSyntheticLambda13();
        aODDisplayUtil$$ExternalSyntheticLambda13.f$0 = this;
        aODDisplayUtil$$ExternalSyntheticLambda13.f$1 = zIsInPanoramicOffWhileDreamingAnimProcess;
        aODDisplayUtil$$ExternalSyntheticLambda13.f$2 = zBooleanValue;
        aODDisplayUtil$$ExternalSyntheticLambda13.f$3 = z;
        aODDisplayUtil$$ExternalSyntheticLambda13.f$4 = str;
        VarHandle.storeStoreFence();
        handler.post(aODDisplayUtil$$ExternalSyntheticLambda13);
    }

    public final void removeScreenStateVirtualClient(String str) {
        synchronized (this.mClients) {
            try {
                Iterator it = this.mClients.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    AODClient aODClient = (AODClient) it.next();
                    if ((aODClient instanceof AODVirtualDozeClient) && TextUtils.equals(((AODVirtualDozeClient) aODClient).mReason, str)) {
                        aODClient.destroy();
                        it.remove();
                        LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "removeScreenStateVirtualClient:" + str);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void requestScreenState(int i, int i2, String str) {
        AODVirtualDozeClient aODVirtualDozeClient;
        if (SmoothTransitionController.Companion.getSmtDEBUG() && LogUtil.getNormalDebug()) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("requestScreenState reason:", str, ",new state:");
            sbM.append(Display.stateToString(i));
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", sbM.toString());
        }
        if (isDreaming()) {
            if (TextUtils.isEmpty(str)) {
                a$$ExternalSyntheticBUOutline0.m("AODDisplayUtil#requestScreenState needs a reason");
                return;
            }
            if (i2 > 6000) {
                a$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "AODDisplayUtil#requestScreenState duration lasts too long, duration"));
                return;
            }
            if (!AodManager.getInstance(this.mContext).isPortrait()) {
                FeatureOption.INSTANCE.getClass();
                if (!FeatureOption.isTablet() && !AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
                    return;
                }
            }
            clearUnusedClient();
            synchronized (this.mClients) {
                try {
                    ArrayList arrayList = this.mClients;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size) {
                            aODVirtualDozeClient = null;
                            break;
                        }
                        Object obj = arrayList.get(i3);
                        i3++;
                        AODClient aODClient = (AODClient) obj;
                        if ((aODClient instanceof AODVirtualDozeClient) && TextUtils.equals(str, ((AODVirtualDozeClient) aODClient).mReason)) {
                            aODVirtualDozeClient = (AODVirtualDozeClient) aODClient;
                            break;
                        }
                    }
                    if (aODVirtualDozeClient == null) {
                        aODVirtualDozeClient = new AODVirtualDozeClient(str, i2);
                        this.mClients.add(aODVirtualDozeClient);
                    } else {
                        aODVirtualDozeClient.setDuration(i2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            BaseDisplayUtil.AnonymousClass3 anonymousClass3 = this.mWorkerHandler;
            AnonymousClass12 anonymousClass12 = new AnonymousClass12();
            anonymousClass12.val$client = aODVirtualDozeClient;
            anonymousClass12.val$state = i;
            VarHandle.storeStoreFence();
            anonymousClass3.post(anonymousClass12);
        }
    }

    public final void requestScreenStateWhileDreamingStart(int i, String str, boolean z) {
        int i2;
        AODTransitionClient aODTransitionClient;
        if (z || i <= 0) {
            LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", KeyguardLogger$$ExternalSyntheticOutline0.m("requestScreenStateWhileDreamingStart, reshowWhileDreaming:", z, ", duration:", i));
            return;
        }
        LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", KeyguardLogger$$ExternalSyntheticOutline0.m("requestSmoothTransitionScreenState reason=", str, ", state=2, duration=", i));
        if (i > 5000) {
            a$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "AODDisplayUtil#requestSmoothTransitionScreenState duration lasts too long, duration"));
            return;
        }
        clearUnusedClient();
        synchronized (this.mClients) {
            try {
                ArrayList arrayList = this.mClients;
                int size = arrayList.size();
                i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        aODTransitionClient = null;
                        break;
                    }
                    Object obj = arrayList.get(i3);
                    i3++;
                    AODClient aODClient = (AODClient) obj;
                    if ((aODClient instanceof AODTransitionClient) && TextUtils.equals(str, ((AODTransitionClient) aODClient).mReason)) {
                        aODTransitionClient = (AODTransitionClient) aODClient;
                        break;
                    }
                }
                if (aODTransitionClient == null) {
                    aODTransitionClient = new AODTransitionClient(str, i);
                    this.mClients.add(aODTransitionClient);
                } else {
                    aODTransitionClient.setDuration(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        BaseDisplayUtil.AnonymousClass3 anonymousClass3 = this.mWorkerHandler;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11(i2);
        anonymousClass11.val$client = aODTransitionClient;
        VarHandle.storeStoreFence();
        anonymousClass3.post(anonymousClass11);
    }

    public final void scheduleDozeStuckWatchdog(int i) {
        BaseDisplayUtil.AnonymousClass3 anonymousClass3 = this.mWorkerHandler;
        AnonymousClass1 anonymousClass1 = this.mDozeStuckWatchdog;
        anonymousClass3.removeCallbacks(anonymousClass1);
        if (i == 3) {
            anonymousClass3.postDelayed(anonymousClass1, 120000L);
        }
    }

    public void setBlockRequestState(boolean z) {
        if (this.mBlockRequestState != z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setBlockRequestState:", LogUtil.TAG_AOD, "AODDisplayUtil", z);
            this.mBlockRequestState = z;
        }
    }

    public void setFpBlockRequestState(boolean z) {
        if (this.mFpBlockRequestState != z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setFpBlockRequestState:", LogUtil.TAG_AOD, "AODDisplayUtil", z);
            this.mFpBlockRequestState = z;
        }
    }

    public void setIsUserUnlocked(boolean z) {
        this.mUserUnlocked = z;
    }

    public void setKeepAodOn(int i) {
        this.mKeepAodOn = i;
    }

    public void setOriginalSleepReason(int i) {
        this.mOriginalSleepReason = i;
    }

    public void setPendingWakingUpAnimForNoneLocalHbmDevice(boolean z) {
        this.mPendingWakingUpAnimForNoneLocalHbmDevice = z;
    }

    public final void startOffForAODAnim() {
        if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
            LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "startOffForAODAnim current is aod full screen, return!");
            return;
        }
        if (!isDreaming()) {
            LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "startOffForAODAnim, return for dreaming stop");
            return;
        }
        if ((this.mPerformAodType == 0 || this.mPerformAodType == 1) && !this.mOplusAODMaskAnimController.isAnimatorExist()) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isLightOs()) {
                LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "startOffForAODAnim, reprepare aod mask anim for special scene.");
                this.mOplusAODMaskAnimController.prepareAodMaskAnim(0, this.mIAodMaskAnimatorListener);
            }
        }
        this.mOplusAODMaskAnimController.startAodMaskAnim();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateDisplayState() {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.AODDisplayUtil.updateDisplayState():void");
    }

    public final void updateDisplayStateWithoutAodClientPolicy(String str) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "Final-state=" + Display.stateToString(1) + " >>> updateDisplayStateWithoutAodClientPolicy: " + str);
        }
        setScreenState(1);
    }

    public final void requestScreenState(View view, int i, boolean z) {
        if (SmoothTransitionController.Companion.getSmtDEBUG()) {
            StringBuilder sb = new StringBuilder("requestScreenState view=");
            sb.append(view);
            sb.append(", state=");
            sb.append(i);
            sb.append(", findClientByRootView=");
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_AOD, "AODDisplayUtil", sb, z);
        }
        if (isDreaming() && SmoothTransitionController.isGoingToSleep && view != null) {
            if ((i == 3 || i == 1) && view.isAttachedToWindow()) {
                if (view.isShown() || i == 1) {
                    if (!AodManager.getInstance(this.mContext).isPortrait()) {
                        FeatureOption.INSTANCE.getClass();
                        if (!FeatureOption.isTablet() && i != 1) {
                            return;
                        }
                    }
                    View rootView = z ? view.getRootView() : view;
                    synchronized (this.mClients) {
                        try {
                            AnonymousClass10 anonymousClass10 = new AnonymousClass10();
                            anonymousClass10.this$0 = this;
                            anonymousClass10.val$clientView = rootView;
                            anonymousClass10.val$state = i;
                            anonymousClass10.val$view = view;
                            VarHandle.storeStoreFence();
                            this.mUpdateTask = anonymousClass10;
                            if (KeyguardThreadUtil.canRunOnCurrentThread(this.mWorkerHandler)) {
                                this.mUpdateTask.run();
                            } else {
                                this.mWorkerHandler.post(this.mUpdateTask);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }
}
