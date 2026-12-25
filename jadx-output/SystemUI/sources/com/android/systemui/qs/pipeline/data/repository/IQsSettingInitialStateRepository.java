package com.android.systemui.qs.pipeline.data.repository;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IQsSettingInitialStateRepository {
    List<String> getInitOrCurrentTileSpecs(int i);

    List<String> getInitTileSpecs(int i);

    void setInitTileSpecs(int i, List<String> list);
}
