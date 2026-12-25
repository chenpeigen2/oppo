package com.oplus.systemui.statusbar.notification.dagger;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.row.BigPictureIconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusExpandableNotificationRowComponent implements ExpandableNotificationRowComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder extends ExpandableNotificationRowComponent.Builder {
        @Override // com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent.Builder
        OplusExpandableNotificationRowComponent build();

        @Override // com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent.Builder
        /* synthetic */ ExpandableNotificationRowComponent.Builder expandableNotificationRow(ExpandableNotificationRow expandableNotificationRow);

        @Override // com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent.Builder
        /* synthetic */ ExpandableNotificationRowComponent.Builder onExpandClickListener(ExpandableNotificationRow.OnExpandClickListener onExpandClickListener);

        @Override // com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent.Builder
        /* synthetic */ ExpandableNotificationRowComponent.Builder pipelineEntry(PipelineEntry pipelineEntry);
    }

    @Override // com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent
    public abstract /* synthetic */ BigPictureIconManager getBigPictureIconManager();

    @Override // com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent
    public abstract /* synthetic */ ExpandableNotificationRowController getExpandableNotificationRowController();
}
