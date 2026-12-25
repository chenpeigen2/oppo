package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.content.ComponentName;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PanelTaskViewController$stateCallback$1 implements TaskView.Listener {
    public /* synthetic */ PanelTaskViewController this$0;

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onBackPressedOnTaskRoot(int i) {
        this.this$0.hide.invoke();
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onInitialized() {
        PanelTaskViewController panelTaskViewController = this.this$0;
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(panelTaskViewController.activityContext, 0, 0);
        activityOptionsMakeCustomAnimation.setTaskAlwaysOnTop(true);
        TaskView taskView = panelTaskViewController.getTaskView();
        PanelTaskViewController$stateCallback$1$onInitialized$1 panelTaskViewController$stateCallback$1$onInitialized$1 = new PanelTaskViewController$stateCallback$1$onInitialized$1();
        panelTaskViewController$stateCallback$1$onInitialized$1.this$0 = panelTaskViewController;
        panelTaskViewController$stateCallback$1$onInitialized$1.$options = activityOptionsMakeCustomAnimation;
        VarHandle.storeStoreFence();
        taskView.post(panelTaskViewController$stateCallback$1$onInitialized$1);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskCreated(int i, ComponentName componentName) {
        this.this$0.getTaskView().setAlpha(1.0f);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskRemovalStarted(int i) {
        this.this$0.release();
    }
}
