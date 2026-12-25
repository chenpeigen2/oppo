package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.InflationTask;
import com.android.systemui.statusbar.notification.InflationException;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderImpl;
import com.android.systemui.statusbar.notification.collection.inflation.NotificationRowBinderLogger;
import com.android.systemui.statusbar.notification.row.BigPictureIconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifInflationErrorManager;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NotifInflaterImpl implements NotifInflater {
    public final NotifInflaterLogger mLogger;
    public final NotifInflationErrorManager mNotifErrorManager;
    public NotificationRowBinderImpl mNotificationRowBinder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.collection.NotifInflaterImpl$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements NotificationRowContentBinder.InflationCallback {
        public /* synthetic */ NotifInflaterImpl this$0;
        public /* synthetic */ NotifInflater.InflationCallback val$callback;
        public /* synthetic */ NotificationEntry val$entry;

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException(Exception exc) {
            this.this$0.mNotifErrorManager.setInflationError(this.val$entry, exc);
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished() {
            NotifInflationErrorManager notifInflationErrorManager = this.this$0.mNotifErrorManager;
            NotificationEntry notificationEntry = this.val$entry;
            notifInflationErrorManager.clearInflationError(notificationEntry);
            NotifInflater.InflationCallback inflationCallback = this.val$callback;
            if (inflationCallback != null) {
                inflationCallback.onInflationFinished(notificationEntry, notificationEntry.getRowController());
            }
        }
    }

    public NotifInflaterImpl(NotifInflationErrorManager notifInflationErrorManager, NotifInflaterLogger notifInflaterLogger) {
        this.mNotifErrorManager = notifInflationErrorManager;
        this.mLogger = notifInflaterLogger;
    }

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifInflater
    public final boolean abortInflation(NotificationEntry notificationEntry) {
        boolean z;
        InflationTask inflationTask = notificationEntry.mRunningTask;
        if (inflationTask != null) {
            inflationTask.abort();
            notificationEntry.mRunningTask = null;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.mLogger.logAbortInflationAbortedTask(notificationEntry);
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifInflater
    public final void inflateViews(NotificationEntry notificationEntry, NotifInflater.Params params, NotifInflater.InflationCallback inflationCallback) {
        NotifInflaterLogger notifInflaterLogger = this.mLogger;
        notifInflaterLogger.logInflatingViews(notificationEntry, params);
        inflateViewsImpl(notificationEntry, params, inflationCallback);
        notifInflaterLogger.logInflatedViews(notificationEntry);
    }

    public final void inflateViewsImpl(NotificationEntry notificationEntry, NotifInflater.Params params, NotifInflater.InflationCallback inflationCallback) {
        try {
            NotificationRowBinderImpl notificationRowBinderImpl = this.mNotificationRowBinder;
            if (notificationRowBinderImpl == null) {
                throw new RuntimeException("NotificationRowBinder must be attached before using NotifInflaterImpl.");
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$entry = notificationEntry;
            anonymousClass1.val$callback = inflationCallback;
            VarHandle.storeStoreFence();
            notificationRowBinderImpl.inflateViews(notificationEntry, params, anonymousClass1);
        } catch (InflationException e) {
            this.mLogger.logInflationException(notificationEntry, e);
            this.mNotifErrorManager.setInflationError(notificationEntry, e);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifInflater
    public final void rebindViews(NotificationEntry notificationEntry, NotifInflater.Params params, NotifInflater.InflationCallback inflationCallback) {
        NotifInflaterLogger notifInflaterLogger = this.mLogger;
        notifInflaterLogger.logRebindingViews(notificationEntry, params);
        inflateViewsImpl(notificationEntry, params, inflationCallback);
        notifInflaterLogger.logReboundViews(notificationEntry);
    }

    @Override // com.android.systemui.statusbar.notification.collection.inflation.NotifInflater
    public final void releaseViews(NotificationEntry notificationEntry) {
        BigPictureIconManager bigPictureIconManager;
        this.mLogger.logReleasingViews(notificationEntry);
        NotificationRowBinderImpl notificationRowBinderImpl = this.mNotificationRowBinder;
        if (notificationRowBinderImpl == null) {
            a$$ExternalSyntheticBUOutline0.m("NotificationRowBinder must be attached before using NotifInflaterImpl.");
            return;
        }
        RowContentBindStage rowContentBindStage = notificationRowBinderImpl.mRowContentBindStage;
        boolean zRowExists = notificationEntry.rowExists();
        NotificationRowBinderLogger notificationRowBinderLogger = notificationRowBinderImpl.mLogger;
        if (!zRowExists) {
            notificationRowBinderLogger.logNotReleasingViewsRowDoesntExist(notificationEntry);
            return;
        }
        notificationRowBinderLogger.logReleasingViews(notificationEntry);
        ExpandableNotificationRow row = notificationEntry.getRow();
        if (row != null && (bigPictureIconManager = row.getBigPictureIconManager()) != null) {
            bigPictureIconManager.cancelJobs();
        }
        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry);
        rowContentBindParams.markContentViewsFreeable(1);
        rowContentBindParams.markContentViewsFreeable(2);
        rowContentBindParams.markContentViewsFreeable(8);
        rowContentBindParams.markContentViewsFreeable(16);
        rowContentBindParams.markContentViewsFreeable(128);
        rowContentBindStage.requestRebind(notificationEntry, null);
    }

    public void setRowBinder(NotificationRowBinderImpl notificationRowBinderImpl) {
        this.mNotificationRowBinder = notificationRowBinderImpl;
    }
}
