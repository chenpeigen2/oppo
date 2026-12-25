package com.android.systemui.qs.panels.data.repository;

import com.android.systemui.qs.panels.shared.model.InfiniteGridLayoutType;
import com.android.systemui.qs.panels.shared.model.PaginatedGridLayoutType;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GridLayoutTypeRepository {
    private final Flow defaultLayoutType = FlowKt.flowOf(PaginatedGridLayoutType.INSTANCE);
    private final Flow dualShadeLayoutType = FlowKt.flowOf(InfiniteGridLayoutType.INSTANCE);

    public final Flow getDefaultLayoutType() {
        return this.defaultLayoutType;
    }

    public final Flow getDualShadeLayoutType() {
        return this.dualShadeLayoutType;
    }
}
