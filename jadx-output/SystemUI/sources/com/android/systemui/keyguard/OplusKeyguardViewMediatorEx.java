package com.android.systemui.keyguard;

import android.animation.Animator;
import android.app.TaskInfo;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.SurfaceControl;
import android.view.View;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardDrawnCallback;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.ViewMediatorCallback;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardViewMediatorEx {
    public static final Companion Companion = new Companion();
    public static final String REQUEST_COMMAND_ON_SYSTEM_REBOOTED = "system.rebooted";
    public boolean betweenExitKeyguardAndFinishSurfaceBehind;
    public volatile boolean hasStartedGoingToSleepAfterKeyguardExitAnim;
    public boolean isFlashReboot;
    public boolean isKeyguardDone;
    public boolean isKeyguardDoneDelayForMultiUserSwitch;
    public boolean isLockAfterUserSwitch;
    public boolean needCheckKeyguardState;
    public boolean oplusKeyguardGoingAway;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public void addAnimJankListener(Animator animator, int i, String str, String str2) {
    }

    public int appendKeyguardGoingAwayFlags(int i) {
        return i;
    }

    public void beforeOccludeAnimationStart() {
    }

    public SurfaceTransition changeUnlockTransitionIfNeed(SurfaceTransition surfaceTransition, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, AnimatedSurface[] animatedSurfaceArr) {
        return surfaceTransition;
    }

    public boolean checkFullscreenAodDelay(int i, long j) {
        return false;
    }

    public void clearBiometricRecognized() {
    }

    public void clearNotificationCount() {
    }

    public boolean clearSurfaceForLauncher() {
        return false;
    }

    public void composeKeyguardForRelock(String str) {
    }

    public void consumeKeyguardDoneDelay() {
    }

    public void dismiss() {
    }

    public void doKeyguardLaterLockedForFullscreenAod() {
    }

    public void exitKeyguardAndFinishSurfaceBehindRemoteAnimation() {
    }

    public void finishSurfaceBehindRemoteAnimation(boolean z) {
    }

    public boolean getBetweenExitKeyguardAndFinishSurfaceBehind() {
        return this.betweenExitKeyguardAndFinishSurfaceBehind;
    }

    public int getCurrentUserId() {
        return KeyguardUpdateMonitor.getCurrentUser();
    }

    public boolean getHasStartedGoingToSleepAfterKeyguardExitAnim() {
        return this.hasStartedGoingToSleepAfterKeyguardExitAnim;
    }

    public boolean getInterruptPlayUnlockSound() {
        return false;
    }

    public KeyguardViewMediator getKeyguardViewMediator() {
        return null;
    }

    public final boolean getNeedCheckKeyguardState() {
        return this.needCheckKeyguardState;
    }

    public boolean getOplusKeyguardGoingAway() {
        return this.oplusKeyguardGoingAway;
    }

    public OplusKgdTransitionAnimationController getOplusKgdTransitionAnimationController() {
        return new OplusKgdTransitionAnimationController();
    }

    public boolean getUserSwitchShouldKeyguardDoneDelay() {
        return false;
    }

    public boolean getUserSwitchShouldStopDoKeyguard() {
        return false;
    }

    public boolean getWindowFocusListenerRegistered() {
        return false;
    }

    public void handleAnimationFinished(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
    }

    public void handleCancelKeyguardExitAnimation(boolean z) {
    }

    public boolean handleDismiss(IKeyguardDismissCallback iKeyguardDismissCallback, KeyguardViewController keyguardViewController) {
        return false;
    }

    public boolean handleHide(Runnable runnable, Animation animation, boolean z, boolean z2) {
        return false;
    }

    public void handleKeyguardDone() {
    }

    public void handlePreventModeChanged() {
    }

    public void handleShow() {
    }

    public void handleStartKeyguardExitAnimation() {
    }

    public void handleSystemReady(ViewMediatorCallback viewMediatorCallback) {
    }

    public boolean hasAnySimCardLocked() {
        return false;
    }

    public float hookRemoteChangeLeashAlphaInit(TaskInfo taskInfo) {
        return 1.0f;
    }

    public void init(KeyguardViewMediator keyguardViewMediator, KeyguardUpdateMonitor keyguardUpdateMonitor, LockPatternUtils lockPatternUtils, KeyguardStateController keyguardStateController, Handler handler) {
    }

    public void initAutoCarConnection(View view) {
    }

    public boolean isEsimLockedBySlot(int i) {
        return false;
    }

    public boolean isFirstTimeInKeyguard() {
        return false;
    }

    public boolean isFullScreenAODMode(boolean z) {
        return false;
    }

    public boolean isLockAfterUserSwitch() {
        return this.isLockAfterUserSwitch;
    }

    public boolean isMultiUserBeginSwitch() {
        return false;
    }

    public boolean isMultiUserSwitching() {
        return false;
    }

    public boolean isNotificationPanelExpanded() {
        return false;
    }

    public boolean isOneShotUnlockAnimKeyguard() {
        return false;
    }

    public boolean isPanoramicAodInShowWhenFpUnlock() {
        return false;
    }

    public boolean isReceivedFindPhoneBroadcast(String str, boolean z) {
        return false;
    }

    public boolean isSimAlreadyUnlocked(int i) {
        return false;
    }

    public boolean isWorkshopPerformType() {
        return false;
    }

    public void keepWallpaperIfLeaveOpenOnKeyguardScene(boolean z) {
    }

    public void keyguardExitNoRemoteAnim() {
    }

    public void keyguardExitNoRemoteAnimStart() {
    }

    public void keyguardGoingAway() {
    }

    public void keyguardGone() {
    }

    public long lockAfterTimeout(ContentResolver contentResolver) {
        return Settings.Secure.getInt(contentResolver, "lock_screen_lock_after_timeout", 5000);
    }

    public void modifyRemoteChangeIfNeed(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
    }

    public void modifyTransitionInfoIfNeed(TransitionInfo transitionInfo) {
    }

    public boolean needLockWhenStrongAuthChanged() {
        return false;
    }

    public boolean needRapidUnlock(AnimatedSurface[] animatedSurfaceArr) {
        return false;
    }

    public boolean notShowKeyguardForFactoryVersion(LockPatternUtils lockPatternUtils) {
        return false;
    }

    public void notifyLauncherForInteractiveKeyguard() {
    }

    public void notifyLauncherSurfaceControlIfNeeded(TransitionInfo transitionInfo) {
    }

    public void notifyStartSurfaceBehindRemoteAnimation(Runnable runnable) {
    }

    public void notifyUnlockCounter(LockPatternUtils lockPatternUtils, int i, boolean z) {
    }

    public void onBeforeUserSwitching() {
    }

    public void onBootCompleted() {
    }

    public void onFadeInEnd() {
    }

    public void onFinishedGoingToSleep(int i) {
    }

    public void onKeyguardExitFinished() {
    }

    public void onKeyguardExitRemoteAnimationFinished(boolean z) {
    }

    public void onMergeAnimation(boolean z, boolean z2) {
    }

    public void onRunnerUnlockAnimationEnd() {
    }

    public void onScreenTurningOn(IKeyguardDrawnCallback iKeyguardDrawnCallback) {
    }

    public void onStartedGoingToSleep(int i) {
    }

    public void onStartedWakingUp(int i) {
    }

    public void onSystemReady() {
    }

    public void onTransitionUnlockAnimationStart(SurfaceTransition surfaceTransition) {
    }

    public void onUnOccludeAnimationStart(boolean z, KeyguardViewController keyguardViewController) {
    }

    public void onUnOccludeAnimationStartEnd() {
    }

    public void onUnOccludeAnimationUpdate(float f) {
    }

    public void onUserSwitchComplete(int i) {
    }

    public boolean oneShotAnimRunning() {
        return false;
    }

    public void requestKeyguard(String str) {
    }

    public void resetKeyguardDoneDelayForMultiUserSwitchIfNeeded() {
    }

    public void resetStateForInterruptExitAnim(KeyguardViewController keyguardViewController) {
    }

    public void sendKeyguardDoneDelayForMultiUserSwitch() {
    }

    public void sendMsgToLauncher(String str, boolean z) {
        sendMsgToLauncher(str, z, null);
    }

    public void setBetweenExitKeyguardAndFinishSurfaceBehind(boolean z) {
        this.betweenExitKeyguardAndFinishSurfaceBehind = z;
    }

    public void setBlockAlphaFlag(boolean z) {
    }

    public void setFlashReboot(boolean z) {
        this.isFlashReboot = z;
    }

    public void setHasStartedGoingToSleepAfterKeyguardExitAnim(boolean z) {
        this.hasStartedGoingToSleepAfterKeyguardExitAnim = z;
    }

    public void setKeyguardDone(boolean z) {
        this.isKeyguardDone = z;
    }

    public void setKeyguardDoneDelayForMultiUserSwitch(boolean z) {
        this.isKeyguardDoneDelayForMultiUserSwitch = z;
    }

    public void setLockAfterUserSwitch(boolean z) {
        this.isLockAfterUserSwitch = z;
    }

    public void setLockLater(boolean z) {
    }

    public void setLockLaterForFullscreenAod(boolean z) {
    }

    public void setMultiUserBeginSwitch(boolean z) {
    }

    public final void setNeedCheckKeyguardState(boolean z) {
        this.needCheckKeyguardState = z;
    }

    public void setOplusKeyguardGoingAway(boolean z) {
        this.oplusKeyguardGoingAway = z;
    }

    public void setShowingLocked(boolean z, boolean z2) {
    }

    public void setStartKeyguardExitAnimHandleState(boolean z) {
    }

    public void setupLocked(BroadcastReceiver broadcastReceiver, BroadcastDispatcher broadcastDispatcher) {
    }

    public boolean shouldKeepFingerprintRecognizedOnKeyguardDone() {
        return false;
    }

    public boolean shouldRegisterFingerprintAtUnoccludeStart() {
        return false;
    }

    public void start() {
    }

    public boolean startKeyguardExitAnimation(KeyguardViewMediator.OplusStartKeyguardExitAnimParams oplusStartKeyguardExitAnimParams, boolean z) {
        return false;
    }

    public void swipeOneShotClockTransXForSliderLayout(float f) {
    }

    public void syncOneShotClockAlphaForShade(float f) {
    }

    public void tryCleanWillLauncherSupportRapidUnlockOneShot() {
    }

    public boolean tryDeferTrimMemoryForOneShot(Runnable runnable) {
        return false;
    }

    public void tryStartOneShotUnlock(Runnable runnable) {
    }

    public boolean updateActivityLockScreenState(boolean z, boolean z2, String str) {
        return false;
    }

    public void userActivity(PowerManager powerManager) {
    }

    public void waveformKeyguardLockedVibrate() {
    }

    public boolean willSupportLockOneShotLater() {
        return false;
    }

    public boolean sendMsgToLauncher(String str, boolean z, Bundle bundle) {
        return false;
    }
}
