package com.android.wm.shell.pip.tv;

import android.annotation.NonNull;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.TvWindowMenuActionButton;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TvPipAction {
    public static final int ACTION_CLOSE = 1;
    public static final int ACTION_CUSTOM = 4;
    public static final int ACTION_CUSTOM_CLOSE = 5;
    public static final int ACTION_EXPAND_COLLAPSE = 3;
    public static final int ACTION_FULLSCREEN = 0;
    public static final int ACTION_MOVE = 2;
    public static final String EXTRA_IS_PIP_CUSTOM_ACTION = "EXTRA_IS_PIP_CUSTOM_ACTION";
    private final int mActionType;

    @NonNull
    private final SystemActionsHandler mSystemActionsHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ActionType {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SystemActionsHandler {
        void executeAction(int i);
    }

    public TvPipAction(int i, @NonNull SystemActionsHandler systemActionsHandler) {
        Objects.requireNonNull(systemActionsHandler);
        this.mActionType = i;
        this.mSystemActionsHandler = systemActionsHandler;
    }

    public static String getActionTypeString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNDEFINED" : "ACTION_CUSTOM_CLOSE" : "ACTION_CUSTOM" : "ACTION_EXPAND_COLLAPSE" : "ACTION_MOVE" : "ACTION_CLOSE" : "ACTION_FULLSCREEN";
    }

    public void executeAction() {
        this.mSystemActionsHandler.executeAction(this.mActionType);
    }

    public int getActionType() {
        return this.mActionType;
    }

    public abstract PendingIntent getPendingIntent();

    public boolean isCloseAction() {
        int i = this.mActionType;
        return i == 1 || i == 5;
    }

    public abstract void populateButton(@NonNull TvWindowMenuActionButton tvWindowMenuActionButton, Handler handler);

    public abstract Notification.Action toNotificationAction(Context context);
}
