package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.AddInputData;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.DataConvertorKt;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgHelper;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgManager;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoveTile extends BaseActionForAB {
    private final Loc dstLoc;
    public final int dstPosition;
    public final boolean needPersist;
    private final List<String> specs;

    public MoveTile(List<String> list, int i, Loc loc, boolean z) {
        super(z);
        this.specs = list;
        this.dstPosition = i;
        this.dstLoc = loc;
        this.needPersist = z;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForAB
    public Object applyAB(List<TileConfig> list, GridInfoEntity gridInfoEntity, List<TileConfig> list2, Continuation continuation) {
        Object next;
        SpanSize default_size;
        Object obj = null;
        int i = this.dstPosition;
        if (i >= 0) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : mutableList) {
                if (this.specs.contains(((TileConfig) obj2).getTileSpec())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((TileConfig) obj3).getSupportSizes().contains(SpanCache.INSTANCE.spanSize(1, 1))) {
                    arrayList2.add(obj3);
                }
            }
            if (arrayList2.size() != arrayList.size()) {
                return new Pair(list, list2);
            }
            mutableList.removeAll(arrayList);
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj4 = arrayList.get(i2);
                i2++;
                TileConfig tileConfig = (TileConfig) obj4;
                arrayList3.add(new TileConfig(tileConfig.getTileSpec(), (SpanSize) null, tileConfig.getSupportSizes(), 6));
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            int size3 = mutableList2.size();
            if (i > size3) {
                i = size3;
            }
            mutableList2.addAll(i, arrayList3);
            return new Pair(mutableList, mutableList2);
        }
        Loc loc = this.dstLoc;
        if (loc == null) {
            return new Pair(list, list2);
        }
        Loc locRevertToTwoCols = DataConvertorKt.revertToTwoCols(loc);
        List mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
        String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.specs);
        if (str == null) {
            return new Pair(list, list2);
        }
        Iterator it = mutableList3.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TileConfig) next).getTileSpec(), str)) {
                break;
            }
        }
        TileConfig tileConfig2 = (TileConfig) next;
        if (tileConfig2 == null) {
            return new Pair(list, list2);
        }
        List<SpanSize> supportSizes = tileConfig2.getSupportSizes();
        TileStaticConfig.Companion companion = TileStaticConfig.Companion;
        if (supportSizes.contains(companion.getDEFAULT_SIZE())) {
            default_size = companion.getDEFAULT_SIZE();
        } else {
            Iterator<T> it2 = tileConfig2.getSupportSizes().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (!LocationAlgHelper.isLocationUsed(locRevertToTwoCols, (SpanSize) next2)) {
                    obj = next2;
                    break;
                }
            }
            default_size = (SpanSize) obj;
        }
        if (default_size == null) {
            return new Pair(list, list2);
        }
        TileConfig tileConfig3 = new TileConfig(str, default_size, locRevertToTwoCols, tileConfig2.getSupportSizes());
        mutableList3.remove(tileConfig2);
        return new Pair(LocationAlgManager.INSTANCE.startLocationAlgorithm(LocationAlgManager.ACTION_ADD, new AddInputData(CollectionsKt___CollectionsKt.toMutableList((Collection) list), gridInfoEntity, CollectionsKt__CollectionsJVMKt.listOf(tileConfig3), 0, -1)), mutableList3);
    }

    public final MoveTile copy(List<String> list, int i, Loc loc, boolean z) {
        return new MoveTile(list, i, loc, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MoveTile)) {
            return false;
        }
        MoveTile moveTile = (MoveTile) obj;
        return Intrinsics.areEqual(this.specs, moveTile.specs) && this.dstPosition == moveTile.dstPosition && Intrinsics.areEqual(this.dstLoc, moveTile.dstLoc) && this.needPersist == moveTile.needPersist;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    public boolean getNeedPersist() {
        return this.needPersist;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.dstPosition, this.specs.hashCode() * 31, 31);
        Loc loc = this.dstLoc;
        return Boolean.hashCode(this.needPersist) + ((iM + (loc == null ? 0 : loc.hashCode())) * 31);
    }

    public String toString() {
        return "MoveTile(specs=" + this.specs + ", dstPosition=" + this.dstPosition + ", dstLoc=" + this.dstLoc + ", needPersist=" + this.needPersist + ")";
    }
}
