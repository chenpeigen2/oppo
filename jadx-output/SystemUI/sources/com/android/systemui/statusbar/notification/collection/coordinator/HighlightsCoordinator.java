package com.android.systemui.statusbar.notification.collection.coordinator;

import android.service.notification.NotificationListenerService;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.render.NodeController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HighlightsCoordinator implements Coordinator {
    private final NodeController highlightsHeaderController;
    private final NotifSectioner highlightsSectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.HighlightsCoordinator$highlightsSectioner$1
        {
            super("Highlights", 14);
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public NodeController getHeaderNodeController() {
            return this.this$0.highlightsHeaderController;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
        public final boolean isInSection(PipelineEntry pipelineEntry) {
            ListEntry listEntryAsListEntry;
            NotificationEntry representativeEntry;
            NotificationListenerService.Ranking ranking;
            return ((pipelineEntry == null || (listEntryAsListEntry = pipelineEntry.asListEntry()) == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null || (ranking = representativeEntry.getRanking()) == null) ? 0 : ranking.getImportance()) == 5;
        }
    };

    public HighlightsCoordinator(NodeController nodeController) {
        this.highlightsHeaderController = nodeController;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
    }

    public final NotifSectioner getHighlightsSectioner() {
        return this.highlightsSectioner;
    }
}
