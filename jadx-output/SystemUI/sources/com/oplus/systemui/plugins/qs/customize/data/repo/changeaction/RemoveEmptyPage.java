package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.algorithm.BaseInputData;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgManager;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RemoveEmptyPage extends BaseActionForA {
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA
    public Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, Continuation continuation) {
        return LocationAlgManager.INSTANCE.startLocationAlgorithm(LocationAlgManager.ACTION_REMOVE_EMPTY_PAGE, new BaseInputData(CollectionsKt___CollectionsKt.toMutableList((Collection) list), gridInfoEntity));
    }
}
