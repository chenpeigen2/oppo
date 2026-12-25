package com.android.systemui.statusbar.notification.collection;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.net.Uri;
import android.service.notification.NotificationListenerService;
import android.service.notification.SnoozeCriterion;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Slog;
import android.view.ContentInfo;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.DependencyEx;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticBUOutline0;
import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifPromoter;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.shared.HeadsUpStatusBarModel;
import com.android.systemui.statusbar.notification.row.shared.NotificationContentModel;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.statusbar.notification.collection.OplusListEntryExImpl;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplusos.systemui.common.BaseBinder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationEntry extends ListEntry {
    public EditedSuggestionInfo editedSuggestionInfo;
    public boolean hasSentReply;
    public boolean interruption;
    public long lastFullScreenIntentLaunchTime;
    public boolean mBlockable;
    public Notification.BubbleMetadata mBubbleMetadata;
    public int mCachedContrastColor;
    public int mCachedContrastColorIsFor;
    public int mCancellationReason;
    public final List mDismissInterceptors;
    public DismissState mDismissState;
    public boolean mHasEverBeenGroupChild;
    public boolean mHasEverBeenGroupSummary;
    public final MutableStateFlow mHeadsUpStatusBarText;
    public final MutableStateFlow mHeadsUpStatusBarTextPublic;
    public IconPack mIcons;
    public boolean mIsDemoted;
    public boolean mIsFullScreenIntentNewlyAdded;
    public boolean mIsMarkedForUserTriggeredMovement;
    public final List mLifetimeExtenders;
    public OplusNotificationEntryEx mNotificationEntryEx;
    public PromotedNotificationContentModels mPromotedNotificationContentModels;
    public NotificationListenerService.Ranking mRanking;
    public boolean mRemoteEditImeAnimatingAway;
    public boolean mRemoteEditImeVisible;
    public final RemoteInputEntryAdapter mRemoteInputEntryAdapter;
    public ExpandableNotificationRowController mRowController;
    public InflationTask mRunningTask;
    public StatusBarNotification mSbn;
    public final MutableStateFlow mSensitive;
    public ContentInfo remoteInputAttachment;
    public String remoteInputMimeType;
    public CharSequence remoteInputText;
    public CharSequence remoteInputTextWhenReset;
    public Uri remoteInputUri;
    public List remoteInputs;
    public ExpandableNotificationRow row;
    public int targetSdk;
    public Pair timeAddedToBundle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class DismissState {
        public static final /* synthetic */ DismissState[] $VALUES;
        public static final DismissState DISMISSED;
        public static final DismissState NOT_DISMISSED;
        public static final DismissState PARENT_DISMISSED;

        static {
            DismissState dismissState = new DismissState("NOT_DISMISSED", 0);
            NOT_DISMISSED = dismissState;
            DismissState dismissState2 = new DismissState("DISMISSED", 1);
            DISMISSED = dismissState2;
            DismissState dismissState3 = new DismissState("PARENT_DISMISSED", 2);
            PARENT_DISMISSED = dismissState3;
            $VALUES = new DismissState[]{dismissState, dismissState2, dismissState3};
        }

        public static DismissState valueOf(String str) {
            return (DismissState) Enum.valueOf(DismissState.class, str);
        }

        public static DismissState[] values() {
            return (DismissState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class EditedSuggestionInfo {
        public int index;
        public CharSequence originalText;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NotificationEntry(StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, long j) {
        Objects.requireNonNull(statusBarNotification);
        String key = statusBarNotification.getKey();
        Objects.requireNonNull(key);
        super(key, j);
        this.mLifetimeExtenders = new ArrayList();
        this.mDismissInterceptors = new ArrayList();
        this.mCancellationReason = -1;
        this.mDismissState = DismissState.NOT_DISMISSED;
        this.mIcons = new IconPack(false, null, null, null, null);
        this.lastFullScreenIntentLaunchTime = -2000L;
        this.remoteInputs = null;
        this.mCachedContrastColor = 1;
        this.mCachedContrastColorIsFor = 1;
        this.mRunningTask = null;
        this.mHeadsUpStatusBarText = StateFlowKt.MutableStateFlow(null);
        this.mHeadsUpStatusBarTextPublic = StateFlowKt.MutableStateFlow(null);
        this.mSensitive = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this.mIsDemoted = false;
        this.timeAddedToBundle = new Pair(null, 0L);
        Objects.requireNonNull(ranking);
        this.mNotificationEntryEx = (OplusNotificationEntryEx) makeEx();
        setSbn(statusBarNotification);
        setRanking(ranking);
        this.mRemoteInputEntryAdapter = new RemoteInputEntryAdapter(this);
    }

    public final boolean containsCustomViews() {
        return getSbn().getNotification().containsCustomViews();
    }

    public List<NotificationEntry> getAttachedNotifChildren() {
        GroupEntry groupEntry;
        if (getParent() != null) {
            PipelineEntry parent = getParent();
            if ((parent instanceof GroupEntry) && ((GroupEntry) parent).getSummary() == this && (groupEntry = (GroupEntry) getParent()) != null) {
                return new ArrayList(groupEntry.getChildren());
            }
        }
        return null;
    }

    public Notification.BubbleMetadata getBubbleMetadata() {
        return this.mBubbleMetadata;
    }

    @Override // com.android.systemui.statusbar.notification.collection.ListEntry, com.android.systemui.statusbar.notification.collection.PipelineEntry
    public int getBucketForLogging() {
        if (!isBundled()) {
            return getBucket();
        }
        String id = getChannel().getId();
        id.hashCode();
        switch (id) {
            case "android.app.social":
                return 11;
            case "android.app.news":
                return 10;
            case "android.app.recs":
                return 12;
            case "android.app.promotions":
                return 13;
            default:
                return 15;
        }
    }

    public NotificationChannel getChannel() {
        return this.mRanking.getChannel();
    }

    public DismissState getDismissState() {
        return this.mDismissState;
    }

    public OplusNotificationEntryEx getEx() {
        return this.mNotificationEntryEx;
    }

    public NotifFilter getExcludingFilter() {
        return getAttachState().getExcludingFilter();
    }

    public NotificationGuts getGuts() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            return expandableNotificationRow.getGuts();
        }
        return null;
    }

    public ExpandableNotificationRow getHeadsUpAnimationView() {
        return this.row;
    }

    public StateFlow getHeadsUpStatusBarText() {
        return this.mHeadsUpStatusBarText;
    }

    public StateFlow getHeadsUpStatusBarTextPublic() {
        return this.mHeadsUpStatusBarTextPublic;
    }

    public IconPack getIcons() {
        return this.mIcons;
    }

    public int getImportance() {
        return this.mRanking.getImportance();
    }

    public long getLastAudiblyAlertedMs() {
        return this.mRanking.getLastAudiblyAlertedMillis();
    }

    public NotifPromoter getNotifPromoter() {
        return getAttachState().getPromoter();
    }

    public String getNotificationStyle() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null && expandableNotificationRow.mIsSummaryWithChildren) {
            return "summary";
        }
        Class notificationStyle = getSbn().getNotification().getNotificationStyle();
        return notificationStyle == null ? "nostyle" : notificationStyle.getSimpleName();
    }

    public PinnedStatus getPinnedStatus() {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        return expandableNotificationRow != null ? expandableNotificationRow.getPinnedStatus() : PinnedStatus.NotPinned;
    }

    public PromotedNotificationContentModels getPromotedNotificationContentModels() {
        return this.mPromotedNotificationContentModels;
    }

    public NotificationListenerService.Ranking getRanking() {
        return this.mRanking;
    }

    public RemoteInputEntryAdapter getRemoteInputEntryAdapter() {
        return this.mRemoteInputEntryAdapter;
    }

    @Override // com.android.systemui.statusbar.notification.collection.ListEntry
    public NotificationEntry getRepresentativeEntry() {
        return this;
    }

    public ExpandableNotificationRow getRow() {
        return this.row;
    }

    public ExpandableNotificationRowController getRowController() {
        return this.mRowController;
    }

    @VisibleForTesting
    public InflationTask getRunningTask() {
        return this.mRunningTask;
    }

    public StatusBarNotification getSbn() {
        return this.mSbn;
    }

    public List<Notification.Action> getSmartActions() {
        return this.mRanking.getSmartActions();
    }

    public List<CharSequence> getSmartReplies() {
        return this.mRanking.getSmartReplies();
    }

    public List<SnoozeCriterion> getSnoozeCriteria() {
        return this.mRanking.getSnoozeCriteria();
    }

    public String getSummarization() {
        String summarization = (!TextUtils.isEmpty(null) || getRanking() == null) ? null : getRanking().getSummarization();
        if (summarization != null) {
            return summarization.toString();
        }
        return null;
    }

    public int getSuppressedVisualEffects() {
        return this.mRanking.getSuppressedVisualEffects();
    }

    public final boolean isBubble() {
        return (this.mSbn.getNotification().flags & 4096) != 0;
    }

    public final boolean isBundled() {
        if (getRanking() == null) {
            Slog.wtfQuiet("NotificationEntry", "getRanking() is null " + getKey());
            return false;
        }
        if (getRanking().getChannel() != null) {
            return getRanking().getChannel().isBundleChannel();
        }
        Slog.wtfQuiet("NotificationEntry", "getRanking().getChannel() is null " + getKey());
        return false;
    }

    public final boolean isCanceled() {
        return this.mCancellationReason != -1;
    }

    public final boolean isClearable() {
        if (!this.mSbn.isClearable()) {
            return false;
        }
        List<NotificationEntry> attachedNotifChildren = getAttachedNotifChildren();
        if (attachedNotifChildren == null || attachedNotifChildren.size() <= 0) {
            return true;
        }
        for (int i = 0; i < attachedNotifChildren.size(); i++) {
            if (!attachedNotifChildren.get(i).getSbn().isClearable()) {
                return false;
            }
        }
        return true;
    }

    @VisibleForTesting
    public boolean isDemoted() {
        return this.mIsDemoted;
    }

    @VisibleForTesting
    public boolean isExemptFromDndVisualSuppression() {
        Notification notification = this.mSbn.getNotification();
        if (Objects.equals(notification.category, SystemDialogReceiver.REASON_CALL) || Objects.equals(notification.category, "msg") || Objects.equals(notification.category, "alarm") || Objects.equals(notification.category, "event") || Objects.equals(notification.category, "reminder")) {
            return false;
        }
        return this.mSbn.getNotification().isFgsOrUij() || this.mSbn.getNotification().isMediaNotification() || !this.mBlockable;
    }

    public final boolean isRowPinned() {
        return getPinnedStatus().isPinned();
    }

    public final boolean isStickyAndNotDemoted() {
        StatusBarNotification sbn = getSbn();
        boolean z = (sbn == null || (sbn.getNotification().flags & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) == 0) ? false : true;
        if (!z && !this.mIsDemoted) {
            this.mIsDemoted = true;
        }
        return z && !this.mIsDemoted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public final BaseBinder makeEx() {
        if (this.mNotificationEntryEx == null) {
            OplusNotificationEntryEx oplusNotificationEntryEx = (OplusNotificationEntryEx) DependencyEx.sDependency.createNewInstance(OplusNotificationEntryEx.class);
            this.mNotificationEntryEx = oplusNotificationEntryEx;
            OplusListEntryExImpl oplusListEntryExImpl = (OplusListEntryExImpl) oplusNotificationEntryEx;
            oplusListEntryExImpl.getClass();
            oplusListEntryExImpl.bind$1(this);
        }
        return this.mNotificationEntryEx;
    }

    public final boolean rowExists() {
        return this.row != null;
    }

    public void setBubbleMetadata(Notification.BubbleMetadata bubbleMetadata) {
        this.mBubbleMetadata = bubbleMetadata;
    }

    public void setContentModel(NotificationContentModel notificationContentModel) {
        HeadsUpStatusBarModel headsUpStatusBarModel = notificationContentModel.getHeadsUpStatusBarModel();
        this.mHeadsUpStatusBarText.setValue(headsUpStatusBarModel.getPrivateText());
        this.mHeadsUpStatusBarTextPublic.setValue(headsUpStatusBarModel.getPublicText());
    }

    @VisibleForTesting
    public void setDismissState(DismissState dismissState) {
        Objects.requireNonNull(dismissState);
        this.mDismissState = dismissState;
    }

    public void setExpandAnimationRunning(boolean z) {
    }

    public boolean setFlagBubble(boolean z) {
        boolean zIsBubble = isBubble();
        if (!z) {
            this.mSbn.getNotification().flags &= -4097;
        } else if (this.mBubbleMetadata != null && this.mRanking.canBubble()) {
            this.mSbn.getNotification().flags |= 4096;
        }
        return zIsBubble != isBubble();
    }

    public void setHeadsUp(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.setHeadsUp(z);
        }
    }

    public void setHeadsUpAnimatingAway(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.setHeadsUpAnimatingAway(z);
        }
    }

    public void setIcons(IconPack iconPack) {
        this.mIcons = iconPack;
    }

    public void setInflationTask(InflationTask inflationTask) {
        InflationTask inflationTask2 = this.mRunningTask;
        if (inflationTask2 != null) {
            inflationTask2.abort();
            this.mRunningTask = null;
        }
        this.mRunningTask = inflationTask;
    }

    public void setIsHeadsUpEntry(boolean z) {
    }

    public void setPromotedNotificationContentModels(PromotedNotificationContentModels promotedNotificationContentModels) {
        this.mPromotedNotificationContentModels = promotedNotificationContentModels;
    }

    public void setPulseSuppressed(boolean z) {
    }

    public void setRanking(NotificationListenerService.Ranking ranking) {
        Objects.requireNonNull(ranking);
        Objects.requireNonNull(ranking.getKey());
        if (!ranking.getKey().equals(getKey())) {
            ActionReceiver$$ExternalSyntheticBUOutline0.m("New key ", ranking.getKey(), " doesn't match existing key ", getKey());
            return;
        }
        this.mRanking = ranking.withAudiblyAlertedInfo(this.mRanking);
        if (getChannel() == null) {
            this.mBlockable = false;
        } else if (!getChannel().isImportanceLockedByCriticalDeviceFunction() || getChannel().isBlockable()) {
            this.mBlockable = true;
        } else {
            this.mBlockable = false;
        }
    }

    public void setRow(ExpandableNotificationRow expandableNotificationRow) {
        this.row = expandableNotificationRow;
    }

    public void setRowController(ExpandableNotificationRowController expandableNotificationRowController) {
        this.mRowController = expandableNotificationRowController;
    }

    public void setRowPinnedStatus(PinnedStatus pinnedStatus) {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.setPinnedStatus(pinnedStatus);
        }
    }

    public void setSbn(StatusBarNotification statusBarNotification) {
        Objects.requireNonNull(statusBarNotification);
        Objects.requireNonNull(statusBarNotification.getKey());
        if (!statusBarNotification.getKey().equals(getKey())) {
            ActionReceiver$$ExternalSyntheticBUOutline0.m("New key ", statusBarNotification.getKey(), " doesn't match existing key ", getKey());
            return;
        }
        StatusBarNotification statusBarNotification2 = this.mSbn;
        PendingIntent pendingIntent = statusBarNotification2 == null ? null : statusBarNotification2.getNotification().fullScreenIntent;
        if (statusBarNotification.getNotification().fullScreenIntent == null) {
            this.mIsFullScreenIntentNewlyAdded = false;
        } else if (pendingIntent == null && (statusBarNotification2 == null || (statusBarNotification2.getNotification().flags & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) == 0)) {
            this.mIsFullScreenIntentNewlyAdded = true;
        }
        this.mSbn = statusBarNotification;
        this.mBubbleMetadata = statusBarNotification.getNotification().getBubbleMetadata();
        ((OplusNotificationEntryExImpl) this.mNotificationEntryEx).init();
    }

    public void setUserSwipingToExpandRow(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.row;
        if (expandableNotificationRow != null) {
            expandableNotificationRow.setUserSwipingToExpandRow(z);
        }
    }

    public final boolean shouldSuppressVisualEffect(int i) {
        return (isExemptFromDndVisualSuppression() || (getSuppressedVisualEffects() & i) == 0) ? false : true;
    }

    public final void updateBundle(long j, String str) {
        if (str != null) {
            Pair pair = this.timeAddedToBundle;
            String str2 = (String) pair.first;
            if (((Long) pair.second).longValue() == 0 || !(str2 == null || str2.equals(str))) {
                this.timeAddedToBundle = new Pair(str, Long.valueOf(j));
            }
        }
    }
}
