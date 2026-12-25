package com.oplus.systemui.aod.common;

import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.Pair;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodNotificationListenerService {
    public static final CopyOnWriteArrayList sAodNotificationEntries = new CopyOnWriteArrayList();
    public static final ConcurrentHashMap sAodNotificationUpdateMap = new ConcurrentHashMap();
    public AnonymousClass1 aodNotificationObserver;
    public Handler mHandler;
    public ArrayList mListeners;
    public int mTurns;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.common.AodNotificationListenerService$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements LockScreenNotificationDispatcher.LockScreenNotificationObserver {
        public /* synthetic */ AodNotificationListenerService this$0;

        @Override // com.android.systemui.statusbar.LockScreenNotificationDispatcher.LockScreenNotificationObserver
        public final synchronized void updateLockScreenNotifications(List list, int i) {
            if (i == 1 || i == 2) {
                try {
                    AodNotificationListenerService aodNotificationListenerService = this.this$0;
                    aodNotificationListenerService.mTurns = (aodNotificationListenerService.mTurns + 1) % Integer.MAX_VALUE;
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodNotificationListenerService", "updateLockScreenNotifications: type = " + i + ", size = " + list.size() + "process turn =" + this.this$0.mTurns);
                    }
                    new ArrayList();
                    AodNotificationListenerService aodNotificationListenerService2 = this.this$0;
                    int i2 = aodNotificationListenerService2.mTurns;
                    AodNotificationListenerService.sAodNotificationEntries.clear();
                    Handler handler = aodNotificationListenerService2.mHandler;
                    AodNotificationListenerService$$ExternalSyntheticLambda2 aodNotificationListenerService$$ExternalSyntheticLambda2 = new AodNotificationListenerService$$ExternalSyntheticLambda2();
                    aodNotificationListenerService$$ExternalSyntheticLambda2.f$0 = aodNotificationListenerService2;
                    aodNotificationListenerService$$ExternalSyntheticLambda2.f$1 = list;
                    aodNotificationListenerService$$ExternalSyntheticLambda2.f$2 = i2;
                    aodNotificationListenerService$$ExternalSyntheticLambda2.f$3 = i;
                    VarHandle.storeStoreFence();
                    handler.post(aodNotificationListenerService$$ExternalSyntheticLambda2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ArrayList<NotificationEntry> getActiveNotificationEntries() {
        try {
            ArrayList<NotificationEntry> arrayList = new ArrayList<>();
            Iterator it = sAodNotificationEntries.iterator();
            while (it.hasNext()) {
                NotificationEntry notificationEntry = (NotificationEntry) it.next();
                if (notificationEntry != null) {
                    arrayList.add(notificationEntry);
                }
            }
            return arrayList;
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_AOD, "AodNotificationListenerService", "getActiveNotificationEntries Exception: ", e);
            return null;
        }
    }

    public StatusBarNotification[] getActiveNotifications() {
        ArrayList<NotificationEntry> activeNotificationEntries = getActiveNotificationEntries();
        if (activeNotificationEntries == null || activeNotificationEntries.isEmpty()) {
            return null;
        }
        return (StatusBarNotification[]) sAodNotificationEntries.stream().map(new AodNotificationListenerService$$ExternalSyntheticLambda0()).toArray(new AodNotificationListenerService$$ExternalSyntheticLambda1());
    }

    public final void onAodReceiveNotification(StatusBarNotification statusBarNotification, int i, boolean z, int i2) {
        if (this.mListeners.isEmpty()) {
            return;
        }
        Handler handler = this.mHandler;
        AodNotificationListenerService$$ExternalSyntheticLambda3 aodNotificationListenerService$$ExternalSyntheticLambda3 = new AodNotificationListenerService$$ExternalSyntheticLambda3();
        aodNotificationListenerService$$ExternalSyntheticLambda3.f$0 = this;
        aodNotificationListenerService$$ExternalSyntheticLambda3.f$1 = statusBarNotification;
        aodNotificationListenerService$$ExternalSyntheticLambda3.f$2 = z;
        aodNotificationListenerService$$ExternalSyntheticLambda3.f$3 = i2;
        aodNotificationListenerService$$ExternalSyntheticLambda3.f$4 = i;
        VarHandle.storeStoreFence();
        handler.post(aodNotificationListenerService$$ExternalSyntheticLambda3);
    }

    public final void onUpdateNotificationEntry(String str, StatusBarNotification statusBarNotification, int i, boolean z, int i2) {
        onAodReceiveNotification(statusBarNotification, i, z, i2);
        sAodNotificationUpdateMap.put(str, new Pair(Integer.valueOf(i), statusBarNotification));
    }
}
