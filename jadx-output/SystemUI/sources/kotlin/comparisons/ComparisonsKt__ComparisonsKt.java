package kotlin.comparisons;

import java.lang.invoke.VarHandle;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ComparisonsKt__ComparisonsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.comparisons.ComparisonsKt__ComparisonsKt$compareBy$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Comparator {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Function1 $selector;

        public /* synthetic */ AnonymousClass2(int i, Function1 function1) {
            this.$r8$classId = i;
            this.$selector = function1;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    Function1 function1 = this.$selector;
                    return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                default:
                    Function1 function12 = this.$selector;
                    return ComparisonsKt__ComparisonsKt.compareValues((Comparable) function12.invoke(obj2), (Comparable) function12.invoke(obj));
            }
        }
    }

    public static <T> Comparator<T> compareBy(Function1... function1Arr) {
        if (function1Arr.length <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return null;
        }
        ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 = new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0(2);
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0.f$0 = function1Arr;
        VarHandle.storeStoreFence();
        return comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0;
    }

    public static <T extends Comparable<?>> int compareValues(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }

    public static final <T> int compareValuesBy(T t, T t2, Function1... function1Arr) {
        if (function1Arr.length <= 0) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return 0;
        }
        for (Function1 function1 : function1Arr) {
            int iCompareValues = compareValues((Comparable) function1.invoke(t), (Comparable) function1.invoke(t2));
            if (iCompareValues != 0) {
                return iCompareValues;
            }
        }
        return 0;
    }

    public static final <T extends Comparable<? super T>> Comparator<T> naturalOrder() {
        return NaturalOrderComparator.INSTANCE;
    }

    public static final <T> Comparator<T> nullsFirst(Comparator<? super T> comparator) {
        ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 = new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0(1);
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0.f$0 = comparator;
        VarHandle.storeStoreFence();
        return comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0;
    }

    public static final <T> Comparator<T> nullsLast(Comparator<? super T> comparator) {
        ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0 = new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0(0);
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0.f$0 = comparator;
        VarHandle.storeStoreFence();
        return comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda0;
    }

    public static <T extends Comparable<? super T>> Comparator<T> reverseOrder() {
        return ReverseOrderComparator.INSTANCE;
    }

    public static final <T> Comparator<T> reversed(Comparator<T> comparator) {
        if (comparator instanceof ReversedComparator) {
            return (Comparator<T>) ((ReversedComparator) comparator).getComparator();
        }
        NaturalOrderComparator naturalOrderComparator = NaturalOrderComparator.INSTANCE;
        return Intrinsics.areEqual(comparator, naturalOrderComparator) ? ReverseOrderComparator.INSTANCE : Intrinsics.areEqual(comparator, ReverseOrderComparator.INSTANCE) ? naturalOrderComparator : new ReversedComparator(comparator);
    }

    public static final <T> Comparator<T> then(Comparator<T> comparator, Comparator<? super T> comparator2) {
        ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1 comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1 = new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1(1);
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1.f$0 = comparator;
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1.f$1 = comparator2;
        VarHandle.storeStoreFence();
        return comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1;
    }

    public static final <T> Comparator<T> thenDescending(Comparator<T> comparator, Comparator<? super T> comparator2) {
        ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1 comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1 = new ComparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1(0);
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1.f$0 = comparator;
        comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1.f$1 = comparator2;
        VarHandle.storeStoreFence();
        return comparisonsKt__ComparisonsKt$$ExternalSyntheticLambda1;
    }
}
