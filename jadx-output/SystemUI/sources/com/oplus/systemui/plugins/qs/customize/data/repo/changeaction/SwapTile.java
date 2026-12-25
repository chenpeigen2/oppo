package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.oplus.systemui.plugins.qs.customize.data.algorithm.LocationAlgHelper;
import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SwapTile extends BaseActionForAB {
    public final boolean needPersist;
    private final String specOfOthersArea;
    private final String specOfPersonalArea;

    public SwapTile(String str, String str2, boolean z) {
        super(z);
        this.specOfPersonalArea = str;
        this.specOfOthersArea = str2;
        this.needPersist = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForAB
    public Object applyAB(List<TileConfig> list, GridInfoEntity gridInfoEntity, List<TileConfig> list2, Continuation continuation) {
        Object next;
        Object next2;
        SpanSize next3;
        SpanSize size;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TileConfig) next).getTileSpec(), this.specOfPersonalArea)) {
                break;
            }
        }
        TileConfig tileConfig = (TileConfig) next;
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (Intrinsics.areEqual(((TileConfig) next2).getTileSpec(), this.specOfOthersArea)) {
                break;
            }
        }
        TileConfig tileConfig2 = (TileConfig) next2;
        if (tileConfig == null || tileConfig2 == null) {
            return new Pair(list, list2);
        }
        boolean zContains = tileConfig.getSupportSizes().contains(SpanCache.INSTANCE.spanSize(1, 1));
        if (tileConfig2.getSupportSizes().contains(tileConfig.getSize())) {
            size = tileConfig.getSize();
        } else {
            Iterator it3 = tileConfig2.getSupportSizes().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next3 = 0;
                    break;
                }
                next3 = it3.next();
                if (!LocationAlgHelper.isLocationUsed(tileConfig.getLocation(), (SpanSize) next3)) {
                    break;
                }
            }
            size = next3;
        }
        if (!zContains || size == null) {
            return new Pair(list, list2);
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        mutableList.set(mutableList.indexOf(tileConfig), new TileConfig(tileConfig2.getTileSpec(), size, tileConfig.getLocation(), tileConfig2.getSupportSizes()));
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
        mutableList2.set(mutableList2.indexOf(tileConfig2), new TileConfig(tileConfig.getTileSpec(), (SpanSize) null, tileConfig.getSupportSizes(), 6));
        return new Pair(mutableList, mutableList2);
    }

    public final SwapTile copy(String str, String str2, boolean z) {
        return new SwapTile(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwapTile)) {
            return false;
        }
        SwapTile swapTile = (SwapTile) obj;
        return Intrinsics.areEqual(this.specOfPersonalArea, swapTile.specOfPersonalArea) && Intrinsics.areEqual(this.specOfOthersArea, swapTile.specOfOthersArea) && this.needPersist == swapTile.needPersist;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    public boolean getNeedPersist() {
        return this.needPersist;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.needPersist) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.specOfPersonalArea.hashCode() * 31, 31, this.specOfOthersArea);
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", ExifInterface$$ExternalSyntheticOutline1.m("SwapTile(specOfPersonalArea=", this.specOfPersonalArea, ", specOfOthersArea=", this.specOfOthersArea, ", needPersist="), this.needPersist);
    }
}
