package com.android.systemui.statusbar.notification.collection.coordinator;

import android.app.NotificationChannel;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.icon.ConversationIconManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConversationCoordinator implements Coordinator {
    private static final Companion Companion = new Companion();
    private static final String TAG = "ConversationCoordinator";
    private final NodeController conversationHeaderNodeController;
    private final ConversationIconManager conversationIconManager;
    private final HighPriorityProvider highPriorityProvider;
    private final NotifComparator notifComparator;
    private final ConversationCoordinator$notificationPromoter$1 notificationPromoter;
    private final OnBeforeRenderListListener onBeforeRenderListListener;
    private final NotifSectioner peopleAlertingSectioner;
    private final NodeController peopleHeaderController;
    private final PeopleNotificationIdentifier peopleNotificationIdentifier;
    private final NotifSectioner priorityPeopleSectioner;
    private final Map<NotificationEntry, NotificationEntry> promotedEntriesToSummaryOfSameChannel = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator$notificationPromoter$1] */
    public ConversationCoordinator(PeopleNotificationIdentifier peopleNotificationIdentifier, ConversationIconManager conversationIconManager, HighPriorityProvider highPriorityProvider, NodeController nodeController) {
        this.peopleNotificationIdentifier = peopleNotificationIdentifier;
        this.conversationIconManager = conversationIconManager;
        this.highPriorityProvider = highPriorityProvider;
        this.peopleHeaderController = nodeController;
        ConversationCoordinator$onBeforeRenderListListener$1 conversationCoordinator$onBeforeRenderListListener$1 = new ConversationCoordinator$onBeforeRenderListListener$1();
        conversationCoordinator$onBeforeRenderListListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onBeforeRenderListListener = conversationCoordinator$onBeforeRenderListListener$1;
        this.notificationPromoter = new NotifPromoter() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator$notificationPromoter$1
            {
                super("ConversationCoordinator");
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter
            public final boolean shouldPromoteToTopLevel(NotificationEntry notificationEntry) {
                NotificationChannel channel = notificationEntry.getChannel();
                boolean z = false;
                if (channel != null && channel.isImportantConversation()) {
                    z = true;
                }
                if (z) {
                    PipelineEntry parent = notificationEntry.getParent();
                    GroupEntry groupEntry = parent instanceof GroupEntry ? (GroupEntry) parent : null;
                    NotificationEntry summary = groupEntry != null ? groupEntry.getSummary() : null;
                    if (summary != null && Intrinsics.areEqual(notificationEntry.getChannel(), summary.getChannel())) {
                        this.this$0.promotedEntriesToSummaryOfSameChannel.put(notificationEntry, summary);
                    }
                }
                return z;
            }
        };
        this.priorityPeopleSectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator$priorityPeopleSectioner$1
            {
                super("Priority People", 7);
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public final boolean isInSection(PipelineEntry pipelineEntry) {
                return !BundleUtil.Companion.isClassified(pipelineEntry) && this.this$0.getPeopleType(pipelineEntry) == 3;
            }
        };
        this.peopleAlertingSectioner = new NotifSectioner() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator$peopleAlertingSectioner$1
            {
                super("People(alerting)", 4);
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public NotifComparator getComparator() {
                return null;
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public NodeController getHeaderNodeController() {
                return this.this$0.conversationHeaderNodeController;
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner
            public final boolean isInSection(PipelineEntry pipelineEntry) {
                if (BundleUtil.Companion.isClassified(pipelineEntry)) {
                    return false;
                }
                ConversationCoordinator conversationCoordinator = this.this$0;
                return conversationCoordinator.highPriorityProvider.isHighPriorityConversation(pipelineEntry) || conversationCoordinator.getPeopleType(pipelineEntry) != 0;
            }
        };
        this.notifComparator = new NotifComparator() { // from class: com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator$notifComparator$1
            {
                super("People");
            }

            @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifComparator
            public final int compare(PipelineEntry pipelineEntry, PipelineEntry pipelineEntry2) {
                return Intrinsics.compare(this.this$0.getPeopleType(pipelineEntry2), this.this$0.getPeopleType(pipelineEntry));
            }
        };
        this.conversationHeaderNodeController = null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        notifPipeline.addPromoter(this.notificationPromoter);
        notifPipeline.addOnBeforeRenderListListener(this.onBeforeRenderListListener);
    }

    public final NotifSectioner getPeopleAlertingSectioner() {
        return this.peopleAlertingSectioner;
    }

    public final int getPeopleType(PipelineEntry pipelineEntry) {
        NotificationEntry representativeEntry;
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        if (listEntryAsListEntry == null || (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) == null) {
            return 0;
        }
        return this.peopleNotificationIdentifier.getPeopleNotificationType(representativeEntry);
    }

    public final NotifSectioner getPriorityPeopleSectioner() {
        return this.priorityPeopleSectioner;
    }
}
