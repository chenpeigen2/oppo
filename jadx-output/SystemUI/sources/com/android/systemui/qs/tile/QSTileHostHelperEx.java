package com.android.systemui.qs.tile;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSTileHostHelperEx {
    public void checkDefaultCustomTileAvailable() {
    }

    public boolean filterSpecs(List<String> list) {
        return false;
    }

    @Deprecated
    public List<String> getDefaultTileSpecs(Context context) {
        return new ArrayList();
    }

    public String getDefaultTileString(Context context) {
        return "";
    }

    public List<String> getExtraTileSpecs(Context context) {
        return new ArrayList();
    }

    public List<String> getStockTileSpecs(Context context) {
        return new ArrayList();
    }
}
