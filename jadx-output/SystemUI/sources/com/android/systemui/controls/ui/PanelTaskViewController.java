package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PanelTaskViewController {
    private final Context activityContext;
    private final Intent fillInIntent;
    private final Function0 hide;
    private final PendingIntent pendingIntent;
    private final PanelTaskViewController$stateCallback$1 stateCallback;
    private final TaskView taskView;
    private final Executor uiExecutor;

    public PanelTaskViewController(Context context, Executor executor, PendingIntent pendingIntent, TaskView taskView, Function0 function0) {
        this.activityContext = context;
        this.uiExecutor = executor;
        this.pendingIntent = pendingIntent;
        this.taskView = taskView;
        this.hide = function0;
        taskView.setAlpha(0.0f);
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.addFlags(134217728);
        this.fillInIntent = intent;
        PanelTaskViewController$stateCallback$1 panelTaskViewController$stateCallback$1 = new PanelTaskViewController$stateCallback$1();
        panelTaskViewController$stateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateCallback = panelTaskViewController$stateCallback$1;
    }

    public final TaskView getTaskView() {
        return this.taskView;
    }

    public final void launchTaskView() {
        this.taskView.setListener(this.uiExecutor, this.stateCallback);
    }

    public final void refreshBounds() {
        this.taskView.onLocationChanged();
    }

    @VisibleForTesting
    public final void release() {
        this.taskView.release();
    }

    public final void removeTask() {
        this.taskView.removeTask();
    }
}
