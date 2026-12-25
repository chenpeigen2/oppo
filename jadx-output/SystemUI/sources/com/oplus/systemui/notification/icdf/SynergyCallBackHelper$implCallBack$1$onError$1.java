package com.oplus.systemui.notification.icdf;

import android.os.Handler;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.synergynotificationsdk.icdf.IcdfNotificationManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SynergyCallBackHelper$implCallBack$1$onError$1 implements Runnable {
    public /* synthetic */ IcdfNotificationManagerImpl.Invoker $iv;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SynergyCallBackHelper this$0;

    public /* synthetic */ SynergyCallBackHelper$implCallBack$1$onError$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.getIcdfNotificationHelper().setInvoker(3, this.$iv);
                break;
            case 1:
                SynergyCallBackHelper synergyCallBackHelper = this.this$0;
                IcdfNotificationManagerImpl.Invoker invoker = this.$iv;
                ArrayList arrayList = new ArrayList();
                for (NotificationEntry notificationEntry : synergyCallBackHelper.getNotifCollection().getAllNotifs()) {
                    if (notificationEntry.rowExists()) {
                        arrayList.add(notificationEntry);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    arrayList2.add(Boolean.valueOf(synergyCallBackHelper.getIcdfBuilder().resolveOnGoingForIcdf((NotificationEntry) obj)));
                }
                Handler workHandler = synergyCallBackHelper.getWorkHandler();
                SynergyCallBackHelper$syncNotifications$1 synergyCallBackHelper$syncNotifications$1 = new SynergyCallBackHelper$syncNotifications$1();
                synergyCallBackHelper$syncNotifications$1.this$0 = synergyCallBackHelper;
                synergyCallBackHelper$syncNotifications$1.$iv = invoker;
                synergyCallBackHelper$syncNotifications$1.$entries = arrayList;
                synergyCallBackHelper$syncNotifications$1.$onGoingList = arrayList2;
                VarHandle.storeStoreFence();
                workHandler.post(synergyCallBackHelper$syncNotifications$1);
                break;
            case 2:
                this.this$0.getIcdfNotificationHelper().setInvoker(1, this.$iv);
                break;
            default:
                this.this$0.getIcdfNotificationHelper().setInvoker(2, this.$iv);
                SynergyCallBackHelper.access$updateRanking(this.this$0);
                break;
        }
    }
}
