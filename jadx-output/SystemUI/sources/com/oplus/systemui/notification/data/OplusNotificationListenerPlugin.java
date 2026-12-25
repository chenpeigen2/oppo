package com.oplus.systemui.notification.data;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.NotificationListenerController;
import com.android.systemui.statusbar.NotificationListener;
import com.oplus.systemui.notification.smallreply.SmallWindowReplyController;
import com.oplus.systemui.statusbar.notification.helper.NotificationCenterHelper;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusNotificationListenerPlugin implements CoreStartable, NotificationListenerController {
    private final Context context;
    private final List<StatusBarNotification> needDelayList = new ArrayList();
    private final Lazy notificationCenterHelper;
    private final NotificationListener notificationListener;
    private final NotificationListenerDelayImpl notificationListenerExt;
    private final SmallWindowReplyController smallWindowReplyController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.data.OplusNotificationListenerPlugin$getActiveNotifications$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Predicate {
        public /* synthetic */ OplusNotificationListenerPlugin this$0;

        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) obj;
            List list = this.this$0.needDelayList;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((StatusBarNotification) it.next()).getKey(), statusBarNotification.getKey())) {
                    return true;
                }
            }
            return false;
        }
    }

    public OplusNotificationListenerPlugin(NotificationListener notificationListener, Context context, Lazy lazy, NotificationListenerDelayImpl notificationListenerDelayImpl, SmallWindowReplyController smallWindowReplyController) {
        this.notificationListener = notificationListener;
        this.context = context;
        this.notificationCenterHelper = lazy;
        this.notificationListenerExt = notificationListenerDelayImpl;
        this.smallWindowReplyController = smallWindowReplyController;
    }

    @Override // com.android.systemui.plugins.NotificationListenerController
    public StatusBarNotification[] getActiveNotifications(StatusBarNotification[] statusBarNotificationArr) {
        if (this.needDelayList.isEmpty()) {
            return super.getActiveNotifications(statusBarNotificationArr);
        }
        StatusBarNotification[] activeNotifications = super.getActiveNotifications(statusBarNotificationArr);
        activeNotifications.getClass();
        List mutableList = ArraysKt___ArraysKt.toMutableList(activeNotifications);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        mutableList.removeIf(anonymousClass1);
        this.needDelayList.clear();
        return (StatusBarNotification[]) mutableList.toArray(new StatusBarNotification[0]);
    }

    @Override // com.android.systemui.plugins.NotificationListenerController
    public void onListenerConnected(NotificationListenerController.NotificationProvider notificationProvider) {
        StatusBarNotification[] activeNotifications;
        this.needDelayList.clear();
        if (notificationProvider != null && (activeNotifications = notificationProvider.getActiveNotifications()) != null) {
            for (StatusBarNotification statusBarNotification : activeNotifications) {
                NotificationListenerDelayImpl notificationListenerDelayImpl = this.notificationListenerExt;
                statusBarNotification.getClass();
                NotificationListener notificationListener = this.notificationListener;
                if (notificationListenerDelayImpl.onDelayNotificationPost(statusBarNotification, notificationListener.mNotificationHandlers, notificationListener)) {
                    this.needDelayList.add(statusBarNotification);
                }
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.needDelayList.size(), "onListenerConnected::check need delay size: ", "OplusNotificationListenerPlugin-->", "SystemUi--Notification");
        }
    }

    @Override // com.android.systemui.plugins.NotificationListenerController
    public boolean onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
        if (i != 1) {
            return false;
        }
        ((NotificationCenterHelper) this.notificationCenterHelper.get()).notifyChannelOrGroupAdded(str, userHandle, notificationChannel, i);
        return false;
    }

    @Override // com.android.systemui.plugins.NotificationListenerController
    public boolean onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        NotificationListenerDelayImpl notificationListenerDelayImpl = this.notificationListenerExt;
        NotificationListener notificationListener = this.notificationListener;
        return notificationListenerDelayImpl.onDelayNotificationPost(statusBarNotification, notificationListener.mNotificationHandlers, notificationListener) || this.notificationListenerExt.onInterceptNotificationPosted(statusBarNotification, rankingMap, this.notificationListener.mNotificationHandlers);
    }

    @Override // com.android.systemui.plugins.NotificationListenerController
    public boolean onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        NotificationListenerDelayImpl notificationListenerDelayImpl = this.notificationListenerExt;
        NotificationListener notificationListener = this.notificationListener;
        if (notificationListenerDelayImpl.onDelayNotificationRemove(statusBarNotification, notificationListener.mNotificationHandlers, notificationListener)) {
            return true;
        }
        this.notificationListenerExt.onNotificationRemovedBefore(statusBarNotification);
        return false;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.notificationListener.onPluginConnected(this);
        this.smallWindowReplyController.start();
    }
}
