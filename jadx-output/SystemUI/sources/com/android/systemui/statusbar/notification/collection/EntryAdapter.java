package com.android.systemui.statusbar.notification.collection;

import android.content.Context;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface EntryAdapter {
    void addOnSensitivityChangedListener(PipelineEntry.OnSensitivityChangedListener onSensitivityChangedListener);

    boolean canDragAndDrop();

    boolean canPeek();

    void endLifetimeExtension(NotifLifetimeExtender.OnEndLifetimeExtensionCallback onEndLifetimeExtensionCallback, NotifLifetimeExtender notifLifetimeExtender);

    int getBackingHashCode();

    int getBundleType();

    int getContrastedColor(Context context, boolean z, int i);

    PipelineEntry getEntry();

    IconPack getIcons();

    String getKey();

    int getLoggingBucket();

    PipelineEntry getParent();

    int getPeopleNotificationType();

    default PromotedNotificationContentModels getPromotedContentModel() {
        return null;
    }

    NotificationListenerService.Ranking getRanking();

    RemoteInputEntryAdapter getRemoteInputEntryAdapter();

    ExpandableNotificationRow getRow();

    StatusBarNotification getSbn();

    int getSectionBucket();

    String getStyle();

    String getSummarization();

    int getTargetSdk();

    long getWhen();

    boolean isAmbient();

    boolean isBlockable();

    boolean isBubble();

    boolean isBundle();

    boolean isBundled();

    boolean isClearable();

    boolean isColorized();

    boolean isFullScreenCapable();

    boolean isGroupRoot();

    boolean isHighPriority();

    boolean isMarkedForUserTriggeredMovement();

    boolean isParentDismissed();

    boolean isPromotedOngoing();

    boolean isSeenInShade();

    StateFlow isSensitive();

    boolean isTopLevelEntry();

    boolean isViewBacked();

    void markForReinflation(RowContentBindStage rowContentBindStage);

    void markForUserTriggeredMovement(boolean z);

    void onBundleDisabledForApp();

    void onBundleDisabledForEntry();

    void onDragSuccess();

    void onEntryAnimatingAwayEnded();

    void onEntryClicked(ExpandableNotificationRow expandableNotificationRow);

    void onImportanceChanged();

    void onNotificationActionClicked();

    void onNotificationBubbleIconClicked();

    default void prepareForInflation() {
    }

    Runnable registerFutureDismissal();

    void removeOnSensitivityChangedListener(PipelineEntry.OnSensitivityChangedListener onSensitivityChangedListener);

    void requestRebind(RowContentBindStage rowContentBindStage, NotifBindPipeline.BindCallback bindCallback);

    void setInlineControlsShown(boolean z);

    void setSeenInShade(boolean z);
}
