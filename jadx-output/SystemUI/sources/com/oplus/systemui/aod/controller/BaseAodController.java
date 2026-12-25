package com.oplus.systemui.aod.controller;

import android.content.Context;
import android.content.Intent;
import android.media.session.MediaSessionManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.widget.FrameLayout;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.aod.OplusDozeServiceEx;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.oplus.systemui.aod.aodclock.constant.AodConstants;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodBlackLayout;
import com.oplus.systemui.aod.aodclock.off.AodRootLayout;
import com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.CurvedDisplayManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplus.systemui.aod.common.ThreeKeyEventManager;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.lifecycle.AodLifecycle;
import com.oplus.systemui.aod.scene.AodViewSingleClickWakeUpHolder;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.surface.OplusAodCurvedDisplayView;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.aod.utils.SurfaceData;
import com.oplus.systemui.aod.zenmode.ZenAodUtils;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BaseAodController implements IDreamPolicy, AodLifecycle.Observer {
    public static final Companion Companion = new Companion();
    private final String TAG = getClass().getSimpleName();
    private AodBlackLayout aodBlackLayout;
    private final Lazy aodData$delegate;
    private final Lazy aodDisplayUtil$delegate;
    private final Lazy aodManager$delegate;
    private final Lazy aodSensorManager$delegate;
    private AodThreekeyLayout aodThreeKeyLayout;
    private final Lazy aodUpdateManager$delegate;
    private BatteryStatus batteryStatus;
    private final Context context;
    public int currentNightMode;
    private CurvedDisplayManager curvedDisplayManager;
    private final Handler displayStateChangeHandler;
    public boolean dreamingStarted;
    private final Lazy oplusOsAodManager$delegate;
    private final Lazy oplusSubDisplayUtils$delegate;
    private final Lazy oplusWakeUpController$delegate;
    private final Lazy powerManager$delegate;
    private BaseRootLayout rootLayout;
    private final Lazy smoothTransitionController$delegate;
    private final BaseAodController$stateChangeListener$1 stateChangeListener;
    private ThreeKeyEventManager threeKeyEventManager;
    private AodControllerUpdateReceiver updateReceiver;
    public boolean withAodThreeKeyLayout;
    public boolean withCurvedDisplayView;
    public boolean withRootLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodControllerUpdateReceiver implements IReceiverListener {
        public /* synthetic */ BaseAodController this$0;

        @Override // com.oplusos.systemui.common.receiver.IReceiverListener
        public void onReceive(Context context, Intent intent) {
            BaseAodController baseAodController = this.this$0;
            LogUtil.i$default(LogUtil.TAG_AOD, baseAodController.getTAG(), "AodControllerUpdateReceiver, performAodUpdate", null, 8);
            baseAodController.performAodUpdate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.BaseAodController$maybeRecreateToSmallFoldAodIfNeeded$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $reason;
        public /* synthetic */ OplusDozeServiceEx $service;
        public /* synthetic */ BaseAodController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$service.isDozing() && this.this$0.getDreamingStarted() && this.this$0.getAodData().mAodOptionsMgr.isCurrentFullScreen()) {
                LogUtil.i$default(LogUtil.TAG_AOD, this.this$0.getTAG(), "fold to sub display in fullscreen mode, recreate to SmallFoldAodController, reason=".concat(this.$reason), null, 8);
                this.$service.onSmallFoldAodChange();
            }
        }
    }

    /* renamed from: $r8$lambda$U5IdA0e-b9HUxwj5c8_DFTRtCck, reason: not valid java name */
    public static PowerManager m10145$r8$lambda$U5IdA0eb9HUxwj5c8_DFTRtCck(BaseAodController baseAodController) {
        Object systemService = baseAodController.context.getSystemService("power");
        if (systemService instanceof PowerManager) {
            return (PowerManager) systemService;
        }
        return null;
    }

    public BaseAodController(Context context) {
        this.context = context;
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda0 = new BaseAodController$$ExternalSyntheticLambda0(3);
        baseAodController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodDisplayUtil$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda0);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda02 = new BaseAodController$$ExternalSyntheticLambda0(4);
        baseAodController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.smoothTransitionController$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda02);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda03 = new BaseAodController$$ExternalSyntheticLambda0(5);
        baseAodController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodData$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda03);
        this.oplusOsAodManager$delegate = LazyKt__LazyJVMKt.lazy(new BaseAodController$$ExternalSyntheticLambda4());
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda04 = new BaseAodController$$ExternalSyntheticLambda0(6);
        baseAodController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodManager$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda04);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda05 = new BaseAodController$$ExternalSyntheticLambda0(7);
        baseAodController$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodSensorManager$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda05);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda06 = new BaseAodController$$ExternalSyntheticLambda0(8);
        baseAodController$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusWakeUpController$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda06);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda07 = new BaseAodController$$ExternalSyntheticLambda0(9);
        baseAodController$$ExternalSyntheticLambda07.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodUpdateManager$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda07);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda08 = new BaseAodController$$ExternalSyntheticLambda0(10);
        baseAodController$$ExternalSyntheticLambda08.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusSubDisplayUtils$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda08);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda09 = new BaseAodController$$ExternalSyntheticLambda0(1);
        baseAodController$$ExternalSyntheticLambda09.f$0 = this;
        VarHandle.storeStoreFence();
        this.powerManager$delegate = LazyKt__LazyJVMKt.lazy(baseAodController$$ExternalSyntheticLambda09);
        final Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.displayStateChangeHandler = new Handler(looperMyLooper) { // from class: com.oplus.systemui.aod.controller.BaseAodController$displayStateChangeHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                BaseAodController baseAodController = this.this$0;
                if (i != 103) {
                    baseAodController.handleAodShowingStateChange(message);
                    return;
                }
                AodManager.getInstance(baseAodController.getContext()).updateRotation(true);
                BaseAodController baseAodController2 = this.this$0;
                synchronized (this) {
                    if (!baseAodController2.getDreamingStarted()) {
                        LogUtil.i$default(LogUtil.TAG_AOD, baseAodController2.getTAG(), "orientation changed but onDreamingStarted not called yet, wait...", null, 8);
                        return;
                    }
                    baseAodController2.reShow("AOD_CONFIGURATION_CHANGED");
                    baseAodController2.getContext();
                    OplusBiometricAuthControllerEx oplusBiometricAuthController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController();
                    oplusBiometricAuthController.startToAnimInDream();
                    oplusBiometricAuthController.aodConfigChanged();
                }
            }
        };
        this.currentNightMode = 16;
        BaseAodController$stateChangeListener$1 baseAodController$stateChangeListener$1 = new BaseAodController$stateChangeListener$1();
        baseAodController$stateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateChangeListener = baseAodController$stateChangeListener$1;
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public boolean addCurvedDisplayView(OplusAodCurvedDisplayView oplusAodCurvedDisplayView) {
        if (!this.withCurvedDisplayView) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "withCurvedDisplayView, not support!", null, 8);
            return false;
        }
        try {
            synchronized (this) {
                if (getAodManager().mCurrentNearState) {
                    LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "addCurvedDisplayView: prevent mode active return!", null, 8);
                    return false;
                }
                AodBlackLayout aodBlackLayout = this.aodBlackLayout;
                if (aodBlackLayout == null || oplusAodCurvedDisplayView == null) {
                    return false;
                }
                getAodData().setShowingCurvedDisplay(true);
                LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "addCurvedDisplayView", null, 8);
                getAodDisplayUtil().requestScreenState(1, 1000, "addCurvedDisplayView");
                aodBlackLayout.addView(oplusAodCurvedDisplayView, -1, new FrameLayout.LayoutParams(-1, -1));
                return true;
            }
        } catch (IllegalStateException e) {
            LogUtil.e(LogUtil.TAG, this.TAG, "addCurvedDisplayView: error", e);
            return false;
        }
    }

    public void clearAllComponent() {
        OplusAodCurvedDisplayView curvedDisplayView;
        AodBlackLayout aodBlackLayout;
        AodThreekeyLayout aodThreekeyLayout = this.aodThreeKeyLayout;
        if (aodThreekeyLayout != null && (aodBlackLayout = this.aodBlackLayout) != null) {
            aodBlackLayout.removeView(aodThreekeyLayout);
        }
        ThreeKeyEventManager threeKeyEventManager = this.threeKeyEventManager;
        if (threeKeyEventManager != null) {
            threeKeyEventManager.release();
        }
        this.threeKeyEventManager = null;
        this.aodThreeKeyLayout = null;
        getOplusSubDisplayUtils().removeRootWindow();
        getAodDisplayUtil().removeAODOnDrawableListener();
        BaseRootLayout baseRootLayout = this.rootLayout;
        if (baseRootLayout != null) {
            baseRootLayout.setVisibility(8);
        }
        BaseRootLayout baseRootLayout2 = this.rootLayout;
        if (baseRootLayout2 != null) {
            baseRootLayout2.removeAllViews();
        }
        this.rootLayout = null;
        CurvedDisplayManager curvedDisplayManager = this.curvedDisplayManager;
        if (curvedDisplayManager != null) {
            NotificationManager notificationManager = NotificationManager.getInstance(curvedDisplayManager.mContext);
            notificationManager.init();
            notificationManager.removeNotificationListener(curvedDisplayManager);
        }
        CurvedDisplayManager curvedDisplayManager2 = this.curvedDisplayManager;
        if (curvedDisplayManager2 != null && curvedDisplayManager2.checkCurvedState()) {
            Context context = curvedDisplayManager2.mContext;
            HashMap map = curvedDisplayManager2.mCurvedDisplayRecordMap;
            boolean z = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
            if (map != null && !map.isEmpty()) {
                KeyguardStatistic.sendEventData(context, "curved_notification", map);
            }
        }
        CurvedDisplayManager curvedDisplayManager3 = this.curvedDisplayManager;
        if (curvedDisplayManager3 != null && (curvedDisplayView = curvedDisplayManager3.getCurvedDisplayView()) != null) {
            removeCurvedDisplayView(curvedDisplayView);
        }
        CurvedDisplayManager curvedDisplayManager4 = this.curvedDisplayManager;
        if (curvedDisplayManager4 != null) {
            NotificationManager notificationManager2 = NotificationManager.getInstance(curvedDisplayManager4.mContext);
            notificationManager2.init();
            notificationManager2.removeNotificationListener(curvedDisplayManager4);
            AodData.getInstance(curvedDisplayManager4.mContext).setShowingCurvedDisplay(false);
            curvedDisplayManager4.mHandler.removeCallbacksAndMessages(null);
            LogUtil.i(LogUtil.TAG_AOD, "CurvedDisplayManager", "onCurvedViewDestroy");
            OplusAodCurvedDisplayView oplusAodCurvedDisplayView = curvedDisplayManager4.mCurvedDisplayView;
            if (oplusAodCurvedDisplayView != null) {
                oplusAodCurvedDisplayView.removeAnimationEndListener();
                curvedDisplayManager4.mCurvedDisplayView = null;
            }
        }
        this.curvedDisplayManager = null;
        this.aodBlackLayout = null;
    }

    public final BaseRootLayout createAndInitRootView() {
        LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "createAndInitRootView", null, 8);
        if (getOplusSubDisplayUtils().getSubDisplayShow()) {
            return getOplusSubDisplayUtils().getInitSubDisplayAodRootView();
        }
        View notificationShadeWindowView = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().getNotificationShadeWindowView();
        if (notificationShadeWindowView == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "NotificationShadeWindowView is null !!!", null, 8);
            return null;
        }
        View viewFindViewById = notificationShadeWindowView.findViewById(R.id.aod_off_layout);
        AodRootLayout aodRootLayout = viewFindViewById instanceof AodRootLayout ? (AodRootLayout) viewFindViewById : null;
        if (aodRootLayout == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "root layout is null !!!", null, 8);
            return null;
        }
        aodRootLayout.removeCallbacks(aodRootLayout.mHideRunnable);
        aodRootLayout.setVisibility(0);
        ViewRootImpl viewRootImpl = aodRootLayout.getViewRootImpl();
        if (viewRootImpl != null) {
            viewRootImpl.setReportNextDraw(false, "aod");
        }
        return aodRootLayout;
    }

    public final boolean dispatchKeyEvent(Context context, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 24 || keyCode == 25) {
            Object systemService = context.getSystemService("media_session");
            MediaSessionManager mediaSessionManager = systemService instanceof MediaSessionManager ? (MediaSessionManager) systemService : null;
            if (mediaSessionManager != null) {
                mediaSessionManager.dispatchVolumeKeyEvent(keyEvent, Integer.MIN_VALUE, false);
                return true;
            }
        }
        return false;
    }

    public final AodBlackLayout getAodBlackLayout() {
        return this.aodBlackLayout;
    }

    public final AodData getAodData() {
        return (AodData) this.aodData$delegate.getValue();
    }

    public final AODDisplayUtil getAodDisplayUtil() {
        return (AODDisplayUtil) this.aodDisplayUtil$delegate.getValue();
    }

    public final AodManager getAodManager() {
        return (AodManager) this.aodManager$delegate.getValue();
    }

    public final AodSensorManager getAodSensorManager() {
        return (AodSensorManager) this.aodSensorManager$delegate.getValue();
    }

    public final AodThreekeyLayout getAodThreeKeyLayout() {
        return this.aodThreeKeyLayout;
    }

    public final AodUpdateManager getAodUpdateManager() {
        return (AodUpdateManager) this.aodUpdateManager$delegate.getValue();
    }

    public final BatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getCurrentNightMode() {
        return this.currentNightMode;
    }

    public final CurvedDisplayManager getCurvedDisplayManager() {
        return this.curvedDisplayManager;
    }

    public final Handler getDisplayStateChangeHandler() {
        return this.displayStateChangeHandler;
    }

    public final boolean getDreamingStarted() {
        return this.dreamingStarted;
    }

    public final OplusOSAodManager getOplusOsAodManager() {
        return (OplusOSAodManager) this.oplusOsAodManager$delegate.getValue();
    }

    public final OplusSubDisplayUtils getOplusSubDisplayUtils() {
        return (OplusSubDisplayUtils) this.oplusSubDisplayUtils$delegate.getValue();
    }

    public final OplusWakeUpController getOplusWakeUpController() {
        return (OplusWakeUpController) this.oplusWakeUpController$delegate.getValue();
    }

    public final PowerManager getPowerManager() {
        return (PowerManager) this.powerManager$delegate.getValue();
    }

    public final BaseRootLayout getRootLayout() {
        return this.rootLayout;
    }

    public final SmoothTransitionController getSmoothTransitionController() {
        return (SmoothTransitionController) this.smoothTransitionController$delegate.getValue();
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final ThreeKeyEventManager getThreeKeyEventManager() {
        return this.threeKeyEventManager;
    }

    public long getTimeToAlarm() {
        return 0L;
    }

    public final AodControllerUpdateReceiver getUpdateReceiver() {
        return this.updateReceiver;
    }

    public final boolean getWithAodThreeKeyLayout() {
        return this.withAodThreeKeyLayout;
    }

    public final boolean getWithBlackLayout() {
        return this.withAodThreeKeyLayout || this.withCurvedDisplayView;
    }

    public final boolean getWithCurvedDisplayView() {
        return this.withCurvedDisplayView;
    }

    public final boolean getWithRootLayout() {
        return this.withRootLayout;
    }

    public void handleAodShowingStateChange(Message message) {
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void hideAodClock() {
    }

    public void hideClock(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initDefaultComponent() {
        /*
            r5 = this;
            boolean r0 = r5.getWithBlackLayout()
            if (r0 == 0) goto L14
            com.oplus.systemui.aod.anim.OplusAODMaskAnimController$Companion r0 = com.oplus.systemui.aod.anim.OplusAODMaskAnimController.Companion
            android.content.Context r1 = r5.context
            com.oplus.systemui.aod.anim.OplusAODMaskAnimController r0 = r0.getInstance(r1)
            com.oplus.systemui.aod.aodclock.off.AodBlackLayout r0 = r0.showAodBlackLayout()
            r5.aodBlackLayout = r0
        L14:
            boolean r0 = r5.withRootLayout
            if (r0 == 0) goto L21
            com.oplus.systemui.aod.aodclock.off.BaseRootLayout r0 = r5.createAndInitRootView()
            r5.rootLayout = r0
            r5.updateRootBgColor()
        L21:
            boolean r0 = r5.withAodThreeKeyLayout
            if (r0 == 0) goto Le8
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isOplusAlertSlider()
            java.lang.String r1 = "Aod"
            java.lang.String r2 = "SystemUi--Aod"
            if (r0 != 0) goto L49
            java.lang.String r0 = r5.TAG
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto Le8
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r1 == 0) goto Le8
            java.lang.String r1 = "-->initThreeKeyManager, not support!"
            com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(r0, r1, r2)
            goto Le8
        L49:
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = r5.getAodData()
            com.oplus.systemui.aod.aodclock.constant.AodOptionsManager r0 = r0.mAodOptionsMgr
            boolean r0 = r0.isCurrentAodSwitchEnable()
            if (r0 != 0) goto L75
            com.oplus.systemui.aod.stealthmode.AodStealthModeManager r0 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.systemui.aod.stealthmode.AodStealthModeManager.isStealthSecurityModeEnable()
            if (r0 != 0) goto L75
            java.lang.String r0 = r5.TAG
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto Le8
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r1 == 0) goto Le8
            java.lang.String r1 = "-->initThreeKeyManager, not support when aod not enable and not in vip mode!"
            com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(r0, r1, r2)
            goto Le8
        L75:
            com.oplus.systemui.aod.common.ThreeKeyEventManager$Companion r0 = com.oplus.systemui.aod.common.ThreeKeyEventManager.Companion
            android.content.Context r2 = r5.context
            com.oplus.systemui.aod.common.ThreeKeyEventManager r0 = r0.getInstance(r2)
            r5.threeKeyEventManager = r0
            com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout r0 = r5.aodThreeKeyLayout
            if (r0 == 0) goto L8a
            com.oplus.systemui.aod.aodclock.off.AodBlackLayout r2 = r5.aodBlackLayout
            if (r2 == 0) goto L8a
            r2.removeView(r0)
        L8a:
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isFoldDevice()
            r2 = 8
            r3 = 0
            if (r0 == 0) goto Lbc
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isFoldRemapDisabled()
            if (r0 == 0) goto Lbc
            com.oplusos.systemui.navigationbar.devicestate.DeviceStateController r0 = com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.getInstance()
            boolean r0 = r0.isFolding()
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r5.TAG
            java.lang.String r4 = "initThreeKeyManager, AOD Get SubDisplay Context"
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r0, r4, r3, r2)
            com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout r0 = new com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout
            android.content.Context r1 = r5.context
            android.content.Context r1 = r1.getApplicationContext()
            android.content.Context r1 = com.oplus.systemui.aod.utils.AodUtils.getSubDisplayContext(r1)
            r0.<init>(r1)
            r5.aodThreeKeyLayout = r0
            goto Ld0
        Lbc:
            java.lang.String r0 = r5.TAG
            java.lang.String r4 = "initThreeKeyManager, AOD Get MajorDisplay Context"
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r0, r4, r3, r2)
            com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout r0 = new com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout
            android.content.Context r1 = r5.context
            android.content.Context r1 = r1.getApplicationContext()
            r0.<init>(r1)
            r5.aodThreeKeyLayout = r0
        Ld0:
            com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout r0 = r5.aodThreeKeyLayout
            if (r0 == 0) goto Le8
            com.oplus.systemui.aod.aodclock.off.AodBlackLayout r1 = r5.aodBlackLayout
            if (r1 == 0) goto Le1
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r3 = -1
            r2.<init>(r3, r3)
            r1.addView(r0, r2)
        Le1:
            com.oplus.systemui.aod.common.ThreeKeyEventManager r1 = r5.threeKeyEventManager
            if (r1 == 0) goto Le8
            r1.setup(r0)
        Le8:
            boolean r0 = r5.withCurvedDisplayView
            if (r0 == 0) goto Lf5
            com.oplus.systemui.aod.common.CurvedDisplayManager r0 = new com.oplus.systemui.aod.common.CurvedDisplayManager
            android.content.Context r1 = r5.context
            r0.<init>(r1)
            r5.curvedDisplayManager = r0
        Lf5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.controller.BaseAodController.initDefaultComponent():void");
    }

    public void initPrivateComponent(boolean z) {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isInitAodRoot() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.oplus.systemui.aod.aodclock.off.BaseRootLayout r0 = r1.rootLayout     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            boolean r0 = r0 instanceof com.oplus.systemui.aod.aodclock.off.AodRootLayout     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            r0 = 0
        Le:
            monitor-exit(r1)
            return r0
        L10:
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.controller.BaseAodController.isInitAodRoot():boolean");
    }

    public final boolean isUpsideDownEnable() {
        if (ZenAodUtils.isZenAodSwitchOn(this.context)) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "isUpsideDownEnable : false for aod is not enable", null, 8);
            return false;
        }
        if (OplusSubDisplayUtils.Companion.getInstance(this.context).getSubDisplayShow()) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "isUpsideDownEnable : false for sub display", null, 8);
            return false;
        }
        if (getAodDisplayUtil().getKeepAodOn() == 1) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "isUpsideDownEnable : true for keeping aod on", null, 8);
            return true;
        }
        if (getAodDisplayUtil().isPanoramicProcessTypeInEnergySaveSituation()) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "isUpsideDownEnable : false for panoramic aod not support all day", null, 8);
            return false;
        }
        if (!getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() || !CommonUtils.checkInDuration(this.context)) {
            return getAodData().mAodOptionsMgr.isCurrentAodEnableImmediateOpen();
        }
        LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "isUpsideDownEnable : true enable time open", null, 8);
        return true;
    }

    public final void maybeRecreateToSmallFoldAodIfNeeded(String str) {
        if (!(this instanceof SmallFoldAodController) && OplusSubDisplayUtils.Companion.getInstance(this.context).getSupportSubDisplay() && getAodData().mAodOptionsMgr.isCurrentFullScreen()) {
            OplusDozeServiceEx oplusDozeService = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService();
            if (oplusDozeService.isDozing() && this.dreamingStarted) {
                Handler mainHandler = SystemUIThreadUtil.getMainHandler();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$service = oplusDozeService;
                anonymousClass1.this$0 = this;
                anonymousClass1.$reason = str;
                VarHandle.storeStoreFence();
                mainHandler.post(anonymousClass1);
            }
        }
    }

    public boolean needUpdateClock() {
        if (AodManager.getInstance(this.context).mCurrentNearState && !getAodData().mAodIsInShow) {
            String str = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->needUpdateClock: no need to update aod because proximity sensor is on near state", "SystemUi--Aod");
            }
            return false;
        }
        if (AodManager.getInstance(this.context).mIsOrientationUpsideDown) {
            String str2 = this.TAG;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str2, "-->needUpdateClock: isOrientationUpsideDown, no need to update aod because orientation sensor orientation upside down", "SystemUi--Aod");
            }
            hideClock(13);
            return false;
        }
        BatteryStatus batteryStatus = this.batteryStatus;
        if (batteryStatus != null) {
            batteryStatus.updateInfo();
        }
        String str3 = this.TAG;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
            sbM16m.append("needUpdateClock: check battery Status: " + this.batteryStatus);
            Log.d("SystemUi--Aod", sbM16m.toString());
        }
        BatteryStatus batteryStatus2 = this.batteryStatus;
        if (batteryStatus2 == null || !batteryStatus2.isLowBattery()) {
            return true;
        }
        hideClock(10);
        return false;
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void notifyAodSceneViewSeedling(boolean z) {
    }

    public final void onAodRemoveComponent() {
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda0 = new BaseAodController$$ExternalSyntheticLambda0(2);
        baseAodController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            baseAodController$$ExternalSyntheticLambda0.invoke();
        } else {
            this.displayStateChangeHandler.post(new BaseAodController$sam$java_lang_Runnable$0(baseAodController$$ExternalSyntheticLambda0));
        }
    }

    public final void onAodStartShow(boolean z) {
        if (!this.dreamingStarted) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "onAodStartShow, not dreamingStarted !!!", null, 8);
            return;
        }
        boolean zShouldBlockAodStartShow = shouldBlockAodStartShow();
        String str = this.TAG;
        if (zShouldBlockAodStartShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, str, "onAodStartShow, shouldBlockAodStartShow: true.", null, 8);
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, str, KeyguardLogger$$ExternalSyntheticOutline0.m("onAodStartShow, byWakeupReceiver :", z), null, 8);
            startShow(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0074  */
    @Override // com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void onConfigurationChanged(android.content.res.Configuration r11) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.controller.BaseAodController.onConfigurationChanged(android.content.res.Configuration):void");
    }

    public void onDreamingCreated() {
        initDefaultComponent();
        this.currentNightMode = this.context.getResources().getConfiguration().uiMode & 48;
        AodControllerUpdateReceiver aodControllerUpdateReceiver = new AodControllerUpdateReceiver();
        aodControllerUpdateReceiver.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateReceiver = aodControllerUpdateReceiver;
        getAodUpdateManager().init();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "AodUpdateManager", "init AodUpdateManager");
        }
        this.batteryStatus = new BatteryStatus(this.context);
        getAodManager().updateRotation(false);
        String str = this.TAG;
        boolean zIsAodEnable = AodData.getInstance(this.context).isAodEnable();
        boolean zIsCurrentAodSwitchEnable = getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable();
        boolean zIsPortrait = getAodManager().isPortrait();
        AodFeatureOption.INSTANCE.getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, str, KeyguardLogger$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("onDreamingCreated enable=", ", aodSwitchEnable=", ", portrait=", zIsAodEnable, zIsCurrentAodSwitchEnable), zIsPortrait, ", RamlessAOD Supported ", AodFeatureOption.isSupportRamLessAod()), null, 8);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().updateAodIsShow(true);
        getOplusOsAodManager().setAodIsShow(true);
        DreamHelper.getInstance().mCreatedDreamPolicy = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    @Override // com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDreamingDestroyed(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.TAG
            java.lang.String r1 = "Aod"
            java.lang.String r2 = "onDreamingDestroyed"
            r3 = 0
            r4 = 8
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r0, r2, r3, r4)
            if (r6 != 0) goto L49
            com.oplus.systemui.aod.display.AODDisplayUtil r6 = r5.getAodDisplayUtil()
            if (r6 == 0) goto L2d
            boolean r6 = r6.mUserUnlocked
            if (r6 != 0) goto L2d
            com.oplusos.systemui.common.feature.FeatureOption r6 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r6.getClass()
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isFactoryMode()
            if (r6 != 0) goto L2d
            java.lang.String r6 = r5.TAG
            java.lang.String r0 = "onDreamingDestroyed defer hideAodBlackView, wait KEYGUARD/FBE ready"
            com.oplusos.systemui.common.util.LogUtil.i$default(r1, r6, r0, r3, r4)
            goto L49
        L2d:
            com.oplus.systemui.aod.display.AODDisplayUtil r6 = r5.getAodDisplayUtil()
            if (r6 == 0) goto L49
            java.lang.String r0 = r5.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "#onDreamingDestroyed"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r6.hideAodBlackView(r0)
        L49:
            r6 = 0
            r5.dreamingStarted = r6
            r5.clearAllComponent()
            r5.batteryStatus = r3
            com.oplus.systemui.aod.aodclock.off.AodUpdateManager r0 = r5.getAodUpdateManager()
            r0.getClass()
            com.oplus.systemui.aod.aodclock.off.AodUpdateManager$$ExternalSyntheticLambda0 r2 = new com.oplus.systemui.aod.aodclock.off.AodUpdateManager$$ExternalSyntheticLambda0
            r4 = 1
            r2.<init>(r4)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplus.systemui.aod.aodclock.util.AodThreadUtil.runOnWorkThread(r2)
            boolean r2 = r0.mHasRegisterUpdateReceiver
            if (r2 == 0) goto L8f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "unregisterUpdateBroadcast(): AodUpdateReceiver ready unregister.mContext address "
            r2.<init>(r4)
            android.content.Context r4 = r0.mContext
            java.lang.String r4 = r4.toString()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "AodUpdateManager"
            com.oplusos.systemui.common.util.LogUtil.i(r1, r4, r2)
            com.oplus.systemui.aod.receiver.AodUpdateReceiver r1 = com.oplus.systemui.aod.receiver.AodUpdateReceiver.getInstance()
            android.content.Context r2 = r0.mContext
            r1.unregister(r2)
            r0.mHasRegisterUpdateReceiver = r6
        L8f:
            java.lang.Class<com.android.keyguard.OplusKeyguardDependencyEx> r0 = com.android.keyguard.OplusKeyguardDependencyEx.class
            com.android.systemui.DependencyEx r1 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r0 = r1.getDependency(r0)
            com.android.keyguard.OplusKeyguardDependencyEx r0 = (com.android.keyguard.OplusKeyguardDependencyEx) r0
            com.android.systemui.aod.OplusDozeServiceEx r0 = r0.getOplusDozeService()
            r0.updateAodIsShow(r6)
            com.oplus.systemui.aod.utils.OplusOSAodManager r0 = com.oplus.systemui.aod.utils.OplusOSAodManager.getInstance()
            r0.setAodIsShow(r6)
            com.oplus.systemui.aod.display.AODDisplayUtil r6 = r5.getAodDisplayUtil()
            r6.removeAODOnDrawableListener()
            com.oplus.systemui.aod.utils.OplusOSAodManager r6 = r5.getOplusOsAodManager()
            r6.mAodDisplayStateChange = r3
            com.oplus.systemui.aod.common.DreamHelper r6 = com.oplus.systemui.aod.common.DreamHelper.getInstance()
            r6.mDreamPolicy = r3
            r6.mCreatedDreamPolicy = r3
            com.oplus.systemui.aod.sensor.AodSensorManager r6 = r5.getAodSensorManager()
            r6.unRegisterSensor()
            com.oplus.systemui.aod.sensor.AodSensorManager r6 = r5.getAodSensorManager()
            r6.clear()
            android.content.Context r5 = r5.context
            com.oplus.systemui.aod.common.NotificationManager r5 = com.oplus.systemui.aod.common.NotificationManager.getInstance(r5)
            java.util.ArrayList r5 = r5.mListeners
            r5.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.controller.BaseAodController.onDreamingDestroyed(boolean):void");
    }

    @Override // com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public void onDreamingStarted(boolean z) {
        Trace.traceBegin(8L, "onDreamingStarted");
        this.dreamingStarted = true;
        if (!z) {
            AODDisplayUtil aodDisplayUtil = getAodDisplayUtil();
            aodDisplayUtil.getClass();
            AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(4);
            aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aodDisplayUtil;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(aODDisplayUtil$$ExternalSyntheticLambda0);
        }
        boolean zIsCurrentAodSwitchEnable = getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable();
        String str = this.TAG;
        if (zIsCurrentAodSwitchEnable) {
            LogUtil.i$default(LogUtil.TAG_AOD, str, KeyguardLogger$$ExternalSyntheticOutline0.m("onDreamingStarted, aod type:", getAodData().getAodType(), ", show wallpaper in aod:", getAodData().shouldShowWallpaperInAOD()), null, 8);
            if (getAodData().mAodOptionsMgr.isCurrentAodEnableImmediateOpen()) {
                LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "onDreamingStarted, Show all day", null, 8);
            } else if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen()) {
                String str2 = this.TAG;
                int beginHour = getAodData().getBeginHour();
                int beginMin = getAodData().getBeginMin();
                LogUtil.i$default(LogUtil.TAG_AOD, str2, Fragment$5$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("onDreamingStarted, Timing display: from ", beginHour, beginMin, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, " to "), getAodData().getEndHour(), getAodData().getEndMin(), UserA11yQsShortcutsRepository.SETTING_SEPARATOR), null, 8);
            } else {
                boolean zIsCurrentEnergySavingOpen = getAodData().mAodOptionsMgr.isCurrentEnergySavingOpen();
                String str3 = this.TAG;
                if (zIsCurrentEnergySavingOpen) {
                    LogUtil.i$default(LogUtil.TAG_AOD, str3, "onDreamingStarted, Energy saving display", null, 8);
                } else {
                    LogUtil.i$default(LogUtil.TAG_AOD, str3, "onDreamingStarted, unrecognized option", null, 8);
                }
            }
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, str, "onDreamingStarted, Switch Close", null, 8);
        }
        if (!OplusWakeUpController.Companion.getInstance(this.context).isEnableTap) {
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isLcdScreenAodModeSupport() && getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                AodViewSingleClickWakeUpHolder.INSTANCE.registerAodViewWakeUpEventCallback(this.context);
            }
        }
        DeviceStateController.getInstance().addCallback(this.stateChangeListener);
        maybeRecreateToSmallFoldAodIfNeeded("onDreamingStarted");
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
            getAodDisplayUtil().setPendingWakingUpAnimForNoneLocalHbmDevice(false);
        }
        Trace.traceEnd(8L);
    }

    public void onDreamingStopped() {
        LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "onDreamingStopped", null, 8);
        this.dreamingStarted = false;
        this.displayStateChangeHandler.removeMessages(103);
        DeviceStateController.getInstance().removeCallback(this.stateChangeListener);
        if (getOplusWakeUpController().isEnableTap) {
            return;
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isLcdScreenAodModeSupport() && getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            AodViewSingleClickWakeUpHolder.INSTANCE.getClass();
            AodViewSingleClickWakeUpHolder.unregisterAodViewWakeUpEventCallback();
        }
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void onFpTouchDown() {
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void onFpTouchUp() {
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void onWakingUpAnimationStart() {
    }

    public void performAodUpdate() {
    }

    public final void reShow(String str) {
        boolean z = this.dreamingStarted;
        String str2 = this.TAG;
        if (!z) {
            LogUtil.i$default(LogUtil.TAG_AOD, str2, Bundler$$ExternalSyntheticOutline0.m("reShow: #", str, ", return when not in dreaming!"), null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, str2, FileProvider$$ExternalSyntheticOutline0.m("reShow: #", str), null, 8);
        BaseAodController$$ExternalSyntheticLambda0 baseAodController$$ExternalSyntheticLambda0 = new BaseAodController$$ExternalSyntheticLambda0(0);
        baseAodController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            baseAodController$$ExternalSyntheticLambda0.invoke();
        } else {
            this.displayStateChangeHandler.post(new BaseAodController$sam$java_lang_Runnable$0(baseAodController$$ExternalSyntheticLambda0));
        }
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void removeCurvedDisplayView(OplusAodCurvedDisplayView oplusAodCurvedDisplayView) {
        if (!this.withCurvedDisplayView) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "removeCurvedDisplayView, not support!", null, 8);
            return;
        }
        getAodData().setShowingCurvedDisplay(false);
        try {
            synchronized (this) {
                if (oplusAodCurvedDisplayView != null) {
                    try {
                        LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "removeCurvedDisplayView", null, 8);
                        ViewParent parent = oplusAodCurvedDisplayView.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(oplusAodCurvedDisplayView);
                        }
                        AodBlackLayout aodBlackLayout = this.aodBlackLayout;
                        if (aodBlackLayout != null) {
                            aodBlackLayout.onInvalidated();
                        }
                    } finally {
                    }
                }
            }
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_AOD, this.TAG, FileProvider$$ExternalSyntheticOutline0.m("removeCurvedDisplayView error: ", e.getMessage()), null, 8);
        }
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void removeDream() {
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void resetBurninPosition() {
    }

    public final void setAodBlackLayout(AodBlackLayout aodBlackLayout) {
        this.aodBlackLayout = aodBlackLayout;
    }

    public final void setAodThreeKeyLayout(AodThreekeyLayout aodThreekeyLayout) {
        this.aodThreeKeyLayout = aodThreekeyLayout;
    }

    public final void setBatteryStatus(BatteryStatus batteryStatus) {
        this.batteryStatus = batteryStatus;
    }

    public final void setCurrentNightMode(int i) {
        this.currentNightMode = i;
    }

    public final void setCurvedDisplayManager(CurvedDisplayManager curvedDisplayManager) {
        this.curvedDisplayManager = curvedDisplayManager;
    }

    public final void setDreamingStarted(boolean z) {
        this.dreamingStarted = z;
    }

    public final void setRootLayout(BaseRootLayout baseRootLayout) {
        this.rootLayout = baseRootLayout;
    }

    public final void setThreeKeyEventManager(ThreeKeyEventManager threeKeyEventManager) {
        this.threeKeyEventManager = threeKeyEventManager;
    }

    public final void setUpdateReceiver(AodControllerUpdateReceiver aodControllerUpdateReceiver) {
        this.updateReceiver = aodControllerUpdateReceiver;
    }

    public final void setWithAodThreeKeyLayout(boolean z) {
        this.withAodThreeKeyLayout = z;
    }

    public final void setWithCurvedDisplayView(boolean z) {
        this.withCurvedDisplayView = z;
    }

    public final void setWithRootLayout(boolean z) {
        this.withRootLayout = z;
    }

    public boolean shouldBlockAodStartShow() {
        if (!getAodManager().isPortrait()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isTablet()) {
                LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "shouldBlockAodStartShow: screen orientation not ready yet", null, 8);
                return true;
            }
        }
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusCoverWindowManager().getState() != 1) {
            return false;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "shouldBlockAodStartShow: Do not start dozing because cover is on", null, 8);
        return true;
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void shouldHideRootLayoutOrNot(boolean z) {
    }

    public void startShow(boolean z) {
        initPrivateComponent(z);
        BaseRootLayout baseRootLayout = this.rootLayout;
        if (baseRootLayout != null) {
            AODDisplayUtil aodDisplayUtil = getAodDisplayUtil();
            if (aodDisplayUtil.mIsRamlessAOD) {
                synchronized (aodDisplayUtil.mAODOnDrawListener) {
                    try {
                        if (aodDisplayUtil.mRootLayout == null) {
                            aodDisplayUtil.mRootLayout = baseRootLayout;
                            baseRootLayout.getViewTreeObserver().addOnDrawListener(aodDisplayUtil.mAODOnDrawListener);
                        }
                    } finally {
                    }
                }
            }
        }
        SurfaceData.getInstance(this.context).initData();
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportCurvedDisplay()) {
            SurfaceData surfaceData = SurfaceData.getInstance(this.context);
            Context context = surfaceData.mContext;
            if ((TextUtils.isEmpty(surfaceData.mSurfaceColorEnable) || TextUtils.isEmpty(AodConstants.getDefaultCurvedDisplayNotiColor(context))) ? false : !TextUtils.equals(r3, r6)) {
                LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "startShow, surfaceswitch is open", null, 8);
                DreamHelper.getInstance().mDreamPolicy = this;
            }
        }
        CurvedDisplayManager curvedDisplayManager = this.curvedDisplayManager;
        if (curvedDisplayManager != null && curvedDisplayManager.checkCurvedState() && this.withCurvedDisplayView) {
            LogUtil.i$default(LogUtil.TAG_AOD, this.TAG, "startShow, registerListener mCurvedDisplayManager", null, 8);
            CurvedDisplayManager curvedDisplayManager2 = this.curvedDisplayManager;
            if (curvedDisplayManager2 != null) {
                NotificationManager notificationManager = NotificationManager.getInstance(curvedDisplayManager2.mContext);
                notificationManager.init();
                notificationManager.addNotificationListener(curvedDisplayManager2);
                notificationManager.registerNotification();
            }
        }
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void updateNextPosition(int i) {
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void updateNotificationIconData() {
    }

    @Override // com.oplus.systemui.aod.common.IDreamPolicy
    public void updateRootBgColor() {
    }
}
