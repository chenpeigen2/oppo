package com.android.systemui.statusbar.notification.collection;

import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifCollection.BundleDismissalRunnable;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.OnUserInteractionCallback;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BundleEntryAdapter implements EntryAdapter {
    private final BundleEntry entry;
    private final HighPriorityProvider highPriorityProvider;
    private final OnUserInteractionCallback onUserInteractionCallback;

    public BundleEntryAdapter(HighPriorityProvider highPriorityProvider, OnUserInteractionCallback onUserInteractionCallback, BundleEntry bundleEntry) {
        this.highPriorityProvider = highPriorityProvider;
        this.onUserInteractionCallback = onUserInteractionCallback;
        this.entry = bundleEntry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void addOnSensitivityChangedListener(PipelineEntry.OnSensitivityChangedListener onSensitivityChangedListener) {
        this.entry.addOnSensitivityChangedListener(onSensitivityChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canDragAndDrop() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean canPeek() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    @Deprecated
    public void endLifetimeExtension(NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback, NotifLifetimeExtender notifLifetimeExtender) {
        Log.wtf("BundleEntryAdapter", "endLifetimeExtension() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getBackingHashCode() {
        return this.entry.hashCode();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getBundleType() {
        return this.entry.getBundleRepository().getBundleType();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getContrastedColor(Context context, boolean z, int i) {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final BundleEntry getEntry() {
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
    public int getPeopleNotificationType() {
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public /* bridge */ /* synthetic */ PromotedNotificationContentModels getPromotedContentModel() {
        return super.getPromotedContentModel();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public NotificationListenerService.Ranking getRanking() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public RemoteInputEntryAdapter getRemoteInputEntryAdapter() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public ExpandableNotificationRow getRow() {
        return this.entry.getRow();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public StatusBarNotification getSbn() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getSectionBucket() {
        return this.entry.getBucket();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public String getStyle() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public String getSummarization() {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public int getTargetSdk() {
        return StageCoordinatorExt.MIRAGE_ID_BASE;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public long getWhen() {
        return 0L;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isAmbient() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBlockable() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBubble() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBundle() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isBundled() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isClearable() {
        return this.entry.isClearable();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isColorized() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isFullScreenCapable() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isGroupRoot() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isHighPriority() {
        return this.highPriorityProvider.isHighPriority(this.entry, true);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isMarkedForUserTriggeredMovement() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isParentDismissed() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isPromotedOngoing() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isSeenInShade() {
        return this.entry.isSeenInShade;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public StateFlow isSensitive() {
        return this.entry.isSensitive();
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isTopLevelEntry() {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final boolean isViewBacked() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void markForReinflation(RowContentBindStage rowContentBindStage) {
        Log.wtf("BundleEntryAdapter", "markForReinflation() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void markForUserTriggeredMovement(boolean z) {
        Log.wtf("BundleEntryAdapter", "markForUserTriggeredMovement() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForApp() {
        Log.wtf("BundleEntryAdapter", "onBundleDisabledForApp() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onBundleDisabledForEntry() {
        Log.wtf("BundleEntryAdapter", "onBundleDisabledForEntry() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onDragSuccess() {
        Log.wtf("BundleEntryAdapter", "onDragSuccess() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onEntryAnimatingAwayEnded() {
        Log.wtf("BundleEntryAdapter", "onEntryAnimatingAwayEnded() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void onEntryClicked(ExpandableNotificationRow expandableNotificationRow) {
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onImportanceChanged() {
        Log.wtf("BundleEntryAdapter", "onImportanceChanged() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationActionClicked() {
        Log.wtf("BundleEntryAdapter", "onNotificationActionClicked() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public final void onNotificationBubbleIconClicked() {
        Log.wtf("BundleEntryAdapter", "onNotificationBubbleIconClicked() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public Runnable registerFutureDismissal() {
        OnUserInteractionCallback onUserInteractionCallback = this.onUserInteractionCallback;
        BundleEntry bundleEntry = this.entry;
        OnUserInteractionCallbackImpl onUserInteractionCallbackImpl = (OnUserInteractionCallbackImpl) onUserInteractionCallback;
        NotifCollection notifCollection = onUserInteractionCallbackImpl.mNotifCollection;
        OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0 onUserInteractionCallbackImpl$$ExternalSyntheticLambda0 = new OnUserInteractionCallbackImpl$$ExternalSyntheticLambda0();
        onUserInteractionCallbackImpl$$ExternalSyntheticLambda0.f$0 = onUserInteractionCallbackImpl;
        VarHandle.storeStoreFence();
        notifCollection.getClass();
        NotifCollection.BundleDismissalRunnable bundleDismissalRunnable = notifCollection.new BundleDismissalRunnable(bundleEntry, onUserInteractionCallbackImpl$$ExternalSyntheticLambda0);
        notifCollection.mLogger.logBundleDismissalRegistered(bundleDismissalRunnable);
        notifCollection.mBundleLogger.logBundleDismissed(bundleEntry);
        return bundleDismissalRunnable;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void removeOnSensitivityChangedListener(PipelineEntry.OnSensitivityChangedListener onSensitivityChangedListener) {
        this.entry.removeOnSensitivityChangedListener(onSensitivityChangedListener);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void requestRebind(RowContentBindStage rowContentBindStage, NotifBindPipeline.BindCallback bindCallback) {
        Log.wtf("BundleEntryAdapter", "requestRebind() called");
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void setInlineControlsShown(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public void setSeenInShade(boolean z) {
        this.entry.setSeenInShade(z);
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public PipelineEntry getEntry() {
        return this.entry;
    }

    @Override // com.android.systemui.statusbar.notification.collection.EntryAdapter
    public GroupEntry getParent() {
        return GroupEntry.ROOT_ENTRY;
    }
}
