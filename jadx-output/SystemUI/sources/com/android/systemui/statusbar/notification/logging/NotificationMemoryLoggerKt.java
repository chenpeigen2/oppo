package com.android.systemui.statusbar.notification.logging;

import com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationMemoryLoggerKt {
    public static final Map<Pair<String, Integer>, NotificationMemoryLogger.NotificationMemoryUseAtomBuilder> aggregateMemoryUsageData(List<NotificationMemoryUsage> list) {
        Object next;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            NotificationMemoryUsage notificationMemoryUsage = (NotificationMemoryUsage) obj;
            Pair pair = new Pair(notificationMemoryUsage.getPackageName(), Integer.valueOf(notificationMemoryUsage.getObjectUsage().getStyle()));
            Object obj2 = linkedHashMap.get(pair);
            boolean z = obj2 == null && !linkedHashMap.containsKey(pair);
            NotificationMemoryUsage notificationMemoryUsage2 = (NotificationMemoryUsage) obj;
            NotificationMemoryLogger.NotificationMemoryUseAtomBuilder notificationMemoryUseAtomBuilder = (NotificationMemoryLogger.NotificationMemoryUseAtomBuilder) obj2;
            if (z) {
                notificationMemoryUseAtomBuilder = new NotificationMemoryLogger.NotificationMemoryUseAtomBuilder(notificationMemoryUsage2.getUid(), notificationMemoryUsage2.getObjectUsage().getStyle());
            } else {
                notificationMemoryUseAtomBuilder.getClass();
            }
            notificationMemoryUseAtomBuilder.setCount(notificationMemoryUseAtomBuilder.getCount() + 1);
            if (!notificationMemoryUsage2.getViewUsage().isEmpty()) {
                notificationMemoryUseAtomBuilder.setCountWithInflatedViews(notificationMemoryUseAtomBuilder.getCountWithInflatedViews() + 1);
            }
            notificationMemoryUseAtomBuilder.setSmallIconObject(notificationMemoryUsage2.getObjectUsage().getSmallIcon() + notificationMemoryUseAtomBuilder.getSmallIconObject());
            if (notificationMemoryUsage2.getObjectUsage().getSmallIcon() > 0) {
                notificationMemoryUseAtomBuilder.setSmallIconBitmapCount(notificationMemoryUseAtomBuilder.getSmallIconBitmapCount() + 1);
            }
            notificationMemoryUseAtomBuilder.setLargeIconObject(notificationMemoryUsage2.getObjectUsage().getLargeIcon() + notificationMemoryUseAtomBuilder.getLargeIconObject());
            if (notificationMemoryUsage2.getObjectUsage().getLargeIcon() > 0) {
                notificationMemoryUseAtomBuilder.setLargeIconBitmapCount(notificationMemoryUseAtomBuilder.getLargeIconBitmapCount() + 1);
            }
            notificationMemoryUseAtomBuilder.setBigPictureObject(notificationMemoryUsage2.getObjectUsage().getBigPicture() + notificationMemoryUseAtomBuilder.getBigPictureObject());
            if (notificationMemoryUsage2.getObjectUsage().getBigPicture() > 0) {
                notificationMemoryUseAtomBuilder.setBigPictureBitmapCount(notificationMemoryUseAtomBuilder.getBigPictureBitmapCount() + 1);
            }
            notificationMemoryUseAtomBuilder.setExtras(notificationMemoryUsage2.getObjectUsage().getExtras() + notificationMemoryUseAtomBuilder.getExtras());
            notificationMemoryUseAtomBuilder.setExtenders(notificationMemoryUsage2.getObjectUsage().getExtender() + notificationMemoryUseAtomBuilder.getExtenders());
            Iterator<T> it = notificationMemoryUsage2.getViewUsage().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((NotificationViewUsage) next).getViewType() == ViewType.TOTAL) {
                    break;
                }
            }
            NotificationViewUsage notificationViewUsage = (NotificationViewUsage) next;
            if (notificationViewUsage != null) {
                notificationMemoryUseAtomBuilder.setSmallIconViews(notificationViewUsage.getSmallIcon() + notificationMemoryUseAtomBuilder.getSmallIconViews());
                notificationMemoryUseAtomBuilder.setLargeIconViews(notificationViewUsage.getLargeIcon() + notificationMemoryUseAtomBuilder.getLargeIconViews());
                notificationMemoryUseAtomBuilder.setSystemIconViews(notificationViewUsage.getSystemIcons() + notificationMemoryUseAtomBuilder.getSystemIconViews());
                notificationMemoryUseAtomBuilder.setStyleViews(notificationViewUsage.getStyle() + notificationMemoryUseAtomBuilder.getStyleViews());
                notificationMemoryUseAtomBuilder.setCustomViews(notificationViewUsage.getCustomViews() + notificationMemoryUseAtomBuilder.getCustomViews());
                notificationMemoryUseAtomBuilder.setSoftwareBitmaps(notificationViewUsage.getSoftwareBitmapsPenalty() + notificationMemoryUseAtomBuilder.getSoftwareBitmaps());
            }
            linkedHashMap.put(pair, notificationMemoryUseAtomBuilder);
        }
        return linkedHashMap;
    }
}
