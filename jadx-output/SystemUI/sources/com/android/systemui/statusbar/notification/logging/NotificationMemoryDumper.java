package com.android.systemui.statusbar.notification.logging;

import android.os.Looper;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationMemoryDumper implements Dumpable {
    private final DumpManager dumpManager;
    private final NotifPipeline notificationPipeline;

    public NotificationMemoryDumper(DumpManager dumpManager, NotifPipeline notifPipeline) {
        this.dumpManager = dumpManager;
        this.notificationPipeline = notifPipeline;
    }

    public static String toKb(int i) {
        return i == 0 ? "--" : String.format("%.2f KB", Arrays.copyOf(new Object[]{Float.valueOf(i / 1024.0f)}, 1));
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        Object next;
        String str;
        if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            final int i = 0;
            final int i2 = 1;
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(NotificationMemoryMeter.INSTANCE.notificationMemoryUse(this.notificationPipeline.getAllNotifs()), ComparisonsKt__ComparisonsKt.compareBy(new Function1() { // from class: com.android.systemui.statusbar.notification.logging.NotificationMemoryDumper$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
                    switch (i) {
                        case 0:
                            return notificationMemoryUsage.getPackageName();
                        default:
                            return notificationMemoryUsage.getNotificationKey();
                    }
                }
            }, new Function1() { // from class: com.android.systemui.statusbar.notification.logging.NotificationMemoryDumper$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
                    switch (i2) {
                        case 0:
                            return notificationMemoryUsage.getPackageName();
                        default:
                            return notificationMemoryUsage.getNotificationKey();
                    }
                }
            }));
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Package", "Small Icon", "Large Icon", "Style", "Style Icon", "Big Picture", "Extender", "Extras", "Custom View", "Key"});
            List<NotificationMemoryUsage> list = listSortedWith;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (NotificationMemoryUsage notificationMemoryUsage : list) {
                String packageName = notificationMemoryUsage.getPackageName();
                String kb = toKb(notificationMemoryUsage.getObjectUsage().getSmallIcon());
                String kb2 = toKb(notificationMemoryUsage.getObjectUsage().getLargeIcon());
                int style = notificationMemoryUsage.getObjectUsage().getStyle();
                if (style != -1000) {
                    switch (style) {
                        case 0:
                            str = "None";
                            break;
                        case 1:
                            str = "BigPicture";
                            break;
                        case 2:
                            str = "BigText";
                            break;
                        case 3:
                            str = "Call";
                            break;
                        case 4:
                            str = "DCustomView";
                            break;
                        case 5:
                            str = "Inbox";
                            break;
                        case 6:
                            str = "Media";
                            break;
                        case 7:
                            str = "Messaging";
                            break;
                        case 8:
                            str = "RankerGroup";
                            break;
                        default:
                            str = "Unknown";
                            break;
                    }
                } else {
                    str = "Unspecified";
                }
                arrayList.add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{packageName, kb, kb2, str, toKb(notificationMemoryUsage.getObjectUsage().getStyleIcon()), toKb(notificationMemoryUsage.getObjectUsage().getBigPicture()), toKb(notificationMemoryUsage.getObjectUsage().getExtender()), toKb(notificationMemoryUsage.getObjectUsage().getExtras()), String.valueOf(notificationMemoryUsage.getObjectUsage().getHasCustomView()), StringsKt__StringsJVMKt.replace(notificationMemoryUsage.getNotificationKey(), '|', (char) 9474, false)}));
            }
            NotificationMemoryDumper$dumpNotificationObjects$Totals notificationMemoryDumper$dumpNotificationObjects$Totals = new NotificationMemoryDumper$dumpNotificationObjects$Totals();
            notificationMemoryDumper$dumpNotificationObjects$Totals.smallIcon = 0;
            notificationMemoryDumper$dumpNotificationObjects$Totals.largeIcon = 0;
            notificationMemoryDumper$dumpNotificationObjects$Totals.styleIcon = 0;
            notificationMemoryDumper$dumpNotificationObjects$Totals.bigPicture = 0;
            notificationMemoryDumper$dumpNotificationObjects$Totals.extender = 0;
            notificationMemoryDumper$dumpNotificationObjects$Totals.extras = 0;
            for (NotificationMemoryUsage notificationMemoryUsage2 : list) {
                notificationMemoryDumper$dumpNotificationObjects$Totals.setSmallIcon(notificationMemoryUsage2.getObjectUsage().getSmallIcon() + notificationMemoryDumper$dumpNotificationObjects$Totals.getSmallIcon());
                notificationMemoryDumper$dumpNotificationObjects$Totals.setLargeIcon(notificationMemoryUsage2.getObjectUsage().getLargeIcon() + notificationMemoryDumper$dumpNotificationObjects$Totals.getLargeIcon());
                notificationMemoryDumper$dumpNotificationObjects$Totals.setStyleIcon(notificationMemoryUsage2.getObjectUsage().getStyleIcon() + notificationMemoryDumper$dumpNotificationObjects$Totals.getStyleIcon());
                notificationMemoryDumper$dumpNotificationObjects$Totals.setBigPicture(notificationMemoryUsage2.getObjectUsage().getBigPicture() + notificationMemoryDumper$dumpNotificationObjects$Totals.getBigPicture());
                notificationMemoryDumper$dumpNotificationObjects$Totals.setExtender(notificationMemoryUsage2.getObjectUsage().getExtender() + notificationMemoryDumper$dumpNotificationObjects$Totals.getExtender());
                notificationMemoryDumper$dumpNotificationObjects$Totals.setExtras(notificationMemoryUsage2.getObjectUsage().getExtras() + notificationMemoryDumper$dumpNotificationObjects$Totals.getExtras());
            }
            new DumpsysTableLogger("Notification Object Usage", listListOf, CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TOTALS", toKb(notificationMemoryDumper$dumpNotificationObjects$Totals.getSmallIcon()), toKb(notificationMemoryDumper$dumpNotificationObjects$Totals.getLargeIcon()), "", toKb(notificationMemoryDumper$dumpNotificationObjects$Totals.getStyleIcon()), toKb(notificationMemoryDumper$dumpNotificationObjects$Totals.getBigPicture()), toKb(notificationMemoryDumper$dumpNotificationObjects$Totals.getExtender()), toKb(notificationMemoryDumper$dumpNotificationObjects$Totals.getExtras()), "", ""})))).printTableData(printWriter);
            List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Package", "View Type", "Small Icon", "Large Icon", "Style Use", "Custom View", "Software Bitmaps", "Key"});
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!((NotificationMemoryUsage) obj).getViewUsage().isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                NotificationMemoryUsage notificationMemoryUsage3 = (NotificationMemoryUsage) obj2;
                List<NotificationViewUsage> viewUsage = notificationMemoryUsage3.getViewUsage();
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(viewUsage, 10));
                for (NotificationViewUsage notificationViewUsage : viewUsage) {
                    arrayList4.add(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{notificationMemoryUsage3.getPackageName(), notificationViewUsage.getViewType().toString(), toKb(notificationViewUsage.getSmallIcon()), toKb(notificationViewUsage.getLargeIcon()), toKb(notificationViewUsage.getStyle()), toKb(notificationViewUsage.getCustomViews()), toKb(notificationViewUsage.getSoftwareBitmapsPenalty()), StringsKt__StringsJVMKt.replace(notificationMemoryUsage3.getNotificationKey(), '|', (char) 9474, false)}));
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList4);
            }
            NotificationMemoryDumper$dumpNotificationViewUsage$Totals notificationMemoryDumper$dumpNotificationViewUsage$Totals = new NotificationMemoryDumper$dumpNotificationViewUsage$Totals();
            notificationMemoryDumper$dumpNotificationViewUsage$Totals.smallIcon = 0;
            notificationMemoryDumper$dumpNotificationViewUsage$Totals.largeIcon = 0;
            notificationMemoryDumper$dumpNotificationViewUsage$Totals.style = 0;
            notificationMemoryDumper$dumpNotificationViewUsage$Totals.customViews = 0;
            notificationMemoryDumper$dumpNotificationViewUsage$Totals.softwareBitmapsPenalty = 0;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list) {
                if (!((NotificationMemoryUsage) obj3).getViewUsage().isEmpty()) {
                    arrayList5.add(obj3);
                }
            }
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
            int size2 = arrayList5.size();
            while (i < size2) {
                Object obj4 = arrayList5.get(i);
                i++;
                Iterator<T> it = ((NotificationMemoryUsage) obj4).getViewUsage().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((NotificationViewUsage) next).getViewType() == ViewType.TOTAL) {
                            break;
                        }
                    } else {
                        next = null;
                    }
                }
                arrayList6.add((NotificationViewUsage) next);
            }
            for (NotificationViewUsage notificationViewUsage2 : CollectionsKt___CollectionsKt.filterNotNull(arrayList6)) {
                notificationMemoryDumper$dumpNotificationViewUsage$Totals.setSmallIcon(notificationViewUsage2.getSmallIcon() + notificationMemoryDumper$dumpNotificationViewUsage$Totals.getSmallIcon());
                notificationMemoryDumper$dumpNotificationViewUsage$Totals.setLargeIcon(notificationViewUsage2.getLargeIcon() + notificationMemoryDumper$dumpNotificationViewUsage$Totals.getLargeIcon());
                notificationMemoryDumper$dumpNotificationViewUsage$Totals.setStyle(notificationViewUsage2.getStyle() + notificationMemoryDumper$dumpNotificationViewUsage$Totals.getStyle());
                notificationMemoryDumper$dumpNotificationViewUsage$Totals.setCustomViews(notificationViewUsage2.getCustomViews() + notificationMemoryDumper$dumpNotificationViewUsage$Totals.getCustomViews());
                notificationMemoryDumper$dumpNotificationViewUsage$Totals.setSoftwareBitmapsPenalty(notificationViewUsage2.getSoftwareBitmapsPenalty() + notificationMemoryDumper$dumpNotificationViewUsage$Totals.getSoftwareBitmapsPenalty());
            }
            new DumpsysTableLogger("Notification View Usage", listListOf2, CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TOTALS", "", toKb(notificationMemoryDumper$dumpNotificationViewUsage$Totals.getSmallIcon()), toKb(notificationMemoryDumper$dumpNotificationViewUsage$Totals.getLargeIcon()), toKb(notificationMemoryDumper$dumpNotificationViewUsage$Totals.getStyle()), toKb(notificationMemoryDumper$dumpNotificationViewUsage$Totals.getCustomViews()), toKb(notificationMemoryDumper$dumpNotificationViewUsage$Totals.getSoftwareBitmapsPenalty()), ""})))).printTableData(printWriter);
        }
    }

    public final DumpManager getDumpManager() {
        return this.dumpManager;
    }

    public final NotifPipeline getNotificationPipeline() {
        return this.notificationPipeline;
    }

    public final void init() {
        this.dumpManager.registerNormalDumpable("NotificationMemoryDumper", this);
        Log.i("NotificationMemory", "Registered dumpable.");
    }
}
