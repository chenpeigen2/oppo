package com.android.systemui.screenrecord;

import android.app.Dialog;
import android.app.PendingIntent;
import android.content.IntentFilter;
import android.media.projection.StopReason;
import android.os.CountDownTimer;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.SessionCreationSource;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screenrecord.RecordingController;
import com.android.systemui.screenrecord.ScreenRecordPermissionContentManager;
import com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserTracker;
import dagger.Lazy;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordLegacyUxControllerImpl implements ScreenRecordUxController {
    public static final Companion Companion = new Companion();
    public static final String EXTRA_STATE = "extra_state";
    public static final String INTENT_UPDATE_STATE = "com.android.systemui.screenrecord.UPDATE_STATE";
    private final Executor mainExecutor;
    private final RecordingController recordingController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenRecordLegacyUxControllerImpl(Executor executor, BroadcastDispatcher broadcastDispatcher, Lazy lazy, UserTracker userTracker, RecordingControllerLogger recordingControllerLogger, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, ScreenRecordPermissionDialogDelegate.Factory factory, ScreenRecordPermissionContentManager.Factory factory2) {
        this.mainExecutor = executor;
        this.recordingController = new RecordingController(this, executor, broadcastDispatcher, lazy, userTracker, recordingControllerLogger, mediaProjectionMetricsLogger, screenCaptureDisabledDialogDelegate, factory, factory2);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(ScreenRecordUxController.StateChangeCallback stateChangeCallback) {
        this.recordingController.mListeners.add(stateChangeCallback);
    }

    public final void cancelCountdown$1() {
        RecordingController recordingController = this.recordingController;
        RecordingController.AnonymousClass3 anonymousClass3 = recordingController.mCountDownTimer;
        RecordingControllerLogger recordingControllerLogger = recordingController.mRecordingControllerLogger;
        if (anonymousClass3 != null) {
            recordingControllerLogger.logCountdownCancelled();
            recordingController.mCountDownTimer.cancel();
        } else {
            recordingControllerLogger.logCountdownCancelErrorNoTimer();
        }
        recordingController.mIsStarting = false;
        Iterator it = recordingController.mListeners.iterator();
        while (it.hasNext()) {
            ((ScreenRecordUxController.StateChangeCallback) it.next()).onCountdownEnd();
        }
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public Dialog createScreenRecordDialog(Runnable runnable) {
        RecordingController recordingController = this.recordingController;
        if (((ScreenCaptureDevicePolicyResolver) recordingController.mDevicePolicyResolver.get()).isScreenCaptureCompletelyDisabled(recordingController.getHostUserHandle())) {
            return recordingController.mScreenCaptureDisabledDialogDelegate.createDialog();
        }
        recordingController.mMediaProjectionMetricsLogger.notifyProjectionInitiated(recordingController.getHostUid(), SessionCreationSource.SYSTEM_UI_SCREEN_RECORDER);
        return recordingController.mScreenRecordPermissionDialogDelegateFactory.create(recordingController.mScreenRecordUxController, recordingController.getHostUserHandle(), recordingController.getHostUid(), runnable).createDialog();
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public ScreenRecordPermissionContentManager createScreenRecordPermissionContentManager(Runnable runnable) {
        RecordingController recordingController = this.recordingController;
        return recordingController.mScreenRecordPermissionContentManagerFactory.create(recordingController.getHostUserHandle(), recordingController.getHostUid(), recordingController.mScreenRecordUxController, runnable);
    }

    public final RecordingController getRecordingController() {
        return this.recordingController;
    }

    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    @StopReason
    public int getStopReason() {
        return this.recordingController.getStopReason();
    }

    public final boolean isRecording() {
        boolean z;
        RecordingController recordingController = this.recordingController;
        synchronized (recordingController) {
            z = recordingController.mIsRecording;
        }
        return z;
    }

    public final boolean isStarting() {
        return this.recordingController.mIsStarting;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(ScreenRecordUxController.StateChangeCallback stateChangeCallback) {
        this.recordingController.mListeners.remove(stateChangeCallback);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.os.CountDownTimer, com.android.systemui.screenrecord.RecordingController$3] */
    @Override // com.android.systemui.screenrecord.ScreenRecordUxController
    public void startCountdown(final long j, final long j2, final Runnable runnable, Runnable runnable2) {
        final RecordingController recordingController = this.recordingController;
        recordingController.mIsStarting = true;
        recordingController.mStop = runnable2;
        ?? r1 = new CountDownTimer(j, j2) { // from class: com.android.systemui.screenrecord.RecordingController.3
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                RecordingController recordingController2 = RecordingController.this;
                recordingController2.mIsStarting = false;
                recordingController2.mIsRecording = true;
                Iterator it = recordingController2.mListeners.iterator();
                while (it.hasNext()) {
                    ((ScreenRecordUxController.StateChangeCallback) it.next()).onCountdownEnd();
                }
                try {
                    runnable.run();
                    RecordingController recordingController3 = RecordingController.this;
                    recordingController3.mUserTracker.addCallback(recordingController3.mUserChangedCallback, recordingController3.mMainExecutor);
                    IntentFilter intentFilter = new IntentFilter("com.android.systemui.screenrecord.UPDATE_STATE");
                    RecordingController recordingController4 = RecordingController.this;
                    recordingController4.mBroadcastDispatcher.registerReceiver(recordingController4.mStateChangeReceiver, intentFilter, null, UserHandle.ALL);
                    RecordingController.this.mRecordingControllerLogger.logSentStartIntent();
                } catch (Throwable th) {
                    if (th instanceof PendingIntent.CanceledException) {
                        RecordingController.this.mRecordingControllerLogger.logPendingIntentCancelled(th);
                    }
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j3) {
                Iterator it = RecordingController.this.mListeners.iterator();
                while (it.hasNext()) {
                    ((ScreenRecordUxController.StateChangeCallback) it.next()).onCountdown(j3);
                }
            }
        };
        recordingController.mCountDownTimer = r1;
        r1.start();
    }

    public final void stopRecording(int i) {
        this.recordingController.stopRecording(i);
    }

    public final void updateState(boolean z) {
        this.recordingController.updateState(z);
    }
}
