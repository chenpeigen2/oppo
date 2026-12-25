package com.android.systemui.navigationbar;

import android.R;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.IRotationWatcher;
import android.view.IWallpaperVisibilityListener;
import android.view.IWindowManager;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.accessibility.AccessibilityButtonModeObserver;
import com.android.systemui.accessibility.AccessibilityButtonTargetsObserver;
import com.android.systemui.accessibility.AccessibilityGestureTargetsObserver;
import com.android.systemui.accessibility.SystemActions;
import com.android.systemui.accessibility.SystemActionsHelper;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.rotation.RotationPolicyUtil;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.navigationbar.EdgeBackGestureHandlerController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavBarHelper implements AccessibilityManager.AccessibilityServicesStateChangeListener, AccessibilityButtonModeObserver.ModeChangedListener, AccessibilityButtonTargetsObserver.TargetsChangedListener, LauncherProxyService.LauncherProxyListener, NavigationModeController.ModeChangedListener, Dumpable, CommandQueue.Callbacks, ConfigurationController.ConfigurationListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public long mA11yButtonState;
    public final AccessibilityButtonModeObserver mAccessibilityButtonModeObserver;
    public final AccessibilityButtonTargetsObserver mAccessibilityButtonTargetsObserver;
    public final AccessibilityGestureTargetsObserver mAccessibilityGestureTargetsObserver;
    public final AccessibilityManager mAccessibilityManager;
    public final AnonymousClass1 mAssistContentObserver;
    public final Lazy mAssistManagerLazy;
    public boolean mAssistantAvailable;
    public final Handler mBgHandler;
    public final CommandQueue mCommandQueue;
    public final ContentResolver mContentResolver;
    public final Context mContext;
    public final int mDefaultDisplayId;
    public final EdgeBackGestureHandler.Factory mEdgeBackGestureHandlerFactory;
    public final Handler mHandler;
    public final KeyguardStateController mKeyguardStateController;
    public boolean mLongPressHomeEnabled;
    public final Executor mMainExecutor;
    public int mNavBarMode;
    public final SparseArray mNavBarShowTransientState;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final IRotationWatcher mRotationWatcher;
    public int mRotationWatcherRotation;
    public final List mStateListeners;
    public final SystemActions mSystemActions;
    public boolean mTogglingNavbarTaskbar;
    public final UserTracker mUserTracker;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;
    public final IWallpaperVisibilityListener mWallpaperVisibilityListener;
    public boolean mWallpaperVisible;
    public int mWindowState;
    public int mWindowStateDisplayId;
    public final IWindowManager mWm;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavBarHelper$2, reason: invalid class name */
    class AnonymousClass2 extends IWallpaperVisibilityListener.Stub {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onWallpaperVisibilityChanged$0(boolean z, int i) {
            NavBarHelper navBarHelper = NavBarHelper.this;
            navBarHelper.mWallpaperVisible = z;
            Iterator it = navBarHelper.mStateListeners.iterator();
            while (it.hasNext()) {
                ((NavbarTaskbarStateUpdater) it.next()).updateWallpaperVisibility(i, z);
            }
        }

        public void onWallpaperVisibilityChanged(boolean z, int i) {
            Handler handler = NavBarHelper.this.mHandler;
            NavBarHelper$2$$ExternalSyntheticLambda0 navBarHelper$2$$ExternalSyntheticLambda0 = new NavBarHelper$2$$ExternalSyntheticLambda0();
            navBarHelper$2$$ExternalSyntheticLambda0.f$0 = this;
            navBarHelper$2$$ExternalSyntheticLambda0.f$1 = z;
            navBarHelper$2$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            handler.post(navBarHelper$2$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavBarHelper$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass3 extends IRotationWatcher.Stub {
        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onRotationChanged$0(Boolean bool) {
            NavBarHelper navBarHelper = NavBarHelper.this;
            int i = navBarHelper.mRotationWatcherRotation;
            Iterator it = navBarHelper.mStateListeners.iterator();
            while (it.hasNext()) {
                ((NavbarTaskbarStateUpdater) it.next()).updateRotationWatcherState(i, bool);
            }
        }

        public void onRotationChanged(int i) {
            Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(NavBarHelper.this.mContext);
            NavBarHelper.this.mRotationWatcherRotation = i;
            int i2 = NavBarHelper.$r8$clinit;
            Fragment$5$$ExternalSyntheticOutline0.m(NavBarHelper.this.mRotationWatcherRotation, "NavBarHelper", new StringBuilder("onRotationChanged  mRotationWatcherRotation = "));
            Handler handler = NavBarHelper.this.mHandler;
            NavBarHelper$$ExternalSyntheticLambda1 navBarHelper$$ExternalSyntheticLambda1 = new NavBarHelper$$ExternalSyntheticLambda1(1);
            navBarHelper$$ExternalSyntheticLambda1.f$0 = this;
            navBarHelper$$ExternalSyntheticLambda1.f$1 = boolIsRotationLocked;
            VarHandle.storeStoreFence();
            handler.post(navBarHelper$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class CurrentSysuiState {
        public int mWindowState;
        public int mWindowStateDisplayId;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface NavbarTaskbarStateUpdater {
        void updateAccessibilityServicesState();

        void updateAssistantAvailable(boolean z, boolean z2);

        void updateRotationWatcherState(int i, Boolean bool);

        void updateWallpaperVisibility(int i, boolean z);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.navigationbar.NavBarHelper$1] */
    public NavBarHelper(Context context, AccessibilityManager accessibilityManager, AccessibilityButtonModeObserver accessibilityButtonModeObserver, AccessibilityButtonTargetsObserver accessibilityButtonTargetsObserver, AccessibilityGestureTargetsObserver accessibilityGestureTargetsObserver, SystemActions systemActions, LauncherProxyService launcherProxyService, Lazy lazy, Lazy lazy2, KeyguardStateController keyguardStateController, NavigationModeController navigationModeController, EdgeBackGestureHandler.Factory factory, IWindowManager iWindowManager, UserTracker userTracker, DisplayTracker displayTracker, NotificationShadeWindowController notificationShadeWindowController, ConfigurationController configurationController, DumpManager dumpManager, CommandQueue commandQueue, Executor executor, Handler handler, OplusCircleToSearchManagerEx oplusCircleToSearchManagerEx) {
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.mHandler = handler2;
        this.mStateListeners = new ArrayList();
        this.mNavBarShowTransientState = new SparseArray();
        this.mAssistContentObserver = new ContentObserver(handler2) { // from class: com.android.systemui.navigationbar.NavBarHelper.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                NavBarHelper navBarHelper = NavBarHelper.this;
                int i = NavBarHelper.$r8$clinit;
                navBarHelper.updateAssistantAvailability();
            }
        };
        this.mWallpaperVisibilityListener = new AnonymousClass2();
        this.mRotationWatcher = new AnonymousClass3();
        if (!launcherProxyService.mIsSystemOrVisibleBgUser) {
            Log.wtf("NavBarHelper", "Unexpected initialization for non-primary user", new Throwable());
        }
        this.mContext = context;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mCommandQueue = commandQueue;
        this.mContentResolver = context.getContentResolver();
        this.mAccessibilityManager = accessibilityManager;
        this.mAssistManagerLazy = lazy;
        this.mKeyguardStateController = keyguardStateController;
        this.mUserTracker = userTracker;
        this.mSystemActions = systemActions;
        this.mAccessibilityButtonModeObserver = accessibilityButtonModeObserver;
        this.mAccessibilityButtonTargetsObserver = accessibilityButtonTargetsObserver;
        this.mAccessibilityGestureTargetsObserver = accessibilityGestureTargetsObserver;
        this.mWm = iWindowManager;
        this.mDefaultDisplayId = displayTracker.getDefaultDisplayId();
        this.mEdgeBackGestureHandlerFactory = factory;
        this.mMainExecutor = executor;
        this.mBgHandler = handler;
        this.mNavBarMode = navigationModeController.addListener(this);
        commandQueue.addCallback((CommandQueue.Callbacks) this);
        configurationController.addCallback(this);
        launcherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) this);
        dumpManager.registerDumpable(this);
        NavBarHelper$$ExternalSyntheticLambda0 navBarHelper$$ExternalSyntheticLambda0 = new NavBarHelper$$ExternalSyntheticLambda0();
        navBarHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oplusCircleToSearchManagerEx.registerObservers(navBarHelper$$ExternalSyntheticLambda0);
    }

    private int getShortcutType() {
        int currentAccessibilityButtonMode = this.mAccessibilityButtonModeObserver.getCurrentAccessibilityButtonMode();
        if (this.mNavBarMode == 2) {
            return 32;
        }
        return currentAccessibilityButtonMode == 0 ? 1 : 0;
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    private void setupOnFirstBar(Context context) {
        this.mAccessibilityManager.addAccessibilityServicesStateChangeListener(this);
        this.mAccessibilityButtonModeObserver.addListener(this);
        this.mAccessibilityButtonTargetsObserver.addListener(this);
        this.mAccessibilityGestureTargetsObserver.addListener(this);
        this.mContentResolver.registerContentObserver(Settings.Secure.getUriFor("assistant"), false, this.mAssistContentObserver, -1);
        this.mContentResolver.registerContentObserver(Settings.Secure.getUriFor(NavBarSettingsValueProxy.KEY_ASSIST_LONG_PRESS_HOME_ENABLED), false, this.mAssistContentObserver, -1);
        this.mContentResolver.registerContentObserver(Settings.Secure.getUriFor("search_all_entrypoints_enabled"), false, this.mAssistContentObserver, -1);
        this.mContentResolver.registerContentObserver(Settings.Secure.getUriFor("assist_touch_gesture_enabled"), false, this.mAssistContentObserver, -1);
        try {
            this.mRotationWatcherRotation = this.mWm.watchRotation(this.mRotationWatcher, this.mDefaultDisplayId);
            Log.d("NavBarHelper", "WatchRotation  mRotationWatcherRotation = " + this.mRotationWatcherRotation);
        } catch (Exception e) {
            Log.w("NavBarHelper", "Failed to register rotation watcher", e);
        }
        try {
            this.mWallpaperVisible = this.mWm.registerWallpaperVisibilityListener(this.mWallpaperVisibilityListener, this.mDefaultDisplayId);
        } catch (Exception e2) {
            Log.w("NavBarHelper", "Failed to register wallpaper visibility listener", e2);
        }
        Log.d("NavBarHelper", "defalut EdgeBackGestureHandler.onNavBarAttached displayId = " + context.getDisplayId());
        getEdgeBackGestureHandler(context).onNavBarAttached();
    }

    public static int transitionMode(int i, boolean z) {
        if (z) {
            return 1;
        }
        if ((i & 6) == 6) {
            return 3;
        }
        if ((i & 4) != 0) {
            return 6;
        }
        if ((i & 2) != 0) {
            return 4;
        }
        if ((i & 64) != 0) {
            return 1;
        }
        return (i & 33554432) != 0 ? 9 : 0;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("NavbarTaskbarFriendster", "  longPressHomeEnabled=", printWriter);
        sbM.append(this.mLongPressHomeEnabled);
        printWriter.println(sbM.toString());
        printWriter.println("  mAssistantTouchGestureEnabled=false");
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mAssistantAvailable="), this.mAssistantAvailable, printWriter, "  mNavBarMode="), this.mNavBarMode, printWriter);
    }

    public long getA11yButtonState() {
        return this.mA11yButtonState;
    }

    public CurrentSysuiState getCurrentSysuiState() {
        CurrentSysuiState currentSysuiState = new CurrentSysuiState();
        currentSysuiState.mWindowStateDisplayId = this.mWindowStateDisplayId;
        currentSysuiState.mWindowState = this.mWindowState;
        VarHandle.storeStoreFence();
        return currentSysuiState;
    }

    public final EdgeBackGestureHandler getEdgeBackGestureHandler(Context context) {
        EdgeBackGestureHandler edgeBackController = EdgeBackGestureHandlerController.getEdgeBackController(context.getDisplayId());
        if (edgeBackController != null) {
            return edgeBackController;
        }
        EdgeBackGestureHandler edgeBackGestureHandlerCreate = this.mEdgeBackGestureHandlerFactory.create(context);
        EdgeBackGestureHandlerController.putEdgeBackController(context.getDisplayId(), edgeBackGestureHandlerCreate);
        return edgeBackGestureHandlerCreate;
    }

    public boolean getLongPressHomeEnabled() {
        return this.mLongPressHomeEnabled;
    }

    public final boolean isImeVisible(int i) {
        ViewGroup windowRootView = this.mNotificationShadeWindowController.getWindowRootView();
        boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing;
        if (windowRootView != null && windowRootView.isAttachedToWindow() && windowRootView.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
            return true;
        }
        return (z || (i & 2) == 0) ? false : true;
    }

    @Override // com.android.systemui.accessibility.AccessibilityButtonModeObserver.ModeChangedListener
    public final void onAccessibilityButtonModeChanged(int i) {
        updateA11yState();
    }

    @Override // com.android.systemui.accessibility.AccessibilityButtonTargetsObserver.TargetsChangedListener
    public final void onAccessibilityButtonTargetsChanged(String str) {
        updateA11yState();
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        updateA11yState();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        getEdgeBackGestureHandler(this.mContext).onConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void onConnectionChanged(boolean z) {
        if (z) {
            Executor executor = this.mMainExecutor;
            NavBarHelper$$ExternalSyntheticLambda0 navBarHelper$$ExternalSyntheticLambda0 = new NavBarHelper$$ExternalSyntheticLambda0();
            navBarHelper$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(navBarHelper$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoveSystemDecorations(int i) {
        this.mNavBarShowTransientState.remove(i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoved(int i) {
        onDisplayRemoveSystemDecorations(i);
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavBarMode = i;
        updateAssistantAvailability();
    }

    public final void registerNavTaskStateUpdater(NavbarTaskbarStateUpdater navbarTaskbarStateUpdater, Context context) {
        if (context.getDisplayId() != this.mDefaultDisplayId) {
            Log.d("NavBarHelper", "sub display EdgeBackGestureHandler.onNavBarAttached displayId = " + context.getDisplayId());
            getEdgeBackGestureHandler(context).onNavBarAttached();
            return;
        }
        this.mStateListeners.add(navbarTaskbarStateUpdater);
        int i = 0;
        if (this.mTogglingNavbarTaskbar || ((ArrayList) this.mStateListeners).size() != 1) {
            navbarTaskbarStateUpdater.updateAccessibilityServicesState();
            navbarTaskbarStateUpdater.updateAssistantAvailable(this.mAssistantAvailable, this.mLongPressHomeEnabled);
        } else {
            setupOnFirstBar(context);
            updateAssistantAvailability();
            updateA11yState();
            this.mCommandQueue.recomputeDisableFlags(this.mContext.getDisplayId(), false);
        }
        navbarTaskbarStateUpdater.updateWallpaperVisibility(this.mDefaultDisplayId, this.mWallpaperVisible);
        Handler handler = this.mBgHandler;
        NavBarHelper$$ExternalSyntheticLambda1 navBarHelper$$ExternalSyntheticLambda1 = new NavBarHelper$$ExternalSyntheticLambda1(i);
        navBarHelper$$ExternalSyntheticLambda1.f$0 = this;
        navBarHelper$$ExternalSyntheticLambda1.f$1 = navbarTaskbarStateUpdater;
        VarHandle.storeStoreFence();
        handler.post(navBarHelper$$ExternalSyntheticLambda1);
    }

    public final void removeNavTaskStateUpdater(NavbarTaskbarStateUpdater navbarTaskbarStateUpdater, Context context) {
        if (context.getDisplayId() != this.mDefaultDisplayId) {
            Log.d("NavBarHelper", "sub display EdgeBackGestureHandler.onNavBarDetached displayId = " + context.getDisplayId());
            getEdgeBackGestureHandler(context).onNavBarDetached();
            return;
        }
        this.mStateListeners.remove(navbarTaskbarStateUpdater);
        if (this.mTogglingNavbarTaskbar || !this.mStateListeners.isEmpty()) {
            return;
        }
        this.mAccessibilityManager.removeAccessibilityServicesStateChangeListener(this);
        this.mAccessibilityButtonModeObserver.removeListener(this);
        this.mAccessibilityButtonTargetsObserver.removeListener(this);
        this.mAccessibilityGestureTargetsObserver.removeListener(this);
        this.mContentResolver.unregisterContentObserver(this.mAssistContentObserver);
        try {
            this.mWm.removeRotationWatcher(this.mRotationWatcher);
        } catch (Exception e) {
            Log.w("NavBarHelper", "Failed to unregister rotation watcher", e);
        }
        try {
            this.mWm.unregisterWallpaperVisibilityListener(this.mWallpaperVisibilityListener, this.mDefaultDisplayId);
        } catch (Exception e2) {
            Log.w("NavBarHelper", "Failed to register wallpaper visibility listener", e2);
        }
        Log.d("NavBarHelper", "default EdgeBackGestureHandler.onNavBarDetached displayId = " + context.getDisplayId());
        getEdgeBackGestureHandler(context).onNavBarDetached();
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public void setAssistantOverridesRequested(int[] iArr) {
        ((AssistManager) this.mAssistManagerLazy.get()).setAssistantOverridesRequested(iArr);
        updateAssistantAvailability();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    public void setTogglingNavbarTaskbar(boolean z) {
        this.mTogglingNavbarTaskbar = z;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        if (i2 != 2) {
            return;
        }
        this.mWindowStateDisplayId = i;
        this.mWindowState = i3;
        getUtilsStaticToolsEx().setNavBarWindowVisible(this.mContext, i3 == 0);
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void startAssistant(Bundle bundle) {
        ((AssistManager) this.mAssistManagerLazy.get()).startAssist$1(bundle);
    }

    @VisibleForTesting
    @SuppressLint({"MissingPermission"})
    public void updateA11yState() {
        int size = this.mAccessibilityManager.getAccessibilityShortcutTargets(getShortcutType()).size();
        long j = this.mA11yButtonState;
        boolean z = size >= 1;
        boolean z2 = size >= 2;
        long j2 = (z2 ? 32L : 0L) | (z ? 16L : 0L);
        this.mA11yButtonState = j2;
        if (j != j2) {
            updateSystemAction(11, z);
            updateSystemAction(12, z2);
        }
        Iterator it = this.mStateListeners.iterator();
        while (it.hasNext()) {
            ((NavbarTaskbarStateUpdater) it.next()).updateAccessibilityServicesState();
        }
    }

    public final void updateAssistantAvailability() {
        this.mAssistantAvailable = getUtilsStaticToolsEx().isAssistantAvailable(this.mContext, this.mNavBarMode, this.mUserTracker.getUserId());
        boolean zIsLongPressHomeEnabled = getUtilsStaticToolsEx().isLongPressHomeEnabled(this.mContext, this.mUserTracker.getUserId());
        this.mLongPressHomeEnabled = zIsLongPressHomeEnabled;
        boolean z = this.mAssistantAvailable;
        Iterator it = this.mStateListeners.iterator();
        while (it.hasNext()) {
            ((NavbarTaskbarStateUpdater) it.next()).updateAssistantAvailable(z, zIsLongPressHomeEnabled);
        }
    }

    public final void updateSystemAction(int i, boolean z) {
        int i2;
        String str;
        SystemActions systemActions = this.mSystemActions;
        if (!z) {
            systemActions.mA11yManager.unregisterSystemAction(i);
            return;
        }
        systemActions.getClass();
        switch (i) {
            case 1:
                i2 = R.string.action_menu_overflow_description;
                str = "SYSTEM_ACTION_BACK";
                break;
            case 2:
                i2 = R.string.activitychooserview_choose_application_error;
                str = "SYSTEM_ACTION_HOME";
                break;
            case 3:
                i2 = R.string.aerr_application;
                str = "SYSTEM_ACTION_RECENTS";
                break;
            case 4:
                i2 = R.string.adbwifi_active_notification_message;
                str = "SYSTEM_ACTION_NOTIFICATIONS";
                break;
            case 5:
                i2 = R.string.add_account_label;
                str = "SYSTEM_ACTION_QUICK_SETTINGS";
                break;
            case 6:
                i2 = R.string.add_account_button_label;
                str = "SYSTEM_ACTION_POWER_DIALOG";
                break;
            case 7:
            case 14:
            default:
                return;
            case 8:
                i2 = R.string.adb_active_notification_message;
                str = "SYSTEM_ACTION_LOCK_SCREEN";
                break;
            case 9:
                i2 = R.string.aerr_application_repeated;
                str = "SYSTEM_ACTION_TAKE_SCREENSHOT";
                break;
            case 10:
                i2 = R.string.activitychooserview_choose_application;
                str = "SYSTEM_ACTION_HEADSET_HOOK";
                break;
            case 11:
                i2 = R.string.addToDictionary;
                str = "SYSTEM_ACTION_ACCESSIBILITY_BUTTON";
                break;
            case 12:
                i2 = R.string.adbwifi_active_notification_title;
                str = "SYSTEM_ACTION_ACCESSIBILITY_BUTTON_MENU";
                break;
            case 13:
                i2 = R.string.activity_resolver_work_profiles_support;
                str = "SYSTEM_ACTION_ACCESSIBILITY_SHORTCUT";
                break;
            case 15:
                i2 = R.string.action_mode_done;
                str = SystemActionsHelper.INTENT_ACTION_ACCESSIBILITY_DISMISS_NOTIFICATION_SHADE;
                break;
            case 16:
                i2 = R.string.activity_resolver_use_once;
                str = "SYSTEM_ACTION_DPAD_UP";
                break;
            case 17:
                i2 = R.string.activity_chooser_view_see_all;
                str = "SYSTEM_ACTION_DPAD_DOWN";
                break;
            case 18:
                i2 = R.string.activity_list_empty;
                str = "SYSTEM_ACTION_DPAD_LEFT";
                break;
            case 19:
                i2 = R.string.activity_resolver_use_always;
                str = "SYSTEM_ACTION_DPAD_RIGHT";
                break;
            case 20:
                i2 = R.string.activity_chooser_view_dialog_title_default;
                str = "SYSTEM_ACTION_DPAD_CENTER";
                break;
            case 21:
                i2 = R.string.adb_debugging_notification_channel_tv;
                str = "SYSTEM_ACTION_MENU";
                break;
            case 22:
                i2 = R.string.adb_active_notification_title;
                str = "SYSTEM_ACTION_MEDIA_PLAY_PAUSE";
                break;
        }
        systemActions.mA11yManager.registerSystemAction(systemActions.createRemoteAction(i2, str), i);
    }
}
