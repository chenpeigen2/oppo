package com.oplus.systemui.aod.controller;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.aodclock.off.BaseRootLayout;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryLayout;
import com.oplus.systemui.aod.aodclock.util.AodAnimationUtils;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.CurvedDisplayManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.plugin.AodDataMigration;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplus.systemui.aod.scene.AodSceneViewHolder;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.notification.mediapanel.AodMediaPromptController;
import com.oplus.systemui.notification.mediapanel.SpotifyMediaBrowserHelper;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.aod.mediapanel.AodMediaController;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;
import com.oplusos.systemui.aod.mediapanel.AodMediaViewStateController;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BaseAodClockLayoutController extends BaseAodController implements MediaDataManager.Listener, OplusOSAodManager.IAodDisplayStateChange {
    public static final Companion Companion = new Companion();
    private static final String METHOD_NOTIFY_AOD_SCENE_SEEDLING = "notifyAodSceneViewSeedling";
    private AodClockLayout aodClockLayout;
    private AodMediaController aodMediaController;
    private AodMediaDataListener aodMediaListener;
    private AodMediaPromptController aodMediaPromptController;
    private AodMediaViewStateController aodMediaViewStateController;
    private AodSceneViewHolder aodSceneManager;
    public boolean aodSceneViewShow;
    private ViewGroup mediaContainerView;
    private final Runnable resetBurnInPositionTask;
    private ValueAnimator rootBgColorBgAnimation;
    private SeedlingPluginManager seedlingPluginManager;
    public int updateCount;
    private final Lazy updateMonitor$delegate;
    public final boolean withAodClockLayout;
    public boolean withLockTipsView;
    public boolean withMediaCapsule;
    public boolean withSeedlingCapsule;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Object $aodPlugin;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ View $view;
        public /* synthetic */ BaseAodClockLayoutController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
            /*
                Method dump skipped, instructions count: 390
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.controller.BaseAodClockLayoutController.AnonymousClass2.run():void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.controller.BaseAodClockLayoutController$startShow$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OplusBiometricAuthControllerEx oplusBiometricAuthController;
            switch (this.$r8$classId) {
                case 0:
                    if (((BaseAodClockLayoutController) this.this$0).getDreamingStarted()) {
                        ((BaseAodClockLayoutController) this.this$0).getAodData().setAodNeedUpdateInFirstTime(true);
                        AodDataMigration.getInstance().unbindAodService(((BaseAodClockLayoutController) this.this$0).getContext());
                        ((BaseAodClockLayoutController) this.this$0).getOplusOsAodManager().mAodDisplayStateChange = (BaseAodClockLayoutController) this.this$0;
                        DreamHelper dreamHelper = DreamHelper.getInstance();
                        BaseAodClockLayoutController baseAodClockLayoutController = (BaseAodClockLayoutController) this.this$0;
                        dreamHelper.mDreamPolicy = baseAodClockLayoutController;
                        CurvedDisplayManager curvedDisplayManager = baseAodClockLayoutController.getCurvedDisplayManager();
                        if (curvedDisplayManager != null) {
                            BaseAodClockLayoutController baseAodClockLayoutController2 = (BaseAodClockLayoutController) this.this$0;
                            if (curvedDisplayManager.checkCurvedState()) {
                                LogUtil.i$default(LogUtil.TAG_AOD, baseAodClockLayoutController2.getTAG(), "registerListener mCurvedDisplayManager", null, 8);
                                NotificationManager notificationManager = NotificationManager.getInstance(curvedDisplayManager.mContext);
                                notificationManager.init();
                                notificationManager.addNotificationListener(curvedDisplayManager);
                                notificationManager.registerNotification();
                            }
                        }
                        ((BaseAodClockLayoutController) this.this$0).getAodSensorManager().registerSensor();
                        boolean zIsUpsideDownEnable = ((BaseAodClockLayoutController) this.this$0).isUpsideDownEnable();
                        if (zIsUpsideDownEnable) {
                            LogUtil.i$default(LogUtil.TAG_AOD, ((BaseAodClockLayoutController) this.this$0).getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("startShow Build.IS_DEBUGGABLE:", Build.IS_DEBUGGABLE), null, 8);
                            AodSensorManager aodSensorManager = ((BaseAodClockLayoutController) this.this$0).getAodSensorManager();
                            aodSensorManager.getClass();
                            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "registerOrientationObserver");
                            ObserverDispatcher.getInstance().registerObserver(AodSensorManager.DEVICE_ORIENTATION_URI, aodSensorManager.mOrientationObserver);
                        }
                        ((BaseAodClockLayoutController) this.this$0).getAodSensorManager().setNeedOrientationListener(zIsUpsideDownEnable);
                        BaseAodController.AodControllerUpdateReceiver updateReceiver = ((BaseAodClockLayoutController) this.this$0).getUpdateReceiver();
                        if (updateReceiver != null) {
                            AodUpdateReceiver.getInstance().addListener(updateReceiver);
                        }
                        ((BaseAodClockLayoutController) this.this$0).updateRootBgColor();
                        BaseRootLayout rootLayout = ((BaseAodClockLayoutController) this.this$0).getRootLayout();
                        if (rootLayout != null) {
                            rootLayout.setVisibility(0);
                        }
                        AodClockLayout aodClockLayout = ((BaseAodClockLayoutController) this.this$0).getAodClockLayout();
                        if (aodClockLayout != null) {
                            aodClockLayout.startDelayShowAod();
                        }
                        OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
                        if (oplusKeyguardDependencyEx != null && (oplusBiometricAuthController = oplusKeyguardDependencyEx.getOplusBiometricAuthController()) != null && oplusBiometricAuthController.isTouchDownNow() && oplusKeyguardDependencyEx.getOplusBiometricAuthController().isFingerprintIconReallyVisible()) {
                            LogUtil.i$default(LogUtil.TAG_AOD, ((BaseAodClockLayoutController) this.this$0).getTAG(), "startShow, fp touch down, hide aod views", null, 8);
                            ((BaseAodClockLayoutController) this.this$0).onFpTouchDown();
                            break;
                        }
                    }
                    break;
                case 1:
                    ((BaseAodClockLayoutController) this.this$0).clearAllComponent();
                    break;
                case 2:
                    BaseAodClockLayoutController.access$resetBurnInPositionInner((BaseAodClockLayoutController) this.this$0);
                    break;
                default:
                    ((BaseAodClockLayoutController$$ExternalSyntheticLambda1) this.this$0).invoke();
                    break;
            }
        }
    }

    public BaseAodClockLayoutController(Context context) {
        super(context);
        this.updateMonitor$delegate = LazyKt__LazyJVMKt.lazy(new BaseAodClockLayoutController$$ExternalSyntheticLambda0());
        this.withAodClockLayout = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.resetBurnInPositionTask = anonymousClass1;
        this.updateCount = -1;
    }

    public static final void access$resetBurnInPositionInner(BaseAodClockLayoutController baseAodClockLayoutController) {
        AodClockLayout aodClockLayout = baseAodClockLayoutController.aodClockLayout;
        if (aodClockLayout != null) {
            aodClockLayout.resetBurninPosition();
        }
    }

    private final KeyguardUpdateMonitor getUpdateMonitor() {
        return (KeyguardUpdateMonitor) this.updateMonitor$delegate.getValue();
    }

    public final void bindAodMediaPanelView(String str) {
        OplusNotificationLogger.logAodMediaPanel(getTAG(), "bindAodMediaPanelView reason = ".concat(str));
        AodMediaController aodMediaController = this.aodMediaController;
        if (aodMediaController != null) {
            ViewGroup viewGroup = this.mediaContainerView;
            if (viewGroup == null) {
                aodMediaController.onMediaShownStateChange(false);
                return;
            }
            AodMediaDataListener aodMediaDataListener = this.aodMediaListener;
            MediaData curData = aodMediaDataListener != null ? aodMediaDataListener.getCurData() : null;
            AodMediaDataListener aodMediaDataListener2 = this.aodMediaListener;
            String curKeyHandling = aodMediaDataListener2 != null ? aodMediaDataListener2.getCurKeyHandling() : null;
            aodMediaController.setRehearsing(false, false);
            if (aodMediaController.bindMediaDataForView(viewGroup, curData, curKeyHandling)) {
                return;
            }
            aodMediaController.onMediaShownStateChange(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bindMediaWhenAodInit(ViewGroup viewGroup, Object obj) {
        MediaData curData;
        Class<? super Object> superclass;
        AodMediaViewStateController aodMediaViewStateController;
        AodMediaPromptController aodMediaPromptController;
        this.mediaContainerView = viewGroup;
        AodMediaDataListener aodMediaDataListener = this.aodMediaListener;
        if (aodMediaDataListener == null) {
            aodMediaDataListener = (AodMediaDataListener) DependencyEx.sDependency.getDependency(AodMediaDataListener.class);
        }
        this.aodMediaListener = aodMediaDataListener;
        AodMediaPromptController aodMediaPromptController2 = this.aodMediaPromptController;
        if (aodMediaPromptController2 == null) {
            aodMediaPromptController2 = (AodMediaPromptController) DependencyEx.sDependency.getDependency(AodMediaPromptController.class);
        }
        this.aodMediaPromptController = aodMediaPromptController2;
        AodMediaDataListener aodMediaDataListener2 = this.aodMediaListener;
        if (aodMediaDataListener2 != null) {
            aodMediaDataListener2.addListener(this);
        }
        AodMediaViewStateController aodMediaViewStateController2 = this.aodMediaViewStateController;
        if (aodMediaViewStateController2 == null) {
            aodMediaViewStateController2 = (AodMediaViewStateController) DependencyEx.sDependency.getDependency(AodMediaViewStateController.class);
        }
        this.aodMediaViewStateController = aodMediaViewStateController2;
        AodMediaController aodMediaController = this.aodMediaController;
        if (aodMediaController == null) {
            aodMediaController = (aodMediaViewStateController2 == null || (aodMediaPromptController = this.aodMediaPromptController) == null) ? null : new AodMediaController(this, getContext(), aodMediaViewStateController2, aodMediaPromptController);
        }
        this.aodMediaController = aodMediaController;
        if (aodMediaController != null) {
            aodMediaController.bindAodManager(obj);
        }
        if ((this instanceof WorkshopAodController) && (aodMediaViewStateController = this.aodMediaViewStateController) != null) {
            aodMediaViewStateController.addListener((AodMediaViewStateController.AodMediaViewStateListener) this);
        }
        AodMediaPromptController aodMediaPromptController3 = this.aodMediaPromptController;
        if (aodMediaPromptController3 != null) {
            aodMediaPromptController3.onBindMediaWhenAodInit(this, this.aodMediaController);
        }
        Class<? super Object> superclass2 = viewGroup.getClass().getSuperclass();
        if (superclass2 != null && (superclass = superclass2.getSuperclass()) != null) {
            Object objMethodInvoke = ReflectionUtils.methodInvoke(viewGroup, superclass, "getGroupLayout", null, new Object[0]);
            AodMediaViewStateController aodMediaViewStateController3 = this.aodMediaViewStateController;
            if (aodMediaViewStateController3 != null) {
                aodMediaViewStateController3.setLayoutDirection(objMethodInvoke);
            }
        }
        AodMediaController aodMediaController2 = this.aodMediaController;
        if (aodMediaController2 != null) {
            aodMediaController2.initPrepare();
        }
        AodMediaDataListener aodMediaDataListener3 = this.aodMediaListener;
        if (aodMediaDataListener3 == null || !aodMediaDataListener3.isAodMediaEnable()) {
            OplusNotificationLogger.logAodMediaPanel(getTAG(), "Aod media disable!");
            AodMediaController aodMediaController3 = this.aodMediaController;
            if (aodMediaController3 != null) {
                aodMediaController3.onMediaShownStateChange(false);
                return;
            }
            return;
        }
        AodMediaDataListener aodMediaDataListener4 = this.aodMediaListener;
        if (aodMediaDataListener4 == null || (curData = aodMediaDataListener4.getCurData()) == null) {
            OplusNotificationLogger.logAodMediaPanel(getTAG(), "Non Aod media data!");
            AodMediaPromptController aodMediaPromptController4 = this.aodMediaPromptController;
            if (aodMediaPromptController4 != null) {
                aodMediaPromptController4.checkTriggerSpotifyMediaService();
            }
            AodMediaController aodMediaController4 = this.aodMediaController;
            if (aodMediaController4 != null) {
                aodMediaController4.onMediaShownStateChange(false);
                return;
            }
            return;
        }
        String packageName = curData.getPackageName();
        if (AodMediaDataListener.Companion.isAodMediaSupport(packageName)) {
            bindAodMediaPanelView("bindMediaWhenAodInit");
            return;
        }
        OplusNotificationLogger.logAodMediaPanel(getTAG(), "Aod media not support for " + packageName);
        AodMediaController aodMediaController5 = this.aodMediaController;
        if (aodMediaController5 != null) {
            aodMediaController5.onMediaShownStateChange(false);
        }
    }

    public final void bindSceneViewHolder(Object obj, View view) {
        if (view == null) {
            LogUtil.w$default(LogUtil.TAG_AOD, getTAG(), "bindSceneViewHolder sceneView is null", null, 8);
            return;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        anonymousClass2.$aodPlugin = obj;
        anonymousClass2.$view = view;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(anonymousClass2);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void clearAllComponent() {
        AodSceneViewHolder aodSceneViewHolder = this.aodSceneManager;
        if (aodSceneViewHolder != null) {
            aodSceneViewHolder.unregisterSceneIntentCallback();
        }
        this.aodSceneManager = null;
        AodClockLayout aodClockLayout = this.aodClockLayout;
        if (aodClockLayout != null) {
            aodClockLayout.removeAodCallbacks();
        }
        AodClockLayout aodClockLayout2 = this.aodClockLayout;
        if (aodClockLayout2 != null) {
            aodClockLayout2.onAodClockLayoutDestroy();
        }
        this.aodClockLayout = null;
        super.clearAllComponent();
    }

    public final AodClockLayout getAodClockLayout() {
        return this.aodClockLayout;
    }

    public final ViewGroup getMediaContainerView() {
        return this.mediaContainerView;
    }

    public final ValueAnimator getRootBgColorBgAnimation() {
        return this.rootBgColorBgAnimation;
    }

    public final int getUpdateCount() {
        return this.updateCount;
    }

    public final boolean getWithLockTipsView() {
        return this.withLockTipsView;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public void handleAodShowingStateChange(Message message) {
        SeedlingPluginManager seedlingPluginManager;
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    AodClockLayout aodClockLayout = this.aodClockLayout;
                    if (aodClockLayout != null) {
                        aodClockLayout.hideClock(i);
                    }
                    AodSceneViewHolder aodSceneViewHolder = this.aodSceneManager;
                    if (aodSceneViewHolder != null) {
                        aodSceneViewHolder.unregisterSceneIntentCallback();
                    }
                    AodMediaController aodMediaController = this.aodMediaController;
                    if (aodMediaController != null) {
                        aodMediaController.unRegisterBlackScreenGestureCallback();
                        return;
                    }
                    return;
                }
                if (i == 4) {
                    AodClockLayout aodClockLayout2 = this.aodClockLayout;
                    if (aodClockLayout2 != null) {
                        aodClockLayout2.showClock(i);
                    }
                    AodSceneViewHolder aodSceneViewHolder2 = this.aodSceneManager;
                    if (aodSceneViewHolder2 != null && this.aodSceneViewShow && (seedlingPluginManager = this.seedlingPluginManager) != null) {
                        aodSceneViewHolder2.registerSceneIntentCallback(seedlingPluginManager);
                    }
                    AodMediaController aodMediaController2 = this.aodMediaController;
                    if (aodMediaController2 != null) {
                        aodMediaController2.registerBlackScreenGestureCallback();
                        return;
                    }
                    return;
                }
                if (i != 6) {
                    if (i == 7) {
                        AodClockLayout aodClockLayout3 = this.aodClockLayout;
                        if (aodClockLayout3 != null) {
                            aodClockLayout3.notifyBrightnessState(true);
                            return;
                        }
                        return;
                    }
                    if (i == 8) {
                        AodClockLayout aodClockLayout4 = this.aodClockLayout;
                        if (aodClockLayout4 != null) {
                            aodClockLayout4.notifyBrightnessState(false);
                            return;
                        }
                        return;
                    }
                    if (i != 13) {
                        if (i != 14) {
                            if (i == 101) {
                                synchronized (this) {
                                    BaseRootLayout rootLayout = getRootLayout();
                                    if (rootLayout != null) {
                                        rootLayout.hideAllViewOrNot(true);
                                    }
                                }
                                return;
                            }
                            if (i == 102) {
                                onFpTouchUpInner();
                                return;
                            }
                            if (i == 104) {
                                if (!getAodData().mAodIsInShow || !(this instanceof WorkshopAodController)) {
                                    reShow("AOD_NIGHT_MODE_CHANGED");
                                    return;
                                }
                                AodClockLayout aodClockLayout5 = this.aodClockLayout;
                                if (aodClockLayout5 != null) {
                                    aodClockLayout5.cancelRunningSetupAnimator();
                                }
                                AODDisplayUtil.getInstance(getContext()).mOplusAODMaskAnimController.doMaskAnimForNightModeChange();
                                return;
                            }
                            if (i == 106) {
                                boolean z = message.arg1 == 1;
                                Object obj = message.obj;
                                updateRootBgColorInner(z, obj instanceof AnimatorListenerAdapter ? (AnimatorListenerAdapter) obj : null);
                                return;
                            } else if (i != 107) {
                                return;
                            }
                        }
                    }
                }
            }
            AodClockLayout aodClockLayout6 = this.aodClockLayout;
            if (aodClockLayout6 != null) {
                aodClockLayout6.showClock(i);
                return;
            }
            return;
        }
        AodClockLayout aodClockLayout7 = this.aodClockLayout;
        if (aodClockLayout7 != null) {
            aodClockLayout7.hideClock(i);
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void hideAodClock() {
        AodClockLayout aodClockLayout = this.aodClockLayout;
        if (aodClockLayout != null) {
            String tag = getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->hide aod for bouncer is showing", "SystemUi--Aod");
            }
            aodClockLayout.setVisibility(4);
            aodClockLayout.setCancelAodByBouncer(true);
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void hideClock(int i) {
        if (getDreamingStarted()) {
            AodClockLayout aodClockLayout = this.aodClockLayout;
            if (aodClockLayout != null) {
                aodClockLayout.hideClock(i);
                return;
            }
            return;
        }
        String tag = getTAG();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->hideClock return because not in dreaming!", "SystemUi--Aod");
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void initPrivateComponent(boolean z) {
        BaseRootLayout rootLayout;
        AodMediaViewStateController aodMediaViewStateController;
        if (z) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "initPrivateComponent byWakeupReceiver true!", null, 8);
            return;
        }
        if (this.aodClockLayout != null) {
            BaseRootLayout rootLayout2 = getRootLayout();
            if (rootLayout2 != null) {
                rootLayout2.removeView(this.aodClockLayout);
            }
            AodClockLayout aodClockLayout = this.aodClockLayout;
            if (aodClockLayout != null) {
                aodClockLayout.removeAodCallbacks();
            }
            AodClockLayout aodClockLayout2 = this.aodClockLayout;
            if (aodClockLayout2 != null) {
                aodClockLayout2.onAodClockLayoutDestroy();
            }
            this.aodClockLayout = null;
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "initPrivateComponent remove redundant aodClockLayout", null, 8);
        }
        boolean z2 = this.withAodClockLayout;
        if (z2) {
            this.aodClockLayout = new AodClockLayout(getContext().getApplicationContext(), this, this.seedlingPluginManager);
        }
        if (this.withMediaCapsule && z2) {
            AodMediaViewStateController aodMediaViewStateController2 = this.aodMediaViewStateController;
            if (aodMediaViewStateController2 != null) {
                aodMediaViewStateController2.shouldReloadResIfNeed();
            }
            AodClockLayout aodClockLayout3 = this.aodClockLayout;
            if (aodClockLayout3 != null && (aodMediaViewStateController = this.aodMediaViewStateController) != null) {
                aodMediaViewStateController.addAodClockView(aodClockLayout3);
            }
        }
        getAodData().setShowSamllFontLanaguage(ArraysKt___ArraysKt.toList(getContext().getResources().getStringArray(R.array.aod_default_view_size)).contains(Locale.getDefault().toLanguageTag()));
        AodData aodData = getAodData();
        aodData.getClass();
        String languageTag = Locale.getDefault().toLanguageTag();
        aodData.setMyMmLanguage(TextUtils.equals(languageTag, "my-MM") || TextUtils.equals(languageTag, "my-ZG"));
        AodClockLayout aodClockLayout4 = this.aodClockLayout;
        if (aodClockLayout4 != null) {
            aodClockLayout4.setVisibility(4);
        }
        AodClockLayout aodClockLayout5 = this.aodClockLayout;
        if (aodClockLayout5 == null || (rootLayout = getRootLayout()) == null) {
            return;
        }
        rootLayout.addView(aodClockLayout5, new FrameLayout.LayoutParams(-2, -2));
    }

    public final boolean isAodMediaExpand() {
        AodMediaController aodMediaController = this.aodMediaController;
        if (aodMediaController != null) {
            return aodMediaController.isAodPanelExpanded();
        }
        return false;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void notifyAodSceneViewSeedling(boolean z) {
        SeedlingPluginManager seedlingPluginManager;
        if (!this.withSeedlingCapsule) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "notifyAodSceneViewSeedling not support!", null, 8);
            return;
        }
        this.aodSceneViewShow = z;
        AodSceneViewHolder aodSceneViewHolder = this.aodSceneManager;
        if (aodSceneViewHolder == null || (seedlingPluginManager = this.seedlingPluginManager) == null) {
            return;
        }
        if (z) {
            aodSceneViewHolder.registerSceneIntentCallback(seedlingPluginManager);
        } else {
            aodSceneViewHolder.unregisterSceneIntentCallback();
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    public final void onDreamingCreated() {
        super.onDreamingCreated();
        getAodData().initAodRegion();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.lifecycle.AodLifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDreamingStopped() {
        /*
            r5 = this;
            super.onDreamingStopped()
            android.os.Handler r0 = r5.getDisplayStateChangeHandler()
            java.lang.Runnable r1 = r5.resetBurnInPositionTask
            r0.removeCallbacks(r1)
            android.os.Handler r0 = r5.getDisplayStateChangeHandler()
            r1 = 101(0x65, float:1.42E-43)
            r0.removeMessages(r1)
            android.os.Handler r0 = r5.getDisplayStateChangeHandler()
            r1 = 102(0x66, float:1.43E-43)
            r0.removeMessages(r1)
            android.os.Handler r0 = r5.getDisplayStateChangeHandler()
            r1 = 106(0x6a, float:1.49E-43)
            r0.removeMessages(r1)
            com.oplus.systemui.aod.controller.BaseAodClockLayoutController$startShow$1 r0 = new com.oplus.systemui.aod.controller.BaseAodClockLayoutController$startShow$1
            r1 = 1
            r0.<init>(r1)
            r0.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplus.systemui.aod.aodclock.constant.AodData r2 = r5.getAodData()
            boolean r2 = r2.mAodIsInShow
            if (r2 == 0) goto L7d
            com.oplusos.systemui.common.feature.FeatureOption r2 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r2.getClass()
            boolean r2 = com.oplusos.systemui.common.feature.FeatureOption.isPlatformMTK()
            if (r2 == 0) goto L46
            goto L55
        L46:
            com.oplus.systemui.biometrics.finger.FingerSwitchHelper$Companion r2 = com.oplus.systemui.biometrics.finger.FingerSwitchHelper.Companion
            android.content.Context r3 = r5.getContext()
            com.oplus.systemui.biometrics.finger.FingerSwitchHelper r2 = r2.getInstance(r3)
            boolean r2 = r2.isFingerprintUnlockEnable()
            r1 = r1 ^ r2
        L55:
            if (r1 == 0) goto L7d
            com.oplus.systemui.aod.aodclock.off.AodClockLayout r1 = r5.aodClockLayout
            r2 = 0
            if (r1 == 0) goto L61
            android.animation.Animator r1 = r1.getDreamingStopAnimate()
            goto L62
        L61:
            r1 = r2
        L62:
            if (r1 == 0) goto L7d
            com.oplus.systemui.aod.controller.BaseAodClockLayoutController$doDreamingStopAnimate$1$1 r3 = new com.oplus.systemui.aod.controller.BaseAodClockLayoutController$doDreamingStopAnimate$1$1
            r3.<init>()
            r1.addListener(r3)
            r1.start()
            java.lang.String r0 = r5.getTAG()
            java.lang.String r1 = "Do dreaming stop anim"
            r3 = 8
            java.lang.String r4 = "Aod"
            com.oplusos.systemui.common.util.LogUtil.i$default(r4, r0, r1, r2, r3)
            goto L80
        L7d:
            r0.run()
        L80:
            r0 = 0
            r5.updateCount = r0
            com.oplus.systemui.aod.controller.BaseAodController$AodControllerUpdateReceiver r1 = r5.getUpdateReceiver()
            if (r1 == 0) goto L90
            com.oplus.systemui.aod.receiver.AodUpdateReceiver r2 = com.oplus.systemui.aod.receiver.AodUpdateReceiver.getInstance()
            r2.removeListener(r1)
        L90:
            com.oplus.systemui.aod.aodclock.off.AodUpdateManager r1 = r5.getAodUpdateManager()
            r1.unregisterWakeupBroadcast()
            r1.unregisterHideBroadcast()
            r1.resetAodAlwaysDisplayTime()
            r1.resetAllUpdateCounter()
            r1.setShowClockFromAwake(r0)
            r1.setIsHideBySpecialRule(r0)
            com.oplus.systemui.aod.sensor.AodSensorManager r1 = r5.getAodSensorManager()
            r1.unregisterHideBroadcast()
            com.oplus.systemui.aod.aodclock.constant.AodData r1 = r5.getAodData()
            r1.setAodIsInShow(r0)
            r1.updateTodayDisplayTimeForUpload(r0)
            java.lang.String r2 = "aod_duration_none"
            r1.mCurrentAodDisplayKey = r2
            r1.setHideFromReset(r0)
            r2 = 0
            r1.setCurrentHideTime(r2)
            r1.setCurrentTime(r2)
            com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils$Companion r1 = com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils.Companion
            android.content.Context r2 = r5.getContext()
            com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils r1 = r1.getInstance(r2)
            r1.updateFingerprintIconAlpha()
            com.oplus.systemui.aod.common.AodManager r1 = r5.getAodManager()
            r1.setCurrentNearState(r0)
            com.oplusos.systemui.aod.mediapanel.AodMediaViewStateController r5 = r5.aodMediaViewStateController
            if (r5 == 0) goto Le1
            r5.removeAodClickLayout()
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.controller.BaseAodClockLayoutController.onDreamingStopped():void");
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public void onEnergySavingNotifyHide() {
        if (!getOplusOsAodManager().mAodIsShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: return for aod is not displayed", null, 8);
            return;
        }
        if (!getAodData().mAodOptionsMgr.isCurrentEnergySavingOpen()) {
            AodFeatureOption.INSTANCE.getClass();
            if (!AodFeatureOption.isVideoModeAodSupport()) {
                LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: energySaving mode is closed", null, 8);
                return;
            }
        }
        if (getAodDisplayUtil().getKeepAodOn() == 1) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide: keep aod on for test!", null, 8);
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onEnergySavingNotifyHide", null, 8);
            getDisplayStateChangeHandler().sendEmptyMessage(3);
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void onFpTouchDown() {
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onFpTouchDown", null, 8);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            synchronized (this) {
                BaseRootLayout rootLayout = getRootLayout();
                if (rootLayout != null) {
                    rootLayout.hideAllViewOrNot(true);
                }
            }
            return;
        }
        Message messageObtainMessage = getDisplayStateChangeHandler().obtainMessage(101);
        if (getDisplayStateChangeHandler().hasMessages(101)) {
            return;
        }
        getDisplayStateChangeHandler().removeMessages(102);
        getDisplayStateChangeHandler().sendMessageAtFrontOfQueue(messageObtainMessage);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void onFpTouchUp() {
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onFpTouchUp", null, 8);
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            onFpTouchUpInner();
            return;
        }
        Message messageObtainMessage = getDisplayStateChangeHandler().obtainMessage(102);
        if (!getDisplayStateChangeHandler().hasMessages(102) || getDisplayStateChangeHandler().hasMessages(101)) {
            getDisplayStateChangeHandler().sendMessageDelayed(messageObtainMessage, 100L);
        }
    }

    public final void onFpTouchUpInner() {
        if (getUpdateMonitor().isFingerprintAuthenticated() || getUpdateMonitor().mKeyguardGoingAway) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onFpTouchUpInner fp touch up: fp auth succeed return", null, 8);
            return;
        }
        if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().getFpFailedAttempts() >= 4 && getUpdateMonitor().isBouncerShowing()) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onFpTouchUpInner fp auth failed 4 times return", null, 8);
            return;
        }
        synchronized (this) {
            BaseRootLayout rootLayout = getRootLayout();
            if (rootLayout != null) {
                rootLayout.hideAllViewOrNot(false);
            }
        }
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        bindAodMediaPanelView("onMediaDataLoaded");
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        unbindAodMedia();
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onNearStateChange(int i) {
        if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext())) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onNearStateChange: checkInDuration false", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onNearStateChange: state = "), null, 8);
        if (i == 0) {
            getDisplayStateChangeHandler().sendEmptyMessage(0);
            return;
        }
        if (i == 1) {
            getDisplayStateChangeHandler().sendEmptyMessage(1);
            return;
        }
        if (i == 4) {
            getDisplayStateChangeHandler().sendEmptyMessage(4);
            return;
        }
        if (i == 107) {
            getDisplayStateChangeHandler().sendEmptyMessage(107);
            return;
        }
        if (i == 6) {
            getDisplayStateChangeHandler().sendEmptyMessage(6);
        } else if (i == 7) {
            getDisplayStateChangeHandler().sendEmptyMessage(7);
        } else {
            if (i != 8) {
                return;
            }
            getDisplayStateChangeHandler().sendEmptyMessage(8);
        }
    }

    @Override // com.oplus.systemui.aod.utils.OplusOSAodManager.IAodDisplayStateChange
    public final void onOrientationUpsideDown(int i) {
        if (getOplusWakeUpController().getProxNear()) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onOrientationUpsideDown: return for proximity sensor is on near state", null, 8);
            return;
        }
        if (!getOplusOsAodManager().mAodIsShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onOrientationUpsideDown: return for aod is not displayed", null, 8);
            return;
        }
        if (getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(getContext())) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "onOrientationUpsideDown: checkInDuration false", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onOrientationUpsideDown: state = "), null, 8);
        if (i == 13 || i == 14) {
            getDisplayStateChangeHandler().sendEmptyMessage(i);
        }
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void performAodUpdate() {
        AodClockLayout aodClockLayout = this.aodClockLayout;
        if (aodClockLayout != null) {
            aodClockLayout.performAodUpdate(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void releaseAodMedia() {
        AodMediaViewStateController aodMediaViewStateController;
        AodMediaDataListener aodMediaDataListener = this.aodMediaListener;
        if (aodMediaDataListener != null) {
            aodMediaDataListener.removeListener(this);
        }
        if ((this instanceof WorkshopAodController) && (aodMediaViewStateController = this.aodMediaViewStateController) != null) {
            aodMediaViewStateController.removeListener((AodMediaViewStateController.AodMediaViewStateListener) this);
        }
        unbindAodMedia();
        AodMediaPromptController aodMediaPromptController = this.aodMediaPromptController;
        if (aodMediaPromptController != null) {
            aodMediaPromptController.onReleasedMedia();
        }
        this.aodMediaPromptController = null;
        AodMediaController aodMediaController = this.aodMediaController;
        if (aodMediaController != null) {
            aodMediaController.release();
        }
        this.aodMediaController = null;
        this.mediaContainerView = null;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void removeDream() {
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "removeDream", null, 8);
        BaseAodClockLayoutController$$ExternalSyntheticLambda1 baseAodClockLayoutController$$ExternalSyntheticLambda1 = new BaseAodClockLayoutController$$ExternalSyntheticLambda1();
        baseAodClockLayoutController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            baseAodClockLayoutController$$ExternalSyntheticLambda1.invoke();
            return;
        }
        Handler displayStateChangeHandler = getDisplayStateChangeHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(3);
        anonymousClass1.this$0 = baseAodClockLayoutController$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        displayStateChangeHandler.postAtFrontOfQueue(anonymousClass1);
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void resetBurninPosition() {
        getDisplayStateChangeHandler().post(this.resetBurnInPositionTask);
    }

    public final void setAodClockLayout(AodClockLayout aodClockLayout) {
        this.aodClockLayout = aodClockLayout;
    }

    public final void setRootBgColorBgAnimation(ValueAnimator valueAnimator) {
        this.rootBgColorBgAnimation = valueAnimator;
    }

    public final void setUpdateCount(int i) {
        this.updateCount = i;
    }

    public final void setWithLockTipsView(boolean z) {
        this.withLockTipsView = z;
    }

    public final boolean shouldAodRootLayoutBeOpaqueSpecialScenes() {
        PowerManager powerManager;
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion() || (powerManager = getPowerManager()) == null || !powerManager.isAmbientDisplaySuppressed()) {
            AodStealthModeManager.INSTANCE.getClass();
            if (!AodStealthModeManager.isStealthSecurityModeEnable() && (!AodManager.getInstance(getContext()).isInCall() || getAodData().mAodIsInShow)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController
    public final void startShow(boolean z) {
        super.startShow(z);
        Handler displayStateChangeHandler = getDisplayStateChangeHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        displayStateChangeHandler.post(anonymousClass1);
    }

    public final void unbindAodMedia() {
        AodMediaPromptController aodMediaPromptController = this.aodMediaPromptController;
        if (aodMediaPromptController != null) {
            aodMediaPromptController.removeMediaPromptRelatedActions();
            SpotifyMediaBrowserHelper.Companion.getInstance().requestDisconnectMediaService();
        }
        ViewGroup viewGroup = this.mediaContainerView;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        AodMediaController aodMediaController = this.aodMediaController;
        if (aodMediaController != null) {
            aodMediaController.unbindMediaData();
        }
    }

    public final void updateBatteryLevel(BatteryLayout batteryLayout) {
        batteryLayout.updateBatteryLevel(getBatteryStatus());
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateNextPosition(int i) {
        AodClockLayout aodClockLayout = this.aodClockLayout;
        if (aodClockLayout == null) {
            return;
        }
        if (aodClockLayout.isCustomPositionUpdate()) {
            AodClockLayout aodClockLayout2 = this.aodClockLayout;
            if (aodClockLayout2 != null) {
                aodClockLayout2.doCustomPositionUpdate(i);
                return;
            }
            return;
        }
        getAodDisplayUtil().getClass();
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), ListPopupWindow$$ExternalSyntheticOutline0.m(i, "updateNextPosition position:"), null, 8);
        AodClockLayout aodClockLayout3 = this.aodClockLayout;
        if (aodClockLayout3 != null) {
            aodClockLayout3.setTranslationY(i);
        }
        AODDisplayUtil aodDisplayUtil = getAodDisplayUtil();
        if (aodDisplayUtil == null || !aodDisplayUtil.mIsRamlessAOD) {
            return;
        }
        aodDisplayUtil.updateViewLocation();
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateNotificationIconData() {
        AodClockLayout aodClockLayout = this.aodClockLayout;
        if (aodClockLayout != null) {
            aodClockLayout.updateNotificationIconData();
        }
    }

    public final void updateRootBgColor(boolean z, AnimatorListenerAdapter animatorListenerAdapter) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            updateRootBgColorInner(z, animatorListenerAdapter);
            return;
        }
        Message messageObtainMessage = getDisplayStateChangeHandler().obtainMessage(106);
        messageObtainMessage.arg1 = z ? 1 : 0;
        messageObtainMessage.obj = animatorListenerAdapter;
        if (getDisplayStateChangeHandler().hasMessages(106)) {
            return;
        }
        getDisplayStateChangeHandler().removeMessages(106);
        getDisplayStateChangeHandler().sendMessageAtFrontOfQueue(messageObtainMessage);
    }

    public final void updateRootBgColorInner(boolean z, AnimatorListenerAdapter animatorListenerAdapter) {
        AodMediaViewStateController aodMediaViewStateController;
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "updateRootBgColorInner return, Called outside of main thread.", null, 8);
            return;
        }
        if (getRootLayout() == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), "updateRootBgColorInner, rootLayout is null !!!", null, 8);
            return;
        }
        ValueAnimator valueAnimator = this.rootBgColorBgAnimation;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() != 0) {
            KeyguardVFXController.Companion companion = KeyguardVFXController.Companion;
            companion.getInstance(getContext()).getClass();
            if (!KeyguardVFXController.shouldDisableSOAVFX() && companion.getInstance(getContext()).mSOAVFXEnable && !companion.getInstance(getContext()).isSOAFullyShowOrInterrupt() && !getAodData().mAodIsInShow && !shouldAodRootLayoutBeOpaqueSpecialScenes() && (!getAodData().mAodOptionsMgr.isCurrentAodSwitchEnable() || !getAodData().mAodOptionsMgr.isCurrentAodEnableTimeOpen() || CommonUtils.checkInDuration(getContext()))) {
                String tag = getTAG();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->updateRootBgColor set background transparent", "SystemUi--Aod");
                }
                BaseRootLayout rootLayout = getRootLayout();
                if (rootLayout != null) {
                    rootLayout.setBackgroundColor(0);
                    return;
                }
                return;
            }
        }
        boolean z2 = this.aodClockLayout == null || needUpdateClock();
        if (!(this instanceof WorkshopAodController) || OplusSubDisplayUtils.Companion.getInstance(getContext()).getSubDisplayShow() || !z2 || (((aodMediaViewStateController = this.aodMediaViewStateController) != null && aodMediaViewStateController.curState == 1) || shouldAodRootLayoutBeOpaqueSpecialScenes())) {
            if (z) {
                ValueAnimator valueAnimatorStartRootBgColorBgAnimation = AodAnimationUtils.startRootBgColorBgAnimation(getRootLayout(), 0, 255, 150);
                valueAnimatorStartRootBgColorBgAnimation.addListener(animatorListenerAdapter);
                this.rootBgColorBgAnimation = valueAnimatorStartRootBgColorBgAnimation;
                valueAnimatorStartRootBgColorBgAnimation.start();
            } else {
                BaseRootLayout rootLayout2 = getRootLayout();
                if (rootLayout2 != null) {
                    rootLayout2.setBackgroundColor(getContext().getColor(R.color.aod_clock_black));
                }
            }
            LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("updateRootBgColor set background aod_clock_black, withAlpha:", z), null, 8);
            return;
        }
        if (z) {
            ValueAnimator valueAnimatorStartRootBgColorBgAnimation2 = AodAnimationUtils.startRootBgColorBgAnimation(getRootLayout(), 255, 0, 250);
            valueAnimatorStartRootBgColorBgAnimation2.addListener(animatorListenerAdapter);
            this.rootBgColorBgAnimation = valueAnimatorStartRootBgColorBgAnimation2;
            valueAnimatorStartRootBgColorBgAnimation2.start();
        } else {
            BaseRootLayout rootLayout3 = getRootLayout();
            if (rootLayout3 != null) {
                rootLayout3.setBackgroundColor(0);
            }
        }
        LogUtil.i$default(LogUtil.TAG_AOD, getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("updateRootBgColor TRANSPARENT, withAlpha:", z), null, 8);
    }

    public final void withSeedlingCapsule(SeedlingPluginManager seedlingPluginManager) {
        this.withSeedlingCapsule = true;
        this.seedlingPluginManager = seedlingPluginManager;
    }

    @Override // com.oplus.systemui.aod.controller.BaseAodController, com.oplus.systemui.aod.common.IDreamPolicy
    public final void updateRootBgColor() {
        updateRootBgColor(false, null);
    }
}
