package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TilesSettingConverter {
    public static final String DELIMITER = ",";
    public static final TilesSettingConverter INSTANCE = new TilesSettingConverter();

    public final String toSpecString(Iterable<? extends TileSpec> iterable) {
        return CollectionsKt___CollectionsKt.joinToString$default(toSpecStringList(iterable), ",", null, null, null, 62);
    }

    public final List<String> toSpecStringList(Iterable<? extends TileSpec> iterable) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator<? extends TileSpec> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getSpec());
        }
        return arrayList;
    }

    public final List<TileSpec> toTilesList(String str) {
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.create((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!Intrinsics.areEqual((TileSpec) obj, TileSpec.Invalid.INSTANCE)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final Set<TileSpec> toTilesSet(String str) {
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
        TileSpec.Companion companion = TileSpec.Companion;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.create((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!Intrinsics.areEqual((TileSpec) obj, TileSpec.Invalid.INSTANCE)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList2);
    }
}
