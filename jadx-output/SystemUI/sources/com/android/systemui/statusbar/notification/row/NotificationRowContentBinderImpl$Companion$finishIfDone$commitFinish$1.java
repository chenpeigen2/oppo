package com.android.systemui.statusbar.notification.row;

import android.os.Trace;
import android.view.NotificationHeaderView;
import android.widget.RemoteViews;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl;
import com.android.systemui.statusbar.notification.row.ui.viewbinder.SingleLineViewBinder;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.SingleLineViewModel;
import com.android.systemui.statusbar.policy.InflatedSmartReplyState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$Companion$finishIfDone$commitFinish$1 implements Runnable {
    public /* synthetic */ NotificationRowContentBinder.InflationCallback $endListener;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ boolean $isMinimized;
    public /* synthetic */ int $reInflateFlags;
    public /* synthetic */ NotifRemoteViewCache $remoteViewCache;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationProgress $result;
    public /* synthetic */ ExpandableNotificationRow $row;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationRowContentBinder.InflationCallback inflationCallback = this.$endListener;
        if ((inflationCallback instanceof NotificationRowContentBinderImpl.AsyncInflationTask) && ((NotificationRowContentBinderImpl.AsyncInflationTask) inflationCallback).isCancelled()) {
            return;
        }
        this.$row.mImageModelIndex = this.$result.getRowImageInflater().getNewImageIndex();
        this.$entry.setContentModel(this.$result.getContentModel());
        this.$entry.setPromotedNotificationContentModels(this.$result.getPromotedContent());
        InflatedSmartReplyState inflatedSmartReplyState = this.$result.getInflatedSmartReplyState();
        if (inflatedSmartReplyState != null) {
            this.$row.getPrivateLayout().setInflatedSmartReplyState(inflatedSmartReplyState);
        }
        NotificationRowContentBinderImpl.Companion companion = NotificationRowContentBinderImpl.Companion;
        int i = this.$reInflateFlags;
        NotificationEntry notificationEntry = this.$entry;
        NotifRemoteViewCache notifRemoteViewCache = this.$remoteViewCache;
        NotificationRowContentBinderImpl.InflationProgress inflationProgress = this.$result;
        ExpandableNotificationRow expandableNotificationRow = this.$row;
        boolean z = this.$isMinimized;
        companion.getClass();
        NotificationContentView privateLayout = expandableNotificationRow.getPrivateLayout();
        NotificationContentView publicLayout = expandableNotificationRow.getPublicLayout();
        NotificationRowContentBinderImpl.Companion.RemoteViewsUpdater remoteViewsUpdater = new NotificationRowContentBinderImpl.Companion.RemoteViewsUpdater(i, notificationEntry, notifRemoteViewCache);
        remoteViewsUpdater.setContentView(1, inflationProgress.getRemoteViews().getContracted(), inflationProgress.getInflatedContentView(), new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$1(1, privateLayout, NotificationContentView.class, "setContractedChild", "setContractedChild(Landroid/view/View;)V", 0));
        remoteViewsUpdater.setContentView(2, inflationProgress.getRemoteViews().getExpanded(), inflationProgress.getInflatedExpandedView(), new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$2(1, privateLayout, NotificationContentView.class, "setExpandedChild", "setExpandedChild(Landroid/view/View;)V", 0));
        remoteViewsUpdater.setSmartReplies(2, inflationProgress.getRemoteViews().getExpanded(), inflationProgress.getExpandedInflatedSmartReplies(), new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$3(1, privateLayout, NotificationContentView.class, "setExpandedInflatedSmartReplies", "setExpandedInflatedSmartReplies(Lcom/android/systemui/statusbar/policy/InflatedSmartReplyViewHolder;)V", 0));
        if ((2 & i) != 0) {
            expandableNotificationRow.setExpandable(inflationProgress.getRemoteViews().getExpanded() != null);
        }
        remoteViewsUpdater.setContentView(4, inflationProgress.getRemoteViews().getHeadsUp(), inflationProgress.getInflatedHeadsUpView(), new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$4(1, privateLayout, NotificationContentView.class, "setHeadsUpChild", "setHeadsUpChild(Landroid/view/View;)V", 0));
        remoteViewsUpdater.setSmartReplies(4, inflationProgress.getRemoteViews().getHeadsUp(), inflationProgress.getHeadsUpInflatedSmartReplies(), new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$5(1, privateLayout, NotificationContentView.class, "setHeadsUpInflatedSmartReplies", "setHeadsUpInflatedSmartReplies(Lcom/android/systemui/statusbar/policy/InflatedSmartReplyViewHolder;)V", 0));
        remoteViewsUpdater.setContentView(8, inflationProgress.getRemoteViews().getPublic(), inflationProgress.getInflatedPublicView(), new NotificationRowContentBinderImpl$Companion$setContentViewsFromRemoteViews$6(1, publicLayout, NotificationContentView.class, "setContractedChild", "setContractedChild(Landroid/view/View;)V", 0));
        RemoteViews normalGroupHeader = inflationProgress.getRemoteViews().getNormalGroupHeader();
        NotificationHeaderView inflatedGroupHeaderView = inflationProgress.getInflatedGroupHeaderView();
        NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 = new NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0(0);
        notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
        notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        remoteViewsUpdater.setContentView(32, normalGroupHeader, inflatedGroupHeaderView, notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0);
        RemoteViews minimizedGroupHeader = inflationProgress.getRemoteViews().getMinimizedGroupHeader();
        NotificationHeaderView inflatedMinimizedGroupHeaderView = inflationProgress.getInflatedMinimizedGroupHeaderView();
        NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02 = new NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0(1);
        notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02.f$0 = expandableNotificationRow;
        notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02.f$1 = z;
        VarHandle.storeStoreFence();
        remoteViewsUpdater.setContentView(64, minimizedGroupHeader, inflatedMinimizedGroupHeaderView, notificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda02);
        if ((this.$reInflateFlags & 16) != 0) {
            HybridNotificationView inflatedSingleLineView = this.$result.getInflatedSingleLineView();
            SingleLineViewModel singleLineViewModel = this.$result.getContentModel().getSingleLineViewModel();
            if (inflatedSingleLineView != null && singleLineViewModel != null) {
                SingleLineViewBinder.bind(singleLineViewModel, inflatedSingleLineView);
                this.$row.getPrivateLayout().setSingleLineView(this.$result.getInflatedSingleLineView());
            }
        }
        if ((this.$reInflateFlags & 128) != 0) {
            HybridNotificationView inflatedPublicSingleLineView = this.$result.getInflatedPublicSingleLineView();
            SingleLineViewModel publicSingleLineViewModel = this.$result.getContentModel().getPublicSingleLineViewModel();
            if (inflatedPublicSingleLineView != null && publicSingleLineViewModel != null) {
                SingleLineViewBinder.bind(publicSingleLineViewModel, inflatedPublicSingleLineView);
                this.$row.getPublicLayout().setSingleLineView(this.$result.getInflatedPublicSingleLineView());
            }
        }
        Trace.endAsyncSection("NotificationRowContentBinderImpl#apply", System.identityHashCode(this.$row));
        NotificationRowContentBinder.InflationCallback inflationCallback2 = this.$endListener;
        if (inflationCallback2 != null) {
            inflationCallback2.onAsyncInflationFinished$1();
        }
    }
}
