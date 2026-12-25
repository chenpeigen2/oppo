package kotlin.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.ArrayIteratorsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ArraysKt___ArraysKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ArraysKt___ArraysKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ArrayIteratorsKt.iterator((char[]) obj);
            case 1:
                return ArrayIteratorsKt.iterator((double[]) obj);
            case 2:
                return ArrayIteratorsKt.iterator((short[]) obj);
            case 3:
                return ArrayIteratorsKt.iterator((float[]) obj);
            case 4:
                return ArrayIteratorsKt.iterator((boolean[]) obj);
            case 5:
                return ArrayIteratorsKt.iterator((long[]) obj);
            case 6:
                return ArrayIteratorsKt.iterator((byte[]) obj);
            case 7:
                return ArrayIteratorKt.iterator((Object[]) obj);
            default:
                return ArrayIteratorsKt.iterator((int[]) obj);
        }
    }
}
