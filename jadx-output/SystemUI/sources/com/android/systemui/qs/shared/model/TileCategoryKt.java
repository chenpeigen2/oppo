package com.android.systemui.qs.shared.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileCategoryKt {
    public static final <T extends CategoryAndName> Map<TileCategory, List<T>> groupAndSort(List<? extends T> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            TileCategory category = ((CategoryAndName) obj).getCategory();
            Object arrayList = linkedHashMap.get(category);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(category, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        SortedMap sortedMap = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(sortedMap.size()));
        for (Map.Entry entry : sortedMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), CollectionsKt___CollectionsKt.sortedWith((Iterable) entry.getValue(), new TileCategoryKt$groupAndSort$lambda$2$$inlined$sortedBy$1()));
        }
        return linkedHashMap2;
    }

    public static final TileCategory tileCategoryFor(String str) {
        switch (str.hashCode()) {
            case -1743674825:
                if (str.equals("android.service.quicksettings.CATEGORY_DISPLAY")) {
                    return TileCategory.DISPLAY;
                }
                return null;
            case -1350989502:
                if (str.equals("android.service.quicksettings.CATEGORY_CONNECTIVITY")) {
                    return TileCategory.CONNECTIVITY;
                }
                return null;
            case 292991807:
                if (str.equals("android.service.quicksettings.CATEGORY_UTILITIES")) {
                    return TileCategory.UTILITIES;
                }
                return null;
            case 565030141:
                if (str.equals("android.service.quicksettings.CATEGORY_PRIVACY")) {
                    return TileCategory.PRIVACY;
                }
                return null;
            case 1362727683:
                if (str.equals("android.service.quicksettings.CATEGORY_ACCESSIBILITY")) {
                    return TileCategory.ACCESSIBILITY;
                }
                return null;
            default:
                return null;
        }
    }
}
