package com.android.wm.shell.pip.tv;

import android.annotation.NonNull;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.TvWindowMenuActionButton;
import com.android.wm.shell.pip.tv.TvPipAction;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipCustomAction extends TvPipAction {
    private static final String TAG = "TvPipCustomAction";
    private final RemoteAction mRemoteAction;

    public TvPipCustomAction(int i, @NonNull RemoteAction remoteAction, TvPipAction.SystemActionsHandler systemActionsHandler) {
        super(i, systemActionsHandler);
        Objects.requireNonNull(remoteAction);
        this.mRemoteAction = remoteAction;
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public void executeAction() throws PendingIntent.CanceledException {
        super.executeAction();
        try {
            this.mRemoteAction.getActionIntent().send();
        } catch (PendingIntent.CanceledException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6741602268318781270L, 0L, String.valueOf(TAG), String.valueOf(e));
            }
        }
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public PendingIntent getPendingIntent() {
        return this.mRemoteAction.getActionIntent();
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public void populateButton(@NonNull TvWindowMenuActionButton tvWindowMenuActionButton, Handler handler) {
        if (tvWindowMenuActionButton == null || handler == null) {
            return;
        }
        int length = this.mRemoteAction.getContentDescription().length();
        RemoteAction remoteAction = this.mRemoteAction;
        if (length > 0) {
            tvWindowMenuActionButton.setTextAndDescription(remoteAction.getContentDescription());
        } else {
            tvWindowMenuActionButton.setTextAndDescription(remoteAction.getTitle());
        }
        tvWindowMenuActionButton.setImageIconAsync(this.mRemoteAction.getIcon(), handler);
        tvWindowMenuActionButton.setEnabled(isCloseAction() || this.mRemoteAction.isEnabled());
        tvWindowMenuActionButton.setIsCustomCloseAction(isCloseAction());
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public Notification.Action toNotificationAction(Context context) {
        Notification.Action.Builder builder = new Notification.Action.Builder(this.mRemoteAction.getIcon(), this.mRemoteAction.getTitle(), this.mRemoteAction.getActionIntent());
        Bundle bundle = new Bundle();
        bundle.putCharSequence("android.pictureContentDescription", this.mRemoteAction.getContentDescription());
        bundle.putBoolean(TvPipAction.EXTRA_IS_PIP_CUSTOM_ACTION, true);
        builder.addExtras(bundle);
        builder.setSemanticAction(isCloseAction() ? 4 : 0);
        builder.setContextual(true);
        return builder.build();
    }
}
