package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.algorithm.DeformInputData;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgManager;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DeformAction extends BaseActionForA {
    public final int targetIndex;
    private final SpanSize targetSize;

    public DeformAction(int i, SpanSize spanSize, boolean z) {
        super(z);
        this.targetIndex = i;
        this.targetSize = spanSize;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA
    public Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, Continuation continuation) {
        int i = this.targetIndex;
        return Intrinsics.areEqual(list.get(i).getSize(), this.targetSize) ? list : LocationAlgManager.INSTANCE.startLocationAlgorithm(LocationAlgManager.ACTION_DEFORM, new DeformInputData(CollectionsKt___CollectionsKt.toMutableList((Collection) list), gridInfoEntity, i, this.targetSize));
    }
}
