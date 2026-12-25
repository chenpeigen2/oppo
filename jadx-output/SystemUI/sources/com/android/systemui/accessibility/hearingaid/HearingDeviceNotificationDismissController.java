package com.android.systemui.accessibility.hearingaid;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HearingDeviceNotificationDismissController {
    public static final Companion Companion = new Companion();
    private final List<Integer> thresholds = CollectionsKt___CollectionsKt.sorted(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 10, 20}));
    private final Set<String> dismissedDevices = new LinkedHashSet();
    private final Map<String, Integer> lastThresholdMap = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void dismissNotification(String str) {
        this.dismissedDevices.add(str);
    }

    public final void removeDevice(String str) {
        this.dismissedDevices.remove(str);
        this.lastThresholdMap.remove(str);
    }

    public final void reset() {
        this.dismissedDevices.clear();
        this.lastThresholdMap.clear();
    }

    public final boolean updateAndCheckNotification(String str, int i) {
        Object next;
        Iterator<T> it = this.thresholds.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (i <= ((Number) next).intValue()) {
                break;
            }
        }
        Integer num = (Integer) next;
        Map<String, Integer> map = this.lastThresholdMap;
        if (num == null) {
            map.remove(str);
        } else {
            Integer num2 = map.get(str);
            if (num2 == null || num.intValue() < num2.intValue()) {
                this.dismissedDevices.remove(str);
            }
            this.lastThresholdMap.put(str, num);
        }
        return !this.dismissedDevices.contains(str);
    }
}
