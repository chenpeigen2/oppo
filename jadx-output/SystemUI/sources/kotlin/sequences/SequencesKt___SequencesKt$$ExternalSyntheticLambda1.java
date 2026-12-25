package kotlin.sequences;

import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt__RangesKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SequencesKt___SequencesKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SequencesKt___SequencesKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Sequence sequence = (Sequence) obj2;
                if (obj != null) {
                    return obj;
                }
                RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(sequence, "null element found in ");
                return null;
            case 1:
                IndexedValue indexedValue = (IndexedValue) obj;
                Boolean bool = (Boolean) ((Function2) obj2).invoke(Integer.valueOf(indexedValue.getIndex()), indexedValue.getValue());
                bool.booleanValue();
                return bool;
            case 2:
                ((Function1) obj2).invoke(obj);
                return obj;
            case 3:
                return Boolean.valueOf(ArraysKt___ArraysKt.contains((Object[]) obj2, obj));
            case 4:
                return Boolean.valueOf(((Collection) obj2).contains(obj));
            default:
                return Boolean.valueOf(((List) obj2).contains(obj));
        }
    }
}
