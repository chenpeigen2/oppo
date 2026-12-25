package com.android.systemui.qs.panels.ui.model;

import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileGridCellKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        int i2 = this.f$1;
        int iIntValue = ((Integer) obj).intValue() + i;
        List list = (List) obj2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        int width = 0;
        while (it.hasNext()) {
            TileGridCell tileGridCell = new TileGridCell((SizedTile) it.next(), iIntValue, width);
            width += tileGridCell.getWidth();
            arrayList.add(tileGridCell);
        }
        Iterator it2 = list.iterator();
        int width2 = 0;
        while (it2.hasNext()) {
            width2 += ((SizedTile) it2.next()).getWidth();
        }
        int i3 = i2 - width2;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        for (int i4 = 0; i4 < i3; i4++) {
            mutableList.add(new SpacerGridCell(iIntValue, LazyGridSpanKt.GridItemSpan(1)));
        }
        return mutableList;
    }
}
