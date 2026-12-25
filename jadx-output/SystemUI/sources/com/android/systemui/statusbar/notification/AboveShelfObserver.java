package com.android.systemui.statusbar.notification;

import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AboveShelfObserver implements AboveShelfChangedListener {
    public NotificationStackScrollLayout mHostLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface HasViewAboveShelfChangedListener {
    }

    @VisibleForTesting
    public boolean hasViewsAboveShelf() {
        return false;
    }

    public void setListener(HasViewAboveShelfChangedListener hasViewAboveShelfChangedListener) {
    }
}
