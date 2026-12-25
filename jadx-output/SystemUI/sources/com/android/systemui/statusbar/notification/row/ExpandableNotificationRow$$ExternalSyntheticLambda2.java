package com.android.systemui.statusbar.notification.row;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.helper.OsenseHelper;
import com.android.systemui.util.NotificationJankUtils;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl$requestSystemUiSwipeBoost$1;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        switch (i) {
            case 0:
                SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    expandableNotificationRow.mChildrenContainer.setRecentlyAudiblyAlerted(false);
                }
                expandableNotificationRow.mPrivateLayout.setRecentlyAudiblyAlerted(false);
                expandableNotificationRow.mPublicLayout.setRecentlyAudiblyAlerted(false);
                break;
            default:
                expandableNotificationRow.mGroupExpansionChanging = false;
                NotificationJankUtils.gfxGroupExpandEnd(expandableNotificationRow.getContext());
                OsenseHelperImpl osenseHelperImpl = (OsenseHelperImpl) ((OsenseHelper) DependencyEx.sDependency.getDependency(OsenseHelper.class));
                osenseHelperImpl.getClass();
                OsenseHelperImpl$requestSystemUiSwipeBoost$1 osenseHelperImpl$requestSystemUiSwipeBoost$1 = new OsenseHelperImpl$requestSystemUiSwipeBoost$1();
                osenseHelperImpl$requestSystemUiSwipeBoost$1.$enable = false;
                osenseHelperImpl$requestSystemUiSwipeBoost$1.$timeout = 3000;
                osenseHelperImpl$requestSystemUiSwipeBoost$1.this$0 = osenseHelperImpl;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnWorkThread(osenseHelperImpl$requestSystemUiSwipeBoost$1);
                expandableNotificationRow.mRowEx.setChildrenExpandedAnimating(false);
                expandableNotificationRow.updateBackgroundForGroupState();
                break;
        }
    }
}
