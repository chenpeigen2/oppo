package com.android.systemui.screenrecord;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.projection.StopReason;
import android.os.Process;
import android.os.UserHandle;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screenrecord.ScreenRecordPermissionContentManager;
import com.android.systemui.screenrecord.ScreenRecordPermissionDialogDelegate;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.CallbackController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RecordingController implements CallbackController {
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final Lazy mDevicePolicyResolver;
    public boolean mIsRecording;
    public boolean mIsStarting;
    public final Executor mMainExecutor;
    public final MediaProjectionMetricsLogger mMediaProjectionMetricsLogger;
    public final RecordingControllerLogger mRecordingControllerLogger;
    public final ScreenCaptureDisabledDialogDelegate mScreenCaptureDisabledDialogDelegate;
    public final ScreenRecordPermissionContentManager.Factory mScreenRecordPermissionContentManagerFactory;
    public final ScreenRecordPermissionDialogDelegate.Factory mScreenRecordPermissionDialogDelegateFactory;
    public final ScreenRecordLegacyUxControllerImpl mScreenRecordUxController;

    @VisibleForTesting
    protected final BroadcastReceiver mStateChangeReceiver;
    public Runnable mStop;

    @VisibleForTesting
    final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public int mStopReason = 0;
    public AnonymousClass3 mCountDownTimer = null;
    public final CopyOnWriteArrayList mListeners = new CopyOnWriteArrayList();

    public RecordingController(ScreenRecordLegacyUxControllerImpl screenRecordLegacyUxControllerImpl, Executor executor, BroadcastDispatcher broadcastDispatcher, Lazy lazy, UserTracker userTracker, RecordingControllerLogger recordingControllerLogger, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, ScreenRecordPermissionDialogDelegate.Factory factory, ScreenRecordPermissionContentManager.Factory factory2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mStateChangeReceiver = new BroadcastReceiver() { // from class: com.android.systemui.screenrecord.RecordingController.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (intent == null || !"com.android.systemui.screenrecord.UPDATE_STATE".equals(intent.getAction())) {
                    return;
                }
                if (!intent.hasExtra("extra_state")) {
                    RecordingController.this.mRecordingControllerLogger.logIntentMissingState();
                    return;
                }
                boolean booleanExtra = intent.getBooleanExtra("extra_state", false);
                RecordingController.this.mRecordingControllerLogger.logIntentStateUpdated(booleanExtra);
                RecordingController.this.updateState(booleanExtra);
            }
        };
        this.mScreenRecordUxController = screenRecordLegacyUxControllerImpl;
        this.mMainExecutor = executor;
        this.mDevicePolicyResolver = lazy;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mUserTracker = userTracker;
        this.mRecordingControllerLogger = recordingControllerLogger;
        this.mMediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.mScreenCaptureDisabledDialogDelegate = screenCaptureDisabledDialogDelegate;
        this.mScreenRecordPermissionDialogDelegateFactory = factory;
        this.mScreenRecordPermissionContentManagerFactory = factory2;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.mListeners.add((ScreenRecordUxController.StateChangeCallback) obj);
    }

    public int getHostUid() {
        return Process.myUid();
    }

    public UserHandle getHostUserHandle() {
        return UserHandle.of(UserHandle.myUserId());
    }

    @StopReason
    public int getStopReason() {
        return this.mStopReason;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mListeners.remove((ScreenRecordUxController.StateChangeCallback) obj);
    }

    public final void stopRecording(int i) {
        RecordingControllerLogger recordingControllerLogger = this.mRecordingControllerLogger;
        this.mStopReason = i;
        try {
            if (this.mStop != null) {
                recordingControllerLogger.logRecordingStopped();
                this.mStop.run();
            } else {
                recordingControllerLogger.logRecordingStopErrorNoStopIntent();
            }
            updateState(false);
        } catch (Throwable th) {
            if (th instanceof PendingIntent.CanceledException) {
                recordingControllerLogger.logRecordingStopError(th);
            }
        }
    }

    public final synchronized void updateState(boolean z) {
        try {
            this.mRecordingControllerLogger.logStateUpdated(z);
            if (!z && this.mIsRecording) {
                this.mUserTracker.removeCallback(this.mUserChangedCallback);
                this.mBroadcastDispatcher.unregisterReceiver(this.mStateChangeReceiver);
            }
            this.mIsRecording = z;
            Iterator it = this.mListeners.iterator();
            while (it.hasNext()) {
                ScreenRecordUxController.StateChangeCallback stateChangeCallback = (ScreenRecordUxController.StateChangeCallback) it.next();
                if (z) {
                    stateChangeCallback.onRecordingStart();
                } else {
                    stateChangeCallback.onRecordingEnd();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenrecord.RecordingController$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ RecordingController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.stopRecording(6);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
