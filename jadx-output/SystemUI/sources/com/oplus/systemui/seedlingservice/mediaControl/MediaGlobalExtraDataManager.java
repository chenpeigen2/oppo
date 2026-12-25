package com.oplus.systemui.seedlingservice.mediaControl;

import android.net.Uri;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaGlobalExtraDataManager {
    private static final int ENTRANCE_ALL = 15;
    public static final int ENTRANCE_NOTIFICATION = 2;
    public static final int ENTRANCE_SECOND_HOME = 4;
    public static final int ENTRANCE_SECOND_LOCKSCREEN = 8;
    public static final int ENTRANCE_STATUS_BAR = 1;
    public static final MediaGlobalExtraDataManager INSTANCE = new MediaGlobalExtraDataManager();
    private static ConcurrentHashMap<Uri, Integer> uriContentChangedMap = new ConcurrentHashMap<>();

    private MediaGlobalExtraDataManager() {
    }

    public final Set<Uri> getAndResetChangedState(int i) {
        int i2 = i & 15;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<Uri, Integer> entry : uriContentChangedMap.entrySet()) {
            Uri key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            if ((i2 & iIntValue) != 0) {
                uriContentChangedMap.replace(key, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue ^ i2));
                linkedHashSet.add(key);
            }
        }
        uriContentChangedMap.entrySet().removeIf(new Predicate() { // from class: com.oplus.systemui.seedlingservice.mediaControl.MediaGlobalExtraDataManager.getAndResetChangedState.2
            @Override // java.util.function.Predicate
            public final boolean test(Map.Entry<Uri, Integer> entry2) {
                Integer value = entry2.getValue();
                return value != null && value.intValue() == 0;
            }
        });
        return linkedHashSet;
    }

    public final Map<Uri, Integer> getChangedState() {
        return uriContentChangedMap;
    }

    public final void reset() {
        uriContentChangedMap.clear();
    }

    public final void resetChangedState(int i) {
        int i2 = i & 15;
        for (Map.Entry<Uri, Integer> entry : uriContentChangedMap.entrySet()) {
            Uri key = entry.getKey();
            int iIntValue = entry.getValue().intValue();
            uriContentChangedMap.replace(key, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue ^ i2));
        }
        uriContentChangedMap.entrySet().removeIf(new Predicate() { // from class: com.oplus.systemui.seedlingservice.mediaControl.MediaGlobalExtraDataManager.resetChangedState.2
            @Override // java.util.function.Predicate
            public final boolean test(Map.Entry<Uri, Integer> entry2) {
                return entry2.getValue().intValue() <= 0;
            }
        });
    }

    public final void setContentChangedUri(Uri uri) {
        uriContentChangedMap.put(uri, 15);
    }
}
