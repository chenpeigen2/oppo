package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.desktop.DesktopFirstRepository;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.model.SysUiState;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.concurrency.DelayableExecutor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LegacyActivityStarterInternalImpl implements ActivityStarterInternal {
    public static final Companion Companion = new Companion();
    private static final String KEY_START_BUNDLE_EXTRA = "androidx.activity.extra";
    private static final String KEY_START_FROM_SYSUI_QS = "start_from_systemui_qs";
    private static final String TAG = "LegacyActivityStarterInternalImpl";
    private final ActivityIntentHelper activityIntentHelper;
    private final IActivityTaskManager activityTaskManager;
    private final ActivityTransitionAnimator activityTransitionAnimator;
    private final CoroutineScope applicationScope;
    private final Lazy assistManagerLazy;
    private final Lazy biometricUnlockControllerLazy;
    private final Lazy centralSurfacesOptLazy;
    private final CommandQueue commandQueue;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final ShadeDialogContextInteractor contextInteractor;
    private final DesktopFirstRepository desktopFirstRepository;
    private final DeviceProvisionedController deviceProvisionedController;
    private final Lazy dozeServiceHostLazy;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy keyguardViewMediatorLazy;
    private final NotificationLockscreenUserManager lockScreenUserManager;
    private final DelayableExecutor mainExecutor;
    private final Lazy notifShadeWindowControllerLazy;
    private final PerDisplayRepository perDisplaySysUiStateRepository;
    private final Lazy platformBlurManager;
    private final Lazy separateNotificationAndQSEx;
    private final ShadeAnimationInteractor shadeAnimationInteractor;
    private final Lazy shadeControllerLazy;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final SysuiStatusBarStateController statusBarStateController;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;
    private final UserTracker userTracker;
    private final WakefulnessLifecycle wakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $animate;
        public /* synthetic */ boolean $collapse;
        public /* synthetic */ String $customMessage;
        public /* synthetic */ boolean $isCommunalDismissLaunch;
        public /* synthetic */ LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1 $runnable;
        public /* synthetic */ boolean $willLaunchResolverActivity;
        public /* synthetic */ LegacyActivityStarterInternalImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ActivityStarterInternal.executeRunnableDismissingKeyguard$default(this.this$0, this.$runnable, null, this.$collapse, this.$willLaunchResolverActivity, this.$isCommunalDismissLaunch, this.$animate, this.$customMessage, 2);
        }
    }

    public LegacyActivityStarterInternalImpl(Lazy lazy, KeyguardStateController keyguardStateController, SysuiStatusBarStateController sysuiStatusBarStateController, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, CommandQueue commandQueue, ShadeAnimationInteractor shadeAnimationInteractor, Lazy lazy7, Lazy lazy8, ActivityTransitionAnimator activityTransitionAnimator, ShadeDialogContextInteractor shadeDialogContextInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, StatusBarWindowControllerStore statusBarWindowControllerStore, WakefulnessLifecycle wakefulnessLifecycle, KeyguardUpdateMonitor keyguardUpdateMonitor, DeviceProvisionedController deviceProvisionedController, UserTracker userTracker, ActivityIntentHelper activityIntentHelper, IActivityTaskManager iActivityTaskManager, DelayableExecutor delayableExecutor, CoroutineScope coroutineScope, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, Lazy lazy9, Lazy lazy10, PerDisplayRepository perDisplayRepository, DesktopFirstRepository desktopFirstRepository) {
        this.centralSurfacesOptLazy = lazy;
        this.keyguardStateController = keyguardStateController;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.assistManagerLazy = lazy2;
        this.dozeServiceHostLazy = lazy3;
        this.biometricUnlockControllerLazy = lazy4;
        this.keyguardViewMediatorLazy = lazy5;
        this.shadeControllerLazy = lazy6;
        this.commandQueue = commandQueue;
        this.shadeAnimationInteractor = shadeAnimationInteractor;
        this.statusBarKeyguardViewManagerLazy = lazy7;
        this.notifShadeWindowControllerLazy = lazy8;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.contextInteractor = shadeDialogContextInteractor;
        this.lockScreenUserManager = notificationLockscreenUserManager;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.deviceProvisionedController = deviceProvisionedController;
        this.userTracker = userTracker;
        this.activityIntentHelper = activityIntentHelper;
        this.activityTaskManager = iActivityTaskManager;
        this.mainExecutor = delayableExecutor;
        this.applicationScope = coroutineScope;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.separateNotificationAndQSEx = lazy9;
        this.platformBlurManager = lazy10;
        this.perDisplaySysUiStateRepository = perDisplayRepository;
        this.desktopFirstRepository = desktopFirstRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CentralSurfaces getCentralSurfaces() {
        return (CentralSurfaces) ((Optional) this.centralSurfacesOptLazy.get()).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getCurrentShadeContext() {
        return this.contextInteractor.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCurrentShadeDisplayId() {
        return getCurrentShadeContext().getDisplayId();
    }

    private final long getShadeSysUiState() {
        SysUiState sysUiState = (SysUiState) this.perDisplaySysUiStateRepository.get(getCurrentShadeDisplayId());
        if (sysUiState != null) {
            return sysUiState.getFlags();
        }
        RecordingInputConnection$$ExternalSyntheticOutline0.m(getCurrentShadeDisplayId(), "SysUiState is null for display ", TAG);
        return 0L;
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void dismissKeyguardThenExecute(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable, boolean z, String str) {
        CentralSurfaces centralSurfaces;
        Log.i(TAG, "Invoking dismissKeyguardThenExecute, afterKeyguardGone: " + z);
        if (!onDismissAction.willRunAnimationOnKeyguard() && this.wakefulnessLifecycle.getWakefulness() == 0 && ((KeyguardStateControllerImpl) this.keyguardStateController).mCanDismissLockScreen && !((StatusBarStateControllerImpl) this.statusBarStateController).leaveOpenOnKeyguardHide() && ((DozeServiceHost) this.dozeServiceHostLazy.get()).mPulsing) {
            ((BiometricUnlockController) this.biometricUnlockControllerLazy.get()).startWakeAndUnlock(2, (BiometricUnlockSource) null);
        }
        if (((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) {
            ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).dismissWithAction(onDismissAction, runnable, z, str);
            return;
        }
        if (this.keyguardUpdateMonitor.mIsDreaming && (centralSurfaces = getCentralSurfaces()) != null) {
            ((CentralSurfacesImpl) centralSurfaces).awakenDreams();
        }
        onDismissAction.onDismiss();
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        LegacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1 legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1 = new LegacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1();
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$runnable = runnable;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.this$0 = this;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$dismissShade = z;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$deferred = z3;
        legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1.$willAnimateOnKeyguard = z4;
        VarHandle.storeStoreFence();
        dismissKeyguardThenExecute(legacyActivityStarterInternalImpl$executeRunnableDismissingKeyguard$onDismissAction$1, runnable2, z2, str);
    }

    public final UserHandle getActivityUserHandle(Intent intent) {
        String packageName = getCurrentShadeContext().getPackageName();
        ComponentName component = intent.getComponent();
        return Intrinsics.areEqual(packageName, component != null ? component.getPackageName() : null) ? new UserHandle(UserHandle.myUserId()) : this.userTracker.getUserHandle();
    }

    public final boolean isCommunalWidgetLaunch() {
        return this.communalSettingsInteractor.isCommunalFlagEnabled() && ((Boolean) this.communalSceneInteractor.isCommunalVisible().getValue()).booleanValue() && ((Boolean) this.communalSceneInteractor.isLaunchingWidget().getValue()).booleanValue();
    }

    public final void postOnUiThread(Runnable runnable) {
        this.mainExecutor.executeDelayed(runnable, 0L);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        this.activityTransitionAnimator.registerLongLivedTransitions(transitionCookie, new LegacyActivityStarterInternalImpl$registerTransition$factory$1(controllerFactory, this, controllerFactory.getCookie(), controllerFactory.getComponent(), controllerFactory.getLaunchCujType(), controllerFactory.getReturnCujType()), coroutineScope);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final boolean shouldAnimateLaunch(boolean z) {
        return shouldAnimateLaunch$1(z, false);
    }

    public final boolean shouldAnimateLaunch$1(boolean z, boolean z2) {
        boolean z3 = z2 || isCommunalWidgetLaunch();
        boolean z4 = (getShadeSysUiState() & 67108864) != 0;
        boolean zIsDisplayDesktopFirst = this.desktopFirstRepository.isDisplayDesktopFirst(getCurrentShadeDisplayId());
        boolean z5 = ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("shouldAnimateLaunch: isActivityIntent=", ", showOverLockscreen=", ", ignoreOcclusion=", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isInDesktopModeOnCurrentShadeDisplay=", ", isDisplayDesktopFirst=", sbM, z3, z4);
        sbM.append(zIsDisplayDesktopFirst);
        sbM.append(", isKeyguardShowing=");
        sbM.append(z5);
        Log.i(TAG, sbM.toString());
        if ((((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded && !z3) || (getShadeSysUiState() & 67108864) != 0 || this.desktopFirstRepository.isDisplayDesktopFirst(getCurrentShadeDisplayId())) {
            return false;
        }
        if (z2 || !z5) {
            return true;
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle) {
        CentralSurfaces centralSurfaces;
        UserHandle activityUserHandle = userHandle == null ? getActivityUserHandle(intent) : userHandle;
        if (this.keyguardStateController.isUnlocked() || !z2) {
            ActivityStarterInternal.startActivityDismissingKeyguard$default(this, intent, z, false, null, 0, controller, null, false, activityUserHandle, null, 576);
            return;
        }
        int i = 0;
        boolean z3 = controller != null && shouldAnimateLaunch$1(true, z2);
        LegacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1 legacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1 = null;
        if (z3) {
            ActivityTransitionAnimator.Controller controllerWrapAnimationControllerForShadeOrStatusBar = wrapAnimationControllerForShadeOrStatusBar(controller, z, true);
            if (controllerWrapAnimationControllerForShadeOrStatusBar != null) {
                legacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1 = new LegacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1(controllerWrapAnimationControllerForShadeOrStatusBar, this, z);
            }
        } else if (z) {
            if (((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).enableSeparateNotificationAndQS()) {
                ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).collapseQSPanel(true, true, false);
            }
            ((ShadeController) this.shadeControllerLazy.get()).cancelExpansionAndCollapseShade();
        }
        if (this.keyguardUpdateMonitor.mIsDreaming && (centralSurfaces = getCentralSurfaces()) != null) {
            ((CentralSurfacesImpl) centralSurfaces).awakenDreams();
        }
        ActivityTransitionAnimator.Companion.getClass();
        ActivityTransitionAnimator activityTransitionAnimator = this.activityTransitionAnimator;
        String str = intent.getPackage();
        boolean z4 = z3;
        LegacyActivityStarterInternalImpl$$ExternalSyntheticLambda0 legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0 = new LegacyActivityStarterInternalImpl$$ExternalSyntheticLambda0(i);
        legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0.f$0 = this;
        legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0.f$1 = intent;
        legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0.f$2 = activityUserHandle;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, legacyActivityStarterInternalImpl$wrapAnimationControllerForLockscreen$1$1, z4, str, z2, legacyActivityStarterInternalImpl$$ExternalSyntheticLambda0, 16);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions) {
        Intent intent = activityStartOptions.getIntent();
        UserHandle userHandle = activityStartOptions.getUserHandle();
        if (userHandle == null) {
            userHandle = getActivityUserHandle(intent);
        }
        if (!activityStartOptions.getOnlyProvisioned() || ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned()) {
            boolean z = this.activityIntentHelper.getTargetActivityInfo(intent, this.lockScreenUserManager.getCurrentUserId(), false) == null;
            boolean z2 = (activityStartOptions.getAnimationController() == null || z || !shouldAnimateLaunch$1(true, false)) ? false : true;
            ActivityTransitionAnimator.Controller controllerWrapAnimationControllerForShadeOrStatusBar = wrapAnimationControllerForShadeOrStatusBar(activityStartOptions.getAnimationController(), activityStartOptions.getDismissShade(), true);
            boolean z3 = activityStartOptions.getDismissShade() && controllerWrapAnimationControllerForShadeOrStatusBar == null;
            LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1();
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.this$0 = this;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$intent = intent;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$options = activityStartOptions;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$animController = controllerWrapAnimationControllerForShadeOrStatusBar;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$animate = z2;
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1.$userHandle = userHandle;
            VarHandle.storeStoreFence();
            LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1 legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1 = new LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1();
            legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1.$options = activityStartOptions;
            VarHandle.storeStoreFence();
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
            executeRunnableDismissingKeyguard(legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1, legacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1, z3, z, !(keyguardStateControllerImpl.mShowing && keyguardStateControllerImpl.mOccluded) || (this.communalSettingsInteractor.isCommunalFlagEnabled() && ((Boolean) this.communalSceneInteractor.isCommunalVisible().getValue()).booleanValue() && z3), z2, activityStartOptions.getCustomMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startPendingIntentDismissingKeyguard(android.app.PendingIntent r9, boolean r10, java.lang.Runnable r11, android.view.View r12, com.android.systemui.animation.ActivityTransitionAnimator.Controller r13, boolean r14, boolean r15, android.content.Intent r16, android.os.Bundle r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl.startPendingIntentDismissingKeyguard(android.app.PendingIntent, boolean, java.lang.Runnable, android.view.View, com.android.systemui.animation.ActivityTransitionAnimator$Controller, boolean, boolean, android.content.Intent, android.os.Bundle, java.lang.String):void");
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        this.activityTransitionAnimator.unregisterLongLivedTransitions(transitionCookie);
    }

    public final ActivityTransitionAnimator.Controller wrapAnimationControllerForShadeOrStatusBar(ActivityTransitionAnimator.Controller controller, boolean z, boolean z2) {
        if (controller == null) {
            return null;
        }
        View rootView = controller.getTransitionContainer().getRootView();
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(rootView.getContext().getDisplayId());
        Optional optionalWrapAnimationControllerIfInStatusBar = statusBarWindowController != null ? ((StatusBarWindowControllerImpl) statusBarWindowController).wrapAnimationControllerIfInStatusBar(rootView, controller) : null;
        if (optionalWrapAnimationControllerIfInStatusBar != null && optionalWrapAnimationControllerIfInStatusBar.isPresent()) {
            return (ActivityTransitionAnimator.Controller) optionalWrapAnimationControllerIfInStatusBar.get();
        }
        if (getCentralSurfaces() == null || !z) {
            return controller;
        }
        return new StatusBarTransitionAnimatorController(controller, this.shadeAnimationInteractor, (ShadeController) this.shadeControllerLazy.get(), (NotificationShadeWindowController) this.notifShadeWindowControllerLazy.get(), this.commandQueue, getCurrentShadeDisplayId(), z2, (Boolean) null, (Bundle) null, (View) null, 1920);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    @Deprecated
    public void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions) {
        startActivityDismissingKeyguard(new ActivityStartOptions(intent, z, z2, callback, i, controller, str, z3, userHandle, activityOptions));
    }
}
