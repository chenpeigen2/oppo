package com.android.systemui.statusbar.notification;

import android.content.Context;
import com.android.systemui.util.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationSectionsFeatureManager {
    private final Context context;

    public NotificationSectionsFeatureManager(Context context) {
        this.context = context;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean isMediaControlsEnabled() {
        return Utils.useQsMediaPlayer(this.context);
    }
}
