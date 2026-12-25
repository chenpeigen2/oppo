package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.listbuilder.SemiStableSort;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SemiStableSort$sortTo$$inlined$sortBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SemiStableSort.StableOrder $stableOrder$inlined;

    public /* synthetic */ SemiStableSort$sortTo$$inlined$sortBy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Integer rank = ((ShadeListBuilder$$ExternalSyntheticLambda0) this.$stableOrder$inlined).getRank(obj);
                rank.getClass();
                Integer rank2 = ((ShadeListBuilder$$ExternalSyntheticLambda0) this.$stableOrder$inlined).getRank(obj2);
                rank2.getClass();
                return ComparisonsKt__ComparisonsKt.compareValues(rank, rank2);
            default:
                Integer rank3 = ((ShadeListBuilder$$ExternalSyntheticLambda0) this.$stableOrder$inlined).getRank(obj);
                rank3.getClass();
                Integer rank4 = ((ShadeListBuilder$$ExternalSyntheticLambda0) this.$stableOrder$inlined).getRank(obj2);
                rank4.getClass();
                return ComparisonsKt__ComparisonsKt.compareValues(rank3, rank4);
        }
    }
}
