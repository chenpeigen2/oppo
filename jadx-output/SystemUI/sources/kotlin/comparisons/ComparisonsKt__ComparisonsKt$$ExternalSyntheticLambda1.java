package kotlin.comparisons;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Comparator f$0;
    public /* synthetic */ Comparator f$1;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Comparator comparator = this.f$0;
                Comparator comparator2 = this.f$1;
                int iCompare = comparator.compare(obj, obj2);
                return iCompare != 0 ? iCompare : comparator2.compare(obj2, obj);
            default:
                Comparator comparator3 = this.f$0;
                Comparator comparator4 = this.f$1;
                int iCompare2 = comparator3.compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : comparator4.compare(obj, obj2);
        }
    }
}
