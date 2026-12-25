package com.android.systemui.statusbar.notification.row;

import android.view.View;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PartialConversationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PartialConversationInfo f$0;

    public /* synthetic */ PartialConversationInfo$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChannelEditorDialogController channelEditorDialogController;
        int i = this.$r8$classId;
        PartialConversationInfo partialConversationInfo = this.f$0;
        switch (i) {
            case 0:
                partialConversationInfo.mGutsContainer.closeControls(view, false);
                break;
            default:
                if (!partialConversationInfo.mPresentingChannelEditorDialog && (channelEditorDialogController = partialConversationInfo.mChannelEditorDialogController) != null) {
                    partialConversationInfo.mPresentingChannelEditorDialog = true;
                    channelEditorDialogController.prepareDialogForApp(partialConversationInfo.mAppName, partialConversationInfo.mPackageName, partialConversationInfo.mAppUid, partialConversationInfo.mNotificationChannel, partialConversationInfo.mPkgIcon, partialConversationInfo.mOnSettingsClickListener);
                    ChannelEditorDialogController channelEditorDialogController2 = partialConversationInfo.mChannelEditorDialogController;
                    PartialConversationInfo$$ExternalSyntheticLambda4 partialConversationInfo$$ExternalSyntheticLambda4 = new PartialConversationInfo$$ExternalSyntheticLambda4();
                    partialConversationInfo$$ExternalSyntheticLambda4.f$0 = partialConversationInfo;
                    VarHandle.storeStoreFence();
                    channelEditorDialogController2.setOnFinishListener(partialConversationInfo$$ExternalSyntheticLambda4);
                    ChannelEditorDialogController channelEditorDialogController3 = partialConversationInfo.mChannelEditorDialogController;
                    if (!channelEditorDialogController3.prepared) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Must call prepareDialogForApp() before calling show()");
                        break;
                    } else {
                        ChannelEditorDialog channelEditorDialog = channelEditorDialogController3.dialog;
                        if (channelEditorDialog == null) {
                            channelEditorDialog = null;
                        }
                        channelEditorDialog.show();
                        break;
                    }
                }
                break;
        }
    }
}
