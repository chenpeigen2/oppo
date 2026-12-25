package com.android.systemui.statusbar.notification.data.repository;

import com.android.systemui.statusbar.notification.shared.HeadsUpRowKey;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HeadsUpRowRepository extends HeadsUpRowKey {
    Object getElementKey();

    String getKey();

    StateFlow getPinnedStatus();
}
