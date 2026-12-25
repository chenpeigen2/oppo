package com.android.systemui.util.service.dagger;

import android.content.res.Resources;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ObservableServiceModule {
    public static int provideBaseReconnectDelayMs(Resources resources) {
        return resources.getInteger(R.integer.config_communalSourceReconnectBaseDelay);
    }

    public static int providesMaxReconnectAttempts(Resources resources) {
        return resources.getInteger(R.integer.config_communalSourceMaxReconnectAttempts);
    }

    public static int providesMinConnectionDuration(Resources resources) {
        return resources.getInteger(R.integer.config_connectionMinDuration);
    }
}
