package com.android.systemui.statusbar.notification;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface NotificationFadeAware {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface FadeOptimizedNotification extends NotificationFadeAware {
        @Override // com.android.systemui.statusbar.notification.NotificationFadeAware
        /* synthetic */ void setNotificationFaded(boolean z);
    }

    static void setLayerTypeForFaded(View view, boolean z) {
        if (view != null) {
            view.setLayerType(z ? 2 : 0, null);
        }
    }

    void setNotificationFaded(boolean z);
}
