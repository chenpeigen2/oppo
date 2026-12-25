package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgManager;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.RearrangeInputData;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplusos.systemui.common.model.LocCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ChangeTilesBySpec extends BaseActionForAB {
    public static final Companion Companion = new Companion();
    private final List<String> newTiles;
    private final List<TileStaticConfig> staticConfigs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ChangeTilesBySpec(List<String> list, List<TileStaticConfig> list2) {
        super(true);
        this.newTiles = list;
        this.staticConfigs = list2;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForAB
    public Object applyAB(List<TileConfig> list, GridInfoEntity gridInfoEntity, List<TileConfig> list2, Continuation continuation) {
        List<String> list3 = this.newTiles;
        int size = list3.size();
        if (size > 6) {
            size = 6;
        }
        List<Pair> listZip = CollectionsKt___CollectionsKt.zip(list3.subList(0, size), this.staticConfigs);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZip, 10));
        for (Pair pair : listZip) {
            arrayList.add(new TileConfig((String) pair.getFirst(), ((TileStaticConfig) pair.getSecond()).getDefaultSize(), LocCache.loc$default(LocCache.INSTANCE, 0, 0, 7), ((TileStaticConfig) pair.getSecond()).getSupportSizes()));
        }
        List<TileConfig> listStartLocationAlgorithm = LocationAlgManager.INSTANCE.startLocationAlgorithm(LocationAlgManager.ACTION_REARRANGE, new RearrangeInputData(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), gridInfoEntity));
        if (arrayList.size() >= this.newTiles.size()) {
            return new Pair(listStartLocationAlgorithm, CollectionsKt__CollectionsKt.emptyList());
        }
        List<Pair> listZip2 = CollectionsKt___CollectionsKt.zip(this.newTiles.subList(arrayList.size(), this.newTiles.size()), this.staticConfigs.subList(arrayList.size(), this.newTiles.size()));
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZip2, 10));
        for (Pair pair2 : listZip2) {
            arrayList2.add(new TileConfig((String) pair2.getFirst(), (SpanSize) null, ((TileStaticConfig) pair2.getSecond()).getSupportSizes(), 6));
        }
        return new Pair(listStartLocationAlgorithm, arrayList2);
    }

    public final List<String> component1() {
        return this.newTiles;
    }

    public final List<TileStaticConfig> component2() {
        return this.staticConfigs;
    }

    public final ChangeTilesBySpec copy(List<String> list, List<TileStaticConfig> list2) {
        return new ChangeTilesBySpec(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChangeTilesBySpec)) {
            return false;
        }
        ChangeTilesBySpec changeTilesBySpec = (ChangeTilesBySpec) obj;
        return Intrinsics.areEqual(this.newTiles, changeTilesBySpec.newTiles) && Intrinsics.areEqual(this.staticConfigs, changeTilesBySpec.staticConfigs);
    }

    public final List<String> getNewTiles() {
        return this.newTiles;
    }

    public final List<TileStaticConfig> getStaticConfigs() {
        return this.staticConfigs;
    }

    public final int hashCode() {
        return this.staticConfigs.hashCode() + (this.newTiles.hashCode() * 31);
    }

    public String toString() {
        return "ChangeTilesBySpec(newTiles=" + this.newTiles + ", staticConfigs=" + this.staticConfigs + ")";
    }
}
