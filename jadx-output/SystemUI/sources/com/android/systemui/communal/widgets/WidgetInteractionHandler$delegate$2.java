package com.android.systemui.communal.widgets;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.util.InteractionHandlerDelegate;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WidgetInteractionHandler$delegate$2 implements InteractionHandlerDelegate.IntentStarter {
    public Job job;
    public /* synthetic */ WidgetInteractionHandler this$0;

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public final boolean startActivity(PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, ActivityTransitionAnimator.Controller controller) {
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = null;
        WidgetInteractionHandler.access$startActivityIntent(this.this$0, pendingIntent, intent, activityOptions, controller);
        return true;
    }

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public final boolean startPendingIntent(View view, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions) {
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = null;
        WidgetInteractionHandler widgetInteractionHandler = this.this$0;
        this.job = CoroutineTracingKt.launchTraced$default(widgetInteractionHandler.applicationScope, "WidgetInteractionHandler#monitorForActivityStart", null, null, new WidgetInteractionHandler$delegate$2$startPendingIntent$1(widgetInteractionHandler, null), 6);
        return super.startPendingIntent(view, pendingIntent, intent, activityOptions);
    }
}
