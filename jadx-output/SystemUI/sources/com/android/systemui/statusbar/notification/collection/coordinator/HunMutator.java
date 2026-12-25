package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.headsup.PinnedStatus;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface HunMutator {
    void removeNotification(String str, boolean z);

    void updateNotification(String str, PinnedStatus pinnedStatus);
}
