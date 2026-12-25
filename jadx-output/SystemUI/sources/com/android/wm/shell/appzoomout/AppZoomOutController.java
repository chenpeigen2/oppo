package com.android.wm.shell.appzoomout;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.util.Slog;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class AppZoomOutController implements RemoteCallable<AppZoomOutController>, ShellTaskOrganizer.FocusListener, DisplayChangeController.OnDisplayChangingListener, FocusTransitionListener {
    private static final String TAG = "AppZoomOutController";
    private final AppZoomOutDisplayAreaOrganizer mAppDisplayAreaOrganizer;
    private final Context mContext;
    private final DisplayController mDisplayController;
    private final ShellExecutor mMainExecutor;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TopLevelZoomOutDisplayAreaOrganizer mTopLevelDisplayAreaOrganizer;
    private final AppZoomOutImpl mImpl = new AppZoomOutImpl(this, 0);
    private final DisplayController.OnDisplaysChangedListener mDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.appzoomout.AppZoomOutController.1
        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayAdded(int i) {
            if (i != 0) {
                return;
            }
            AppZoomOutController.this.updateDisplayLayout(i);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public void onDisplayConfigurationChanged(int i, Configuration configuration) {
            if (i != 0) {
                return;
            }
            AppZoomOutController.this.updateDisplayLayout(i);
        }
    };

    public AppZoomOutController(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, AppZoomOutDisplayAreaOrganizer appZoomOutDisplayAreaOrganizer, TopLevelZoomOutDisplayAreaOrganizer topLevelZoomOutDisplayAreaOrganizer, @ShellMainThread ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mDisplayController = displayController;
        this.mAppDisplayAreaOrganizer = appZoomOutDisplayAreaOrganizer;
        this.mTopLevelDisplayAreaOrganizer = topLevelZoomOutDisplayAreaOrganizer;
        this.mMainExecutor = shellExecutor;
        AppZoomOutController$$ExternalSyntheticLambda0 appZoomOutController$$ExternalSyntheticLambda0 = new AppZoomOutController$$ExternalSyntheticLambda0();
        appZoomOutController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(appZoomOutController$$ExternalSyntheticLambda0, this);
    }

    public static AppZoomOutController create(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayLayout displayLayout, @ShellMainThread ShellExecutor shellExecutor, InteractionJankMonitor interactionJankMonitor) {
        return new AppZoomOutController(context, shellInit, shellTaskOrganizer, displayController, new AppZoomOutDisplayAreaOrganizer(context, displayLayout, shellExecutor), new TopLevelZoomOutDisplayAreaOrganizer(displayLayout, context, shellExecutor, interactionJankMonitor), shellExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mTaskOrganizer.addFocusListener(this);
        this.mDisplayController.addDisplayWindowListener(this.mDisplaysChangedListener);
        this.mDisplayController.addDisplayChangingController(this);
        updateDisplayLayout(this.mContext.getDisplayId());
        this.mAppDisplayAreaOrganizer.registerOrganizer();
        this.mTopLevelDisplayAreaOrganizer.registerOrganizer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopLevelProgress(float f, long j, Handler handler) {
        this.mTopLevelDisplayAreaOrganizer.setProgress(f, j, handler);
    }

    private void updateIsHomeTaskFocusedIfNeeded(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (runningTaskInfo != null && runningTaskInfo.getActivityType() == 2) {
            this.mAppDisplayAreaOrganizer.setIsHomeTaskFocused(z);
        }
    }

    public AppZoomOut asAppZoomOut() {
        return this.mImpl;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i3 != -1) {
            this.mAppDisplayAreaOrganizer.onRotateDisplay(this.mContext, i3);
            this.mTopLevelDisplayAreaOrganizer.onRotateDisplay(this.mContext, i3);
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.FocusListener
    public void onFocusTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (FocusTransitionListener.isDisplayLocalIsFocusedMigrationEnabled()) {
            return;
        }
        updateIsHomeTaskFocusedIfNeeded(runningTaskInfo, runningTaskInfo.isFocused);
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        if (FocusTransitionListener.isDisplayLocalIsFocusedMigrationEnabled()) {
            updateIsHomeTaskFocusedIfNeeded(runningTaskInfo, z);
        }
    }

    public void updateDisplayLayout(int i) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout == null) {
            Slog.w(TAG, "Failed to get new DisplayLayout.");
        } else {
            this.mAppDisplayAreaOrganizer.setDisplayLayout(displayLayout);
            this.mTopLevelDisplayAreaOrganizer.setDisplayLayout(displayLayout);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    /* loaded from: classes4.dex */
    class AppZoomOutImpl implements AppZoomOut {
        private AppZoomOutImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setTopLevelProgress$0(float f, long j, Handler handler) {
            AppZoomOutController.this.setTopLevelProgress(f, j, handler);
        }

        @Override // com.android.wm.shell.appzoomout.AppZoomOut
        public void setTopLevelProgress(float f, long j, Handler handler) {
            ShellExecutor shellExecutor = AppZoomOutController.this.mMainExecutor;
            AppZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0 appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0 = new AppZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0();
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$0 = this;
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$1 = f;
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$2 = j;
            appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0.f$3 = handler;
            VarHandle.storeStoreFence();
            shellExecutor.execute(appZoomOutController$AppZoomOutImpl$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ AppZoomOutImpl(AppZoomOutController appZoomOutController, int i) {
            this();
        }
    }
}
