package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.algorithm.DragInputData;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgManager;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.Loc;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DragAction extends BaseActionForA {
    public final int draggedIndex;
    private final Loc toLoc;

    public DragAction(int i, Loc loc, boolean z) {
        super(z);
        this.draggedIndex = i;
        this.toLoc = loc;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA
    public Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, Continuation continuation) {
        int i = this.draggedIndex;
        if (Intrinsics.areEqual(list.get(i).getLocation(), this.toLoc) || this.toLoc.getPageIndex() >= 1) {
            return list;
        }
        return LocationAlgManager.INSTANCE.startLocationAlgorithm(LocationAlgManager.ACTION_DRAG, new DragInputData(CollectionsKt___CollectionsKt.toMutableList((Collection) list), gridInfoEntity, i, this.toLoc));
    }
}
