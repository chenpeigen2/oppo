package com.android.systemui.motioncues;

import android.app.motioncues.IMotionCuesCallback;
import android.app.motioncues.MotionCuesSettings;
import android.app.motioncues.MotionCuesVisualStyle;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.IBinder;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.CommandQueue;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MotionCuesManager implements CoreStartable, CommandQueue.Callbacks, UserTracker.Callback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MotionCuesManager";
    private final CommandQueue commandQueue;
    private final Context context;
    private final Executor mainExecutor;
    private final MotionCuesCallbackImpl motionCuesCallback = new MotionCuesCallbackImpl();
    private final MotionCuesManager$motionCuesConnection$1 motionCuesConnection = new ServiceConnection() { // from class: com.android.systemui.motioncues.MotionCuesManager$motionCuesConnection$1
        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            Log.e("MotionCuesManager", "Binding died for service: " + componentName);
            this.this$0.endMotionCuesSession();
        }

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            Log.e("MotionCuesManager", "Service returned null from onBind: " + componentName);
            this.this$0.endMotionCuesSession();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.i("MotionCuesManager", "Connected to bound service: " + componentName);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.w("MotionCuesManager", "Service disconnected unexpectedly: " + componentName);
            this.this$0.resetSession();
        }
    };
    private final MotionCuesUi motionCuesUi;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MotionCuesCallbackImpl extends IMotionCuesCallback.Stub {
        public MotionCuesCallbackImpl() {
        }

        public void updateBubblePixelPos(float f, float f2) {
            MotionCuesManager.this.getMotionCuesUi().updateBubblePos(f, f2);
        }

        public void updateMotionCuesVisualStyle(MotionCuesVisualStyle motionCuesVisualStyle) {
            MotionCuesManager.this.getMotionCuesUi().updateMotionCuesVisualStyle(motionCuesVisualStyle);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.motioncues.MotionCuesManager$motionCuesConnection$1] */
    public MotionCuesManager(Context context, CommandQueue commandQueue, MotionCuesUi motionCuesUi, UserTracker userTracker, Executor executor) {
        this.context = context;
        this.commandQueue = commandQueue;
        this.motionCuesUi = motionCuesUi;
        this.userTracker = userTracker;
        this.mainExecutor = executor;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void endMotionCuesSession() {
        try {
            Log.i(TAG, "Ending Motion Cues Session.");
            this.context.unbindService(this.motionCuesConnection);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Failed to unbind service; it may have already been unbound.", e);
        }
        resetSession();
    }

    public final MotionCuesUi getMotionCuesUi() {
        return this.motionCuesUi;
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public void onUserChanged(int i, Context context) {
        Log.i(TAG, "Ending Motion Cues Session on user change.");
        endMotionCuesSession();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    public final void resetSession() {
        MotionCuesUi motionCuesUi = this.motionCuesUi;
        if (!motionCuesUi.isStarted) {
            Log.w("MotionCuesUi", "Motionbubbles not started. Ignoring call to stop.");
            return;
        }
        Log.i("MotionCuesUi", "Stopping motion bubbles overlay.");
        motionCuesUi.stopDrawingAndRemoveView();
        motionCuesUi.reset$1();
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

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.commandQueue.addCallback((CommandQueue.Callbacks) this);
        this.userTracker.addCallback(this, this.mainExecutor);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public void startMotionCuesSession(ComponentName componentName, int i, MotionCuesSettings motionCuesSettings) {
        if (this.motionCuesUi.isStarted) {
            Log.w(TAG, "startMotionCuesSession called while a session is already active. Ignoring.");
            return;
        }
        Intent intent = new Intent("android.app.motioncues.MotionCuesService");
        intent.setComponent(componentName);
        intent.putExtra("android.app.motioncues.extra.API_CALLBACK", this.motionCuesCallback.asBinder());
        Log.i(TAG, "Starting Motion Cues Session.");
        if (this.context.bindService(intent, this.motionCuesConnection, 1)) {
            this.motionCuesUi.start(motionCuesSettings, i, componentName.getPackageName());
            return;
        }
        Log.e(TAG, "Failed to bind to MotionCuesService: " + componentName);
        endMotionCuesSession();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
