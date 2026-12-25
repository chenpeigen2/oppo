package com.android.systemui.statusbar.notification.promoted;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AODLowFrequencyModeDelayMsImpl implements AODLowFrequencyModeDelayMs {
    private final Context context;
    public final long value;

    public AODLowFrequencyModeDelayMsImpl(Context context) {
        this.context = context;
        this.value = context.getResources().getInteger(R.integer.aod_notification_low_frequency_delay_ms);
    }

    @Override // com.android.systemui.statusbar.notification.promoted.AODLowFrequencyModeDelayMs
    public long getValue() {
        return this.value;
    }
}
