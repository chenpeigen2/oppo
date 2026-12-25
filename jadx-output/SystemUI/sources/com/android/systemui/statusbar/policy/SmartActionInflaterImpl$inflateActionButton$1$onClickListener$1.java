package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.view.View;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.SmartReplyView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SmartActionInflaterImpl$inflateActionButton$1$onClickListener$1 implements View.OnClickListener {
    public /* synthetic */ Notification.Action $action;
    public /* synthetic */ int $actionIndex;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ SmartReplyView.SmartActions $smartActions;
    public /* synthetic */ SmartActionInflaterImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.onSmartActionClick(this.$entry, this.$smartActions, this.$actionIndex, this.$action);
    }
}
