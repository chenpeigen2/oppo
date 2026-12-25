package com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop;

import android.content.Context;
import android.os.SystemClock;
import android.os.UserHandle;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.Coordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnAfterRenderListListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx;
import com.oplus.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinatorExImpl;
import com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp;
import com.oplusos.systemui.common.BaseBinder;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationTopCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationTopCoordinator";
    private final Context context;
    private final Set<String> lastGroupedKeys = new LinkedHashSet();
    private final NotificationTopCoordinator$notificationTopFilter$1 notificationTopFilter;
    private final OnAfterRenderListListener notificationTopGroupIconRefreshListener;
    private final OnBeforeRenderListListener notificationTopIconRefreshListener;
    private final NotificationTopCoordinator$notificationTopListListener$1 notificationTopListListener;
    private final NotificationTopListManage notificationTopListManage;
    public int oldLayoutDirection;
    public NotifPipeline pipline;
    private final VisualStabilityCoordinatorExImpl visualStabilityCoordinatorExImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationTopCoordinator(Context context, VisualStabilityCoordinatorExImpl visualStabilityCoordinatorExImpl) {
        this.context = context;
        this.visualStabilityCoordinatorExImpl = visualStabilityCoordinatorExImpl;
        this.notificationTopListManage = NotificationTopListManage.Companion.newInstance(context);
        NotificationTopCoordinator$notificationTopListListener$1 notificationTopCoordinator$notificationTopListListener$1 = new NotificationTopCoordinator$notificationTopListListener$1();
        notificationTopCoordinator$notificationTopListListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notificationTopListListener = notificationTopCoordinator$notificationTopListListener$1;
        this.notificationTopFilter = new NotificationTopCoordinator$notificationTopFilter$1("NotificationTopCoordinatortopNotifi");
        NotificationTopCoordinator$notificationTopIconRefreshListener$1 notificationTopCoordinator$notificationTopIconRefreshListener$1 = new NotificationTopCoordinator$notificationTopIconRefreshListener$1();
        notificationTopCoordinator$notificationTopIconRefreshListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notificationTopIconRefreshListener = notificationTopCoordinator$notificationTopIconRefreshListener$1;
        NotificationTopCoordinator$notificationTopGroupIconRefreshListener$1 notificationTopCoordinator$notificationTopGroupIconRefreshListener$1 = new NotificationTopCoordinator$notificationTopGroupIconRefreshListener$1();
        notificationTopCoordinator$notificationTopGroupIconRefreshListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notificationTopGroupIconRefreshListener = notificationTopCoordinator$notificationTopGroupIconRefreshListener$1;
    }

    public static final void access$resolveNotificationTopIcon(NotificationTopCoordinator notificationTopCoordinator, Set set) {
        if (set == null) {
            return;
        }
        NotifPipeline notifPipeline = notificationTopCoordinator.pipline;
        if (notifPipeline == null) {
            notifPipeline = null;
        }
        Collection<NotificationEntry> allNotifs = notifPipeline.getAllNotifs();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allNotifs) {
            NotificationEntry notificationEntry = (NotificationEntry) obj;
            if (set.contains(NotificationTopUtils.getNotificationTopKey(notificationEntry.getSbn().getPackageName(), Integer.valueOf(UserHandle.getUserId(notificationEntry.getSbn().getUid()))))) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            NotificationEntry notificationEntry2 = (NotificationEntry) obj2;
            ExpandableNotificationRow row = notificationEntry2.getRow();
            if (row != null) {
                ExpandableNotificationRow expandableNotificationRow = notificationEntry2.row;
                if (expandableNotificationRow == null || !expandableNotificationRow.mIsSummaryWithChildren) {
                    for (NotificationContentView notificationContentView : row.getLayouts()) {
                        refreshNotificationTopIcon(notificationContentView.getVisibleWrapper(1));
                        refreshNotificationTopIcon(notificationContentView.getVisibleWrapper(2));
                        refreshNotificationTopIcon(notificationContentView.getVisibleWrapper(0));
                    }
                } else {
                    refreshNotificationTopIcon(row.getNotificationViewWrapper());
                }
            }
        }
    }

    public static final void access$updateNotificationUI(NotificationTopCoordinator notificationTopCoordinator, Set set) {
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            notificationTopCoordinator.visualStabilityCoordinatorExImpl.temporarilyAllowReOrder((String) it.next(), SystemClock.uptimeMillis());
        }
        notificationTopCoordinator.notificationTopFilter.invalidateList(TAG);
    }

    public static void refreshNotificationTopIcon(NotificationViewWrapper notificationViewWrapper) {
        BaseBinder baseBinder = notificationViewWrapper != null ? notificationViewWrapper.mViewWrapperEx : null;
        OplusNotificationHeaderViewWrapperEx oplusNotificationHeaderViewWrapperEx = baseBinder instanceof OplusNotificationHeaderViewWrapperEx ? (OplusNotificationHeaderViewWrapperEx) baseBinder : null;
        if (oplusNotificationHeaderViewWrapperEx != null) {
            ((OplusNotificationHeaderViewWrapperExImp) oplusNotificationHeaderViewWrapperEx).resolveNotificationTopIcon();
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        this.pipline = notifPipeline;
        if (notifPipeline == null) {
            notifPipeline = null;
        }
        notifPipeline.addFinalizeFilter(this.notificationTopFilter);
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion()) {
            NotifPipeline notifPipeline2 = this.pipline;
            if (notifPipeline2 == null) {
                notifPipeline2 = null;
            }
            notifPipeline2.addOnBeforeRenderListListener(this.notificationTopIconRefreshListener);
            NotifPipeline notifPipeline3 = this.pipline;
            (notifPipeline3 != null ? notifPipeline3 : null).addOnAfterRenderListListener(this.notificationTopGroupIconRefreshListener);
        }
        NotificationTopListManage notificationTopListManage = this.notificationTopListManage;
        if (notificationTopListManage != null) {
            ((NotificationTopListManageImpl) notificationTopListManage).addNotificationTopListListener(this.notificationTopListListener);
        }
    }
}
