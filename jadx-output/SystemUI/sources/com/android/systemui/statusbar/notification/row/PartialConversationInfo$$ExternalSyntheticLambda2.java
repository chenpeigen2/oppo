package com.android.systemui.statusbar.notification.row;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PartialConversationInfo$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public /* synthetic */ PartialConversationInfo f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PartialConversationInfo partialConversationInfo = this.f$0;
        partialConversationInfo.mOnSettingsClickListener.onClick(partialConversationInfo.mNotificationChannel, this.f$1);
    }
}
