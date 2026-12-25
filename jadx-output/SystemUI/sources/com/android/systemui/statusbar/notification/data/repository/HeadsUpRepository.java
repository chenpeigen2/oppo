package com.android.systemui.statusbar.notification.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface HeadsUpRepository {
    Flow getActiveHeadsUpRows();

    Flow getTopHeadsUpRow();

    StateFlow isHeadsUpAnimatingAway();

    boolean isHeadsUpEntry(String str);

    Flow isTrackingHeadsUp();

    void setHeadsUpAnimatingAway(boolean z);

    void unpinAll(boolean z, String str);
}
