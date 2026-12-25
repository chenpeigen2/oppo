package com.android.systemui.shade;

import android.app.IActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import android.view.IWindow;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor;
import com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.scene.ui.view.WindowRootViewComponent;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplus.systemui.shade.OplusNotificationShadeWindowControllerExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NotificationShadeWindowControllerImpl implements NotificationShadeWindowController, Dumpable, ConfigurationController.ConfigurationListener {
    public final AuthController mAuthController;
    public final Executor mBackgroundExecutor;
    public final SysuiColorExtractor mColorExtractor;
    public final Lazy mCommunalSceneInteractor;
    public final Context mContext;
    public int mDeferWindowLayoutParams;
    public final DozeParameters mDozeParameters;
    public final Lazy mExt;
    public NotificationShadeWindowController.ForcePluginOpenListener mForcePluginOpenListener;
    public boolean mHasTopUi;
    public final KeyguardBypassController mKeyguardBypassController;
    public final float mKeyguardMaxRefreshRate;
    public final float mKeyguardPreferredRefreshRate;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public boolean mLastKeyguardRotationAllowed;
    public NotificationShadeWindowController.OtherwisedCollapsedListener mListener;
    public final long mLockScreenDisplayTimeout;
    public final ShadeWindowLogger mLogger;
    public WindowManager.LayoutParams mLp;
    public final WindowManager.LayoutParams mLpChanged;
    public final NotificationShadeWindowModel mNotificationShadeWindowModel;
    public Consumer mScrimsVisibilityListener;
    public final Lazy mShadeInteractorLazy;
    public final WindowManager.LayoutParams mShadeWindowLayoutParams;
    public final AnonymousClass1 mStateListener;
    public final Lazy mUserInteractor;
    public final UserTracker.Callback mUserTrackerCallback;
    public final WindowManager mWindowManager;
    public WindowRootView mWindowRootView;
    public final WindowRootViewComponent.Factory mWindowRootViewComponentFactory;
    public final NotificationShadeWindowState mCurrentState = new NotificationShadeWindowState();
    public final ArrayList mCallbacks = new ArrayList();
    public final NotificationShadeWindowState.Buffer mStateBuffer = new NotificationShadeWindowState.Buffer();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationShadeWindowControllerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ NotificationShadeWindowControllerImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            this.this$0.setDozing(z);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDreamingChanged(boolean z) {
            this.this$0.setDreaming(z);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.setStatusBarState(i);
        }
    }

    public NotificationShadeWindowControllerImpl(Context context, WindowRootViewComponent.Factory factory, WindowManager windowManager, IActivityManager iActivityManager, DozeParameters dozeParameters, StatusBarStateController statusBarStateController, ConfigurationController configurationController, KeyguardViewMediator keyguardViewMediator, KeyguardBypassController keyguardBypassController, Executor executor, Executor executor2, SysuiColorExtractor sysuiColorExtractor, DumpManager dumpManager, KeyguardStateController keyguardStateController, AuthController authController, Lazy lazy, ShadeWindowLogger shadeWindowLogger, Lazy lazy2, UserTracker userTracker, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy3, NotificationShadeWindowModel notificationShadeWindowModel, Lazy lazy4, WindowManager.LayoutParams layoutParams, TopUiController topUiController, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, JavaAdapter javaAdapter) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = anonymousClass2;
        this.mContext = context;
        this.mWindowRootViewComponentFactory = factory;
        this.mWindowManager = windowManager;
        this.mDozeParameters = dozeParameters;
        this.mKeyguardStateController = keyguardStateController;
        this.mLogger = shadeWindowLogger;
        this.mShadeWindowLayoutParams = layoutParams;
        dozeParameters.getScreenBrightnessDoze();
        this.mLpChanged = new WindowManager.LayoutParams();
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mBackgroundExecutor = executor2;
        this.mColorExtractor = sysuiColorExtractor;
        this.mNotificationShadeWindowModel = notificationShadeWindowModel;
        dumpManager.registerCriticalDumpable("{slow}NotificationShadeWindowControllerImpl", this);
        this.mAuthController = authController;
        this.mUserInteractor = lazy2;
        this.mCommunalSceneInteractor = lazy4;
        this.mLastKeyguardRotationAllowed = ((KeyguardStateControllerImpl) keyguardStateController).mOplusKeyguardStateController.isKeyguardScreenRotationAllowed();
        this.mLockScreenDisplayTimeout = context.getResources().getInteger(R.integer.config_lockScreenDisplayTimeout);
        this.mShadeInteractorLazy = lazy;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mExt = lazy3;
        ((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) statusBarStateController)).addCallback(anonymousClass1, 1);
        configurationController.addCallback(this);
        userTracker.addCallback(anonymousClass2, executor);
        float refreshRate = -1.0f;
        if (context.getResources().getInteger(R.integer.config_keyguardRefreshRate) > -1.0f) {
            Display.Mode[] systemSupportedModes = context.getDisplay().getSystemSupportedModes();
            int length = systemSupportedModes.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Display.Mode mode = systemSupportedModes[i];
                if (Math.abs(mode.getRefreshRate() - r8) <= 0.1d) {
                    refreshRate = mode.getRefreshRate();
                    break;
                }
                i++;
            }
        }
        this.mKeyguardPreferredRefreshRate = refreshRate;
        this.mKeyguardMaxRefreshRate = context.getResources().getInteger(R.integer.config_keyguardMaxRefreshRate);
    }

    private void setKeyguardDark(boolean z) {
        int systemUiVisibility = this.mWindowRootView.getSystemUiVisibility();
        this.mWindowRootView.setSystemUiVisibility(z ? systemUiVisibility | 8208 : systemUiVisibility & (-8209));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStatusBarState(int i) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.statusBarState = i;
        apply(notificationShadeWindowState);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void apply(com.android.systemui.shade.NotificationShadeWindowState r41) {
        /*
            Method dump skipped, instructions count: 1017
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationShadeWindowControllerImpl.apply(com.android.systemui.shade.NotificationShadeWindowState):void");
    }

    public final void applyWindowLayoutParams() {
        WindowManager.LayoutParams layoutParams;
        if (this.mDeferWindowLayoutParams != 0 || (layoutParams = this.mLp) == null || layoutParams.copyFrom(this.mLpChanged) == 0) {
            return;
        }
        Trace.beginSection("updateViewLayout");
        this.mWindowManager.updateViewLayout(this.mWindowRootView, this.mLp);
        Trace.endSection();
    }

    public final void batchApplyWindowLayoutParams(Runnable runnable) {
        this.mDeferWindowLayoutParams++;
        runnable.run();
        this.mDeferWindowLayoutParams--;
        applyWindowLayoutParams();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("NotificationShadeWindowController:", "  mKeyguardMaxRefreshRate=", printWriter), this.mKeyguardMaxRefreshRate, printWriter, "  mKeyguardPreferredRefreshRate="), this.mKeyguardPreferredRefreshRate, printWriter, "  preferredMinDisplayRefreshRate="), this.mLpChanged.preferredMinDisplayRefreshRate, printWriter, "  preferredMaxDisplayRefreshRate="), this.mLpChanged.preferredMaxDisplayRefreshRate, printWriter, "  mDeferWindowLayoutParams="), this.mDeferWindowLayoutParams, printWriter, "  mPowerBlock=");
        sbM.append(((OplusNotificationShadeWindowControllerEx) this.mExt.get()).isPowerBlock());
        printWriter.println(sbM.toString());
        printWriter.println(this.mCurrentState);
        WindowRootView windowRootView = this.mWindowRootView;
        if (windowRootView != null && windowRootView.getViewRootImpl() != null) {
            Trace.beginSection("mWindowRootView.dump()");
            this.mWindowRootView.getViewRootImpl().dump("  ", printWriter);
            Trace.endSection();
        }
        Trace.beginSection("Table<State>");
        new DumpsysTableLogger(OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, NotificationShadeWindowState.TABLE_HEADERS, this.mStateBuffer.toList()).printTableData(printWriter);
        Trace.endSection();
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public NotificationShadeWindowState getCurrentShadeWindowState() {
        return this.mCurrentState;
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public boolean getForcePluginOpen() {
        return this.mCurrentState.forcePluginOpen;
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public boolean getPanelExpanded() {
        return this.mCurrentState.shadeOrQsExpanded;
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public ViewGroup getWindowRootView() {
        return this.mWindowRootView;
    }

    public final boolean isExpanded(NotificationShadeWindowState notificationShadeWindowState) {
        boolean z = ((notificationShadeWindowState.launchingActivityFromNotification || notificationShadeWindowState.launchingActivityFromWidget) && notificationShadeWindowState.forceHideAfterActivityLaunch) ? false : (!notificationShadeWindowState.forceWindowCollapsed && (notificationShadeWindowState.isKeyguardShowingAndNotOccluded() || notificationShadeWindowState.panelVisible || notificationShadeWindowState.keyguardFadingAway || notificationShadeWindowState.bouncerShowing || notificationShadeWindowState.headsUpNotificationShowing || notificationShadeWindowState.scrimsVisibility != 0)) || notificationShadeWindowState.launchingActivityFromNotification || notificationShadeWindowState.isAnimatingGoneToAod || notificationShadeWindowState.launchingActivityFromWidget;
        this.mLogger.logIsExpanded(z, notificationShadeWindowState.forceWindowCollapsed, notificationShadeWindowState.isKeyguardShowingAndNotOccluded(), notificationShadeWindowState.panelVisible, notificationShadeWindowState.keyguardFadingAway, notificationShadeWindowState.bouncerShowing, notificationShadeWindowState.headsUpNotificationShowing, notificationShadeWindowState.scrimsVisibility != 0, notificationShadeWindowState.launchingActivityFromNotification, notificationShadeWindowState.forceHideAfterActivityLaunch, notificationShadeWindowState.isAnimatingGoneToAod);
        return !z ? ((OplusNotificationShadeWindowControllerEx) this.mExt.get()).isShadeExpandedFromOtherScene(notificationShadeWindowState, this) : z;
    }

    public final boolean isPowerBlock() {
        return ((OplusNotificationShadeWindowControllerEx) this.mExt.get()).isPowerBlock();
    }

    public final void notifyStateChangedCallbacks() {
        OplusNotificationShadeWindowControllerEx oplusNotificationShadeWindowControllerEx = (OplusNotificationShadeWindowControllerEx) this.mExt.get();
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        oplusNotificationShadeWindowControllerEx.updateBackGestureEnable(notificationShadeWindowState);
        Iterator it = ((List) this.mCallbacks.stream().map(new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda1()).filter(new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda2()).collect(Collectors.toList())).iterator();
        while (it.hasNext()) {
            ((StatusBarWindowCallback) it.next()).onStateChanged(notificationShadeWindowState.keyguardShowing, notificationShadeWindowState.keyguardOccluded, notificationShadeWindowState.keyguardGoingAway, notificationShadeWindowState.bouncerShowing, notificationShadeWindowState.dozing, notificationShadeWindowState.shadeOrQsExpanded, notificationShadeWindowState.dreaming, notificationShadeWindowState.communalVisible);
        }
    }

    @VisibleForTesting
    public void onCommunalVisibleChanged(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.communalVisible = zBooleanValue;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        boolean zIsKeyguardScreenRotationAllowed = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mOplusKeyguardStateController.isKeyguardScreenRotationAllowed();
        if (this.mLastKeyguardRotationAllowed != zIsKeyguardScreenRotationAllowed) {
            apply(this.mCurrentState);
            this.mLastKeyguardRotationAllowed = zIsKeyguardScreenRotationAllowed;
        }
    }

    @VisibleForTesting
    public void onIsOnOrGoingToDreamChanged(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.isOnOrGoingToDream = zBooleanValue;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.RemoteInputController.Callback
    public final void onRemoteInputActive(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.remoteInputActive = z;
        apply(notificationShadeWindowState);
    }

    @VisibleForTesting
    public void onShadeOrQsExpanded(Boolean bool) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.shadeOrQsExpanded != bool.booleanValue()) {
            notificationShadeWindowState.shadeOrQsExpanded = bool.booleanValue();
            if (bool.booleanValue()) {
                ((OplusNotificationShadeWindowControllerEx) this.mExt.get()).setNotificationShadeSurfaceAlpha(1.0f);
            }
            apply(notificationShadeWindowState);
            IBinder windowToken = this.mWindowRootView.getWindowToken();
            if (windowToken != null) {
                Executor executor = this.mBackgroundExecutor;
                NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda0 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda0();
                notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = windowToken;
                notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0.f$1 = bool;
                VarHandle.storeStoreFence();
                executor.execute(notificationShadeWindowControllerImpl$$ExternalSyntheticLambda0);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        if (this.mWindowRootView == null) {
            return;
        }
        setKeyguardDark(this.mColorExtractor.getNeutralColors().supportsDarkText());
    }

    public final void reapplyCurrentState() {
        apply(this.mCurrentState);
    }

    public final void registerCallback(StatusBarWindowCallback statusBarWindowCallback) {
        int i = 0;
        while (true) {
            int size = this.mCallbacks.size();
            ArrayList arrayList = this.mCallbacks;
            if (i >= size) {
                arrayList.add(new WeakReference(statusBarWindowCallback));
                return;
            } else if (((WeakReference) arrayList.get(i)).get() == statusBarWindowCallback) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setBackdropShowing(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.mediaBackdropShowing = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setBackgroundBlurRadius(int i) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.backgroundBlurRadius == i) {
            return;
        }
        notificationShadeWindowState.backgroundBlurRadius = i;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setBouncerShowing(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.bouncerShowing = z;
        apply(notificationShadeWindowState);
        if (z) {
            ((OplusNotificationShadeWindowControllerEx) this.mExt.get()).hideViewIfNeeded();
        }
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setDozeScreenBrightness(float f) {
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setDozing(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.dozing = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setDreaming(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.dreaming = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setForceDozeBrightness(boolean z) {
        if (!z) {
            TaskbarDelegate$1$$ExternalSyntheticOutline0.m("setForceDozeBrightness, igmore:", LogUtil.TAG_AOD, OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, z);
            return;
        }
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.forceDozeBrightness == z) {
            return;
        }
        notificationShadeWindowState.forceDozeBrightness = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setForceHideAfterActivityLaunch(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.forceHideAfterActivityLaunch = z;
        apply(notificationShadeWindowState);
    }

    public final void setForcePluginOpen(Object obj, boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (z) {
            notificationShadeWindowState.forceOpenTokens.add(obj);
        } else {
            notificationShadeWindowState.forceOpenTokens.remove(obj);
        }
        boolean z2 = notificationShadeWindowState.forcePluginOpen;
        boolean z3 = !notificationShadeWindowState.forceOpenTokens.isEmpty();
        notificationShadeWindowState.forcePluginOpen = z3;
        if (z2 != z3) {
            apply(notificationShadeWindowState);
            NotificationShadeWindowController.ForcePluginOpenListener forcePluginOpenListener = this.mForcePluginOpenListener;
            if (forcePluginOpenListener != null) {
                ((ShadeTouchableRegionManager$$ExternalSyntheticLambda1) forcePluginOpenListener).f$0.updateTouchableRegion();
            }
        }
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setForcePluginOpenListener(NotificationShadeWindowController.ForcePluginOpenListener forcePluginOpenListener) {
        this.mForcePluginOpenListener = forcePluginOpenListener;
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setForceUserActivity(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.forceUserActivity = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setForceWindowCollapsed(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.forceWindowCollapsed = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setGlanceableHubOrientationAware(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.glanceableHubOrientationAware = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setGlanceableHubShowing(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.glanceableHubShowing = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setHeadsUpShowing(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.headsUpNotificationShowing = z;
        apply(notificationShadeWindowState);
    }

    public final void setIsAboutToOccluded(boolean z, boolean z2) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.keyguardOccluded && z) {
            Log.d(OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, "already occluded, return");
            return;
        }
        notificationShadeWindowState.keyguardIsAboutToOccluded = z;
        Log.d(OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, "setIsAboutToOccluded:" + z + ", needApply:" + z2);
        if (z2) {
            apply(notificationShadeWindowState);
        }
    }

    public void setIsAnimatingGoneToAod(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.isAnimatingGoneToAod = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setKeyguardFadingAway(boolean z) {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (z && notificationShadeWindowState.forceHideAfterActivityLaunch) {
            return;
        }
        notificationShadeWindowState.keyguardFadingAway = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setKeyguardGoingAway(boolean z) {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.keyguardGoingAway = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setKeyguardNeedsInput(boolean z) {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.keyguardNeedsInput = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setKeyguardOccluded(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.keyguardOccluded = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setKeyguardShowing(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.keyguardShowing = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setLaunchingActivity(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.launchingActivityFromNotification = z;
        notificationShadeWindowState.forceHideAfterActivityLaunch = false;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setLightRevealScrimOpaque(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.lightRevealScrimOpaque == z) {
            return;
        }
        notificationShadeWindowState.lightRevealScrimOpaque = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setNotTouchable(boolean z) {
        if (this.mKeyguardUpdateMonitor.useOplusBiometricUnlock()) {
            return;
        }
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.windowNotTouchable = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setNotificationShadeFocusable(boolean z) {
        this.mLogger.logShadeFocusable(z);
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        notificationShadeWindowState.notificationShadeFocusable = z;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setPanelVisible(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.panelVisible == z && notificationShadeWindowState.notificationShadeFocusable == z) {
            return;
        }
        this.mLogger.logShadeVisibleAndFocusable(z);
        notificationShadeWindowState.panelVisible = z;
        notificationShadeWindowState.notificationShadeFocusable = z || notificationShadeWindowState.qsPanelVisible;
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setPendingDisplayChange(boolean z) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.window.flags.ensure_wallpaper_drawn_on_display_switch to be enabled.");
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setPowerBlock(boolean z) {
        ((OplusNotificationShadeWindowControllerEx) this.mExt.get()).setPowerBlock(z, this);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setQSPanelVisible(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.qsPanelVisible == z) {
            return;
        }
        notificationShadeWindowState.qsPanelVisible = z;
        notificationShadeWindowState.notificationShadeFocusable = z || notificationShadeWindowState.panelVisible;
        if (notificationShadeWindowState.shadeOrQsExpanded) {
            apply(notificationShadeWindowState);
        } else {
            onShadeOrQsExpanded(Boolean.valueOf(z));
        }
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setScreenBrightnessOverride(float f) {
        apply(this.mCurrentState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setScrimsVisibility(int i) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (i == notificationShadeWindowState.scrimsVisibility) {
            return;
        }
        boolean zIsExpanded = isExpanded(notificationShadeWindowState);
        notificationShadeWindowState.scrimsVisibility = i;
        if (zIsExpanded != isExpanded(notificationShadeWindowState)) {
            apply(notificationShadeWindowState);
        }
        this.mScrimsVisibilityListener.accept(Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setScrimsVisibilityListener(Consumer<Integer> consumer) {
        if (consumer == null || this.mScrimsVisibilityListener == consumer) {
            return;
        }
        this.mScrimsVisibilityListener = consumer;
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setShadeFadingIn(boolean z) {
        NotificationShadeWindowState notificationShadeWindowState = this.mCurrentState;
        if (notificationShadeWindowState.shadeFadingIn == z) {
            return;
        }
        setShadeFadingInValue(z);
        if (!z && notificationShadeWindowState.keyguardShowing && !notificationShadeWindowState.keyguardGoingAway) {
            ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().onFadeInEnd();
        }
        apply(notificationShadeWindowState);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setShadeFadingInValue(boolean z) {
        this.mCurrentState.shadeFadingIn = z;
        BluetoothUtils$$ExternalSyntheticOutline0.m("setShadeFadingInValue, shadeFadingIn:", OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, z);
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setStateListener(NotificationShadeWindowController.OtherwisedCollapsedListener otherwisedCollapsedListener) {
        this.mListener = otherwisedCollapsedListener;
    }

    @Override // com.android.systemui.statusbar.NotificationShadeWindowController
    public void setTouchExclusionRegion(Region region) {
        try {
            WindowManagerGlobal.getWindowSession().updateTapExcludeRegion(IWindow.Stub.asInterface(getWindowRootView().getWindowToken()), region);
        } catch (RemoteException e) {
            Log.e(OplusNotificationShadeWindowControllerExImpl.SHADE_TOP_UI_TAG, "could not update the tap exclusion region:" + e);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationShadeWindowControllerImpl$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ NotificationShadeWindowControllerImpl this$0;

        private void setIsSwitchingUsers(boolean z) {
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.this$0;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            if (notificationShadeWindowState.isSwitchingUsers == z) {
                return;
            }
            notificationShadeWindowState.isSwitchingUsers = z;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching(int i) {
            setIsSwitchingUsers(true);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            setIsSwitchingUsers(false);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }
    }
}
