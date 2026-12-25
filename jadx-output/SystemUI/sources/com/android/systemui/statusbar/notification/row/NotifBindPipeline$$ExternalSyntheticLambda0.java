package com.android.systemui.statusbar.notification.row;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinder;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotifBindPipeline$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotifBindPipeline f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotifBindPipeline notifBindPipeline = this.f$0;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        notifBindPipeline.mLogger.logStartPipeline(notificationEntry);
        if (notifBindPipeline.mStage == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("No stage was ever set on the pipeline");
            return;
        }
        ExpandableNotificationRow expandableNotificationRow = ((NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry)).row;
        BindStage bindStage = notifBindPipeline.mStage;
        NotifBindPipeline$$ExternalSyntheticLambda3 notifBindPipeline$$ExternalSyntheticLambda3 = new NotifBindPipeline$$ExternalSyntheticLambda3();
        notifBindPipeline$$ExternalSyntheticLambda3.f$0 = notifBindPipeline;
        VarHandle.storeStoreFence();
        RowContentBindStage rowContentBindStage = (RowContentBindStage) bindStage;
        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry);
        rowContentBindStage.mLogger.logExecutingStage(notificationEntry, rowContentBindParams);
        int contentViews = rowContentBindParams.getContentViews();
        int dirtyContentViews = rowContentBindParams.getDirtyContentViews() & contentViews;
        NotificationRowContentBinder notificationRowContentBinder = rowContentBindStage.mBinder;
        notificationRowContentBinder.unbindContent(notificationEntry, expandableNotificationRow, contentViews ^ 255);
        boolean z = rowContentBindParams.mUseMinimized;
        int redactionType = rowContentBindParams.getRedactionType();
        NotificationRowContentBinder.BindParams bindParams = new NotificationRowContentBinder.BindParams();
        bindParams.isMinimized = z;
        bindParams.redactionType = redactionType;
        VarHandle.storeStoreFence();
        boolean z2 = rowContentBindParams.mViewsNeedReinflation;
        RowContentBindStage.AnonymousClass1 anonymousClass1 = new RowContentBindStage.AnonymousClass1();
        anonymousClass1.this$0 = rowContentBindStage;
        anonymousClass1.val$entry = notificationEntry;
        anonymousClass1.val$callback = notifBindPipeline$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        notificationRowContentBinder.cancelBind(notificationEntry, expandableNotificationRow);
        rowContentBindStage.mBinder.bindContent(notificationEntry, expandableNotificationRow, dirtyContentViews, bindParams, z2, anonymousClass1);
    }
}
