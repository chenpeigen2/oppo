package com.android.systemui.statusbar.notification.collection.render;

import android.os.Trace;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeViewManager$viewRenderer$1 implements NotifViewRenderer {
    public /* synthetic */ ShadeViewManager this$0;

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewRenderer
    public final NotifRowController getBundleController(BundleEntry bundleEntry) {
        return (NotifRowController) this.this$0.bundleBarn.requireNodeController(bundleEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewRenderer
    public final NotifGroupController getGroupController(GroupEntry groupEntry) {
        NotifViewBarn notifViewBarn = this.this$0.viewBarn;
        NotificationEntry summary = groupEntry.getSummary();
        if (summary != null) {
            return notifViewBarn.requireGroupController(summary);
        }
        Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) groupEntry, "No Summary: ");
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewRenderer
    public final NotifRowController getRowController(NotificationEntry notificationEntry) {
        return this.this$0.viewBarn.requireRowController(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewRenderer
    public final void onRenderList(List list, Map map) {
        ShadeViewManager shadeViewManager = this.this$0;
        String str = Trace.isTagEnabled(4096L) ? "ShadeViewManager.onRenderList" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            shadeViewManager.viewDiffer.applySpec(shadeViewManager.specBuilder.buildNodeSpec(shadeViewManager.rootController, list, map));
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
