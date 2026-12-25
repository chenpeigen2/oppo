package com.android.systemui.clipboardoverlay;

import android.app.ActivityOptions;
import android.app.ExitTransitionCoordinator;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.IWindowManager;
import android.view.RemoteAnimationAdapter;
import android.view.RemoteAnimationTarget;
import android.view.View;
import android.view.Window;
import android.view.WindowManagerGlobal;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClipboardTransitionExecutor {
    private final ActivityStarter activityStarter;
    private final Context context;
    private final DisplayTracker displayTracker;
    private final UserTracker userTracker;
    private final String TAG = "ClipboardTransitionExec";
    private final IRemoteAnimationRunner.Stub NULL_ACTIVITY_TRANSITION = new IRemoteAnimationRunner.Stub() { // from class: com.android.systemui.clipboardoverlay.ClipboardTransitionExecutor$NULL_ACTIVITY_TRANSITION$1
        public void onAnimationCancelled() {
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } catch (RemoteException e) {
                Log.e(this.this$0.TAG, "Error finishing screenshot remote animation", e);
            }
        }
    };

    public ClipboardTransitionExecutor(Context context, UserTracker userTracker, DisplayTracker displayTracker, ActivityStarter activityStarter) {
        this.context = context;
        this.userTracker = userTracker;
        this.displayTracker = displayTracker;
        this.activityStarter = activityStarter;
    }

    public final ActivityStarter getActivityStarter() {
        return this.activityStarter;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DisplayTracker getDisplayTracker() {
        return this.displayTracker;
    }

    public final UserTracker getUserTracker() {
        return this.userTracker;
    }

    public final void startSharedTransition(Window window, View view, Intent intent, Runnable runnable) {
        ClipboardTransitionExecutor$startSharedTransition$transition$1 clipboardTransitionExecutor$startSharedTransition$transition$1 = new ClipboardTransitionExecutor$startSharedTransition$transition$1();
        clipboardTransitionExecutor$startSharedTransition$transition$1.$onReady = runnable;
        VarHandle.storeStoreFence();
        Pair pairStartSharedElementAnimation = ActivityOptions.startSharedElementAnimation(window, clipboardTransitionExecutor$startSharedTransition$transition$1, null, new Pair[]{Pair.create(view, "screenshot_preview_image")});
        ((ExitTransitionCoordinator) pairStartSharedElementAnimation.second).startExit();
        this.context.startActivity(intent, ((ActivityOptions) pairStartSharedElementAnimation.first).toBundle());
        RemoteAnimationAdapter remoteAnimationAdapter = new RemoteAnimationAdapter(this.NULL_ACTIVITY_TRANSITION, 0L, 0L);
        try {
            IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
            if (windowManagerService == null) {
                throw new IllegalStateException("Required value was null.");
            }
            windowManagerService.overridePendingAppTransitionRemote(remoteAnimationAdapter, this.displayTracker.getDefaultDisplayId());
        } catch (Exception e) {
            Log.e(this.TAG, "Error overriding clipboard app transition", e);
        }
    }
}
