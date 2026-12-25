package com.android.wm.shell.pip.tv;

import android.annotation.NonNull;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Handler;
import com.android.wm.shell.common.TvWindowMenuActionButton;
import com.android.wm.shell.pip.tv.TvPipAction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipSystemAction extends TvPipAction {
    private final PendingIntent mBroadcastIntent;
    private int mIconResource;
    private int mTitleResource;

    public TvPipSystemAction(int i, int i2, int i3, String str, @NonNull Context context, TvPipAction.SystemActionsHandler systemActionsHandler) {
        super(i, systemActionsHandler);
        update(i2, i3);
        this.mBroadcastIntent = TvPipNotificationController.createPendingIntent(context, str);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public PendingIntent getPendingIntent() {
        return this.mBroadcastIntent;
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public void populateButton(@NonNull TvWindowMenuActionButton tvWindowMenuActionButton, Handler handler) {
        tvWindowMenuActionButton.setTextAndDescription(this.mTitleResource);
        tvWindowMenuActionButton.setImageResource(this.mIconResource);
        tvWindowMenuActionButton.setEnabled(true);
        tvWindowMenuActionButton.setIsCustomCloseAction(false);
    }

    @Override // com.android.wm.shell.pip.tv.TvPipAction
    public Notification.Action toNotificationAction(Context context) {
        Notification.Action.Builder builder = new Notification.Action.Builder(Icon.createWithResource(context, this.mIconResource), context.getString(this.mTitleResource), this.mBroadcastIntent);
        builder.setSemanticAction(isCloseAction() ? 4 : 0);
        builder.setContextual(true);
        return builder.build();
    }

    public boolean update(int i, int i2) {
        boolean z = (i == this.mTitleResource && i2 == this.mIconResource) ? false : true;
        this.mTitleResource = i;
        this.mIconResource = i2;
        return z;
    }
}
