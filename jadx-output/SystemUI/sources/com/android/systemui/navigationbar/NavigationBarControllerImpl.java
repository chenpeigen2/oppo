package com.android.systemui.navigationbar;

import android.app.StatusBarManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.View;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.app.displaylib.DisplayDecorationListener;
import com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.statusbar.RegisterStatusBarResult;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.display.flags.WmCallbackForSysDecorFlag;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarComponent;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.TaskbarDelegate;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.navigationbar.views.NavigationBar$$ExternalSyntheticLambda0;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.shared.navigationbar.RegionSamplingHelper;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.Utils;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.pip.Pip;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NavigationBarControllerImpl implements CommandQueue.Callbacks, ConfigurationController.ConfigurationListener, NavigationModeController.ModeChangedListener, Dumpable, NavigationBarController {
    public boolean isOldConfigTablet;
    public final AnonymousClass1 mCommandQueueCallbacks;
    public final InterestingConfigChanges mConfigChanges;
    public final Context mContext;
    public final AnonymousClass2 mDisplayDecorationListener;
    public final DisplayManager mDisplayManager;
    public final DisplayTracker mDisplayTracker;
    public final Executor mExecutor;

    @VisibleForTesting
    boolean mIsLargeScreen;

    @VisibleForTesting
    boolean mIsPhone;
    public final NavBarHelper mNavBarHelper;
    public int mNavMode;
    public final NavigationBarComponent.Factory mNavigationBarComponentFactory;
    public final NavigationBarGestureEx mNavigationBarGestureEx;
    public final NavigationBarSubDisplayEx mNavigationBarSubDisplayEx;
    public final LauncherProxyService mOverviewProxyService;
    public final TaskbarDelegate mTaskbarDelegate;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;

    @VisibleForTesting
    SparseArray<NavigationBar> mNavigationBars = new SparseArray<>();
    public final SparseBooleanArray mHasNavBarOrTaskbar = new SparseBooleanArray();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavigationBarControllerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements CommandQueue.Callbacks {
        public /* synthetic */ NavigationBarControllerImpl this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onDisplayAddSystemDecorations(int i) {
            if (WmCallbackForSysDecorFlag.isEnabled()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Legacy code path not supported when com.android.window.flags.enable_sys_decors_callbacks_via_wm is enabled.");
                return;
            }
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            navigationBarControllerImpl.mDisplayDecorationListener.onDisplayAddSystemDecorations(i);
            navigationBarControllerImpl.mIsLargeScreen = navigationBarControllerImpl.mNavigationBarGestureEx.isTablet(navigationBarControllerImpl.mContext);
            ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onDisplayReady: displayId=", " mIsLargeScreen = "), navigationBarControllerImpl.mIsLargeScreen);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onDisplayRemoveSystemDecorations(int i) {
            if (WmCallbackForSysDecorFlag.isEnabled()) {
                Path$$ExternalSyntheticBUOutline0.m$1("Legacy code path not supported when com.android.window.flags.enable_sys_decors_callbacks_via_wm is enabled.");
            } else {
                this.this$0.mDisplayDecorationListener.onDisplayRemoveSystemDecorations(i);
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onDisplayRemoved(int i) {
            this.this$0.mDisplayDecorationListener.onDisplayRemoveSystemDecorations(i);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setNavigationBarLumaSamplingEnabled(int i, boolean z) {
            NavigationBar navigationBar = this.this$0.getNavigationBar(i);
            if (navigationBar != null) {
                navigationBar.setNavigationBarLumaSamplingEnabled(z);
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
        public final void showPinningEnterExitToast(boolean z) {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            NavigationBarView navigationBarView = navigationBarControllerImpl.getNavigationBarView(navigationBarControllerImpl.mContext.getDisplayId());
            if (navigationBarView != null) {
                ScreenPinningNotify screenPinningNotify = navigationBarView.mScreenPinningNotify;
                if (z) {
                    screenPinningNotify.makeToastAndShow(R.string.screen_pinning_start);
                } else {
                    screenPinningNotify.makeToastAndShow(R.string.screen_pinning_exit);
                }
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void showPinningEscapeToast() {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            NavigationBarView navigationBarView = navigationBarControllerImpl.getNavigationBarView(navigationBarControllerImpl.mContext.getDisplayId());
            if (navigationBarView != null) {
                navigationBarView.mScreenPinningNotify.showEscapeToast(navigationBarView.mNavBarMode == 2, navigationBarView.getRecentsButton().getVisibility() == 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavigationBarControllerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements DisplayDecorationListener {
        public /* synthetic */ NavigationBarControllerImpl this$0;

        @Override // com.android.app.displaylib.DisplayDecorationListener
        public final void onDisplayAddSystemDecorations(int i) {
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            if (DesktopExperienceFlags.ENABLE_DISPLAY_CONTENT_MODE_MANAGEMENT.isTrue()) {
                try {
                    navigationBarControllerImpl.mHasNavBarOrTaskbar.put(i, WindowManagerGlobal.getWindowManagerService().hasNavigationBar(i));
                } catch (RemoteException e) {
                    Log.w("NavigationBarControllerImpl", "Cannot get WindowManager.", e);
                }
            }
            Display display = navigationBarControllerImpl.mDisplayManager.getDisplay(i);
            Context context = navigationBarControllerImpl.mContext;
            navigationBarControllerImpl.mIsLargeScreen = Utilities.isLargeScreen(WindowManagerUtils.getWindowManager(context), context.getResources());
            if (navigationBarControllerImpl.mNavigationBars.get(i) == null) {
                navigationBarControllerImpl.createNavigationBar(display, null, null);
            }
        }

        @Override // com.android.app.displaylib.DisplayDecorationListener
        public final void onDisplayRemoveSystemDecorations(int i) {
            NavigationBar navigationBar;
            NavigationBarControllerImpl navigationBarControllerImpl = this.this$0;
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFoldRemapDisabled() && (navigationBar = navigationBarControllerImpl.mNavigationBars.get(i)) != null) {
                navigationBar.destroyView();
                navigationBarControllerImpl.mNavigationBars.remove(i);
            }
            navigationBarControllerImpl.mHasNavBarOrTaskbar.delete(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.NavigationBarControllerImpl$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ Display val$display;
        public /* synthetic */ NavigationBar val$navBar;
        public /* synthetic */ RegisterStatusBarResult val$result;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (this.val$result != null) {
                NavigationBar navigationBar = this.val$navBar;
                int displayId = this.val$display.getDisplayId();
                RegisterStatusBarResult registerStatusBarResult = this.val$result;
                navigationBar.setImeWindowStatus(displayId, registerStatusBarResult.mImeWindowVis, registerStatusBarResult.mImeBackDisposition, registerStatusBarResult.mShowImeSwitcherButton);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public NavigationBarControllerImpl(Context context, LauncherProxyService launcherProxyService, NavigationModeController navigationModeController, SysUiState sysUiState, CommandQueue commandQueue, Executor executor, ConfigurationController configurationController, NavBarHelper navBarHelper, TaskbarDelegate taskbarDelegate, NavigationBarComponent.Factory factory, DumpManager dumpManager, AutoHideControllerStore autoHideControllerStore, LightBarController lightBarController, TaskStackChangeListeners taskStackChangeListeners, Optional<Pip> optional, Optional<BackAnimation> optional2, SecureSettings secureSettings, NavigationBarSubDisplayEx navigationBarSubDisplayEx, NavigationBarGestureEx navigationBarGestureEx, DisplayTracker displayTracker, DeviceStateManager deviceStateManager, DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat, CoroutineDispatcher coroutineDispatcher) {
        this.isOldConfigTablet = false;
        InterestingConfigChanges interestingConfigChanges = new InterestingConfigChanges(1073746688);
        this.mConfigChanges = interestingConfigChanges;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandQueueCallbacks = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayDecorationListener = anonymousClass2;
        this.mContext = context;
        this.mExecutor = executor;
        this.mNavigationBarComponentFactory = factory;
        this.mDisplayTracker = displayTracker;
        this.mDisplayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass1);
        if (WmCallbackForSysDecorFlag.isEnabled()) {
            displaysWithDecorationsRepositoryCompat.registerDisplayDecorationListener(anonymousClass2, coroutineDispatcher);
        }
        configurationController.addCallback(this);
        interestingConfigChanges.applyNewConfig(context.getResources());
        this.mNavMode = navigationModeController.addListener(this);
        this.mNavBarHelper = navBarHelper;
        this.mTaskbarDelegate = taskbarDelegate;
        AutoHideController autoHideController = (AutoHideController) autoHideControllerStore.forDisplay(context.getDisplayId());
        BackAnimation backAnimationOrElse = optional2.orElse(null);
        taskbarDelegate.mCommandQueue = commandQueue;
        taskbarDelegate.mLauncherProxyService = launcherProxyService;
        taskbarDelegate.mNavBarHelper = navBarHelper;
        taskbarDelegate.mNavigationModeController = navigationModeController;
        taskbarDelegate.mSysUiState = sysUiState;
        dumpManager.registerDumpable(taskbarDelegate);
        taskbarDelegate.mAutoHideController = autoHideController;
        taskbarDelegate.mLightBarController = lightBarController;
        taskbarDelegate.mPipOptional = optional;
        taskbarDelegate.mBackAnimation = backAnimationOrElse;
        LightBarTransitionsController.Factory factory2 = taskbarDelegate.mLightBarTransitionsControllerFactory;
        TaskbarDelegate.AnonymousClass6 anonymousClass6 = new TaskbarDelegate.AnonymousClass6();
        anonymousClass6.this$0 = taskbarDelegate;
        VarHandle.storeStoreFence();
        taskbarDelegate.mLightBarTransitionsController = factory2.create(anonymousClass6);
        taskbarDelegate.mTaskStackChangeListeners = taskStackChangeListeners;
        Log.d("TaskbarDelegate", " taskbar mEdgeBackGestureHandler create  display id = " + taskbarDelegate.mContext.getDisplayId());
        taskbarDelegate.mEdgeBackGestureHandler = navBarHelper.getEdgeBackGestureHandler(taskbarDelegate.mContext);
        taskbarDelegate.mDisplayTracker = displayTracker;
        displaysWithDecorationsRepositoryCompat.registerDisplayDecorationListener(taskbarDelegate.mDisplayDecorationListener, coroutineDispatcher);
        this.mNavigationBarSubDisplayEx = navigationBarSubDisplayEx;
        this.mNavigationBarGestureEx = navigationBarGestureEx;
        this.mOverviewProxyService = launcherProxyService;
        boolean zIsTablet = navigationBarGestureEx.isTablet(context);
        this.mIsLargeScreen = zIsTablet;
        this.isOldConfigTablet = zIsTablet;
        LogUtil.i(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", "NavigationBarController  mIsLargeScreen = " + this.mIsLargeScreen + "  isOldConfigTablet = " + this.isOldConfigTablet);
        context.getResources();
        this.mIsPhone = Utils.isDeviceFoldable(deviceStateManager) ^ true;
        dumpManager.registerDumpable(this);
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    public final boolean canCreateNavBarOrTaskBar(int i) {
        if (this.mHasNavBarOrTaskbar.indexOfKey(i) > -1) {
            return this.mHasNavBarOrTaskbar.get(i);
        }
        try {
            boolean zHasNavigationBar = WindowManagerGlobal.getWindowManagerService().hasNavigationBar(i);
            this.mHasNavBarOrTaskbar.put(i, zHasNavigationBar);
            return zHasNavigationBar;
        } catch (RemoteException e) {
            Log.w("NavigationBarControllerImpl", "Cannot get WindowManager.", e);
            return false;
        }
    }

    public final void checkNavBarModes(int i) {
        NavigationBar navigationBar = this.mNavigationBars.get(i);
        if (navigationBar != null) {
            navigationBar.checkNavBarModes();
        } else {
            this.mTaskbarDelegate.checkNavBarModes(i);
        }
    }

    @VisibleForTesting
    public void createNavigationBar(Display display, Bundle bundle, RegisterStatusBarResult registerStatusBarResult) {
        if (display == null) {
            return;
        }
        int displayId = display.getDisplayId();
        boolean z = displayId == this.mDisplayTracker.getDefaultDisplayId();
        if (!canCreateNavBarOrTaskBar(displayId)) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(displayId, "canCreateNavBarOrTaskBar displayId=", LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl");
                return;
            }
            return;
        }
        boolean zIsEnableExternalDisplay = getUtilsStaticToolsEx().isEnableExternalDisplay(display);
        NavigationBarSubDisplayEx navigationBarSubDisplayEx = this.mNavigationBarSubDisplayEx;
        if (!zIsEnableExternalDisplay || z || !DesktopExperienceFlags.ENABLE_TASKBAR_CONNECTED_DISPLAYS.isTrue() || (navigationBarSubDisplayEx.isSecondaryDisplay(this.mContext, displayId) && CustomizeFeatureOption.sIsSupportMiniApp)) {
            if (z && initializeTaskbarIfNecessary()) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", "isOnDefaultDisplay and initTaskbar return");
                    return;
                }
                return;
            }
            if (this.mNavigationBars.get(displayId) != null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", "do not createNavigationBar because display " + displayId + " has already created navigationBar");
                    return;
                }
                return;
            }
            Context context = this.mContext;
            if (navigationBarSubDisplayEx.isSecondaryDisplay(context, context.getDisplayId()) && !CustomizeFeatureOption.sIsSupportMiniApp) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", "this sub display does not support gesture nav");
                    return;
                }
                return;
            }
            Context contextCreateDisplayContext = this.mContext;
            if (!z) {
                contextCreateDisplayContext = contextCreateDisplayContext.createDisplayContext(display);
            }
            NavigationBar navigationBar = this.mNavigationBarComponentFactory.create(contextCreateDisplayContext, bundle).getNavigationBar();
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(displayId, "createNavigationBar displayId=", LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl");
            }
            navigationBar.init();
            this.mNavigationBars.put(displayId, navigationBar);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.val$result = registerStatusBarResult;
            anonymousClass3.val$navBar = navigationBar;
            anonymousClass3.val$display = display;
            VarHandle.storeStoreFence();
            View view = navigationBar.mView;
            if (view != null) {
                view.addOnAttachStateChangeListener(anonymousClass3);
            }
        }
    }

    public final void disableAnimationsDuringHide(int i, long j) {
        NavigationBar navigationBar = this.mNavigationBars.get(i);
        if (navigationBar != null) {
            ((NavigationBarView) navigationBar.mView).setLayoutTransitionsEnabled(false);
            navigationBar.mHandler.postDelayed(navigationBar.mEnableLayoutTransitions, j + 448);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) throws Resources.NotFoundException {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mIsLargeScreen="), this.mIsLargeScreen, printWriter, "mNavMode="), this.mNavMode, printWriter);
        for (int i = 0; i < this.mNavigationBars.size(); i++) {
            if (i > 0) {
                printWriter.println();
            }
            NavigationBar navigationBarValueAt = this.mNavigationBars.valueAt(i);
            printWriter.println("NavigationBar (displayId=" + navigationBarValueAt.mDisplayId + "):");
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mStartingQuickSwitchRotation="), navigationBarValueAt.mStartingQuickSwitchRotation, printWriter, "  mCurrentRotation="), navigationBarValueAt.mCurrentRotation, printWriter, "  mHomeButtonLongPressDurationMs=");
            sbM.append(navigationBarValueAt.mHomeButtonLongPressDurationMs);
            printWriter.println(sbM.toString());
            printWriter.println("  mOverrideHomeButtonLongPressDurationMs=" + navigationBarValueAt.mOverrideHomeButtonLongPressDurationMs);
            printWriter.println("  mOverrideHomeButtonLongPressSlopMultiplier=" + navigationBarValueAt.mOverrideHomeButtonLongPressSlopMultiplier);
            StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mLongPressHomeEnabled="), navigationBarValueAt.mLongPressHomeEnabled, printWriter, "  mNavigationBarWindowState=");
            sbM2.append(StatusBarManager.windowStateToString(navigationBarValueAt.mNavigationBarWindowState));
            printWriter.println(sbM2.toString());
            printWriter.println("  mNavbarFlags=" + StatusBarManager.navbarFlagsToString(navigationBarValueAt.mNavbarFlags));
            printWriter.println("  mTransitionMode=".concat(BarTransitions.modeToString$1(navigationBarValueAt.mTransitionMode)));
            StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mTransientShown="), navigationBarValueAt.mTransientShown, printWriter, "  mTransientShownFromGestureOnSystemBar="), navigationBarValueAt.mTransientShownFromGestureOnSystemBar, printWriter, "  mScreenPinningActive=");
            sbM3.append(navigationBarValueAt.mScreenPinningActive);
            printWriter.println(sbM3.toString());
            CentralSurfaces.dumpBarTransitions(printWriter, "mNavigationBarView", navigationBarValueAt.getBarTransitions());
            printWriter.println("  mOrientedHandleSamplingRegion: " + navigationBarValueAt.mOrientedHandleSamplingRegion);
            View view = navigationBarValueAt.mView;
            if (view != null) {
                ((NavigationBarView) view).dump(printWriter);
            }
            RegionSamplingHelper regionSamplingHelper = navigationBarValueAt.mRegionSamplingHelper;
            regionSamplingHelper.getClass();
            printWriter.println("RegionSamplingHelper:");
            printWriter.println("\tsampleView isAttached: " + regionSamplingHelper.mSampledView.isAttachedToWindow());
            StringBuilder sb = new StringBuilder("\tsampleView isScValid: ");
            sb.append(regionSamplingHelper.mSampledView.isAttachedToWindow() ? Boolean.valueOf(regionSamplingHelper.mSampledView.getViewRootImpl().getSurfaceControl().isValid()) : "notAttached");
            printWriter.println(sb.toString());
            StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("\tmSamplingEnabled: "), regionSamplingHelper.mSamplingEnabled, printWriter, "\tmSamplingListenerRegistered: "), regionSamplingHelper.mSamplingListenerRegistered, printWriter, "\tmSamplingRequestBounds: ");
            sbM4.append(regionSamplingHelper.mSamplingRequestBounds);
            printWriter.println(sbM4.toString());
            printWriter.println("\tmRegisteredSamplingBounds: " + regionSamplingHelper.mRegisteredSamplingBounds);
            StringBuilder sbM5 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("\tmLastMedianLuma: "), regionSamplingHelper.mLastMedianLuma, printWriter, "\tmCurrentMedianLuma: "), regionSamplingHelper.mCurrentMedianLuma, printWriter, "\tmWindowVisible: "), regionSamplingHelper.mWindowVisible, printWriter, "\tmWindowHasBlurs: "), regionSamplingHelper.mWindowHasBlurs, printWriter, "\tmWaitingOnDraw: "), regionSamplingHelper.mWaitingOnDraw, printWriter, "\tmRegisteredStopLayer: ");
            sbM5.append(regionSamplingHelper.mRegisteredStopLayer);
            printWriter.println(sbM5.toString());
            printWriter.println("\tmWrappedStopLayer: " + regionSamplingHelper.mWrappedStopLayer);
            OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("\tmIsDestroyed: "), regionSamplingHelper.mIsDestroyed, printWriter);
            AutoHideController autoHideController = navigationBarValueAt.mAutoHideController;
            if (autoHideController != null) {
                autoHideController.dump(printWriter);
            }
        }
    }

    public final void finishBarAnimations(int i) {
        NavigationBar navigationBar = this.mNavigationBars.get(i);
        if (navigationBar != null) {
            if (navigationBar.getBarTransitions() != null) {
                BarTransitions.BarBackgroundDrawable barBackgroundDrawable = navigationBar.getBarTransitions().mBarBackground;
                if (barBackgroundDrawable.mAnimating) {
                    barBackgroundDrawable.mAnimating = false;
                    barBackgroundDrawable.invalidateSelf();
                    return;
                }
                return;
            }
            return;
        }
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            taskbarDelegate.mLauncherProxyService.getProxy().finishBarAnimations(i);
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "finishBarAnimations() failed", e);
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationBarController
    public NavigationBar getDefaultNavigationBar() {
        return this.mNavigationBars.get(this.mDisplayTracker.getDefaultDisplayId());
    }

    @Override // com.android.systemui.navigationbar.NavigationBarController
    public NavigationBarView getDefaultNavigationBarView() {
        return getNavigationBarView(this.mDisplayTracker.getDefaultDisplayId());
    }

    public final NavigationBar getNavigationBar(int i) {
        return this.mNavigationBars.get(i);
    }

    public final NavigationBarView getNavigationBarView(int i) {
        NavigationBar navigationBar = getNavigationBar(i);
        if (navigationBar == null) {
            return null;
        }
        return navigationBar.getView();
    }

    @Override // com.android.systemui.navigationbar.NavigationBarController
    public SparseArray<NavigationBar> getNavigationBars() {
        return this.mNavigationBars;
    }

    @Override // com.android.systemui.navigationbar.NavigationBarController
    public TaskbarDelegate getTaskbarDelegate() {
        return this.mTaskbarDelegate;
    }

    public final boolean initializeTaskbarIfNecessary() {
        NavBarHelper navBarHelper = this.mNavBarHelper;
        int displayId = this.mContext.getDisplayId();
        boolean zIsEnableTaskbar = getUtilsStaticToolsEx().isEnableTaskbar(this.mContext);
        boolean z = zIsEnableTaskbar && supportsTaskbar() && canCreateNavBarOrTaskBar(displayId);
        LogUtil.i(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", KeyguardLogger$$ExternalSyntheticOutline0.m(RowView$$ExternalSyntheticOutline0.m(" taskbarStart = ", " mIsLargeScreen = ", zIsEnableTaskbar), this.mIsLargeScreen, "taskbarEnabled = ", z));
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        if (!z) {
            taskbarDelegate.destroy();
            return z;
        }
        Trace.beginSection("NavigationBarController#initializeTaskbarIfNecessary");
        navBarHelper.setTogglingNavbarTaskbar(this.mNavigationBars.contains(displayId));
        NavigationBar navigationBar = this.mNavigationBars.get(displayId);
        if (navigationBar != null) {
            navigationBar.destroyView();
            this.mNavigationBars.remove(displayId);
        }
        taskbarDelegate.init(displayId);
        navBarHelper.setTogglingNavbarTaskbar(false);
        Trace.endSection();
        return z;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        this.mIsLargeScreen = this.mNavigationBarGestureEx.isTablet(this.mContext);
        boolean zApplyNewConfig = this.mConfigChanges.applyNewConfig(this.mContext.getResources());
        boolean z = this.mIsLargeScreen;
        int i = 0;
        boolean z2 = z != this.isOldConfigTablet;
        this.isOldConfigTablet = z;
        StringBuilder sb = new StringBuilder("NavbarController: newConfig=");
        sb.append(configuration);
        sb.append(" mTaskbarDelegate initialized=");
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        KeyguardLogger$$ExternalSyntheticOutline0.m(" willApplyConfigToNavbars=", " navBarCount=", sb, taskbarDelegate.mInitialized, zApplyNewConfig);
        sb.append(this.mNavigationBars.size());
        sb.append(" largeScreenChanged= ");
        sb.append(z2);
        sb.append(" mIsLargeScreen= ");
        sb.append(this.mIsLargeScreen);
        sb.append(" isOldConfigTablet= ");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", sb, this.isOldConfigTablet);
        if (taskbarDelegate.mInitialized) {
            taskbarDelegate.mEdgeBackGestureHandler.onConfigurationChanged(configuration);
            if (zApplyNewConfig) {
                EdgeBackGestureHandler edgeBackGestureHandler = taskbarDelegate.mEdgeBackGestureHandler;
                edgeBackGestureHandler.getClass();
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(8);
                edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = edgeBackGestureHandler;
                VarHandle.storeStoreFence();
                edgeBackGestureHandler.runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda2);
            }
        }
        if (z2 && updateNavbarForTaskbar()) {
            LogUtil.i(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", "onConfigChanged  return");
            return;
        }
        if (!zApplyNewConfig) {
            while (i < this.mNavigationBars.size()) {
                this.mNavigationBars.valueAt(i).onConfigurationChanged(configuration);
                i++;
            }
            return;
        }
        while (i < this.mNavigationBars.size()) {
            NavigationBar navigationBar = this.mNavigationBars.get(this.mNavigationBars.keyAt(i));
            if (navigationBar != null && navigationBar.getView() != null) {
                navigationBar.getView().resizeView();
                navigationBar.onConfigurationChanged(configuration);
            }
            i++;
        }
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mNavMode, LogUtil.TAG_NAVBAR, "b/182478748", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "NavigationBarController.onNavModeChanged: mode=", " mNavMode="));
        }
        int i2 = this.mNavMode;
        if (i2 == i) {
            return;
        }
        this.mNavMode = i;
        Executor executor = this.mExecutor;
        NavigationBarControllerImpl$$ExternalSyntheticLambda0 navigationBarControllerImpl$$ExternalSyntheticLambda0 = new NavigationBarControllerImpl$$ExternalSyntheticLambda0();
        navigationBarControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        navigationBarControllerImpl$$ExternalSyntheticLambda0.f$1 = i2;
        VarHandle.storeStoreFence();
        executor.execute(navigationBarControllerImpl$$ExternalSyntheticLambda0);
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

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @VisibleForTesting
    public boolean supportsTaskbar() {
        return this.mIsLargeScreen;
    }

    public final void touchAutoDim(int i) {
        NavigationBar navigationBar = this.mNavigationBars.get(i);
        boolean z = true;
        if (navigationBar != null) {
            NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = navigationBar.mAutoDim;
            Handler handler = navigationBar.mHandler;
            if (navigationBar.getBarTransitions() != null) {
                navigationBar.getBarTransitions().setAutoDim(false);
            }
            handler.removeCallbacks(navigationBar$$ExternalSyntheticLambda0);
            int state = navigationBar.mStatusBarStateController.getState();
            if (state == 1 || state == 2) {
                return;
            }
            handler.postDelayed(navigationBar$$ExternalSyntheticLambda0, 2250L);
            return;
        }
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            int state2 = taskbarDelegate.mStatusBarStateController.getState();
            if (state2 == 1 || state2 == 2) {
                z = false;
            }
            taskbarDelegate.mLauncherProxyService.getProxy().touchAutoDim(i, z);
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "touchAutoDim() failed", e);
        }
    }

    public final void transitionTo(int i, int i2) {
        NavigationBar navigationBar = this.mNavigationBars.get(i);
        if (navigationBar != null) {
            if (navigationBar.getBarTransitions() != null) {
                navigationBar.getBarTransitions().transitionTo(i2, true);
                return;
            }
            return;
        }
        TaskbarDelegate taskbarDelegate = this.mTaskbarDelegate;
        if (taskbarDelegate.mLauncherProxyService.getProxy() == null) {
            return;
        }
        try {
            taskbarDelegate.mLauncherProxyService.getProxy().transitionTo(i, i2, true);
        } catch (RemoteException e) {
            Log.e("TaskbarDelegate", "transitionTo() failed, barMode: " + i2, e);
        }
    }

    public final boolean updateNavbarForTaskbar() {
        boolean zInitializeTaskbarIfNecessary = initializeTaskbarIfNecessary();
        if (!zInitializeTaskbarIfNecessary && this.mNavigationBars.get(this.mContext.getDisplayId()) == null && OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
            LogUtil.i(LogUtil.TAG_NAVBAR, "NavigationBarControllerImpl", "updateNavbarForTaskbar createNavigationBar");
            createNavigationBar(this.mContext.getDisplay(), null, null);
        }
        return zInitializeTaskbarIfNecessary;
    }
}
