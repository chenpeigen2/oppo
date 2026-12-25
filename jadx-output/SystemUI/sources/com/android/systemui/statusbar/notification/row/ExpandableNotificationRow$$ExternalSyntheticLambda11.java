package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotificationRebindingTracker;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda11 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ NotificationRebindingTracker.RebindFinishedCallback f$1;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        NotificationContentView privateLayout;
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        NotificationRebindingTracker.RebindFinishedCallback rebindFinishedCallback = this.f$1;
        SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
        NotificationRebindingTracker.AnonymousClass1 anonymousClass1 = (NotificationRebindingTracker.AnonymousClass1) rebindFinishedCallback;
        anonymousClass1.$endTrace.invoke();
        MutableStateFlow mutableStateFlow = anonymousClass1.this$0.rebindingKeys;
        mutableStateFlow.setValue(SetsKt___SetsKt.minus((Set<? extends String>) mutableStateFlow.getValue(), anonymousClass1.$key));
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) ((OplusExpandableNotificationRowExImpl) expandableNotificationRow.mRowEx).getView();
        if (expandableNotificationRow2 == null || (privateLayout = expandableNotificationRow2.getPrivateLayout()) == null) {
            return;
        }
        privateLayout.setIsChildInGroup(expandableNotificationRow2.isChildInGroup());
    }
}
