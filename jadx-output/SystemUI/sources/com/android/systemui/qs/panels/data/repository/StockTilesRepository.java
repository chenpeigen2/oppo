package com.android.systemui.qs.panels.data.repository;

import android.R;
import android.content.res.Resources;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StockTilesRepository {
    private final Resources resources;
    public final boolean shouldRemoveRbcTile;
    private final List<TileSpec> stockTiles;

    public StockTilesRepository(Resources resources) {
        this.resources = resources;
        this.shouldRemoveRbcTile = resources.getBoolean(R.bool.config_lowPowerStandbyEnabledByDefault);
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(resources.getString(com.android.systemui.R.string.quick_settings_tiles_stock), new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            String str = (String) obj;
            if (!this.shouldRemoveRbcTile || !str.equals("reduce_brightness")) {
                arrayList.add(obj);
            }
        }
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList2.add(companion.create((String) obj2));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            if (!(((TileSpec) obj3) instanceof TileSpec.Invalid)) {
                arrayList3.add(obj3);
            }
        }
        this.stockTiles = arrayList3;
    }

    public final boolean getShouldRemoveRbcTile() {
        return this.shouldRemoveRbcTile;
    }

    public final List<TileSpec> getStockTiles() {
        return this.stockTiles;
    }
}
