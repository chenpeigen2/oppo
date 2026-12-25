package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import com.android.systemui.statusbar.notification.row.NotificationActionClickManager;
import com.android.systemui.statusbar.notification.row.OnUserInteractionCallback;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EntryAdapterFactoryImpl implements EntryAdapterFactory {
    private final HeadsUpManager headsUpManager;
    private final HighPriorityProvider highPriorityProvider;
    private final NotifPipeline notifPipeline;
    private final NotificationActionClickManager notificationActionClickManager;
    private final NotificationActivityStarter notificationActivityStarter;
    private final OnUserInteractionCallback onUserInteractionCallback;
    private final PeopleNotificationIdentifier peopleNotificationIdentifier;
    private final VisualStabilityCoordinator visualStabilityCoordinator;

    public EntryAdapterFactoryImpl(NotificationActivityStarter notificationActivityStarter, PeopleNotificationIdentifier peopleNotificationIdentifier, VisualStabilityCoordinator visualStabilityCoordinator, NotificationActionClickManager notificationActionClickManager, HighPriorityProvider highPriorityProvider, HeadsUpManager headsUpManager, OnUserInteractionCallback onUserInteractionCallback, NotifPipeline notifPipeline) {
        this.notificationActivityStarter = notificationActivityStarter;
        this.peopleNotificationIdentifier = peopleNotificationIdentifier;
        this.visualStabilityCoordinator = visualStabilityCoordinator;
        this.notificationActionClickManager = notificationActionClickManager;
        this.highPriorityProvider = highPriorityProvider;
        this.headsUpManager = headsUpManager;
        this.onUserInteractionCallback = onUserInteractionCallback;
        this.notifPipeline = notifPipeline;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapterFactory
    public EntryAdapter create(PipelineEntry pipelineEntry) {
        if (pipelineEntry instanceof NotificationEntry) {
            return new NotificationEntryAdapter(this.notificationActivityStarter, this.peopleNotificationIdentifier, this.visualStabilityCoordinator, this.notificationActionClickManager, this.highPriorityProvider, this.headsUpManager, this.onUserInteractionCallback, (NotificationEntry) pipelineEntry, this.notifPipeline);
        }
        if (pipelineEntry instanceof BundleEntry) {
            return new BundleEntryAdapter(this.highPriorityProvider, this.onUserInteractionCallback, (BundleEntry) pipelineEntry);
        }
        JobSupport$$ExternalSyntheticBUOutline0.m(pipelineEntry, "Cannot create entry adapter for ");
        return null;
    }
}
