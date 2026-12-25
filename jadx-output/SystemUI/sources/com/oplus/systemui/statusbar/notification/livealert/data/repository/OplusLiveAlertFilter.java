package com.oplus.systemui.statusbar.notification.livealert.data.repository;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusLiveAlertFilter {
    private IConditionListener listener;

    public void clearCache$1() {
    }

    public abstract int filterEntry(NotificationEntry notificationEntry);

    public final void notifyConditionChanged(String str) {
        IConditionListener iConditionListener = this.listener;
        if (iConditionListener != null) {
            iConditionListener.onConditionChanged(str);
        }
    }

    public void removeCache(String str) {
    }

    public final void setConditionListener(IConditionListener iConditionListener) {
        this.listener = iConditionListener;
    }
}
