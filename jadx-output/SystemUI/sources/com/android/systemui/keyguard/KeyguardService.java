package com.android.systemui.keyguard;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.os.storage.StorageManager;
import android.util.Log;
import android.util.Slog;
import android.view.RemoteAnimationTarget;
import android.view.WindowManagerPolicyConstants;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardDrawnCallback;
import com.android.internal.policy.IKeyguardExitCallback;
import com.android.internal.policy.IKeyguardService;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.internal.policy.KeyguardState;
import com.android.keyguard.KeyguardDisplayManager;
import com.android.keyguard.KeyguardDisplayManager$$ExternalSyntheticLambda0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardViewController;
import com.android.keyguard.OplusKeyguardDisplayManagerEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.mediator.ScreenOnCoordinator;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.application.SystemUIApplication;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardStateCallbackInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardSurfaceBehindParamsApplier;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSurfaceBehindViewModel;
import com.android.systemui.keyguard.ui.viewmodel.WindowManagerLockscreenVisibilityViewModel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.shared.compat.SurfaceTransition;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import dagger.Lazy;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardService extends Service {
    public static Lazy mKeyguardServiceEx;
    public final ActivityManager mActivityManager;
    public final IKeyguardService.Stub mBinder = new IKeyguardService.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.2
        private static final String TRACK_NAME = "IKeyguardService";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.KeyguardService$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 implements Runnable {
            public boolean mInvoked;
            public /* synthetic */ IKeyguardDrawnCallback val$callback;
            public /* synthetic */ int val$traceCookie;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.val$callback == null) {
                    return;
                }
                if (this.mInvoked) {
                    Log.w("KeyguardService", "KeyguardDrawnCallback#onDrawn() invoked > 1 times");
                    return;
                }
                this.mInvoked = true;
                try {
                    Trace.asyncTraceEnd(8L, "Waiting for KeyguardDrawnCallback#onDrawn", this.val$traceCookie);
                    this.val$callback.onDrawn();
                } catch (RemoteException e) {
                    Log.w("KeyguardService", "Exception calling onDrawn():", e);
                }
            }
        }

        private static void trace(String str) {
            Trace.asyncTraceForTrackEnd(4096L, TRACK_NAME, 0);
            Trace.asyncTraceForTrackBegin(4096L, TRACK_NAME, str, 0);
        }

        public void addStateMonitorCallback(IKeyguardStateCallback iKeyguardStateCallback) {
            trace("addStateMonitorCallback");
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            synchronized (keyguardViewMediator) {
                keyguardViewMediator.mKeyguardStateCallbacks.add(iKeyguardStateCallback);
                try {
                    iKeyguardStateCallback.onSimSecureStateChanged(keyguardViewMediator.mUpdateMonitor.isSimPinSecure());
                    iKeyguardStateCallback.onShowingStateChanged(keyguardViewMediator.mShowing, keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                    iKeyguardStateCallback.onInputRestrictedStateChanged(keyguardViewMediator.mInputRestricted);
                    iKeyguardStateCallback.onTrustedChanged(keyguardViewMediator.mUpdateMonitor.getUserHasTrust(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId()));
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call to IKeyguardStateCallback", e);
                }
            }
        }

        public void dismiss(IKeyguardDismissCallback iKeyguardDismissCallback, CharSequence charSequence) {
            trace("dismiss message=" + ((Object) charSequence));
            Log.d("KeyguardService", "dismiss");
            KeyguardService.this.mKeyguardViewMediator.dismiss(iKeyguardDismissCallback, charSequence);
        }

        public void dismissKeyguardToLaunch(Intent intent) {
            trace("dismissKeyguardToLaunch");
            Slog.d("KeyguardService", "Ignoring dismissKeyguardToLaunch " + intent);
        }

        public void doKeyguardTimeout(Bundle bundle) {
            trace("doKeyguardTimeout");
            Log.d("KeyguardService", "doKeyguardTimeout");
            if (bundle != null && bundle.getBoolean("screen_lock_by_watch")) {
                KeyguardService.this.mKeyguardInteractor.notifyWatchDisconnected();
            }
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            KeyguardViewMediator.AnonymousClass14 anonymousClass14 = keyguardViewMediator.mHandler;
            OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx = keyguardViewMediator.mOplusKeyguardViewMediator;
            if (oplusKeyguardViewMediatorEx.getUserSwitchShouldStopDoKeyguard()) {
                if (StorageManager.isCeStorageUnlocked(oplusKeyguardViewMediatorEx.getCurrentUserId())) {
                    keyguardViewMediator.notifyDefaultDisplayCallbacks(keyguardViewMediator.mShowing);
                    Log.d("KeyguardViewMediator", "doKeyguardTimeout return()");
                    return;
                }
                Log.d("KeyguardViewMediator", "doKeyguardTimeout user not unlocked");
            }
            Trace.traceBegin(8L, "KeyguardViewMediator#doKeyguardTimeout");
            Log.d("KeyguardViewMediator", "doKeyguardTimeout()");
            anonymousClass14.removeMessages(10);
            Message messageObtainMessage = anonymousClass14.obtainMessage(10, bundle);
            if (oplusKeyguardViewMediatorEx.isMultiUserBeginSwitch()) {
                anonymousClass14.sendMessageAtFrontOfQueue(messageObtainMessage);
            } else {
                anonymousClass14.sendMessageDelayed(messageObtainMessage, 200L);
            }
            if (keyguardViewMediator.mShowKeyguardWakeLock.isHeld()) {
                Log.d("KeyguardViewMediator", "doKeyguardTimeout() notify framework kgd shown");
                try {
                    ActivityTaskManager.getService().setLockScreenShown(true, keyguardViewMediator.mAodShowing);
                } catch (RemoteException unused) {
                }
            }
            Trace.traceEnd(8L);
        }

        public void onBootCompleted() {
            trace("onBootCompleted");
            KeyguardService.this.mKeyguardViewMediator.onBootCompleted();
        }

        public void onDreamingStarted() {
            trace("onDreamingStarted");
            Log.d("KeyguardService", "onDreamingStarted");
            KeyguardService.this.mKeyguardInteractor.setDreaming(true);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(333, 1, 0));
            synchronized (keyguardViewMediator) {
                try {
                    if (keyguardViewMediator.mDeviceInteractive) {
                        long lockTimeout = keyguardViewMediator.getLockTimeout(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                        if (lockTimeout == 0) {
                            keyguardViewMediator.doKeyguardLocked(null, true);
                        } else {
                            keyguardViewMediator.doKeyguardLaterLocked(lockTimeout);
                        }
                    }
                    if (keyguardViewMediator.mOccluded && !keyguardViewMediator.mShowing && keyguardViewMediator.mPendingLock && !keyguardViewMediator.mDeviceInteractive) {
                        KgdLogUtil.i("KeyguardViewMediator", "onDreamingStarted, set mDozing true!");
                        keyguardViewMediator.mDozing = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onDreamingStopped() {
            trace("onDreamingStopped");
            Log.d("KeyguardService", "onDreamingStopped");
            KeyguardService.this.mKeyguardInteractor.setDreaming(false);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(333, 0, 0));
            KeyguardViewMediator.AnonymousClass14 anonymousClass14 = keyguardViewMediator.mHandler;
            KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda0 = new KeyguardViewMediator$$ExternalSyntheticLambda0(1);
            keyguardViewMediator$$ExternalSyntheticLambda0.f$0 = keyguardViewMediator;
            VarHandle.storeStoreFence();
            anonymousClass14.post(keyguardViewMediator$$ExternalSyntheticLambda0);
            synchronized (keyguardViewMediator) {
                try {
                    if (keyguardViewMediator.mDeviceInteractive && !keyguardViewMediator.mOplusKeyguardViewMediator.isFullScreenAODMode(true)) {
                        keyguardViewMediator.mDelayedShowingSequence++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void onFinishedGoingToSleep(int i, boolean z) {
            trace(KeyguardLogger$$ExternalSyntheticOutline0.m("onFinishedGoingToSleep pmSleepReason=", i, " powerButtonLaunchTriggered=", z));
            Log.d("KeyguardService", "onFinishedGoingToSleep pmSleepReason = " + i + " powerButtonLaunchGestureTriggered = " + z);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            int iTranslateSleepReasonToOffReason = WindowManagerPolicyConstants.translateSleepReasonToOffReason(i);
            keyguardViewMediator.getClass();
            Log.d("KeyguardViewMediator", "onFinishedGoingToSleep(" + iTranslateSleepReasonToOffReason + ")");
            synchronized (keyguardViewMediator) {
                try {
                    keyguardViewMediator.mDeviceInteractive = false;
                    keyguardViewMediator.mGoingToSleep = false;
                    keyguardViewMediator.mWakeAndUnlocking = false;
                    DozeParameters dozeParameters = keyguardViewMediator.mDozeParameters;
                    keyguardViewMediator.mAnimatingScreenOff = dozeParameters.mScreenOffAnimationController.shouldAnimateDozingChange() || dozeParameters.isMinModeActive();
                    keyguardViewMediator.resetKeyguardDonePendingLocked();
                    keyguardViewMediator.mHideAnimationRun = false;
                    Log.d("KeyguardViewMediator", "notifyFinishedGoingToSleep");
                    keyguardViewMediator.mHandler.sendEmptyMessage(5);
                    if (z) {
                        PowerManager powerManager = (PowerManager) keyguardViewMediator.mContext.getSystemService(PowerManager.class);
                        ((SystemClockImpl) keyguardViewMediator.mSystemClock).getClass();
                        powerManager.wakeUp(SystemClock.uptimeMillis(), 5, "com.android.systemui:CAMERA_GESTURE_PREVENT_LOCK");
                        keyguardViewMediator.setPendingLock(false);
                        keyguardViewMediator.mPendingReset = false;
                        keyguardViewMediator.mPowerGestureIntercepted = true;
                        Log.d("KeyguardViewMediator", "cameraGestureTriggered=" + z + ",mPowerGestureIntercepted=" + keyguardViewMediator.mPowerGestureIntercepted);
                    }
                    if ((keyguardViewMediator.mOplusKeyguardViewMediator.getNeedCheckKeyguardState() || (keyguardViewMediator.mPendingReset && !keyguardViewMediator.mLockPatternUtils.isLockScreenDisabled(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId()))) && !keyguardViewMediator.mShowing && !keyguardViewMediator.shouldWaitForProvisioning()) {
                        keyguardViewMediator.mPendingReset = false;
                        keyguardViewMediator.setPendingLock(true);
                    }
                    keyguardViewMediator.mOplusKeyguardViewMediator.setNeedCheckKeyguardState(false);
                    if (keyguardViewMediator.mPendingReset) {
                        keyguardViewMediator.resetStateLocked();
                        keyguardViewMediator.mPendingReset = false;
                    }
                    keyguardViewMediator.maybeHandlePendingLock();
                    if (!keyguardViewMediator.mLockLater && !z) {
                        keyguardViewMediator.doKeyguardForChildProfilesLocked();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            keyguardViewMediator.mOplusKeyguardViewMediator.onFinishedGoingToSleep(iTranslateSleepReasonToOffReason);
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            synchronized (keyguardUpdateMonitor) {
                keyguardUpdateMonitor.mDeviceInteractive = false;
            }
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(320, iTranslateSleepReasonToOffReason, 0));
            if (i != 14) {
                KeyguardService.this.mPowerInteractor.onFinishedGoingToSleep(z);
            }
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(7).sendToTarget();
        }

        public void onFinishedWakingUp() {
            trace("onFinishedWakingUp");
            Trace.beginSection("KeyguardService.mBinder#onFinishedWakingUp");
            Log.d("KeyguardService", "onFinishedWakingUp");
            KeyguardService.this.mPowerInteractor.onFinishedWakingUp();
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(5).sendToTarget();
            Trace.endSection();
        }

        public void onScreenTurnedOff() {
            trace("onScreenTurnedOff");
            Log.d("KeyguardService", "onScreenTurnedOff");
            KeyguardService.this.mPowerInteractor.onScreenPowerStateUpdated(ScreenPowerState.SCREEN_OFF);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.mUpdateMonitor.mHandler.sendEmptyMessage(332);
            synchronized (keyguardViewMediator) {
                try {
                    if (keyguardViewMediator.mPendingReset && !((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get())).needsFullscreenBouncer()) {
                        keyguardViewMediator.resetStateLocked();
                        keyguardViewMediator.mPendingReset = false;
                        keyguardViewMediator.mOplusKeyguardViewMediator.setNeedCheckKeyguardState(true);
                    }
                    if (keyguardViewMediator.mPendingLock) {
                        keyguardViewMediator.doKeyguardLocked(null, true);
                        keyguardViewMediator.setPendingLock(false);
                        keyguardViewMediator.mOplusKeyguardViewMediator.setNeedCheckKeyguardState(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(3).sendToTarget();
            KeyguardService.this.mScreenOnCoordinator.onScreenTurnedOff();
        }

        public void onScreenTurnedOn() {
            trace("onScreenTurnedOn");
            Trace.beginSection("KeyguardService.mBinder#onScreenTurnedOn");
            Log.d("KeyguardService", "onScreenTurnedOn");
            KeyguardService.this.mPowerInteractor.onScreenPowerStateUpdated(ScreenPowerState.SCREEN_ON);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(1).sendToTarget();
            KeyguardService.this.mKeyguardUpdateMonitor.mHandler.sendEmptyMessage(HierarchySnapshot.CHANGED_INSETS);
            KeyguardService.this.mScreenOnCoordinator.onScreenTurnedOn();
            ((OplusKeyguardServiceEx) KeyguardService.mKeyguardServiceEx.get()).onScreenTurnedOn();
            Trace.endSection();
        }

        public void onScreenTurningOff() {
            trace("onScreenTurningOff");
            Log.d("KeyguardService", "onScreenTurningOff");
            KeyguardService.this.mPowerInteractor.onScreenPowerStateUpdated(ScreenPowerState.SCREEN_TURNING_OFF);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(2).sendToTarget();
        }

        public void onScreenTurningOn(int i, IKeyguardDrawnCallback iKeyguardDrawnCallback) {
            trace("onScreenTurningOn");
            Trace.beginSection("KeyguardService.mBinder#onScreenTurningOn");
            Log.d("KeyguardService", "onScreenTurningOn");
            KeyguardService.this.mKeyguardViewMediator.mOplusKeyguardViewMediator.onScreenTurningOn(iKeyguardDrawnCallback);
            KeyguardService.this.mPowerInteractor.onScreenPowerStateUpdated(ScreenPowerState.SCREEN_TURNING_ON);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(0, iKeyguardDrawnCallback).sendToTarget();
            KeyguardService.this.mKeyguardUpdateMonitor.mHandler.sendEmptyMessage(HierarchySnapshot.CHANGED_INSETS);
            int iIdentityHashCode = System.identityHashCode(iKeyguardDrawnCallback);
            Trace.asyncTraceBegin(8L, "Waiting for KeyguardDrawnCallback#onDrawn", iIdentityHashCode);
            ScreenOnCoordinator screenOnCoordinator = KeyguardService.this.mScreenOnCoordinator;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.val$callback = iKeyguardDrawnCallback;
            anonymousClass1.val$traceCookie = iIdentityHashCode;
            VarHandle.storeStoreFence();
            screenOnCoordinator.onScreenTurningOn(i, anonymousClass1);
            Trace.endSection();
        }

        public void onShortPowerPressedGoHome() {
            trace("onShortPowerPressedGoHome");
            KeyguardService.this.mKeyguardViewMediator.getClass();
        }

        public void onStartedGoingToSleep(int i) {
            trace(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onStartedGoingToSleep pmSleepReason="));
            ExifInterface$$ExternalSyntheticOutline1.m(i, "onStartedGoingToSleep:", "KeyguardService");
            ((OplusKeyguardServiceEx) KeyguardService.mKeyguardServiceEx.get()).onStartedGoingToSleep(i);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            int iTranslateSleepReasonToOffReason = WindowManagerPolicyConstants.translateSleepReasonToOffReason(i);
            keyguardViewMediator.getClass();
            Log.d("KeyguardViewMediator", "onStartedGoingToSleep(" + iTranslateSleepReasonToOffReason + ")");
            OplusSysUiSchedMgr.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.KEYGUARD_GO_SLEEP);
            synchronized (keyguardViewMediator) {
                try {
                    keyguardViewMediator.mDeviceInteractive = false;
                    keyguardViewMediator.mPowerGestureIntercepted = false;
                    keyguardViewMediator.mGoingToSleep = true;
                    int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
                    boolean z = keyguardViewMediator.mLockPatternUtils.getPowerButtonInstantlyLocks(selectedUserId) || !keyguardViewMediator.mLockPatternUtils.isSecure(selectedUserId);
                    long lockTimeout = keyguardViewMediator.getLockTimeout(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                    keyguardViewMediator.mLockLater = false;
                    keyguardViewMediator.mOplusKeyguardViewMediator.setLockLaterForFullscreenAod(false);
                    keyguardViewMediator.mOplusKeyguardViewMediator.setLockLater(keyguardViewMediator.mLockLater);
                    keyguardViewMediator.mOplusKeyguardViewMediator.notifyUnlockCounter(keyguardViewMediator.mLockPatternUtils, selectedUserId, true);
                    if (keyguardViewMediator.mShowing && !((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).mKeyguardGoingAway) {
                        keyguardViewMediator.mPendingReset = true;
                    } else if (iTranslateSleepReasonToOffReason == 2 && !z) {
                        keyguardViewMediator.doKeyguardLaterLocked(lockTimeout);
                        keyguardViewMediator.mLockLater = true;
                        KgdLogUtil.i("KeyguardViewMediator", "onStartedGoingToSleep lockLater, timeout=" + lockTimeout + " lockImmediately=false");
                        keyguardViewMediator.mOplusKeyguardViewMediator.setLockLater(keyguardViewMediator.mLockLater);
                    } else if (iTranslateSleepReasonToOffReason == 4) {
                        KgdLogUtil.i("KeyguardViewMediator", "onStartedGoingToSleep OFF_BECAUSE_OF_PROX_SENSOR");
                    } else if (keyguardViewMediator.mOplusKeyguardViewMediator.isFullScreenAODMode(false)) {
                        KgdLogUtil.i("KeyguardViewMediator", "onStartedGoingToSleep isFullScreenAODMode");
                        keyguardViewMediator.mOplusKeyguardViewMediator.doKeyguardLaterLockedForFullscreenAod();
                    } else if (!keyguardViewMediator.mLockPatternUtils.isLockScreenDisabled(selectedUserId)) {
                        keyguardViewMediator.setPendingLock(true);
                    }
                    KgdLogUtil.i("KeyguardViewMediator", "onStartedGoingToSleep isLockScreenDisabled=true, mPendingLock=" + keyguardViewMediator.mPendingLock);
                    if (keyguardViewMediator.mPendingLock && (iTranslateSleepReasonToOffReason != 3 || lockTimeout <= 0)) {
                        keyguardViewMediator.playSound(keyguardViewMediator.mLockSoundId);
                        keyguardViewMediator.mOplusKeyguardViewMediator.waveformKeyguardLockedVibrate();
                    }
                    keyguardViewMediator.mOplusKeyguardViewMediator.setNeedCheckKeyguardState(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iTranslateSleepReasonToOffReason != 4 || keyguardViewMediator.mLockPatternUtils.isLockScreenDisabled(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId())) {
                KeyguardDisplayManager keyguardDisplayManager = keyguardViewMediator.mKeyguardDisplayManager;
                Handler handler = keyguardDisplayManager.mMainHandler;
                KeyguardDisplayManager$$ExternalSyntheticLambda0 keyguardDisplayManager$$ExternalSyntheticLambda0 = new KeyguardDisplayManager$$ExternalSyntheticLambda0(1);
                keyguardDisplayManager$$ExternalSyntheticLambda0.f$0 = keyguardDisplayManager;
                VarHandle.storeStoreFence();
                handler.post(keyguardDisplayManager$$ExternalSyntheticLambda0);
            }
            keyguardViewMediator.mOplusKeyguardViewMediator.onStartedGoingToSleep(iTranslateSleepReasonToOffReason);
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(321, iTranslateSleepReasonToOffReason, 0));
            if (((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).mKeyguardGoingAway) {
                keyguardViewMediator.mKeyguardGoingAwayClearedOnSleep = true;
                Log.d("KeyguardViewMediator", "onStartedGoingToSleep: keyguardGoingAway true→false");
            }
            ((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).notifyKeyguardGoingAway(false);
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass132 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass132.sendMessage(anonymousClass132.obtainMessage(342, Boolean.FALSE));
            Log.d("KeyguardViewMediator", "notifyStartedGoingToSleep");
            keyguardViewMediator.mHandler.sendEmptyMessage(17);
            if (i != 14) {
                KeyguardService.this.mPowerInteractor.onStartedGoingToSleep(i);
            }
            Message messageObtainMessage = KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(6);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
        }

        public void onStartedWakingUp(int i, boolean z) {
            trace(KeyguardLogger$$ExternalSyntheticOutline0.m("onStartedWakingUp pmWakeReason=", i, " powerButtonLaunchGestureTriggered=", z));
            Trace.traceBegin(8L, "KeyguardService#onStartedWakingUp");
            Trace.beginSection("KeyguardService.mBinder#onStartedWakingUp");
            JankUtils.latencySceneBegin(KeyguardService.this.getBaseContext(), 60, JankUtils.KEYGUARD_WAKINGUP_DESC, 1000L);
            Log.d("KeyguardService", "onStartedWakingUp pmWakeReason=" + i + " powerButtonLaunchGestureTriggered=" + z);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.getClass();
            Trace.beginSection("KeyguardViewMediator#onStartedWakingUp");
            keyguardViewMediator.mOplusKeyguardViewMediator.notifyUnlockCounter(keyguardViewMediator.mLockPatternUtils, keyguardViewMediator.mUserTracker.getUserId(), false);
            synchronized (keyguardViewMediator) {
                try {
                    keyguardViewMediator.mDeviceInteractive = true;
                    if (keyguardViewMediator.mPendingLock && !z && !keyguardViewMediator.mWakeAndUnlocking) {
                        keyguardViewMediator.doKeyguardLocked(null, true);
                    }
                    keyguardViewMediator.mAnimatingScreenOff = false;
                    if (!keyguardViewMediator.mOplusKeyguardViewMediator.isFullScreenAODMode(true)) {
                        keyguardViewMediator.mDelayedShowingSequence++;
                    }
                    keyguardViewMediator.mDelayedProfileShowingSequence++;
                    if (z) {
                        keyguardViewMediator.mPowerGestureIntercepted = true;
                    }
                    Log.d("KeyguardViewMediator", "onStartedWakingUp, seq = " + keyguardViewMediator.mDelayedShowingSequence + ", mPowerGestureIntercepted = " + keyguardViewMediator.mPowerGestureIntercepted);
                    keyguardViewMediator.mOplusKeyguardViewMediator.onStartedWakingUp(i);
                    ((StatusBarKeyguardViewManager) ((KeyguardViewController) keyguardViewMediator.mKeyguardViewControllerLazy.get())).mIsSleeping = false;
                    Log.d("KeyguardViewMediator", "notifyStartedWakingUp");
                    keyguardViewMediator.mHandler.sendEmptyMessage(14);
                } catch (Throwable th) {
                    throw th;
                }
            }
            keyguardViewMediator.mUiEventLogger.logWithInstanceIdAndPosition(BiometricUnlockController.BiometricUiEvent.STARTED_WAKING_UP, 0, (String) null, keyguardViewMediator.mSessionTracker.getSessionId(1), i);
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            synchronized (keyguardUpdateMonitor) {
                keyguardUpdateMonitor.mDeviceInteractive = true;
            }
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(319, i, 0));
            KeyguardDisplayManager keyguardDisplayManager = keyguardViewMediator.mKeyguardDisplayManager;
            if (keyguardDisplayManager.mShowing && !((OplusKeyguardDisplayManagerEx) keyguardDisplayManager.mOplusKeyguardDisplayManagerExLazy.get()).isAodEnable()) {
                keyguardDisplayManager.updateDisplays(true);
            }
            keyguardViewMediator.maybeSendUserPresentBroadcast();
            Trace.endSection();
            KeyguardService.this.mPowerInteractor.onStartedWakingUp(i, z);
            Message messageObtainMessage = KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(4);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
            JankUtils.latencySceneEnd(KeyguardService.this.getBaseContext(), 60);
            Trace.endSection();
            Trace.traceEnd(8L);
        }

        public void onSystemKeyPressed(int i) {
            trace(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onSystemKeyPressed keycode="));
            KeyguardService.this.mKeyguardViewMediator.getClass();
        }

        public void onSystemReady() {
            trace("onSystemReady");
            Trace.beginSection("KeyguardService.mBinder#onSystemReady");
            Log.d("KeyguardService", "onSystemReady");
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.getClass();
            Log.d("KeyguardViewMediator", "onSystemReady");
            keyguardViewMediator.mOplusKeyguardViewMediator.onSystemReady();
            keyguardViewMediator.mHandler.obtainMessage(18).sendToTarget();
            Trace.endSection();
        }

        public void requestKeyguard(String str) {
            Log.d("KeyguardService", "requestKeyguard");
            KeyguardService.this.mKeyguardViewMediator.requestKeyguard(str);
        }

        public void restoreKeyguardState(@NonNull KeyguardState keyguardState, @NonNull IKeyguardStateCallback iKeyguardStateCallback, @NonNull IKeyguardDrawnCallback iKeyguardDrawnCallback, boolean z, @Nullable Bundle bundle) {
            addStateMonitorCallback(iKeyguardStateCallback);
            if (keyguardState.systemReady) {
                onSystemReady();
                setCurrentUser(keyguardState.userId);
                int i = keyguardState.interactiveState;
                boolean z2 = i == 1;
                boolean z3 = i == 2;
                if (z3 || z2) {
                    onStartedWakingUp(0, false);
                }
                if (z3) {
                    onFinishedWakingUp();
                }
                int i2 = keyguardState.screenState;
                boolean z4 = i2 == 1;
                boolean z5 = i2 == 2;
                if (z5 || z4) {
                    onScreenTurningOn(0, iKeyguardDrawnCallback);
                }
                if (z5) {
                    onScreenTurnedOn();
                }
            }
            if (keyguardState.bootCompleted) {
                onBootCompleted();
            }
            if (keyguardState.occluded) {
                setOccluded(true);
            }
            if (!keyguardState.enabled) {
                setKeyguardEnabled(false);
            }
            if (keyguardState.dreaming) {
                onDreamingStarted();
            }
            if (z) {
                doKeyguardTimeout(bundle);
            }
        }

        @Deprecated
        public void setCurrentUser(int i) {
            trace(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Deprecated/NOT USED: setCurrentUser userId="));
        }

        public void setExitKeyguardForNearbyUnlock(long j, byte[] bArr) {
            ((OplusKeyguardServiceEx) KeyguardService.mKeyguardServiceEx.get()).performNearbyUnlockKeyguard(j, bArr);
        }

        public void setKeyguardEnabled(boolean z) {
            trace(KeyguardLogger$$ExternalSyntheticOutline0.m("setKeyguardEnabled enabled", z));
            if (((Boolean) ((SecureLockDeviceInteractor) KeyguardService.this.mSecureLockDeviceInteractor.get()).isAuthenticatedButPendingDismissal().getValue()).booleanValue()) {
                return;
            }
            Log.d("KeyguardService", "setKeyguardEnabled");
            KeyguardService.this.mKeyguardEnabledInteractor.notifyKeyguardEnabled(z);
            KeyguardService.this.mKeyguardViewMediator.setKeyguardEnabled(z);
        }

        public void setOccluded(boolean z) {
            trace(KeyguardLogger$$ExternalSyntheticOutline0.m("setOccluded isOccluded=", z));
            Log.d("KeyguardService", "setOccluded(" + z + ")");
            Trace.beginSection("KeyguardService.mBinder#setOccluded");
            BluetoothUtils$$ExternalSyntheticOutline0.m("setOccluded: ", "KeyguardService", z);
            KeyguardService.this.mKeyguardViewMediator.setOccluded(z);
            Trace.endSection();
        }

        public void setSwitchingUser(boolean z) {
            trace(KeyguardLogger$$ExternalSyntheticOutline0.m("setSwitchingUser switching=", z));
            KeyguardService.this.mKeyguardViewMediator.setSwitchingUser(z);
        }

        public void showDismissibleKeyguard() {
            trace("showDismissibleKeyguard");
            if (KeyguardService.this.mActivityManager.getLockTaskModeState() != 0) {
                return;
            }
            KeyguardService.this.mKeyguardInteractor.showDismissibleKeyguard();
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            if (!keyguardViewMediator.mUpdateMonitor.mDeviceProvisioned) {
                Log.d("KeyguardViewMediator", "Device not provisioned, so ignore request to show keyguard.");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("show_dismissible", true);
            keyguardViewMediator.showKeyguard(bundle);
        }

        @Deprecated
        public void startKeyguardExitAnimation(long j, long j2) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "startKeyguardExitAnimation startTime=", " fadeoutDuration=");
            sbM.append(j2);
            trace(sbM.toString());
            Trace.beginSection("KeyguardService.mBinder#startKeyguardExitAnimation");
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.getClass();
            ActivityTransitionAnimator.Companion.getClass();
            keyguardViewMediator.startKeyguardExitAnimation(SurfaceTransition.Params.create(j, j2, 0, null, null, null, null), 0, null, null);
            Trace.endSection();
        }

        public void verifyUnlock(IKeyguardExitCallback iKeyguardExitCallback) {
            trace("verifyUnlock");
            Trace.beginSection("KeyguardService.mBinder#verifyUnlock");
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.getClass();
            Trace.beginSection("KeyguardViewMediator#verifyUnlock");
            synchronized (keyguardViewMediator) {
                Log.d("KeyguardViewMediator", "verifyUnlock");
                if (keyguardViewMediator.shouldWaitForProvisioning()) {
                    Log.d("KeyguardViewMediator", "ignoring because device isn't provisioned");
                    try {
                        iKeyguardExitCallback.onKeyguardExitResult(false);
                    } catch (RemoteException e) {
                        Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(false)", e);
                    }
                } else if (keyguardViewMediator.mExternallyEnabled) {
                    Log.w("KeyguardViewMediator", "verifyUnlock called when not externally disabled");
                    try {
                        iKeyguardExitCallback.onKeyguardExitResult(false);
                    } catch (RemoteException e2) {
                        Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(false)", e2);
                    }
                } else if (keyguardViewMediator.isSecure(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId())) {
                    try {
                        iKeyguardExitCallback.onKeyguardExitResult(false);
                    } catch (RemoteException e3) {
                        Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(false)", e3);
                    }
                } else {
                    keyguardViewMediator.mExternallyEnabled = true;
                    keyguardViewMediator.mNeedToReshowWhenReenabled = false;
                    synchronized (keyguardViewMediator) {
                        keyguardViewMediator.updateInputRestrictedLocked();
                        try {
                            iKeyguardExitCallback.onKeyguardExitResult(true);
                        } catch (RemoteException e4) {
                            Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(true)", e4);
                        }
                    }
                }
            }
            Trace.endSection();
            Trace.endSection();
        }
    };
    public final KeyguardEnabledInteractor mKeyguardEnabledInteractor;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardLifecyclesDispatcher mKeyguardLifecyclesDispatcher;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public final Executor mMainExecutor;
    public final PowerInteractor mPowerInteractor;
    public final ScreenOnCoordinator mScreenOnCoordinator;
    public final Lazy mSecureLockDeviceInteractor;
    public final ShellTransitions mShellTransitions;

    /* renamed from: -$$Nest$smgetTransitionOldType, reason: not valid java name */
    public static int m5934$$Nest$smgetTransitionOldType(int i, int i2, RemoteAnimationTarget[] remoteAnimationTargetArr) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (i == 7 || (i2 & 256) != 0) {
            return remoteAnimationTargetArr.length == 0 ? 21 : 20;
        }
        if (i == 8) {
            return (remoteAnimationTargetArr.length <= 0 || (runningTaskInfo = remoteAnimationTargetArr[0].taskInfo) == null || runningTaskInfo.topActivityType != 5) ? 22 : 33;
        }
        if (i == 9) {
            return 23;
        }
        KeyguardService$$ExternalSyntheticOutline0.m(i, "Unexpected transit type: ", "KeyguardService");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* renamed from: -$$Nest$smwrap, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.RemoteAnimationTarget[] m5935$$Nest$smwrap(android.window.TransitionInfo r13, boolean r14, android.view.SurfaceControl.Transaction r15, android.util.ArrayMap r16, com.android.wm.shell.shared.CounterRotator r17) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardService.m5935$$Nest$smwrap(android.window.TransitionInfo, boolean, android.view.SurfaceControl$Transaction, android.util.ArrayMap, com.android.wm.shell.shared.CounterRotator):android.view.RemoteAnimationTarget[]");
    }

    public KeyguardService(KeyguardViewMediator keyguardViewMediator, KeyguardLifecyclesDispatcher keyguardLifecyclesDispatcher, ScreenOnCoordinator screenOnCoordinator, ShellTransitions shellTransitions, DisplayTracker displayTracker, WindowManagerLockscreenVisibilityViewModel windowManagerLockscreenVisibilityViewModel, WindowManagerLockscreenVisibilityManager windowManagerLockscreenVisibilityManager, KeyguardSurfaceBehindViewModel keyguardSurfaceBehindViewModel, KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier, CoroutineScope coroutineScope, FeatureFlags featureFlags, PowerInteractor powerInteractor, WindowManagerOcclusionManager windowManagerOcclusionManager, Lazy lazy, Executor executor, KeyguardInteractor keyguardInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, Lazy lazy2, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, Lazy lazy3, KeyguardStateCallbackInteractor keyguardStateCallbackInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, ActivityManager activityManager, Lazy lazy4, Lazy lazy5, Lazy lazy6) {
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mKeyguardLifecyclesDispatcher = keyguardLifecyclesDispatcher;
        this.mScreenOnCoordinator = screenOnCoordinator;
        this.mShellTransitions = shellTransitions;
        this.mPowerInteractor = powerInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mMainExecutor = executor;
        this.mKeyguardEnabledInteractor = keyguardEnabledInteractor;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mActivityManager = activityManager;
        mKeyguardServiceEx = lazy4;
        this.mSecureLockDeviceInteractor = lazy5;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(fileDescriptor, printWriter, strArr);
        ((OplusKeyguardServiceEx) mKeyguardServiceEx.get()).dump(fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        KgdLogUtil.i("KeyguardService", "onCreate");
        ((SystemUIApplication) getApplication()).startSystemUserServicesIfNeeded();
    }
}
