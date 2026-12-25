package com.android.systemui.shade;

import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda2 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Dumpable f$0;

    public /* synthetic */ NotificationPanelViewController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Dumpable dumpable = this.f$0;
        switch (i) {
            case 0:
                ((NotificationStackScrollLayoutController) dumpable).mView.setTrackingHeadsUp((ExpandableNotificationRow) obj);
                break;
            default:
                ((NotificationPanelViewController) dumpable).setAlphaInternal(((Float) obj2).floatValue());
                break;
        }
    }
}
