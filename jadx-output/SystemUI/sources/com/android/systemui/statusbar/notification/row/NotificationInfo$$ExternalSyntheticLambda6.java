package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.Intent;
import android.view.View;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationInfo$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationInfo f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NotificationInfo$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChannelEditorDialogController channelEditorDialogController;
        switch (this.$r8$classId) {
            case 0:
                NotificationInfo notificationInfo = this.f$0;
                NotificationChannel notificationChannel = (NotificationChannel) this.f$1;
                if (!notificationInfo.mPresentingChannelEditorDialog && (channelEditorDialogController = notificationInfo.mChannelEditorDialogController) != null) {
                    notificationInfo.mPresentingChannelEditorDialog = true;
                    channelEditorDialogController.prepareDialogForApp(notificationInfo.mAppName, notificationInfo.mPackageName, notificationInfo.mAppUid, notificationChannel, notificationInfo.mPkgIcon, notificationInfo.mOnSettingsClickListener);
                    ChannelEditorDialogController channelEditorDialogController2 = notificationInfo.mChannelEditorDialogController;
                    NotificationInfo$$ExternalSyntheticLambda8 notificationInfo$$ExternalSyntheticLambda8 = new NotificationInfo$$ExternalSyntheticLambda8();
                    notificationInfo$$ExternalSyntheticLambda8.f$0 = notificationInfo;
                    VarHandle.storeStoreFence();
                    channelEditorDialogController2.setOnFinishListener(notificationInfo$$ExternalSyntheticLambda8);
                    ChannelEditorDialogController channelEditorDialogController3 = notificationInfo.mChannelEditorDialogController;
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
            default:
                NotificationInfo notificationInfo2 = this.f$0;
                Intent intent = (Intent) this.f$1;
                NotificationInfo.OnFeedbackClickListener onFeedbackClickListener = notificationInfo2.mFeedbackClickListener;
                if (onFeedbackClickListener != null) {
                    onFeedbackClickListener.onClick(intent);
                    break;
                }
                break;
        }
    }
}
