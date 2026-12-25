package com.oplus.systemui.notification.lockscreen.launch;

import android.app.PendingIntent;
import android.content.Intent;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CapsuleActivityStarter {
    void startViewIntent(PendingIntent pendingIntent, Intent intent, ExpandableView expandableView, boolean z, boolean z2);
}
