package com.android.systemui.statusbar.policy;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RemoteInputViewControllerImpl$sendRemoteInput$sendTask$1 implements Runnable {
    public /* synthetic */ Intent $intent;
    public /* synthetic */ PendingIntent $pendingIntent;
    public /* synthetic */ RemoteInputViewControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.shortcutManager.onApplicationActive(this.this$0.entry.getSbn().getPackageName(), this.this$0.entry.getSbn().getUser().getIdentifier());
        this.this$0.uiEventLogger.logWithInstanceId(RemoteInputView.NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_SEND, this.this$0.entry.getSbn().getUid(), this.this$0.entry.getSbn().getPackageName(), this.this$0.entry.getSbn().getInstanceId());
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            this.$pendingIntent.send(this.this$0.view.getContext(), 0, this.$intent, null, null, null, activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.i("RemoteInput", "Unable to send remote input result", e);
            this.this$0.uiEventLogger.logWithInstanceId(RemoteInputView.NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_FAILURE, this.this$0.entry.getSbn().getUid(), this.this$0.entry.getSbn().getPackageName(), this.this$0.entry.getSbn().getInstanceId());
        }
    }
}
