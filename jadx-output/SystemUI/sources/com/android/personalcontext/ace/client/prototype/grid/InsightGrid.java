package com.android.personalcontext.ace.client.prototype.grid;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import com.android.personalcontext.ace.common.InsightGridItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InsightGrid extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    private final List<InsightGridItem> items;
    private final Set<PublishedContextHint> originHints;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            int[] intArray = bundle.getIntArray("spans");
            intArray.getClass();
            List<Pair> listZip = CollectionsKt___CollectionsKt.zip(list, ArraysKt___ArraysKt.toList(intArray));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZip, 10));
            for (Pair pair : listZip) {
                ContextInsight contextInsight = (ContextInsight) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                contextInsight.getClass();
                arrayList.add(new InsightGridItem(contextInsight, iIntValue));
            }
            return new InsightGrid(arrayList, set);
        }
    }

    public InsightGrid(List<InsightGridItem> list, Set<PublishedContextHint> set) {
        super(PrototypeInsightId.InsightGridId, Companion);
        this.items = list;
        this.originHints = set;
    }

    public final List<InsightGridItem> component1() {
        return this.items;
    }

    public final Set<PublishedContextHint> component2() {
        return this.originHints;
    }

    public final InsightGrid copy(List<InsightGridItem> list, Set<PublishedContextHint> set) {
        return new InsightGrid(list, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InsightGrid)) {
            return false;
        }
        InsightGrid insightGrid = (InsightGrid) obj;
        return Intrinsics.areEqual(this.items, insightGrid.items) && Intrinsics.areEqual(this.originHints, insightGrid.originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        List<InsightGridItem> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((InsightGridItem) it.next()).getSpan()));
        }
        bundle.putIntArray("spans", CollectionsKt___CollectionsKt.toIntArray(arrayList));
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public List<ContextInsight> exportInsightsToList() {
        List<InsightGridItem> list = this.items;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InsightGridItem) it.next()).getInsight());
        }
        return arrayList;
    }

    public final List<InsightGridItem> getItems() {
        return this.items;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final int hashCode() {
        return this.originHints.hashCode() + (this.items.hashCode() * 31);
    }
}
