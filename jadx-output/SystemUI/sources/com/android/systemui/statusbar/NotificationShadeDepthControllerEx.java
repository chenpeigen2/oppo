package com.android.systemui.statusbar;

import android.content.Context;
import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NotificationShadeDepthControllerEx {
    public NotificationShadeDepthController controller;

    public NotificationShadeDepthControllerEx(Context context) {
    }

    public final void bindNotificationShadeDepthController(NotificationShadeDepthController notificationShadeDepthController) {
        setController(notificationShadeDepthController);
    }

    public final NotificationShadeDepthController getController() {
        NotificationShadeDepthController notificationShadeDepthController = this.controller;
        if (notificationShadeDepthController != null) {
            return notificationShadeDepthController;
        }
        return null;
    }

    public boolean isOplusLogic() {
        return false;
    }

    public void restrainNavigationBarInvertColor(int i, boolean z) {
        getController().restrainNavigationBarInvertColor(z);
    }

    public void scheduleUpdate(Choreographer choreographer) {
    }

    public final void setController(NotificationShadeDepthController notificationShadeDepthController) {
        this.controller = notificationShadeDepthController;
    }
}
