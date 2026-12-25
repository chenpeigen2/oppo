package com.android.systemui.qs.pipeline.data.repository;

import android.content.ComponentName;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CustomTileAddedRepository {
    boolean isTileAdded(ComponentName componentName, int i);

    void removeNonCurrentTiles(List<ComponentName> list, int i);

    void removeTilesForPackage(String str, int i);

    void setTileAdded(ComponentName componentName, int i, boolean z);
}
