package com.android.systemui.shade.data.repository;

import com.android.systemui.shade.display.ShadeDisplayPolicy;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ShadeDisplaysRepository {
    ShadeDisplayPolicy getCurrentPolicy();

    StateFlow getDisplayId();

    StateFlow getPendingDisplayId();
}
