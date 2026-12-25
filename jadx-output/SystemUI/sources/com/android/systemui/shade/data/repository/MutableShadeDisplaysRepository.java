package com.android.systemui.shade.data.repository;

import com.android.systemui.shade.display.ShadeDisplayPolicy;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface MutableShadeDisplaysRepository extends ShadeDisplaysRepository {
    @Override // com.android.systemui.shade.data.repository.ShadeDisplaysRepository
    /* synthetic */ ShadeDisplayPolicy getCurrentPolicy();

    @Override // com.android.systemui.shade.data.repository.ShadeDisplaysRepository
    /* synthetic */ StateFlow getDisplayId();

    @Override // com.android.systemui.shade.data.repository.ShadeDisplaysRepository
    /* synthetic */ StateFlow getPendingDisplayId();
}
