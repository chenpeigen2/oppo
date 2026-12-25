package com.android.systemui.navigationbar;

import android.content.Context;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Handler;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import android.view.WindowInsets;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.app.displaylib.DisplayDecorationListener;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda11;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.wm.shell.back.BackAnimation;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger$$ExternalSyntheticLambda0;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class TaskbarDelegate implements CommandQueue.Callbacks, LauncherProxyService.LauncherProxyListener, NavigationModeController.ModeChangedListener, Dumpable {
    public int mAppearance;
    public AutoHideController mAutoHideController;
    public final AnonymousClass4 mAutoHideUiElement;
    public BackAnimation mBackAnimation;
    public int mBehavior;
    public final Handler mBgHandler;
    public CommandQueue mCommandQueue;
    public final Context mContext;
    public int mDefaultDisplayId;
    public int mDisabledFlags;
    public final AnonymousClass5 mDisplayDecorationListener;
    public final DisplayManager mDisplayManager;
    public DisplayTracker mDisplayTracker;
    public EdgeBackGestureHandler mEdgeBackGestureHandler;
    public final AnonymousClass1 mGameModeListener;
    public boolean mInitialized;
    public LauncherProxyService mLauncherProxyService;
    public LightBarController mLightBarController;
    public LightBarTransitionsController mLightBarTransitionsController;
    public final LightBarTransitionsController.Factory mLightBarTransitionsControllerFactory;
    public NavBarHelper mNavBarHelper;
    public int mNavbarFlags;
    public final AnonymousClass2 mNavbarTaskbarStateUpdater;
    public final NavigationBarGestureEx mNavigationBarGestureEx;
    public int mNavigationMode;
    public NavigationModeController mNavigationModeController;
    public final TaskbarDelegate$$ExternalSyntheticLambda0 mPipListener;
    public Optional mPipOptional;
    public ScreenPinningNotify mScreenPinningNotify;
    public final StatusBarStateController mStatusBarStateController;
    public SysUiState mSysUiState;
    public int mTaskBarWindowState;
    public TaskStackChangeListeners mTaskStackChangeListeners;
    public final AnonymousClass3 mTaskStackListener;
    public boolean mTaskbarTransientShowing;
    public int mTransitionMode;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.TaskbarDelegate$1, reason: invalid class name */
    public final class AnonymousClass1 implements IObserverListener {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            if (taskbarDelegate.mSysUiState != null) {
                boolean zOplusAllowSystemGestureIgnoringBarVisibility = taskbarDelegate.mNavigationBarGestureEx.oplusAllowSystemGestureIgnoringBarVisibility();
                TaskbarDelegate$1$$ExternalSyntheticOutline0.m("game mode change update sysui flag oplusAllowSystemGestureIgnoringBarVisibility = ", LogUtil.TAG_NAVBAR, "TaskbarDelegate", zOplusAllowSystemGestureIgnoringBarVisibility);
                taskbarDelegate.mSysUiState.setFlag(131072L, zOplusAllowSystemGestureIgnoringBarVisibility).commitUpdate();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.TaskbarDelegate$2, reason: invalid class name */
    public final class AnonymousClass2 implements NavBarHelper.NavbarTaskbarStateUpdater {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAccessibilityServicesState() {
            this.this$0.updateSysuiFlags();
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAssistantAvailable(boolean z, boolean z2) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
                return;
            }
            try {
                taskbarDelegate.mLauncherProxyService.getProxy().onAssistantAvailable(z, z2);
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "onAssistantAvailable() failed, available: " + z, e);
            }
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateRotationWatcherState(int i, Boolean bool) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            if (taskbarDelegate.mInitialized) {
                taskbarDelegate.mEdgeBackGestureHandler.onRotationChanged(i);
            }
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateWallpaperVisibility(int i, boolean z) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
                return;
            }
            try {
                taskbarDelegate.mLauncherProxyService.getProxy().updateWallpaperVisibility(i, z);
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "updateWallpaperVisibility() failed, visible: " + z, e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.TaskbarDelegate$3, reason: invalid class name */
    public final class AnonymousClass3 implements TaskStackChangeListener {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onLockTaskModeChanged(int i) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            ((SysUiStateImpl) taskbarDelegate.mSysUiState.setFlag(1L, i == 2)).commitUpdate(taskbarDelegate.mDefaultDisplayId);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.TaskbarDelegate$4, reason: invalid class name */
    public final class AnonymousClass4 implements AutoHideUiElement {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public final boolean isVisible() {
            return this.this$0.mTaskbarTransientShowing;
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public final void synchronizeState() {
            TaskbarDelegate taskbarDelegate = this.this$0;
            for (Display display : taskbarDelegate.mDisplayTracker.getAllDisplays()) {
                taskbarDelegate.checkNavBarModes(display.getDisplayId());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.TaskbarDelegate$5, reason: invalid class name */
    public final class AnonymousClass5 implements DisplayDecorationListener {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.app.displaylib.DisplayDecorationListener
        public final void onDisplayAddSystemDecorations(int i) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            EdgeBackGestureHandler edgeBackGestureHandler = taskbarDelegate.mEdgeBackGestureHandler;
            if (edgeBackGestureHandler.mIsEnabled) {
                EdgeBackGestureHandler$$ExternalSyntheticLambda11 edgeBackGestureHandler$$ExternalSyntheticLambda11 = new EdgeBackGestureHandler$$ExternalSyntheticLambda11(1);
                edgeBackGestureHandler$$ExternalSyntheticLambda11.f$0 = edgeBackGestureHandler;
                edgeBackGestureHandler$$ExternalSyntheticLambda11.f$1 = i;
                VarHandle.storeStoreFence();
                edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda11);
            }
            if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
                return;
            }
            try {
                taskbarDelegate.mLauncherProxyService.getProxy().onDisplayAddSystemDecorations(i);
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "onDisplayAddSystemDecorations() failed", e);
            }
        }

        @Override // com.android.app.displaylib.DisplayDecorationListener
        public final void onDisplayRemoveSystemDecorations(int i) {
            TaskbarDelegate taskbarDelegate = this.this$0;
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldRemapDisabled()) {
                EdgeBackGestureHandler edgeBackGestureHandler = taskbarDelegate.mEdgeBackGestureHandler;
                edgeBackGestureHandler.getClass();
                EdgeBackGestureHandler$$ExternalSyntheticLambda11 edgeBackGestureHandler$$ExternalSyntheticLambda11 = new EdgeBackGestureHandler$$ExternalSyntheticLambda11(0);
                edgeBackGestureHandler$$ExternalSyntheticLambda11.f$0 = edgeBackGestureHandler;
                edgeBackGestureHandler$$ExternalSyntheticLambda11.f$1 = i;
                VarHandle.storeStoreFence();
                edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda11);
            }
            if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
                return;
            }
            try {
                taskbarDelegate.mLauncherProxyService.getProxy().onDisplayRemoveSystemDecorations(i);
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "onDisplaySystemDecorationsRemoved() failed", e);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.TaskbarDelegate$6, reason: invalid class name */
    public final class AnonymousClass6 implements LightBarTransitionsController.DarkIntensityApplier {
        public /* synthetic */ TaskbarDelegate this$0;

        @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
        public final void applyDarkIntensity(float f) {
            Handler handler = this.this$0.mBgHandler;
            TaskbarDelegate$6$$ExternalSyntheticLambda0 taskbarDelegate$6$$ExternalSyntheticLambda0 = new TaskbarDelegate$6$$ExternalSyntheticLambda0();
            taskbarDelegate$6$$ExternalSyntheticLambda0.f$0 = this;
            taskbarDelegate$6$$ExternalSyntheticLambda0.f$1 = f;
            VarHandle.storeStoreFence();
            handler.post(taskbarDelegate$6$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
        public int getTintAnimationDuration() {
            return 100;
        }
    }

    public TaskbarDelegate(Context context, LightBarTransitionsController.Factory factory, StatusBarKeyguardViewManager statusBarKeyguardViewManager, StatusBarStateController statusBarStateController, NavigationBarGestureEx navigationBarGestureEx, Handler handler) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGameModeListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNavbarTaskbarStateUpdater = anonymousClass2;
        this.mTaskBarWindowState = 0;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = anonymousClass3;
        this.mNavigationMode = -1;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAutoHideUiElement = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayDecorationListener = anonymousClass5;
        this.mLightBarTransitionsControllerFactory = factory;
        this.mContext = context;
        this.mBgHandler = handler;
        this.mDisplayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        TaskbarDelegate$$ExternalSyntheticLambda0 taskbarDelegate$$ExternalSyntheticLambda0 = new TaskbarDelegate$$ExternalSyntheticLambda0(0);
        taskbarDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipListener = taskbarDelegate$$ExternalSyntheticLambda0;
        this.mNavigationBarGestureEx = navigationBarGestureEx;
        statusBarKeyguardViewManager.setTaskbarDelegate(this);
        this.mStatusBarStateController = statusBarStateController;
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void abortTransient(int i, int i2) {
        if (i == this.mDefaultDisplayId && (WindowInsets.Type.navigationBars() & i2) != 0 && this.mTaskbarTransientShowing) {
            this.mTaskbarTransientShowing = false;
            onTransientStateChanged();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionCancelled(int i) {
        appTransitionPending(false);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
        appTransitionPending(false);
    }

    public final void appTransitionPending(boolean z) {
        if (this.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            this.mLauncherProxyService.getProxy().appTransitionPending(z);
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "appTransitionPending() failed, pending: " + z, e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionStarting(int i, long j, long j2, boolean z) {
        appTransitionPending(false);
    }

    public final void checkNavBarModes(int i) {
        if (this.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            this.mLauncherProxyService.getProxy().checkNavBarModes(i);
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "checkNavBarModes() failed", e);
        }
    }

    public final void destroy() {
        if (this.mInitialized) {
            this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
            this.mLauncherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) this);
            this.mNavigationModeController.removeListener(this);
            Log.d("TaskbarDelegate", "Taskbar removeNavTaskStateUpdater displayId = " + this.mContext.getDisplayId());
            this.mNavBarHelper.removeNavTaskStateUpdater(this.mNavbarTaskbarStateUpdater, this.mContext);
            this.mScreenPinningNotify = null;
            this.mAutoHideController.setNavigationBar(null);
            this.mLightBarTransitionsController.destroy();
            ((LightBarControllerImpl) this.mLightBarController).setNavigationBar(null);
            Optional optional = this.mPipOptional;
            TaskbarDelegate$$ExternalSyntheticLambda0 taskbarDelegate$$ExternalSyntheticLambda0 = new TaskbarDelegate$$ExternalSyntheticLambda0(1);
            taskbarDelegate$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(taskbarDelegate$$ExternalSyntheticLambda0);
            this.mTaskStackChangeListeners.unregisterTaskStackListener(this.mTaskStackListener);
            this.mInitialized = false;
            getUtilsStaticToolsEx().setTaskbarStatus(this.mContext, this.mInitialized);
            this.mNavigationBarGestureEx.unRegisterGameModeListener(this.mGameModeListener);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        if (i == this.mDefaultDisplayId) {
            boolean z2 = (this.mDisabledFlags & 16777216) != 0;
            boolean z3 = (16777216 & i2) != 0;
            if (z2 != z3) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "disable recentChanged display=", " old=");
                RectList$$ExternalSyntheticOutline0.m(this.mDisabledFlags, i2, " new=", " recent=", sbM);
                sbM.append(z3);
                Log.i("TaskbarDelegate", sbM.toString());
            }
            this.mDisabledFlags = i2;
            updateSysuiFlags();
        }
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                iLauncherProxy.disable(i, i2, i3, z);
            } else {
                Log.e("LauncherProxyService", "Failed to get launcher proxy for disable flags.");
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call disable()", e);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("TaskbarDelegate (mDefaultDisplayId=" + this.mDefaultDisplayId + "):");
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mNavbarFlags="), this.mNavbarFlags, printWriter, "  mNavigationMode="), this.mNavigationMode, printWriter, "  mDisabledFlags="), this.mDisabledFlags, printWriter, "  mTaskBarWindowState="), this.mTaskBarWindowState, printWriter, "  mBehavior="), this.mBehavior, printWriter, "  mTaskbarTransientShowing="), this.mTaskbarTransientShowing, printWriter);
        this.mEdgeBackGestureHandler.dump(printWriter);
        if ((this.mDisabledFlags & 23068672) != 0) {
            Context context = this.mContext;
            Handler handler = OplusNotificationLogger.LOG_HANDLER;
            OplusNotificationLogger$$ExternalSyntheticLambda0 oplusNotificationLogger$$ExternalSyntheticLambda0 = new OplusNotificationLogger$$ExternalSyntheticLambda0();
            oplusNotificationLogger$$ExternalSyntheticLambda0.f$0 = context;
            VarHandle.storeStoreFence();
            handler.post(oplusNotificationLogger$$ExternalSyntheticLambda0);
        }
    }

    public int getNavigationMode() {
        return this.mNavigationMode;
    }

    public final void init(int i) {
        Trace.beginSection("TaskbarDelegate#init");
        try {
            if (this.mInitialized) {
                return;
            }
            this.mDefaultDisplayId = i;
            NavBarHelper.CurrentSysuiState currentSysuiState = this.mNavBarHelper.getCurrentSysuiState();
            int i2 = currentSysuiState.mWindowStateDisplayId;
            int i3 = this.mDefaultDisplayId;
            if (i2 == i3) {
                this.mTaskBarWindowState = currentSysuiState.mWindowState;
            }
            NavBarHelper navBarHelper = this.mNavBarHelper;
            this.mTaskbarTransientShowing = (navBarHelper.mNavBarShowTransientState.contains(i3) ? (Boolean) navBarHelper.mNavBarShowTransientState.get(i3) : Boolean.FALSE).booleanValue();
            this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
            this.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) this);
            onNavigationModeChanged(this.mNavigationModeController.addListener(this));
            Log.d("TaskbarDelegate", "Taskbar registerNavTaskStateUpdater displayId = " + this.mContext.getDisplayId());
            this.mNavBarHelper.registerNavTaskStateUpdater(this.mNavbarTaskbarStateUpdater, this.mContext);
            this.mScreenPinningNotify = new ScreenPinningNotify(this.mContext.createWindowContext(this.mDisplayManager.getDisplay(i), 2, null));
            updateSysuiFlags();
            this.mAutoHideController.setNavigationBar(this.mAutoHideUiElement);
            ((LightBarControllerImpl) this.mLightBarController).setNavigationBar(this.mLightBarTransitionsController);
            Optional optional = this.mPipOptional;
            TaskbarDelegate$$ExternalSyntheticLambda0 taskbarDelegate$$ExternalSyntheticLambda0 = new TaskbarDelegate$$ExternalSyntheticLambda0(2);
            taskbarDelegate$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            optional.ifPresent(taskbarDelegate$$ExternalSyntheticLambda0);
            this.mEdgeBackGestureHandler.setBackAnimation(this.mBackAnimation);
            this.mEdgeBackGestureHandler.onConfigurationChanged(this.mContext.getResources().getConfiguration());
            this.mTaskStackChangeListeners.registerTaskStackListener(this.mTaskStackListener);
            this.mInitialized = true;
            getUtilsStaticToolsEx().setTaskbarStatus(this.mContext, this.mInitialized);
            this.mNavigationBarGestureEx.registerGameModeListener(this.mGameModeListener);
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayAddSystemDecorations(int i) {
        this.mDisplayDecorationListener.onDisplayAddSystemDecorations(i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoveSystemDecorations(int i) {
        this.mDisplayDecorationListener.onDisplayRemoveSystemDecorations(i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoved(int i) {
        TaskbarDelegate taskbarDelegate = this.mDisplayDecorationListener.this$0;
        EdgeBackGestureHandler edgeBackGestureHandler = taskbarDelegate.mEdgeBackGestureHandler;
        edgeBackGestureHandler.getClass();
        EdgeBackGestureHandler$$ExternalSyntheticLambda11 edgeBackGestureHandler$$ExternalSyntheticLambda11 = new EdgeBackGestureHandler$$ExternalSyntheticLambda11(0);
        edgeBackGestureHandler$$ExternalSyntheticLambda11.f$0 = edgeBackGestureHandler;
        edgeBackGestureHandler$$ExternalSyntheticLambda11.f$1 = i;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda11);
        if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            taskbarDelegate.mLauncherProxyService.getProxy().onDisplayRemoved(i);
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "onDisplayRemoved() failed", e);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavigationMode = i;
        this.mEdgeBackGestureHandler.onNavigationModeChanged(i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRotationProposal(int i, boolean z) {
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                iLauncherProxy.onRotationProposal(i, z);
            } else {
                Log.e("LauncherProxyService", "Failed to get launcher proxy for proposing rotation.");
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onRotationProposal()", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        boolean zUpdateTransitionMode$1;
        this.mLauncherProxyService.onSystemBarAttributesChanged(i, i3);
        this.mLauncherProxyService.onOplusSystemBarAttributesChanged(i, i3, i2, str);
        if (i != this.mDefaultDisplayId) {
            return;
        }
        if (this.mAppearance != i2) {
            this.mAppearance = i2;
            zUpdateTransitionMode$1 = updateTransitionMode$1(NavBarHelper.transitionMode(i2, this.mTaskbarTransientShowing));
        } else {
            zUpdateTransitionMode$1 = false;
        }
        ((LightBarControllerImpl) this.mLightBarController).onNavigationBarAppearanceChanged(i2, this.mTransitionMode, zUpdateTransitionMode$1, z);
        if (this.mBehavior != i3) {
            this.mBehavior = i3;
            updateSysuiFlags();
        }
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void onTaskbarAutohideSuspend$1(boolean z) {
        AutoHideController autoHideController = this.mAutoHideController;
        if (z) {
            ((AutoHideControllerImpl) autoHideController).suspendAutoHide();
        } else {
            ((AutoHideControllerImpl) autoHideController).resumeSuspendedAutoHide();
        }
    }

    public final void onTransientStateChanged() {
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        boolean z = this.mTaskbarTransientShowing;
        edgeBackGestureHandler.mIsNavBarShownTransiently = z;
        NavBarHelper navBarHelper = this.mNavBarHelper;
        navBarHelper.mNavBarShowTransientState.put(this.mDefaultDisplayId, Boolean.valueOf(z));
        int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, this.mTaskbarTransientShowing);
        if (updateTransitionMode$1(iTransitionMode)) {
            LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) this.mLightBarController;
            lightBarControllerImpl.onNavigationBarAppearanceChanged(lightBarControllerImpl.mAppearance, iTransitionMode, true, lightBarControllerImpl.mNavbarColorManagedByIme);
        }
    }

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
        super.setAssistantOverridesRequested(iArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        if (i != this.mDefaultDisplayId) {
            return;
        }
        int iUpdateNavbarFlagsFromIme = Utilities.updateNavbarFlagsFromIme(this.mNavbarFlags, i3, this.mNavBarHelper.isImeVisible(i2), z);
        if (iUpdateNavbarFlagsFromIme == this.mNavbarFlags) {
            return;
        }
        this.mNavbarFlags = iUpdateNavbarFlagsFromIme;
        updateSysuiFlags();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
        LauncherProxyService launcherProxyService = this.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                iLauncherProxy.onNavigationBarLumaSamplingEnabled(i, z);
            } else {
                Log.e("LauncherProxyService", "Failed to get launcher proxy to enable/disable nav bar lumasampling");
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onNavigationBarLumaSamplingEnabled()", e);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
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
        if (i == this.mDefaultDisplayId && i2 == 2 && this.mTaskBarWindowState != i3) {
            this.mTaskBarWindowState = i3;
            updateSysuiFlags();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showPinningEnterExitToast(boolean z) {
        updateSysuiFlags();
        ScreenPinningNotify screenPinningNotify = this.mScreenPinningNotify;
        if (screenPinningNotify == null) {
            return;
        }
        if (z) {
            screenPinningNotify.makeToastAndShow(R.string.screen_pinning_start);
        } else {
            screenPinningNotify.makeToastAndShow(R.string.screen_pinning_exit);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showPinningEscapeToast() {
        updateSysuiFlags();
        ScreenPinningNotify screenPinningNotify = this.mScreenPinningNotify;
        if (screenPinningNotify == null) {
            return;
        }
        screenPinningNotify.showEscapeToast(QuickStepContract.isGesturalMode(this.mNavigationMode), !QuickStepContract.isGesturalMode(this.mNavigationMode));
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showTransient(int i, int i2, boolean z) {
        if (i != this.mDefaultDisplayId || (WindowInsets.Type.navigationBars() & i2) == 0 || this.mTaskbarTransientShowing) {
            return;
        }
        this.mTaskbarTransientShowing = true;
        onTransientStateChanged();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleTaskbar() {
        if (this.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            this.mLauncherProxyService.getProxy().onTaskbarToggled();
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "onTaskbarToggled() failed", e);
        }
    }

    public final void updateSysuiFlags() {
        long a11yButtonState = this.mNavBarHelper.getA11yButtonState();
        ((SysUiStateImpl) this.mSysUiState.setFlag(16L, (a11yButtonState & 16) != 0).setFlag(32L, (a11yButtonState & 32) != 0).setFlag(262144L, (this.mNavbarFlags & 2) != 0).setFlag(1048576L, (this.mNavbarFlags & 4) != 0).setFlag(68719476736L, (this.mNavbarFlags & 1) != 0).setFlag(128L, (this.mDisabledFlags & 16777216) != 0).setFlag(256L, (this.mDisabledFlags & 2097152) != 0).setFlag(4194304L, (this.mDisabledFlags & 4194304) != 0).setFlag(2L, !(this.mTaskBarWindowState == 0)).setFlag(131072L, this.mNavigationBarGestureEx.oplusAllowSystemGestureIgnoringBarVisibility())).commitUpdate(this.mDefaultDisplayId);
    }

    public final boolean updateTransitionMode$1(int i) {
        if (this.mTransitionMode == i) {
            return false;
        }
        this.mTransitionMode = i;
        if (this.mLauncherProxyService.getProxy() != null) {
            try {
                this.mLauncherProxyService.getProxy().onTransitionModeUpdated(i, true);
            } catch (RemoteException e) {
                Log.e("TaskbarDelegate", "onTransitionModeUpdated() failed, barMode: " + i, e);
            }
        }
        AutoHideController autoHideController = this.mAutoHideController;
        if (autoHideController != null) {
            ((AutoHideControllerImpl) autoHideController).touchAutoHide();
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionPending(int i, boolean z) {
        appTransitionPending(true);
    }
}
