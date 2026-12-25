package com.oplus.systemui.plugins.qs.customize.data.algorithm;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.LocCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LandscapeMappingAlg implements ILocationAlg {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LandscapeMappingAlg";
    public int firstBestSplitRow;
    public int landscapeAEndCol;
    public int landscapeBEndCol;
    public int landscapeRowSize;
    public int secondBestSplitRow;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static boolean isCrossRow(int i, int i2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TileConfig tileConfig = (TileConfig) it.next();
            if (tileConfig.getLocation().getStartRow() > i) {
                return false;
            }
            if (tileConfig.getSize().getRowSpan() + tileConfig.getLocation().getStartRow() > i + i2) {
                return true;
            }
        }
        return false;
    }

    public final List directSplitPage(int i, int i2, int i3, List list) {
        int i4;
        int i5;
        List<TileConfig> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (TileConfig tileConfig : list2) {
            Loc location = tileConfig.getLocation();
            if (tileConfig.getSize().getRowSpan() + location.getStartRow() > i2 + 1) {
                i4 = this.landscapeAEndCol;
                i5 = -(i3 + 1);
            } else {
                i4 = 0;
                i5 = 0;
            }
            int iCoerceIn = RangesKt___RangesKt.coerceIn(location.getStartRow() + i5, 0, this.landscapeRowSize - 1);
            arrayList.add(TileConfig.copy$default(tileConfig, null, null, LocCache.INSTANCE.loc(location.getPageIndex() + i, RangesKt___RangesKt.coerceIn(location.getStartCol() + i4, 0, this.landscapeBEndCol - 1), iCoerceIn), null, 11));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fb A[PHI: r6
  0x01fb: PHI (r6v7 int) = (r6v6 int), (r6v8 int) binds: [B:53:0x0201, B:49:0x01f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02c7  */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig>] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v18 */
    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.ILocationAlg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> process(com.oplus.systemui.plugins.qs.customize.data.algorithm.LandscapeInputData r29) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.algorithm.LandscapeMappingAlg.process(com.oplus.systemui.plugins.qs.customize.data.algorithm.LandscapeInputData):java.util.List");
    }

    @Override // com.oplus.systemui.plugins.qs.customize.data.algorithm.ILocationAlg
    public boolean match(LandscapeInputData landscapeInputData) {
        return true;
    }
}
