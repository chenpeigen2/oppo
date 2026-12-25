package com.android.systemui.communal.smartspace;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.communal.util.InteractionHandlerDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmartspaceInteractionHandler$delegate$2 implements InteractionHandlerDelegate.IntentStarter {
    public /* synthetic */ SmartspaceInteractionHandler this$0;

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public final boolean startActivity(PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, ActivityTransitionAnimator.Controller controller) {
        this.this$0.activityStarter.startPendingIntentWithoutDismissing(pendingIntent, false, null, controller, intent, activityOptions.toBundle());
        return true;
    }

    @Override // com.android.systemui.communal.util.InteractionHandlerDelegate.IntentStarter
    public /* bridge */ /* synthetic */ boolean startPendingIntent(View view, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions) {
        return super.startPendingIntent(view, pendingIntent, intent, activityOptions);
    }
}
