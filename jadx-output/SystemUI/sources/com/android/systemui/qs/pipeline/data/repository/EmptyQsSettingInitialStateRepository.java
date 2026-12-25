package com.android.systemui.qs.pipeline.data.repository;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EmptyQsSettingInitialStateRepository implements IQsSettingInitialStateRepository {
    @Override // com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository
    public List<String> getInitOrCurrentTileSpecs(int i) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository
    public List<String> getInitTileSpecs(int i) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository
    public void setInitTileSpecs(int i, List<String> list) {
    }
}
