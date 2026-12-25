package com.oplus.systemui.plugins.qs.customize.viewmodel;

import com.oplus.systemui.plugins.qs.customize.data.algorithm.DataConvertorKt;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.viewholder.GridData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ViewDataExtKt {
    public static final GridData mergeTwoCols(GridData gridData) {
        return GridData.copy$default(gridData, DataConvertorKt.mergeTwoCols(gridData.getSize()), null, 29);
    }

    public static final List<GridData> mergeTwoColsForListGridData(List<GridData> list) {
        List<GridData> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(mergeTwoCols((GridData) it.next()));
        }
        return arrayList;
    }

    public static final List<Loc> mergeTwoColsForListLoc(List<Loc> list) {
        List<Loc> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(DataConvertorKt.mergeTwoCols((Loc) it.next()));
        }
        return arrayList;
    }

    public static final GridData revertToTwoCols(GridData gridData) {
        return GridData.copy$default(gridData, DataConvertorKt.revertToTwoCols(gridData.getSize()), null, 29);
    }
}
