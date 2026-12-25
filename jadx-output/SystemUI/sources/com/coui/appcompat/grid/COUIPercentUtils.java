package com.coui.appcompat.grid;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes7.dex */
public class COUIPercentUtils {
    private static final int CARD_LIST_FLAG = 2;
    private static final int LARGE_SCRREN_GRID_SIZE = 12;
    private static final int LARGE_SCRREN_WIDTH_LIMIT = 840;
    private static final int MEDIUM_SCRREN_GRID_SIZE = 8;
    private static final int MEDIUM_SCRREN_WIDTH_LIMIT = 600;
    private static final int PADDING_COUNT = 2;
    private static final int PREFERENCE_FLAG = 1;
    private static final int SMALL_SCRREN_GRID_SIZE = 4;
    private static final int SMALL_SCRREN_WIDTH_LIMIT = 480;

    @Deprecated
    public static float calculateWidth(float f, int i, int i2, int i3, Context context) {
        if (i <= 0 || i > i2) {
            return f;
        }
        boolean z = i3 == 1 || i3 == 2;
        return ((((f - ((i3 == 2 ? context.getResources().getDimensionPixelOffset(R.dimen.grid_guide_column_card_margin_start) : context.getResources().getDimensionPixelOffset(R.dimen.grid_guide_column_default_margin_start)) * 2)) - (context.getResources().getDimensionPixelOffset(R.dimen.grid_guide_column_gap) * (i2 - 1))) / i2) * i) + (Math.max(i - 1, 0) * context.getResources().getDimensionPixelOffset(R.dimen.grid_guide_column_gap)) + (z ? r9 : 0);
    }

    @Deprecated
    public static int getTotalGridSize(Context context) {
        int i = context.getResources().getConfiguration().screenWidthDp;
        if (i < 600) {
            return 4;
        }
        if (i < 840) {
            return 8;
        }
        return i > 840 ? 12 : 4;
    }
}
