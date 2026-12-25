package com.oplus.systemui.navigationbar;

import android.content.Context;
import android.content.om.IOverlayManager;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.ServiceManager;
import android.widget.Toast;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.navigationbar.NavBarControllerEx;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.navigationbar.NavigationBarController;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.ScreenPinningNotify;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.navigationbar.NavBarReceiver;
import com.oplus.systemui.navigationbar.gesture.NavBarOpenPlatformCustomize;
import com.oplus.systemui.navigationbar.gesture.olivelink.NavBarOliveLinkConnector;
import com.oplus.systemui.navigationbar.gesture.otherbusiness.GestureHomeHandleEventController;
import com.oplus.systemui.navigationbar.gesture.otherbusiness.OtherBusinessManager;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.navigationbar.gesture.sidegesture.OplusNavigationHandle;
import com.oplus.systemui.navigationbar.observer.IpeSlideGestureRejectionObserver;
import com.oplus.systemui.navigationbar.observer.NavButtonsPositionObserver;
import com.oplus.systemui.navigationbar.observer.NavButtonsSwitchDirectObserver;
import com.oplus.systemui.navigationbar.observer.NavGestureProcessObserver;
import com.oplus.systemui.navigationbar.observer.NavStateObserver;
import com.oplus.systemui.navigationbar.observer.OpBreathModeObserver;
import com.oplus.systemui.navigationbar.observer.OplusGameModeObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpCuiObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrDialogObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeButtonWakeUpOcrObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrDialogObserver;
import com.oplus.systemui.navigationbar.observer.OplusHomeHandleWakeUpOcrObserver;
import com.oplus.systemui.navigationbar.observer.OplusKeyboardShortModelObserver;
import com.oplus.systemui.navigationbar.observer.SuperPowerSaveObserver;
import com.oplus.systemui.navigationbar.observer.SwipeSideGestureBackVibrateObserver;
import com.oplus.systemui.navigationbar.observer.SwipeSideGestureBarTypeObserver;
import com.oplus.systemui.navigationbar.observer.SwipeSideGestureHandleCuiObserver;
import com.oplus.systemui.navigationbar.observer.SwipeSideGestureMistouchPreventionObserver;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureBarTypeObserver;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureKeysModeObserver;
import com.oplus.systemui.navigationbar.observer.SwipeUpGestureMistouchPreventionObserver;
import com.oplus.systemui.navigationbar.observer.TaskbarSettingsOberver;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.utils.OplusThemeController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.NavBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.navigationbar.EdgeBackGestureHandlerController;
import com.oplusos.systemui.navigationbar.OplusNavigationBarView;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import com.oplusos.systemui.navigationbar.observer.VirtualKeyCombinationTypeObserver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NavBarController extends NavBarControllerEx implements NavigationModeController.ModeChangedListener, ConfigurationController.ConfigurationListener {
    public final Context mContext;
    public final Handler mHandler;
    public final AnonymousClass1 mKeyguardCallback;
    public final KeyguardStateController mKeyguardStateController;
    public NavBarHelper mNavbarHelper;
    public final NavigationBarController mNavigationBarController;
    public final NavigationModeController mNavigationModeController;
    public final IOverlayManager mOverlayManager;
    public int mSwitchNum = 0;
    public final AnonymousClass2 mThemeListener;
    public final AnonymousClass3 mWakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.NavBarController$1, reason: invalid class name */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ NavBarController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.setKeyguardStateToHandle();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.NavBarController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements OplusThemeController.ThemeListener {
        public /* synthetic */ NavBarController this$0;

        @Override // com.oplus.systemui.utils.OplusThemeController.ThemeListener
        public final void onThemeChanged() {
            NavigationBarController navigationBarController = this.this$0.mNavigationBarController;
            for (int i = 0; i < navigationBarController.getNavigationBars().size(); i++) {
                NavigationBar navigationBarValueAt = navigationBarController.getNavigationBars().valueAt(i);
                if (navigationBarValueAt == null) {
                    LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onThemeChanged: navbar is null");
                } else {
                    OplusNavigationBarView oplusNavigationBarView = (OplusNavigationBarView) navigationBarValueAt.getView();
                    if (oplusNavigationBarView != null) {
                        LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onThemeChanged: update");
                        oplusNavigationBarView.updateMainIcons();
                    }
                }
            }
            for (int i2 = 0; i2 < EdgeBackGestureHandlerController.getEdgeBackHandlerArrs().size(); i2++) {
                EdgeBackGestureHandler edgeBackGestureHandlerValueAt = EdgeBackGestureHandlerController.getEdgeBackHandlerArrs().valueAt(i2);
                if (edgeBackGestureHandlerValueAt.mSideGestureViewManager != null) {
                    if (LogUtil.getNormalDebug()) {
                        ClipboardOverlayView$$ExternalSyntheticOutline0.m(edgeBackGestureHandlerValueAt.mMainDisplayId, LogUtil.TAG_NAVBAR, "EdgeBackGestureHandler", new StringBuilder("updateBackIcon displayId :"));
                    }
                    edgeBackGestureHandlerValueAt.mSideGestureViewManager.updateBackIcon();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.navigationbar.NavBarController$3, reason: invalid class name */
    public final class AnonymousClass3 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ NavBarController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            ScreenPinningNotify screenPinningNotify;
            Toast toast;
            ScreenPinningNotify screenPinningNotify2;
            Toast toast2;
            NavigationBarController navigationBarController = this.this$0.mNavigationBarController;
            if (NavBarUtils.isVirtualKeyMode()) {
                if (navigationBarController.getTaskbarDelegate() != null && navigationBarController.getTaskbarDelegate().mInitialized && (toast2 = (screenPinningNotify2 = navigationBarController.getTaskbarDelegate().mScreenPinningNotify).mPinningEnterExitToast) != null) {
                    toast2.cancel();
                    screenPinningNotify2.mPinningEnterExitToast = null;
                }
                for (int i = 0; i < navigationBarController.getNavigationBars().size(); i++) {
                    NavigationBar navigationBarValueAt = navigationBarController.getNavigationBars().valueAt(i);
                    if (navigationBarValueAt != null && (toast = (screenPinningNotify = navigationBarValueAt.getView().mScreenPinningNotify).mPinningEnterExitToast) != null) {
                        toast.cancel();
                        screenPinningNotify.mPinningEnterExitToast = null;
                    }
                }
            }
        }
    }

    public NavBarController(Context context, Handler handler, NavigationBarController navigationBarController, NavigationModeController navigationModeController, OtherBusinessManager otherBusinessManager, OplusThemeController oplusThemeController, KeyguardStateController keyguardStateController, NavBarHelper navBarHelper, WakefulnessLifecycle wakefulnessLifecycle, ConfigurationController configurationController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mContext = context;
        this.mHandler = handler;
        this.mNavigationBarController = navigationBarController;
        this.mNavigationModeController = navigationModeController;
        navigationModeController.addListener(this);
        this.mKeyguardStateController = keyguardStateController;
        this.mOverlayManager = IOverlayManager.Stub.asInterface(ServiceManager.getService("overlay"));
        NavBarReceiver navBarReceiver = new NavBarReceiver();
        NavBarReceiver.AnonymousClass1 anonymousClass12 = new NavBarReceiver.AnonymousClass1(0);
        anonymousClass12.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass1 anonymousClass13 = new NavBarReceiver.AnonymousClass1(2);
        anonymousClass13.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass1 anonymousClass14 = new NavBarReceiver.AnonymousClass1(3);
        anonymousClass14.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass1 anonymousClass15 = new NavBarReceiver.AnonymousClass1(4);
        anonymousClass15.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass5 anonymousClass5 = new NavBarReceiver.AnonymousClass5();
        anonymousClass5.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass6 anonymousClass6 = new NavBarReceiver.AnonymousClass6();
        NavBarReceiver.AnonymousClass1 anonymousClass16 = new NavBarReceiver.AnonymousClass1(5);
        anonymousClass16.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass1 anonymousClass17 = new NavBarReceiver.AnonymousClass1(6);
        anonymousClass17.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass1 anonymousClass18 = new NavBarReceiver.AnonymousClass1(7);
        anonymousClass18.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass1 anonymousClass19 = new NavBarReceiver.AnonymousClass1(1);
        anonymousClass19.this$0 = navBarReceiver;
        VarHandle.storeStoreFence();
        NavBarReceiver.AnonymousClass11 anonymousClass11 = new NavBarReceiver.AnonymousClass11();
        anonymousClass11.this$0 = navBarReceiver;
        anonymousClass11.mCurrentUser = OsBinderCacheUtils.getCurrentUserId();
        VarHandle.storeStoreFence();
        navBarReceiver.mNavBarController = this;
        navBarReceiver.mContext = context;
        NavStateObserver navStateObserver = NavStateObserver.INSTANCE;
        navStateObserver.registerForUserSwitch(context, false);
        SwipeSideGestureBackVibrateObserver.INSTANCE.registerForUserSwitch(context, false);
        SwipeSideGestureBarTypeObserver swipeSideGestureBarTypeObserver = SwipeSideGestureBarTypeObserver.INSTANCE;
        swipeSideGestureBarTypeObserver.registerForUserSwitch(context, false);
        SwipeSideGestureMistouchPreventionObserver.INSTANCE.registerForUserSwitch(context, false);
        SwipeUpGestureBarTypeObserver swipeUpGestureBarTypeObserver = SwipeUpGestureBarTypeObserver.INSTANCE;
        swipeUpGestureBarTypeObserver.registerForUserSwitch(context, false);
        SwipeUpGestureKeysModeObserver swipeUpGestureKeysModeObserver = SwipeUpGestureKeysModeObserver.INSTANCE;
        swipeUpGestureKeysModeObserver.registerForUserSwitch(context, false);
        SwipeUpGestureMistouchPreventionObserver.INSTANCE.registerForUserSwitch(context, false);
        VirtualKeyCombinationTypeObserver virtualKeyCombinationTypeObserver = VirtualKeyCombinationTypeObserver.INSTANCE;
        virtualKeyCombinationTypeObserver.registerForUserSwitch(context, false);
        SwipeSideGestureHandleCuiObserver.INSTANCE.registerForUserSwitch(context, false);
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            NavBarFeatureOption.INSTANCE.getClass();
            if (NavBarFeatureOption.sIsSupportTaskbar) {
                OplusHomeButtonWakeUpCuiObserver.INSTANCE.registerForUserSwitch(context, false);
            } else {
                OplusHomeButtonWakeUpOcrObserver.INSTANCE.registerForUserSwitch(context, false);
                OplusHomeHandleWakeUpOcrObserver.INSTANCE.registerForUserSwitch(context, false);
                OplusHomeButtonWakeUpOcrDialogObserver.INSTANCE.registerForUserSwitch(context, false);
                OplusHomeHandleWakeUpOcrDialogObserver.INSTANCE.registerForUserSwitch(context, false);
            }
        }
        if (FeatureOption.isSupportNavBarButtonsPosition()) {
            NavButtonsPositionObserver.INSTANCE.registerForUserSwitch(context, false);
            NavButtonsSwitchDirectObserver.INSTANCE.registerForUserSwitch(context, false);
        }
        OplusKeyboardShortModelObserver.INSTANCE.registerForUserSwitch(context, false);
        NavGestureProcessObserver.Companion companion = NavGestureProcessObserver.Companion;
        companion.getInstance().registerForUserSwitch(context, false);
        companion.getInstance().registerForUserSwitch(context, false);
        OpBreathModeObserver.INSTANCE.registerForUserSwitch(context, false);
        TaskbarSettingsOberver taskbarSettingsOberver = TaskbarSettingsOberver.INSTANCE;
        taskbarSettingsOberver.registerForUserSwitch(context, false);
        SuperPowerSaveObserver superPowerSaveObserver = SuperPowerSaveObserver.INSTANCE;
        superPowerSaveObserver.registerForUserSwitch(context, false);
        OplusGameModeObserver.INSTANCE.registerForUserSwitch(context, false);
        IpeSlideGestureRejectionObserver.INSTANCE.registerForUserSwitch(context, false);
        NavBarOliveLinkConnector.INSTANCE.start(context, NavBarOliveLinkConnector.SEP_NAV_BAR_NAME);
        navStateObserver.addListener(anonymousClass12);
        swipeSideGestureBarTypeObserver.addListener(anonymousClass13);
        swipeUpGestureBarTypeObserver.addListener(anonymousClass14);
        swipeUpGestureKeysModeObserver.addListener(anonymousClass15);
        virtualKeyCombinationTypeObserver.addListener(anonymousClass16);
        if (FeatureOption.isSupportNavBarButtonsPosition()) {
            NavButtonsPositionObserver.INSTANCE.addListener(anonymousClass17);
            NavButtonsSwitchDirectObserver.INSTANCE.addListener(anonymousClass18);
        }
        if (FeatureOption.isFoldDevice()) {
            DeviceStateController.getInstance().addCallback(anonymousClass5);
        }
        taskbarSettingsOberver.addListener(anonymousClass19);
        superPowerSaveObserver.addListener(anonymousClass11);
        TaskStackChangeListeners.getInstance().registerTaskStackListener(anonymousClass6);
        onNavStateChange(navStateObserver.getNavState());
        VarHandle.storeStoreFence();
        NavBarOpenPlatformCustomize.Companion.getInstance(context);
        otherBusinessManager.initOtherBusinessManager();
        NavBarController$$ExternalSyntheticLambda1 navBarController$$ExternalSyntheticLambda1 = new NavBarController$$ExternalSyntheticLambda1(0);
        navBarController$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(navBarController$$ExternalSyntheticLambda1);
        configurationController.addCallback(this);
        if (oplusThemeController != null) {
            oplusThemeController.addCallback(anonymousClass2);
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        wakefulnessLifecycle.mObservers.add(anonymousClass3);
    }

    private OplusNavigationHandle getHomeHandle() {
        for (NavigationBar navigationBar : getNavigationBars()) {
            if (navigationBar.getView() != null && navigationBar.getView().getHomeHandle() != null) {
                return (OplusNavigationHandle) navigationBar.getView().getHomeHandle().getCurrentView();
            }
        }
        return null;
    }

    private List<NavigationBar> getNavigationBars() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            NavigationBarController navigationBarController = this.mNavigationBarController;
            if (i >= navigationBarController.getNavigationBars().size()) {
                return arrayList;
            }
            NavigationBar navigationBarValueAt = navigationBarController.getNavigationBars().valueAt(i);
            if (navigationBarValueAt != null) {
                arrayList.add(navigationBarValueAt);
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NAVBAR, "NavBarController", "navbar is null");
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isOverlayInfoAvailable(int r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = ", exception: "
            java.lang.String r1 = ", userId: "
            java.lang.String r2 = "Cannot get Overlay info - apk: "
            java.lang.String r3 = "NavBarController"
            java.lang.String r4 = "NavBar"
            android.content.om.IOverlayManager r5 = r5.mOverlayManager     // Catch: java.lang.Exception -> L11 android.os.RemoteException -> L13
            android.content.om.OverlayInfo r5 = r5.getOverlayInfo(r7, r6)     // Catch: java.lang.Exception -> L11 android.os.RemoteException -> L13
            goto L33
        L11:
            r5 = move-exception
            goto L15
        L13:
            r5 = move-exception
            goto L24
        L15:
            java.lang.StringBuilder r6 = androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0.m4621m(r6, r2, r7, r1, r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.oplusos.systemui.common.util.LogUtil.e(r4, r3, r5)
            goto L32
        L24:
            java.lang.StringBuilder r6 = androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0.m4621m(r6, r2, r7, r1, r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.oplusos.systemui.common.util.LogUtil.e(r4, r3, r5)
        L32:
            r5 = 0
        L33:
            if (r5 == 0) goto L37
            r5 = 1
            goto L38
        L37:
            r5 = 0
        L38:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.NavBarController.isOverlayInfoAvailable(int, java.lang.String):boolean");
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        NavBarFeatureOption.INSTANCE.getClass();
        if (NavBarFeatureOption.sIsSupportTaskbar) {
            setKeyguardStateToHandle();
        }
    }

    public final void onNavStateChange(int i) {
        int i2 = 0;
        NavigationModeController navigationModeController = this.mNavigationModeController;
        if (i == 0 || i == 1) {
            navigationModeController.updateCurrentInteractionMode(0);
            int currentInteractionMode = navigationModeController.getCurrentInteractionMode();
            int i3 = QuickStepContract.$r8$clinit;
            if (currentInteractionMode != 0) {
                LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onNavStateChange: 3buttons");
                setCurrentSystemNavigationMode(this.mOverlayManager, "system_nav_3buttons");
            }
        } else if (i == 2) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isTablet() || FeatureOption.isFoldDevice()) {
                NavBarSettingsValueProxy.setNavState(this.mContext, 3);
                LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "change swipe_up to swipe_side");
            } else {
                navigationModeController.updateCurrentInteractionMode(2);
                if (!QuickStepContract.isGesturalMode(navigationModeController.getCurrentInteractionMode())) {
                    LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onNavStateChange: swipe up gesture");
                    setCurrentSystemNavigationMode(this.mOverlayManager, "system_nav_gestural");
                }
            }
        } else if (i == 3) {
            navigationModeController.updateCurrentInteractionMode(2);
            if (!QuickStepContract.isGesturalMode(navigationModeController.getCurrentInteractionMode())) {
                LogUtil.i(LogUtil.TAG_NAVBAR, "NavBarController", "onNavStateChange: gesture");
                setCurrentSystemNavigationMode(this.mOverlayManager, "system_nav_gestural");
            }
        }
        NavBarController$$ExternalSyntheticLambda0 navBarController$$ExternalSyntheticLambda0 = new NavBarController$$ExternalSyntheticLambda0(i2);
        navBarController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHandler.post(navBarController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOverlayChanged() {
        /*
            r6 = this;
            android.content.Context r0 = r6.mContext
            int r1 = com.android.systemui.oplusutils.OsBinderCacheUtils.getCurrentUserId()
            int r0 = com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy.getKIDSMode(r0, r1)
            r1 = 1
            if (r0 == r1) goto L63
            boolean r0 = com.oplusos.systemui.util.OpUtils.sIsClosedSuperFirewall
            if (r0 == 0) goto L12
            goto L63
        L12:
            com.oplus.systemui.navigationbar.observer.NavStateObserver r0 = com.oplus.systemui.navigationbar.observer.NavStateObserver.INSTANCE
            int r0 = r0.getNavState()
            com.android.systemui.navigationbar.NavigationModeController r2 = r6.mNavigationModeController
            int r2 = r2.getCurrentInteractionMode()
            if (r0 != 0) goto L25
            int r3 = com.android.systemui.shared.system.QuickStepContract.$r8$clinit
            if (r2 != 0) goto L25
            goto L31
        L25:
            r3 = 2
            r4 = 3
            if (r0 == r3) goto L2b
            if (r0 != r4) goto L35
        L2b:
            boolean r5 = com.android.systemui.shared.system.QuickStepContract.isGesturalMode(r2)
            if (r5 == 0) goto L35
        L31:
            r0 = 0
            r6.mSwitchNum = r0
            return
        L35:
            if (r0 != 0) goto L3c
            int r5 = com.android.systemui.shared.system.QuickStepContract.$r8$clinit
            if (r2 != 0) goto L3c
            goto L63
        L3c:
            if (r0 == r3) goto L40
            if (r0 != r4) goto L47
        L40:
            boolean r3 = com.android.systemui.shared.system.QuickStepContract.isGesturalMode(r2)
            if (r3 == 0) goto L47
            goto L63
        L47:
            int r3 = r6.mSwitchNum
            if (r3 >= r4) goto L63
            java.lang.String r3 = "onOverlayChanged: navState = "
            java.lang.String r4 = " ,NavbarMode = "
            java.lang.String r2 = androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0.m(r0, r2, r3, r4)
            java.lang.String r3 = "NavBar"
            java.lang.String r4 = "NavBarController"
            com.oplusos.systemui.common.util.LogUtil.i(r3, r4, r2)
            int r2 = r6.mSwitchNum
            int r2 = r2 + r1
            r6.mSwitchNum = r2
            r6.onNavStateChange(r0)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.navigationbar.NavBarController.onOverlayChanged():void");
    }

    public final void setCurrentSystemNavigationMode(IOverlayManager iOverlayManager, String str) {
        NavBarController$$ExternalSyntheticLambda2 navBarController$$ExternalSyntheticLambda2 = new NavBarController$$ExternalSyntheticLambda2();
        navBarController$$ExternalSyntheticLambda2.f$0 = this;
        navBarController$$ExternalSyntheticLambda2.f$1 = iOverlayManager;
        navBarController$$ExternalSyntheticLambda2.f$2 = str;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(navBarController$$ExternalSyntheticLambda2);
    }

    public final void setKeyguardStateToHandle() {
        OplusNavigationHandle homeHandle = getHomeHandle();
        if (homeHandle != null) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
            homeHandle.setKeyguardState(keyguardStateControllerImpl.mShowing);
            GestureHomeHandleEventController.INSTANCE.setKeyguardState(keyguardStateControllerImpl.mShowing);
        }
    }
}
