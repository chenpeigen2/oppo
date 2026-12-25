package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.model.AllowedTiles;
import com.android.systemui.qs.pipeline.shared.InternetTileMigration;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HsuTilesRepository {
    private final AllowedTiles allowedTiles;
    private final Resources resources;

    public HsuTilesRepository(Resources resources) throws Resources.NotFoundException {
        AllowedTiles specificTiles;
        this.resources = resources;
        String[] stringArray = resources.getStringArray(R.array.hsu_allow_list_qs_tiles);
        if (stringArray.length == 0) {
            specificTiles = AllowedTiles.AllTiles.INSTANCE;
        } else {
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str : stringArray) {
                TileSpec.Companion companion = TileSpec.Companion;
                str.getClass();
                arrayList.add(companion.create(str));
            }
            specificTiles = new AllowedTiles.SpecificTiles(InternetTileMigration.migrateInternetTile(arrayList));
        }
        this.allowedTiles = specificTiles;
    }

    public final AllowedTiles getAllowedTiles() {
        return this.allowedTiles;
    }

    public final boolean isTileAllowed(TileSpec tileSpec) {
        return this.allowedTiles.isTileAllowed(tileSpec);
    }
}
