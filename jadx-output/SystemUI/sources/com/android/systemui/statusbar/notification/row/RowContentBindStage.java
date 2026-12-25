package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class RowContentBindStage extends BindStage {
    public final NotificationRowContentBinder mBinder;
    public final RowContentBindStageLogger mLogger;
    public final NotifInflationErrorManager mNotifInflationErrorManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.RowContentBindStage$1, reason: invalid class name */
    public final class AnonymousClass1 implements NotificationRowContentBinder.InflationCallback {
        public /* synthetic */ RowContentBindStage this$0;
        public /* synthetic */ NotifBindPipeline$$ExternalSyntheticLambda3 val$callback;
        public /* synthetic */ NotificationEntry val$entry;

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException(Exception exc) {
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void handleInflationException$1(Exception exc) {
            this.this$0.mNotifInflationErrorManager.setInflationError(this.val$entry, exc);
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished() {
        }

        @Override // com.android.systemui.statusbar.notification.row.NotificationRowContentBinder.InflationCallback
        public final void onAsyncInflationFinished$1() {
            RowContentBindStage rowContentBindStage = this.this$0;
            NotifInflationErrorManager notifInflationErrorManager = rowContentBindStage.mNotifInflationErrorManager;
            NotificationEntry notificationEntry = this.val$entry;
            notifInflationErrorManager.clearInflationError(notificationEntry);
            int i = 0;
            ((RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry)).mDirtyContentViews = 0;
            NotifBindPipeline notifBindPipeline = this.val$callback.f$0;
            NotifBindPipeline.BindEntry bindEntry = (NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry);
            ArraySet arraySet = (ArraySet) bindEntry.callbacks;
            notifBindPipeline.mLogger.logFinishedPipeline(notificationEntry, arraySet.size());
            bindEntry.invalidated = false;
            notifBindPipeline.mScratchCallbacksList.addAll(arraySet);
            arraySet.clear();
            while (true) {
                int size = ((ArrayList) notifBindPipeline.mScratchCallbacksList).size();
                List list = notifBindPipeline.mScratchCallbacksList;
                if (i >= size) {
                    list.clear();
                    return;
                } else {
                    ((NotifBindPipeline.BindCallback) ((ArrayList) list).get(i)).onBindFinished(notificationEntry);
                    i++;
                }
            }
        }
    }

    public RowContentBindStage(NotificationRowContentBinder notificationRowContentBinder, NotifInflationErrorManager notifInflationErrorManager, RowContentBindStageLogger rowContentBindStageLogger) {
        this.mContentParams = new ArrayMap();
        this.mBinder = notificationRowContentBinder;
        this.mNotifInflationErrorManager = notifInflationErrorManager;
        this.mLogger = rowContentBindStageLogger;
    }
}
