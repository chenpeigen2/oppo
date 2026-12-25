package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.android.internal.widget.ImageMessageConsumer;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderImpl;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationRowContentBinderImpl$Companion$applyRemoteView$listener$1 implements RemoteViews.OnViewAppliedListener {
    public /* synthetic */ NotificationRowContentBinderImpl.ApplyCallback $applyCallback;
    public /* synthetic */ NotificationRowContentBinder.InflationCallback $callback;
    public /* synthetic */ NotificationEntry $entry;
    public /* synthetic */ View $existingView;
    public /* synthetic */ NotificationViewWrapper $existingWrapper;
    public /* synthetic */ int $inflationId;
    public /* synthetic */ boolean $isMinimized;
    public /* synthetic */ boolean $isNewView;
    public /* synthetic */ NotificationRowContentBinderLogger $logger;
    public /* synthetic */ RemoteViews $newContentView;
    public /* synthetic */ ViewGroup $parentLayout;
    public /* synthetic */ int $reInflateFlags;
    public /* synthetic */ NotifRemoteViewCache $remoteViewCache;
    public /* synthetic */ RemoteViews.InteractionHandler $remoteViewClickHandler;
    public /* synthetic */ Context $remoteViewContext;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationProgress $result;
    public /* synthetic */ ExpandableNotificationRow $row;
    public /* synthetic */ NotificationRowContentBinderImpl.InflationTaskTracker $runningInflations;

    public final void onError(Exception exc) {
        View viewApply;
        try {
            boolean z = this.$isNewView;
            RemoteViews remoteViews = this.$newContentView;
            Context packageContext = this.$remoteViewContext;
            if (z) {
                if (packageContext == null) {
                    packageContext = this.$result.getPackageContext();
                }
                viewApply = remoteViews.apply(packageContext, this.$parentLayout, this.$remoteViewClickHandler);
            } else {
                if (packageContext == null) {
                    packageContext = this.$result.getPackageContext();
                }
                remoteViews.reapply(packageContext, this.$existingView, this.$remoteViewClickHandler);
                viewApply = this.$existingView;
                viewApply.getClass();
            }
            Log.wtf(NotificationRowContentBinderImpl.TAG, "Async Inflation failed but normal inflation finished normally.", exc);
            viewApply.getClass();
            onViewApplied(viewApply);
        } catch (Exception unused) {
            this.$runningInflations.unregisterRemoteViews(this.$inflationId);
            NotificationRowContentBinderImpl.Companion companion = NotificationRowContentBinderImpl.Companion;
            NotificationRowContentBinderImpl.InflationTaskTracker inflationTaskTracker = this.$runningInflations;
            ExpandableNotificationRow expandableNotificationRow = this.$row;
            NotificationEntry notificationEntry = this.$entry;
            NotificationRowContentBinder.InflationCallback inflationCallback = this.$callback;
            NotificationRowContentBinderLogger notificationRowContentBinderLogger = this.$logger;
            companion.getClass();
            NotificationRowContentBinderImpl.Companion.handleInflationError(inflationTaskTracker, exc, expandableNotificationRow, notificationEntry, inflationCallback, notificationRowContentBinderLogger, "applying view");
        }
    }

    public final void onViewApplied(View view) {
        try {
            NotificationRowContentBinderImpl.Companion.validateView(view, this.$entry, this.$row.getResources());
            if (this.$isNewView) {
                this.$applyCallback.setResultView(view);
            } else {
                NotificationViewWrapper notificationViewWrapper = this.$existingWrapper;
                if (notificationViewWrapper != null) {
                    notificationViewWrapper.onReinflated();
                }
            }
            this.$runningInflations.unregisterRemoteViews(this.$inflationId);
            NotificationRowContentBinderImpl.Companion.finishIfDone(this.$result, this.$isMinimized, this.$reInflateFlags, this.$remoteViewCache, this.$runningInflations, this.$callback, this.$entry, this.$row, this.$logger);
        } catch (InflationException e) {
            this.$runningInflations.unregisterRemoteViews(this.$inflationId);
            NotificationRowContentBinderImpl.Companion companion = NotificationRowContentBinderImpl.Companion;
            NotificationRowContentBinderImpl.InflationTaskTracker inflationTaskTracker = this.$runningInflations;
            ExpandableNotificationRow expandableNotificationRow = this.$row;
            NotificationEntry notificationEntry = this.$entry;
            NotificationRowContentBinder.InflationCallback inflationCallback = this.$callback;
            NotificationRowContentBinderLogger notificationRowContentBinderLogger = this.$logger;
            companion.getClass();
            NotificationRowContentBinderImpl.Companion.handleInflationError(inflationTaskTracker, e, expandableNotificationRow, notificationEntry, inflationCallback, notificationRowContentBinderLogger, "applied invalid view");
        }
    }

    public final void onViewInflated(View view) {
        if (view instanceof ImageMessageConsumer) {
            ((ImageMessageConsumer) view).setImageResolver(this.$row.getImageResolver());
        }
    }
}
