package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.NotificationJankUtils;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl$requestSystemUiSwipeBoost$1;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda5 implements GroupExpansionManager.OnGroupExpansionChangeListener {
    public /* synthetic */ NotificationStackScrollLayoutController f$0;

    @Override // com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager.OnGroupExpansionChangeListener
    public final void onGroupExpansionChange(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0.mView;
        if (notificationStackScrollLayout.mAnimationsEnabled && ((notificationStackScrollLayout.mIsExpanded || expandableNotificationRow.mPinnedStatus.isPinned()) && !((NotificationStackScrollLayoutExtImpl) notificationStackScrollLayout.mExt).isQuickFoldGroup())) {
            notificationStackScrollLayout.mExpandedGroupView = expandableNotificationRow;
            notificationStackScrollLayout.mNeedsAnimation = true;
            if (notificationStackScrollLayout.mStatusBarState != 0) {
                OsenseHelperImpl osenseHelperImpl = (OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class));
                osenseHelperImpl.getClass();
                OsenseHelperImpl$requestSystemUiSwipeBoost$1 osenseHelperImpl$requestSystemUiSwipeBoost$1 = new OsenseHelperImpl$requestSystemUiSwipeBoost$1();
                osenseHelperImpl$requestSystemUiSwipeBoost$1.$enable = true;
                osenseHelperImpl$requestSystemUiSwipeBoost$1.$timeout = 3000;
                osenseHelperImpl$requestSystemUiSwipeBoost$1.this$0 = osenseHelperImpl;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnWorkThread(osenseHelperImpl$requestSystemUiSwipeBoost$1);
            }
            NotificationJankUtils.gfxGroupExpandBegin(notificationStackScrollLayout.getContext(), z);
        }
        expandableNotificationRow.setChildrenExpanded(z);
        notificationStackScrollLayout.onChildHeightChanged(expandableNotificationRow, false);
        if (z) {
            notificationStackScrollLayout.mExt.setClearAll(false);
        }
        notificationStackScrollLayout.mExt.onGroupExpandChanged(expandableNotificationRow, z);
        notificationStackScrollLayout.mExt.runAfterExpansionAnimationFinished(expandableNotificationRow);
    }
}
