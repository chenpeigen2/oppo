package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.broadcast.BroadcastSender$$ExternalSyntheticLambda0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DetailDialog$4$1$action$1 implements ActivityStarter.OnDismissAction, TaskView.Listener {
    public /* synthetic */ DetailDialog this$0;

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onBackPressedOnTaskRoot(int i) {
        this.this$0.dismiss();
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public boolean onDismiss() throws PendingIntent.CanceledException {
        DetailDialog detailDialog = this.this$0;
        BroadcastSender broadcastSender = detailDialog.getBroadcastSender();
        broadcastSender.getClass();
        BroadcastSender$$ExternalSyntheticLambda0 broadcastSender$$ExternalSyntheticLambda0 = new BroadcastSender$$ExternalSyntheticLambda0();
        broadcastSender$$ExternalSyntheticLambda0.f$0 = broadcastSender;
        VarHandle.storeStoreFence();
        broadcastSender.sendInBackground("closeSystemDialogs", broadcastSender$$ExternalSyntheticLambda0);
        detailDialog.getPendingIntent().send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        return false;
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onInitialized() {
        DetailDialog detailDialog = this.this$0;
        View view = detailDialog.taskViewContainer;
        if (view == null) {
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (view.getWidth() * detailDialog.taskWidthPercentWidth);
        view.setLayoutParams(layoutParams);
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(detailDialog.getActivityContext(), 0, 0);
        activityOptionsMakeCustomAnimation.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsMakeCustomAnimation.setTaskAlwaysOnTop(true);
        detailDialog.getTaskView().startActivity(detailDialog.getPendingIntent(), detailDialog.fillInIntent, activityOptionsMakeCustomAnimation, ConvenienceExtensionsKt.getBoundsOnScreen(detailDialog.getTaskView()));
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskCreated(int i, ComponentName componentName) {
        ((ViewGroup) this.this$0.requireViewById(R.id.controls_activity_view)).setAlpha(1.0f);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskRemovalStarted(int i) {
        this.this$0.getTaskView().release();
    }
}
