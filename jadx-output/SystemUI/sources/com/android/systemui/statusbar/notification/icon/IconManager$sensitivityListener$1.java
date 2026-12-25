package com.android.systemui.statusbar.notification.icon;

import android.util.Log;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class IconManager$sensitivityListener$1 implements PipelineEntry.OnSensitivityChangedListener {
    public /* synthetic */ IconManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry.OnSensitivityChangedListener
    public final void onSensitivityChanged(NotificationEntry notificationEntry) {
        try {
            this.this$0.updateIcons(notificationEntry, false);
        } catch (InflationException e) {
            Log.e("IconManager", "Unable to update icon", e);
        }
    }
}
