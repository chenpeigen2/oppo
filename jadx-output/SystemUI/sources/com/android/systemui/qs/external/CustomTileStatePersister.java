package com.android.systemui.qs.external;

import android.service.quicksettings.Tile;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CustomTileStatePersister {
    default Locale getPrevLocale() {
        return null;
    }

    void persistState(TileServiceKey tileServiceKey, Tile tile);

    Tile readState(TileServiceKey tileServiceKey);

    void removeState(TileServiceKey tileServiceKey);

    void removeStateForPackageAndUser(String str, int i);
}
