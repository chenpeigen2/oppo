package com.android.systemui.statusbar.notification.collection;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.SystemClock;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationActionClickManager;
import com.android.systemui.statusbar.notification.row.OnUserInteractionCallback;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationEntryAdapter implements EntryAdapter {
    private final NotificationEntry entry;
    private final HeadsUpManager headsUpManager;
    private final HighPriorityProvider highPriorityProvider;
    private final NotifPipeline notifPipeline;
    private final NotificationActionClickManager notificationActionClickManager;
    private final NotificationActivityStarter notificationActivityStarter;
    private final OnUserInteractionCallback onUserInteractionCallback;
    private final PeopleNotificationIdentifier peopleNotificationIdentifier;
    private final VisualStabilityCoordinator visualStabilityCoordinator;

    public NotificationEntryAdapter(NotificationActivityStarter notificationActivityStarter, PeopleNotificationIdentifier peopleNotificationIdentifier, VisualStabilityCoordinator visualStabilityCoordinator, NotificationActionClickManager notificationActionClickManager, HighPriorityProvider highPriorityProvider, HeadsUpManager headsUpManager, OnUserInteractionCallback onUserInteractionCallback, NotificationEntry notificationEntry, NotifPipeline notifPipeline) {
        this.notificationActivityStarter = notificationActivityStarter;
        this.peopleNotificationIdentifier = peopleNotificationIdentifier;
        this.visualStabilityCoordinator = visualStabilityCoordinator;
        this.notificationActionClickManager = notificationActionClickManager;
        this.highPriorityProvider = highPriorityProvider;
        this.headsUpManager = headsUpManager;
        this.onUserInteractionCallback = onUserInteractionCallback;
        this.entry = notificationEntry;
        this.notifPipeline = notifPipeline;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void addOnSensitivityChangedListener(PipelineEntry.OnSensitivityChangedListener onSensitivityChangedListener) {
        this.entry.addOnSensitivityChangedListener(onSensitivityChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canDragAndDrop() {
        boolean zCanBubble = this.entry.mRanking.canBubble();
        Notification notification = this.entry.getSbn().getNotification();
        PendingIntent pendingIntent = notification.contentIntent;
        if (pendingIntent == null) {
            pendingIntent = notification.fullScreenIntent;
        }
        return (pendingIntent == null || !pendingIntent.isActivity() || zCanBubble) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canPeek() {
        return this.entry.isStickyAndNotDemoted();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    @Deprecated
    public void endLifetimeExtension(NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback, NotifLifetimeExtender notifLifetimeExtender) {
        if (onEndLifetimeExtensionCallback != null) {
            ((NotifCollection$$ExternalSyntheticLambda4) onEndLifetimeExtensionCallback).onEndLifetimeExtension(this.entry, notifLifetimeExtender);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getBackingHashCode() {
        return this.entry.hashCode();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getBundleType() {
        Log.wtf("NotifEntryAdapter", "getBundleType() called on non-bundle entry");
        return -1;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getContrastedColor(Context context, boolean z, int i) {
        int i2;
        NotificationEntry notificationEntry = this.entry;
        int i3 = z ? 0 : notificationEntry.mSbn.getNotification().color;
        if (notificationEntry.mCachedContrastColorIsFor == i3 && (i2 = notificationEntry.mCachedContrastColor) != 1) {
            return i2;
        }
        int iResolveContrastColor = ContrastColorUtil.resolveContrastColor(context, i3, i);
        notificationEntry.mCachedContrastColorIsFor = i3;
        notificationEntry.mCachedContrastColor = iResolveContrastColor;
        return iResolveContrastColor;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public PipelineEntry getEntry() {
        return this.entry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public IconPack getIcons() {
        return this.entry.getIcons();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public String getKey() {
        return this.entry.getKey();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getLoggingBucket() {
        return this.entry.getBucketForLogging();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public PipelineEntry getParent() {
        return this.entry.getParent();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getPeopleNotificationType() {
        return this.peopleNotificationIdentifier.getPeopleNotificationType(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public PromotedNotificationContentModels getPromotedContentModel() {
        return this.entry.getPromotedNotificationContentModels();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public NotificationListenerService.Ranking getRanking() {
        return this.entry.getRanking();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public RemoteInputEntryAdapter getRemoteInputEntryAdapter() {
        return this.entry.getRemoteInputEntryAdapter();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public ExpandableNotificationRow getRow() {
        return this.entry.getRow();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public StatusBarNotification getSbn() {
        return this.entry.getSbn();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getSectionBucket() {
        return this.entry.getBucket();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public String getStyle() {
        return this.entry.getNotificationStyle();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public String getSummarization() {
        return this.entry.getSummarization();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getTargetSdk() {
        return this.entry.targetSdk;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public long getWhen() {
        return this.entry.getSbn().getNotification().getWhen();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isAmbient() {
        return this.entry.getRanking().isAmbient();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBlockable() {
        return this.entry.mBlockable;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBubble() {
        return this.entry.isBubble();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBundle() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBundled() {
        return this.entry.isBundled() || NotificationEntryAdapterKt.access$isDebugBundled(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isClearable() {
        return this.entry.isClearable();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isColorized() {
        Notification notification;
        StatusBarNotification sbn = this.entry.getSbn();
        if (sbn == null || (notification = sbn.getNotification()) == null) {
            return false;
        }
        return notification.isColorized();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isFullScreenCapable() {
        return this.entry.getSbn().getNotification().fullScreenIntent != null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isGroupRoot() {
        if (isTopLevelEntry() || getParent() == null) {
            return false;
        }
        PipelineEntry parent = this.entry.getParent();
        GroupEntry groupEntry = parent instanceof GroupEntry ? (GroupEntry) parent : null;
        return Intrinsics.areEqual(groupEntry != null ? groupEntry.getSummary() : null, this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isHighPriority() {
        return this.highPriorityProvider.isHighPriority(this.entry, true);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isMarkedForUserTriggeredMovement() {
        return this.entry.mIsMarkedForUserTriggeredMovement;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isParentDismissed() {
        return this.entry.getDismissState() == NotificationEntry.DismissState.PARENT_DISMISSED;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isPromotedOngoing() {
        return this.entry.mSbn.getNotification().isPromotedOngoing();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isSeenInShade() {
        return this.entry.isSeenInShade;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public StateFlow isSensitive() {
        return this.entry.mSensitive;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isTopLevelEntry() {
        if (getParent() != null) {
            return getParent() == GroupEntry.ROOT_ENTRY || (getParent() instanceof BundleEntry);
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isViewBacked() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void markForReinflation(RowContentBindStage rowContentBindStage) {
        ((RowContentBindParams) rowContentBindStage.getStageParams(this.entry)).setNeedsReinflation(true);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void markForUserTriggeredMovement(boolean z) {
        this.entry.mIsMarkedForUserTriggeredMovement = z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForApp() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (NotificationEntry notificationEntry : this.notifPipeline.getAllNotifs()) {
            if (Intrinsics.areEqual(notificationEntry.getSbn().getPackageName(), this.entry.getSbn().getPackageName()) && Intrinsics.areEqual(notificationEntry.getSbn().getUser(), this.entry.getSbn().getUser()) && (notificationEntry.isBundled() || NotificationEntryAdapterKt.access$isDebugBundled(notificationEntry))) {
                this.visualStabilityCoordinator.temporarilyAllowFreeMovement(notificationEntry, jUptimeMillis);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForEntry() {
        List<ExpandableNotificationRow> attachedChildren;
        this.visualStabilityCoordinator.temporarilyAllowFreeMovement(this.entry, SystemClock.uptimeMillis());
        if (!isGroupRoot() || (attachedChildren = getRow().getAttachedChildren()) == null) {
            return;
        }
        Iterator<T> it = attachedChildren.iterator();
        while (it.hasNext()) {
            ((ExpandableNotificationRow) it.next()).getEntryAdapter().onBundleDisabledForEntry();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onDragSuccess() {
        this.notificationActivityStarter.onDragSuccess(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onEntryAnimatingAwayEnded() {
        this.headsUpManager.onEntryAnimatingAwayEnded(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void onEntryClicked(ExpandableNotificationRow expandableNotificationRow) {
        this.notificationActivityStarter.onNotificationClicked(this.entry, expandableNotificationRow);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onImportanceChanged() {
        this.visualStabilityCoordinator.temporarilyAllowSectionChanges(this.entry, SystemClock.uptimeMillis());
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationActionClicked() {
        this.notificationActionClickManager.onNotificationActionClicked(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationBubbleIconClicked() {
        this.notificationActivityStarter.onNotificationBubbleIconClicked(this.entry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void prepareForInflation() {
        this.entry.getSbn().clearPackageContext();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public Runnable registerFutureDismissal() {
        return ((OnUserInteractionCallbackImpl) this.onUserInteractionCallback).registerFutureDismissal(this.entry, 2);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void removeOnSensitivityChangedListener(PipelineEntry.OnSensitivityChangedListener onSensitivityChangedListener) {
        this.entry.removeOnSensitivityChangedListener(onSensitivityChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void requestRebind(RowContentBindStage rowContentBindStage, NotifBindPipeline.BindCallback bindCallback) {
        rowContentBindStage.requestRebind(this.entry, bindCallback);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void setInlineControlsShown(boolean z) {
        this.headsUpManager.setGutsShown(this.entry, z);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void setSeenInShade(boolean z) {
        this.entry.setSeenInShade(z);
    }
}
