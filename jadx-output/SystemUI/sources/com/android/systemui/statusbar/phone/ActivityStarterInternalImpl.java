package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.desktop.DesktopFirstRepository;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.model.SysUiState;
import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import dagger.Lazy;
import java.util.Optional;
import kotlin.Deprecated;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ActivityStarterInternalImpl implements ActivityStarterInternal {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ActivityStarterInternalImpl";
    private final ActivityIntentHelper activityIntentHelper;
    private final IActivityTaskManager activityTaskManager;
    private final ActivityTransitionAnimator activityTransitionAnimator;
    private final CoroutineScope applicationScope;
    private final Lazy assistManagerLazy;
    private final Lazy centralSurfacesOptLazy;
    private final CommandQueue commandQueue;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final ShadeDialogContextInteractor contextInteractor;
    private final DesktopFirstRepository desktopFirstRepository;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final NotificationLockscreenUserManager lockScreenUserManager;
    private final DelayableExecutor mainExecutor;
    private final Lazy notifShadeWindowControllerLazy;
    private final PerDisplayRepository perDisplaySysUiStateRepository;
    private final SelectedUserInteractor selectedUserInteractor;
    private final ShadeAnimationInteractor shadeAnimationInteractor;
    private final Lazy shadeControllerLazy;
    private final Lazy statusBarKeyguardViewManagerLazy;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ActivityStarterInternalImpl(Lazy lazy, KeyguardInteractor keyguardInteractor, Lazy lazy2, ShadeDialogContextInteractor shadeDialogContextInteractor, SelectedUserInteractor selectedUserInteractor, DeviceEntryInteractor deviceEntryInteractor, ActivityTransitionAnimator activityTransitionAnimator, DeviceProvisioningInteractor deviceProvisioningInteractor, ActivityIntentHelper activityIntentHelper, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy3, IActivityTaskManager iActivityTaskManager, DelayableExecutor delayableExecutor, CoroutineScope coroutineScope, Lazy lazy4, CommunalSceneInteractor communalSceneInteractor, StatusBarWindowControllerStore statusBarWindowControllerStore, ShadeAnimationInteractor shadeAnimationInteractor, Lazy lazy5, CommandQueue commandQueue, NotificationLockscreenUserManager notificationLockscreenUserManager, PerDisplayRepository perDisplayRepository, DesktopFirstRepository desktopFirstRepository) {
        this.statusBarKeyguardViewManagerLazy = lazy;
        this.keyguardInteractor = keyguardInteractor;
        this.centralSurfacesOptLazy = lazy2;
        this.contextInteractor = shadeDialogContextInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        this.activityIntentHelper = activityIntentHelper;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.assistManagerLazy = lazy3;
        this.activityTaskManager = iActivityTaskManager;
        this.mainExecutor = delayableExecutor;
        this.applicationScope = coroutineScope;
        this.shadeControllerLazy = lazy4;
        this.communalSceneInteractor = communalSceneInteractor;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.shadeAnimationInteractor = shadeAnimationInteractor;
        this.notifShadeWindowControllerLazy = lazy5;
        this.commandQueue = commandQueue;
        this.lockScreenUserManager = notificationLockscreenUserManager;
        this.perDisplaySysUiStateRepository = perDisplayRepository;
        this.desktopFirstRepository = desktopFirstRepository;
    }

    private final CentralSurfaces getCentralSurfaces() {
        return (CentralSurfaces) ((Optional) this.centralSurfacesOptLazy.get()).orElse(null);
    }

    private final Context getCurrentShadeContext() {
        return this.contextInteractor.getContext();
    }

    private final int getCurrentShadeDisplayId() {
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
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void executeRunnableDismissingKeyguard(Runnable runnable, Runnable runnable2, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void registerTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie, ActivityTransitionAnimator.ControllerFactory controllerFactory, CoroutineScope coroutineScope) {
        this.activityTransitionAnimator.registerLongLivedTransitions(transitionCookie, new ActivityStarterInternalImpl$registerTransition$factory$1(controllerFactory, this, controllerFactory.getCookie(), controllerFactory.getComponent(), controllerFactory.getLaunchCujType(), controllerFactory.getReturnCujType()), coroutineScope);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public final boolean shouldAnimateLaunch(boolean z) {
        boolean z2 = this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.OCCLUDED;
        boolean z3 = (getShadeSysUiState() & 67108864) != 0;
        boolean zIsDisplayDesktopFirst = this.desktopFirstRepository.isDisplayDesktopFirst(getCurrentShadeDisplayId());
        boolean z4 = !((Boolean) this.deviceEntryInteractor.isDeviceEntered().getValue()).booleanValue();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("shouldAnimateLaunch: isActivityIntent=", ", showOverLockscreen=false, isKeyguardOccluded=", ", ignoreOcclusion=false, isInDesktopModeOnCurrentShadeDisplay=", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isDisplayDesktopFirst=", ", isKeyguardShowing=", sbM, z3, zIsDisplayDesktopFirst);
        sbM.append(z4);
        Log.i(TAG, sbM.toString());
        if (z2 || (getShadeSysUiState() & 67108864) != 0 || this.desktopFirstRepository.isDisplayDesktopFirst(getCurrentShadeDisplayId())) {
            return false;
        }
        if (((Boolean) this.deviceEntryInteractor.isDeviceEntered().getValue()).booleanValue()) {
            return true;
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void startActivity(Intent intent, boolean z, ActivityTransitionAnimator.Controller controller, boolean z2, UserHandle userHandle) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    @Deprecated
    public void startActivityDismissingKeyguard(Intent intent, boolean z, boolean z2, ActivityStarter.Callback callback, int i, ActivityTransitionAnimator.Controller controller, String str, boolean z3, UserHandle userHandle, ActivityOptions activityOptions) {
        startActivityDismissingKeyguard(new ActivityStartOptions(intent, z, z2, callback, i, controller, str, z3, userHandle, activityOptions));
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void startPendingIntentDismissingKeyguard(PendingIntent pendingIntent, boolean z, Runnable runnable, View view, ActivityTransitionAnimator.Controller controller, boolean z2, boolean z3, Intent intent, Bundle bundle, String str) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void unregisterTransition(ActivityTransitionAnimator.TransitionCookie transitionCookie) {
        this.activityTransitionAnimator.unregisterLongLivedTransitions(transitionCookie);
    }

    @Override // com.android.systemui.statusbar.phone.ActivityStarterInternal
    public void startActivityDismissingKeyguard(ActivityStartOptions activityStartOptions) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects SceneContainerFlag to be enabled.");
    }
}
