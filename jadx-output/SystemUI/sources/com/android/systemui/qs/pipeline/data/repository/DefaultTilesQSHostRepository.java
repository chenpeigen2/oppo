package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.model.AllowedTiles;
import com.android.systemui.qs.pipeline.shared.InternetTileMigration;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DefaultTilesQSHostRepository implements DefaultTilesRepository {
    private final HsuTilesRepository hsuTilesRepository;
    private final Resources resources;

    public DefaultTilesQSHostRepository(Resources resources, HsuTilesRepository hsuTilesRepository) {
        this.resources = resources;
        this.hsuTilesRepository = hsuTilesRepository;
    }

    private final List<TileSpec> getDefaultTiles() {
        Resources resources = this.resources;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(resources.getString(R.string.quick_settings_tiles_default_split).split(",")));
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList2.add(companion.create((String) obj));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            if (!Intrinsics.areEqual((TileSpec) obj2, TileSpec.Invalid.INSTANCE)) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.DefaultTilesRepository
    public List<TileSpec> getDefaultTiles(boolean z) {
        List<TileSpec> defaultTiles;
        if (z && (this.hsuTilesRepository.getAllowedTiles() instanceof AllowedTiles.SpecificTiles)) {
            defaultTiles = ((AllowedTiles.SpecificTiles) this.hsuTilesRepository.getAllowedTiles()).getTiles();
        } else {
            defaultTiles = getDefaultTiles();
        }
        return InternetTileMigration.migrateInternetTile(defaultTiles);
    }
}
