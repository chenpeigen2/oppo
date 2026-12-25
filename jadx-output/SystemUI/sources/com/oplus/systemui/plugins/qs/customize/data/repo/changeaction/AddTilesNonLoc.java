package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplus.systemui.plugins.qs.customize.data.model.TileStaticConfig;
import com.oplus.systemui.qs.base.util.SeparateQSStatisicUtil;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AddTilesNonLoc extends BaseActionForB {
    public final boolean needPersist;
    public final int position;
    private final List<TileStaticConfig> staticConfigs;
    private final List<String> tileSpecs;

    public AddTilesNonLoc(List<String> list, List<TileStaticConfig> list2, int i, boolean z) {
        super(z);
        this.tileSpecs = list;
        this.staticConfigs = list2;
        this.position = i;
        this.needPersist = z;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB
    public Object apply(List<TileConfig> list, Continuation continuation) {
        int lastIndex;
        List listZip = CollectionsKt___CollectionsKt.zip(this.tileSpecs, this.staticConfigs);
        ArrayList arrayList = new ArrayList();
        Iterator it = listZip.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Pair pair = (Pair) next;
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((TileConfig) next2).getTileSpec(), pair.getFirst())) {
                    obj = next2;
                    break;
                }
            }
            if (obj == null) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Pair pair2 = (Pair) obj2;
            arrayList2.add(new TileConfig((String) pair2.getFirst(), (SpanSize) null, ((TileStaticConfig) pair2.getSecond()).getSupportSizes(), 6));
        }
        if (list.isEmpty()) {
            lastIndex = 0;
        } else {
            lastIndex = this.position;
            if (lastIndex < 0 || lastIndex >= list.size()) {
                lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list) + 1;
            }
        }
        String type = SeparateQSStatisicUtil.getEditTitleData().getType();
        if (type != null && type.length() != 0) {
            SeparateQSStatisicUtil.collectEditTitleTypeEvent(null, "add_type", false);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.addAll(lastIndex, arrayList2);
        return mutableList;
    }

    public final List<String> component1() {
        return this.tileSpecs;
    }

    public final List<TileStaticConfig> component2() {
        return this.staticConfigs;
    }

    public final AddTilesNonLoc copy(List<String> list, List<TileStaticConfig> list2, int i, boolean z) {
        return new AddTilesNonLoc(list, list2, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddTilesNonLoc)) {
            return false;
        }
        AddTilesNonLoc addTilesNonLoc = (AddTilesNonLoc) obj;
        return Intrinsics.areEqual(this.tileSpecs, addTilesNonLoc.tileSpecs) && Intrinsics.areEqual(this.staticConfigs, addTilesNonLoc.staticConfigs) && this.position == addTilesNonLoc.position && this.needPersist == addTilesNonLoc.needPersist;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    public boolean getNeedPersist() {
        return this.needPersist;
    }

    public final int getPosition() {
        return this.position;
    }

    public final List<TileStaticConfig> getStaticConfigs() {
        return this.staticConfigs;
    }

    public final List<String> getTileSpecs() {
        return this.tileSpecs;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.needPersist) + MonoSpline$$ExternalSyntheticOutline0.m(this.position, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.tileSpecs.hashCode() * 31, 31, this.staticConfigs), 31);
    }

    public String toString() {
        return "AddTilesNonLoc(tileSpecs=" + this.tileSpecs + ", staticConfigs=" + this.staticConfigs + ", position=" + this.position + ", needPersist=" + this.needPersist + ")";
    }
}
