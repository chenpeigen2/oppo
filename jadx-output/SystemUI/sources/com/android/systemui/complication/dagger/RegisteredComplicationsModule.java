package com.android.systemui.complication.dagger;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.android.systemui.complication.ComplicationLayoutParams;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface RegisteredComplicationsModule {
    static ComplicationLayoutParams provideClockTimeLayoutParams(FeatureFlags featureFlags, Context context) {
        return (!featureFlags.isEnabled(Flags.HIDE_SMARTSPACE_ON_DREAM_OVERLAY) || WindowSizeUtils.getWindowSizeCategory(context) == WindowSizeUtils.WindowSizeCategory.MOBILE_PORTRAIT) ? new ComplicationLayoutParams(0, 1, 1) : new ComplicationLayoutParams(0, 8, 2);
    }

    static ComplicationLayoutParams provideHomeControlsChipLayoutParams() {
        return new ComplicationLayoutParams(-2, 8, 4);
    }

    static ComplicationLayoutParams provideMediaEntryLayoutParams(Resources resources) {
        return new ComplicationLayoutParams(-2, 8, 3);
    }

    static ComplicationLayoutParams provideSmartspaceLayoutParams(Resources resources) {
        return new ComplicationLayoutParams(-2, 8, 2, resources.getDimensionPixelSize(R.dimen.dream_overlay_complication_smartspace_padding), resources.getDimensionPixelSize(R.dimen.dream_overlay_complication_smartspace_max_width));
    }
}
