package com.android.systemui.statusbar.systemstatusicons;

import android.R;
import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SystemStatusIconsModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final String[] provideSystemStatusOrderedIconSlotNames(Context context) {
            return context.getResources().getStringArray(R.array.device_state_notification_thermal_contents);
        }
    }
}
