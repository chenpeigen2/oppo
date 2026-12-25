package com.android.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PartialConversationInfo$$ExternalSyntheticLambda4 implements OnChannelEditorDialogFinishedListener {
    public /* synthetic */ PartialConversationInfo f$0;

    @Override // com.android.systemui.statusbar.notification.row.OnChannelEditorDialogFinishedListener
    public final void onChannelEditorDialogFinished() {
        PartialConversationInfo partialConversationInfo = this.f$0;
        partialConversationInfo.mPresentingChannelEditorDialog = false;
        partialConversationInfo.mGutsContainer.closeControls(partialConversationInfo, false);
    }
}
