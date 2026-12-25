package com.android.systemui.statusbar.notification.row.dagger;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.BigPictureIconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ExpandableNotificationRowComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        ExpandableNotificationRowComponent build();

        Builder expandableNotificationRow(ExpandableNotificationRow expandableNotificationRow);

        Builder onExpandClickListener(ExpandableNotificationRow.OnExpandClickListener onExpandClickListener);

        Builder pipelineEntry(PipelineEntry pipelineEntry);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ExpandableNotificationRowModule {
        public ActivatableNotificationView bindExpandableView(ExpandableNotificationRow expandableNotificationRow) {
            return expandableNotificationRow;
        }

        public NotificationEntry provideNotificationEntry(PipelineEntry pipelineEntry) {
            return (NotificationEntry) pipelineEntry;
        }
    }

    BigPictureIconManager getBigPictureIconManager();

    ExpandableNotificationRowController getExpandableNotificationRowController();
}
