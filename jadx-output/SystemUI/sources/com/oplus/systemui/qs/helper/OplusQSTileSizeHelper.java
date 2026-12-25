package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSTileSizeHelper {
    public static final OplusQSTileSizeHelper INSTANCE = new OplusQSTileSizeHelper();

    public static final int getQsTileSize(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 0:
                return resources.getDimensionPixelSize(R.dimen.qs_quick_tile_size);
            case 1:
                return resources.getDimensionPixelSize(R.dimen.qs_quick_qs_tile_size);
            case 2:
                return resources.getDimensionPixelSize(R.dimen.qs_tile_icon_size);
            case 3:
                return resources.getDimensionPixelSize(R.dimen.qs_quick_tile_size_simple_mode);
            case 4:
                return resources.getDimensionPixelSize(R.dimen.qs_quick_qs_tile_size_simple_mode);
            case 5:
                return resources.getDimensionPixelSize(R.dimen.qs_tile_icon_size_simple_mode);
            case 6:
                return resources.getDimensionPixelSize(R.dimen.qs_tile_size_smallspace);
            default:
                return 0;
        }
    }
}
