package com.android.systemui.dreams.complication.dagger;

import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamComplicationModule {
    public static final String COMPLICATIONS_FADE_OUT_DELAY = "complication_fade_out_delay";
    public static final String COMPLICATIONS_RESTORE_TIMEOUT = "complication_restore_timeout";
    public static final DreamComplicationModule INSTANCE = new DreamComplicationModule();

    public final int providesComplicationsFadeOutDelay(Resources resources) {
        return resources.getInteger(R.integer.complicationFadeOutDelayMs);
    }

    public final int providesComplicationsRestoreTimeout(Resources resources) {
        return resources.getInteger(R.integer.complicationRestoreMs);
    }
}
