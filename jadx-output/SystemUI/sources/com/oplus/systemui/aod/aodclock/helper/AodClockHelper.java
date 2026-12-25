package com.oplus.systemui.aod.aodclock.helper;

import android.content.Context;
import android.content.res.Resources;
import com.android.systemui.R;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplusos.systemui.common.feature.AodFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AodClockHelper {
    public static AodClockHelper sAodClockHelper;
    public AodClockLayout mAodClockPolicy;

    public static AodClockHelper getInstance() {
        if (sAodClockHelper == null) {
            sAodClockHelper = new AodClockHelper();
        }
        return sAodClockHelper;
    }

    public static int getTextColorForLockScreen(Context context) {
        if (context == null) {
            return -1;
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportRamLessAod()) {
            return -1;
        }
        Resources resources = context.getResources();
        if (resources.getInteger(R.integer.aod_clock_theme_type) == 0) {
            return -1;
        }
        return resources.getColor(R.color.aod_clock_global_text_color);
    }
}
