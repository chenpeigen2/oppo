package com.android.systemui.statusbar.notification.row;

import android.content.Intent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public /* synthetic */ NotificationConversationInfo f$0;
    public /* synthetic */ Intent f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationConversationInfo notificationConversationInfo = this.f$0;
        notificationConversationInfo.mFeedbackClickListener.onClick(this.f$1);
    }
}
