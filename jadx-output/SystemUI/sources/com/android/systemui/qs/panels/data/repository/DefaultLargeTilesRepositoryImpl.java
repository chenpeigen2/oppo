package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultLargeTilesRepositoryImpl implements DefaultLargeTilesRepository {
    private final Set<TileSpec> defaultLargeTiles;

    public DefaultLargeTilesRepositoryImpl(Resources resources) throws Resources.NotFoundException {
        String[] stringArray = resources.getStringArray(R.array.quick_settings_large_tiles_default_split);
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            arrayList.add(companion.create(str));
        }
        this.defaultLargeTiles = CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @Override // com.android.systemui.qs.panels.data.repository.DefaultLargeTilesRepository
    public Set<TileSpec> getDefaultLargeTiles() {
        return this.defaultLargeTiles;
    }
}
