package com.android.systemui.statusbar.notification.promoted;

import android.content.Context;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ShowPromotedNotificationsOnAODImpl implements ShowPromotedNotificationsOnAOD {
    private final Context context;
    public final boolean isEnabled;

    public ShowPromotedNotificationsOnAODImpl(Context context) {
        this.context = context;
        this.isEnabled = context.getResources().getBoolean(R.bool.config_showPromotedNotificationsOnAOD);
    }
}
