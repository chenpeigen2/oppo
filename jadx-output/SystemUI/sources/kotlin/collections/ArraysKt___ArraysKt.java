package kotlin.collections;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.compose.RecompositionTracerKt$$ExternalSyntheticLambda0;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.AbstractList;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt__RangesKt$$ExternalSyntheticBUOutline0;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__AppendableKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ArraysKt___ArraysKt extends ArraysKt___ArraysJvmKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysKt$groupingBy$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Grouping {
        public /* synthetic */ Function1 $keySelector;
        public /* synthetic */ Object[] $this_groupingBy;

        @Override // kotlin.collections.Grouping
        public final Object keyOf(Object obj) {
            return this.$keySelector.invoke(obj);
        }

        @Override // kotlin.collections.Grouping
        public final Iterator sourceIterator() {
            return ArrayIteratorKt.iterator(this.$this_groupingBy);
        }
    }

    public static final boolean all(byte[] bArr, Function1 function1) {
        for (byte b : bArr) {
            if (!((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(byte[] bArr, Function1 function1) {
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final Iterable<Character> asIterable(char[] cArr) {
        if (cArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(8);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = cArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    public static final Sequence asSequence(char[] cArr) {
        if (cArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(8);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = cArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(byte[] bArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(bArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (byte b : bArr) {
            Pair pair = (Pair) function1.invoke(Byte.valueOf(b));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(byte[] bArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(bArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (byte b : bArr) {
            linkedHashMap.put(function1.invoke(Byte.valueOf(b)), function12.invoke(Byte.valueOf(b)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(byte[] bArr, M m, Function1 function1, Function1 function12) {
        for (byte b : bArr) {
            m.put(function1.invoke(Byte.valueOf(b)), function12.invoke(Byte.valueOf(b)));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(byte[] bArr, M m, Function1 function1) {
        for (byte b : bArr) {
            Pair pair = (Pair) function1.invoke(Byte.valueOf(b));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateWith(K[] kArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(kArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (K k : kArr) {
            linkedHashMap.put(k, function1.invoke(k));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateWithTo(K[] kArr, M m, Function1 function1) {
        for (K k : kArr) {
            m.put(k, function1.invoke(k));
        }
        return m;
    }

    public static final double average(byte[] bArr) {
        double d = 0.0d;
        int i = 0;
        for (byte b : bArr) {
            d += b;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static final double averageOfByte(Byte[] bArr) {
        double dByteValue = 0.0d;
        int i = 0;
        for (Byte b : bArr) {
            dByteValue += b.byteValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dByteValue / i;
    }

    public static final double averageOfDouble(Double[] dArr) {
        double dDoubleValue = 0.0d;
        int i = 0;
        for (Double d : dArr) {
            dDoubleValue += d.doubleValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / i;
    }

    public static final double averageOfFloat(Float[] fArr) {
        double dFloatValue = 0.0d;
        int i = 0;
        for (Float f : fArr) {
            dFloatValue += f.floatValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / i;
    }

    public static final double averageOfInt(Integer[] numArr) {
        double dIntValue = 0.0d;
        int i = 0;
        for (Integer num : numArr) {
            dIntValue += num.intValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / i;
    }

    public static final double averageOfLong(Long[] lArr) {
        double dLongValue = 0.0d;
        int i = 0;
        for (Long l : lArr) {
            dLongValue += l.longValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dLongValue / i;
    }

    public static final double averageOfShort(Short[] shArr) {
        double dShortValue = 0.0d;
        int i = 0;
        for (Short sh : shArr) {
            dShortValue += sh.shortValue();
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dShortValue / i;
    }

    public static <T> boolean contains(T[] tArr, T t) {
        return indexOf(tArr, t) >= 0;
    }

    public static final int count(byte[] bArr, Function1 function1) {
        int i = 0;
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final <T> List<T> distinct(T[] tArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(tArr));
    }

    public static final <K> List<Byte> distinctBy(byte[] bArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (hashSet.add(function1.invoke(Byte.valueOf(b)))) {
                arrayList.add(Byte.valueOf(b));
            }
        }
        return arrayList;
    }

    public static <T> List<T> drop(T[] tArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = tArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return takeLast(tArr, length);
    }

    public static final <T> List<T> dropLast(T[] tArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = tArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return take(tArr, length);
    }

    public static final List<Byte> dropLastWhile(byte[] bArr, Function1 function1) {
        for (int lastIndex = getLastIndex(bArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Byte.valueOf(bArr[lastIndex]))).booleanValue()) {
                return take(bArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Byte> dropWhile(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (byte b : bArr) {
            if (z) {
                arrayList.add(Byte.valueOf(b));
            } else if (!((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
                z = true;
            }
        }
        return arrayList;
    }

    public static final List<Byte> filter(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            }
        }
        return arrayList;
    }

    public static final List<Byte> filterIndexed(byte[] bArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Byte.valueOf(b))).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <C extends Collection<? super Byte>> C filterIndexedTo(byte[] bArr, C c, Function2 function2) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Byte.valueOf(b))).booleanValue()) {
                c.add(Byte.valueOf(b));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final List<Byte> filterNot(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (!((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            }
        }
        return arrayList;
    }

    public static <T> List<T> filterNotNull(T[] tArr) {
        return (List) filterNotNullTo(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C filterNotNullTo(T[] tArr, C c) {
        for (T t : tArr) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Byte>> C filterNotTo(byte[] bArr, C c, Function1 function1) {
        for (byte b : bArr) {
            if (!((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                c.add(Byte.valueOf(b));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Byte>> C filterTo(byte[] bArr, C c, Function1 function1) {
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                c.add(Byte.valueOf(b));
            }
        }
        return c;
    }

    public static final long first(long[] jArr, Function1 function1) {
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                return j;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0L;
    }

    public static final Byte firstOrNull(byte[] bArr, Function1 function1) {
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                return Byte.valueOf(b);
            }
        }
        return null;
    }

    public static final <R> List<R> flatMap(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Byte.valueOf(b)));
        }
        return arrayList;
    }

    public static final <T, R> List<R> flatMapSequence(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Sequence) function1.invoke(t));
        }
        return arrayList;
    }

    public static final <T, R, C extends Collection<? super R>> C flatMapSequenceTo(T[] tArr, C c, Function1 function1) {
        for (T t : tArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Sequence) function1.invoke(t));
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(byte[] bArr, C c, Function1 function1) {
        for (byte b : bArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Byte.valueOf(b)));
        }
        return c;
    }

    public static final <R> R fold(byte[] bArr, R r, Function2 function2) {
        for (byte b : bArr) {
            r = (R) function2.invoke(r, Byte.valueOf(b));
        }
        return r;
    }

    public static final <R> R foldIndexed(byte[] bArr, R r, Function3 function3) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Byte.valueOf(bArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(byte[] bArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Byte.valueOf(bArr[lastIndex]), r);
        }
        return r;
    }

    public static final <R> R foldRightIndexed(byte[] bArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Byte.valueOf(bArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEach(byte[] bArr, Function1 function1) {
        for (byte b : bArr) {
            function1.invoke(Byte.valueOf(b));
        }
    }

    public static final void forEachIndexed(byte[] bArr, Function2 function2) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Byte.valueOf(bArr[i]));
            i++;
            i2++;
        }
    }

    public static final <T> IntRange getIndices(T[] tArr) {
        return new IntRange(0, getLastIndex(tArr), 1);
    }

    public static <T> int getLastIndex(T[] tArr) {
        return tArr.length - 1;
    }

    public static final Byte getOrNull(byte[] bArr, int i) {
        if (i < 0 || i >= bArr.length) {
            return null;
        }
        return Byte.valueOf(bArr[i]);
    }

    public static final <K, V> Map<K, List<V>> groupBy(byte[] bArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b : bArr) {
            Object objInvoke = function1.invoke(Byte.valueOf(b));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Byte.valueOf(b)));
        }
        return linkedHashMap;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(byte[] bArr, M m, Function1 function1, Function1 function12) {
        for (byte b : bArr) {
            Object objInvoke = function1.invoke(Byte.valueOf(b));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Byte.valueOf(b)));
        }
        return m;
    }

    public static final <T, K> Grouping groupingBy(T[] tArr, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_groupingBy = tArr;
        anonymousClass1.$keySelector = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static <T> int indexOf(T[] tArr, T t) {
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (t.equals(tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int indexOfFirst(byte[] bArr, Function1 function1) {
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Byte.valueOf(bArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(byte[] bArr, Function1 function1) {
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Byte.valueOf(bArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final <T> Set<T> intersect(T[] tArr, Iterable<? extends T> iterable) {
        Set<T> mutableSet = toMutableSet(tArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <A extends Appendable> A joinTo(byte[] bArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Byte.valueOf(b)));
            } else {
                a.append(String.valueOf((int) b));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final <T> String joinToString(T[] tArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String joinToString$default(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, RecompositionTracerKt$$ExternalSyntheticLambda0 recompositionTracerKt$$ExternalSyntheticLambda0, int i) {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence3 = charSequence;
        CharSequence charSequence4 = (i & 2) != 0 ? "" : charSequence2;
        String str = (i & 4) == 0 ? ")" : "";
        if ((i & 32) != 0) {
            recompositionTracerKt$$ExternalSyntheticLambda0 = null;
        }
        return joinToString(objArr, charSequence3, charSequence4, str, -1, "...", recompositionTracerKt$$ExternalSyntheticLambda0);
    }

    public static final long last(long[] jArr, Function1 function1) {
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                long j = jArr[length];
                if (!((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return j;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0L;
    }

    public static <T> int lastIndexOf(T[] tArr, T t) {
        if (t == null) {
            int length = tArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (tArr[length] == null) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
        } else {
            int length2 = tArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i2 = length2 - 1;
                    if (t.equals(tArr[length2])) {
                        return length2;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    length2 = i2;
                }
            }
        }
        return -1;
    }

    public static final Byte lastOrNull(byte[] bArr, Function1 function1) {
        int length = bArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            byte b = bArr[length];
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                return Byte.valueOf(b);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final <R> List<R> map(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(function1.invoke(Byte.valueOf(b)));
        }
        return arrayList;
    }

    public static final <R> List<R> mapIndexed(byte[] bArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(bArr.length);
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Byte.valueOf(bArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final <T, R> List<R> mapIndexedNotNull(T[] tArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            Object objInvoke = function2.invoke(Integer.valueOf(i2), tArr[i]);
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <T, R, C extends Collection<? super R>> C mapIndexedNotNullTo(T[] tArr, C c, Function2 function2) {
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            Object objInvoke = function2.invoke(Integer.valueOf(i2), tArr[i]);
            if (objInvoke != null) {
                c.add(objInvoke);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(byte[] bArr, C c, Function2 function2) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Byte.valueOf(bArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final <T, R> List<R> mapNotNull(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            Object objInvoke = function1.invoke(t);
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        return arrayList;
    }

    public static final <T, R, C extends Collection<? super R>> C mapNotNullTo(T[] tArr, C c, Function1 function1) {
        for (T t : tArr) {
            Object objInvoke = function1.invoke(t);
            if (objInvoke != null) {
                c.add(objInvoke);
            }
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(byte[] bArr, C c, Function1 function1) {
        for (byte b : bArr) {
            c.add(function1.invoke(Byte.valueOf(b)));
        }
        return c;
    }

    public static final <R extends Comparable<? super R>> Byte maxByOrNull(byte[] bArr, Function1 function1) {
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = getLastIndex(bArr);
        if (lastIndex == 0) {
            return Byte.valueOf(b);
        }
        Comparable comparable = (Comparable) function1.invoke(Byte.valueOf(b));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Byte.valueOf(b2));
                if (comparable.compareTo(comparable2) < 0) {
                    b = b2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b);
    }

    public static final <R extends Comparable<? super R>> long maxByOrThrow(long[] jArr, Function1 function1) {
        if (jArr.length == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex != 0) {
            Comparable comparable = (Comparable) function1.invoke(Long.valueOf(j));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j2 = jArr[i];
                    Comparable comparable2 = (Comparable) function1.invoke(Long.valueOf(j2));
                    if (comparable.compareTo(comparable2) < 0) {
                        j = j2;
                        comparable = comparable2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return j;
    }

    public static final Double maxOrNull(Double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, dArr[i].doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final double maxOrThrow(Double[] dArr) {
        if (dArr.length == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0.0d;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, dArr[i].doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    public static final Byte maxWithOrNull(byte[] bArr, Comparator<? super Byte> comparator) {
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) < 0) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b);
    }

    public static final long maxWithOrThrow(long[] jArr, Comparator<? super Long> comparator) {
        if (jArr.length == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) < 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return j;
    }

    public static final <R extends Comparable<? super R>> Byte minByOrNull(byte[] bArr, Function1 function1) {
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = getLastIndex(bArr);
        if (lastIndex == 0) {
            return Byte.valueOf(b);
        }
        Comparable comparable = (Comparable) function1.invoke(Byte.valueOf(b));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Byte.valueOf(b2));
                if (comparable.compareTo(comparable2) > 0) {
                    b = b2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b);
    }

    public static final <R extends Comparable<? super R>> long minByOrThrow(long[] jArr, Function1 function1) {
        if (jArr.length == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex != 0) {
            Comparable comparable = (Comparable) function1.invoke(Long.valueOf(j));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j2 = jArr[i];
                    Comparable comparable2 = (Comparable) function1.invoke(Long.valueOf(j2));
                    if (comparable.compareTo(comparable2) > 0) {
                        j = j2;
                        comparable = comparable2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return j;
    }

    public static final Double minOrNull(Double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, dArr[i].doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final double minOrThrow(Double[] dArr) {
        if (dArr.length == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0.0d;
        }
        double dDoubleValue = dArr[0].doubleValue();
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, dArr[i].doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    public static final Byte minWithOrNull(byte[] bArr, Comparator<? super Byte> comparator) {
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) > 0) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b);
    }

    public static final long minWithOrThrow(long[] jArr, Comparator<? super Long> comparator) {
        if (jArr.length == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) > 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return j;
    }

    public static final boolean none(byte[] bArr, Function1 function1) {
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final Pair<List<Byte>, List<Byte>> partition(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                arrayList.add(Byte.valueOf(b));
            } else {
                arrayList2.add(Byte.valueOf(b));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final long random(long[] jArr, Random random) {
        if (jArr.length != 0) {
            return jArr[random.nextInt(jArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0L;
    }

    public static final Byte randomOrNull(byte[] bArr, Random random) {
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[random.nextInt(bArr.length)]);
    }

    public static final long reduce(long[] jArr, Function2 function2) {
        if (jArr.length == 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
            return 0L;
        }
        long jLongValue = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jLongValue = ((Number) function2.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i]))).longValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jLongValue;
    }

    public static final long reduceIndexed(long[] jArr, Function3 function3) {
        if (jArr.length == 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
            return 0L;
        }
        long jLongValue = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jLongValue = ((Number) function3.invoke(Integer.valueOf(i), Long.valueOf(jLongValue), Long.valueOf(jArr[i]))).longValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jLongValue;
    }

    public static final Byte reduceIndexedOrNull(byte[] bArr, Function3 function3) {
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bByteValue = ((Number) function3.invoke(Integer.valueOf(i), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i]))).byteValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(bByteValue);
    }

    public static final Byte reduceOrNull(byte[] bArr, Function2 function2) {
        if (bArr.length == 0) {
            return null;
        }
        byte bByteValue = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                bByteValue = ((Number) function2.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i]))).byteValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(bByteValue);
    }

    public static final long reduceRight(long[] jArr, Function2 function2) {
        int lastIndex = getLastIndex(jArr);
        if (lastIndex < 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
            return 0L;
        }
        long jLongValue = jArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            jLongValue = ((Number) function2.invoke(Long.valueOf(jArr[i]), Long.valueOf(jLongValue))).longValue();
        }
        return jLongValue;
    }

    public static final long reduceRightIndexed(long[] jArr, Function3 function3) {
        int lastIndex = getLastIndex(jArr);
        if (lastIndex < 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
            return 0L;
        }
        long jLongValue = jArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            jLongValue = ((Number) function3.invoke(Integer.valueOf(i), Long.valueOf(jArr[i]), Long.valueOf(jLongValue))).longValue();
        }
        return jLongValue;
    }

    public static final Byte reduceRightIndexedOrNull(byte[] bArr, Function3 function3) {
        int lastIndex = getLastIndex(bArr);
        if (lastIndex < 0) {
            return null;
        }
        byte bByteValue = bArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            bByteValue = ((Number) function3.invoke(Integer.valueOf(i), Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue))).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    public static final Byte reduceRightOrNull(byte[] bArr, Function2 function2) {
        int lastIndex = getLastIndex(bArr);
        if (lastIndex < 0) {
            return null;
        }
        byte bByteValue = bArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            bByteValue = ((Number) function2.invoke(Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue))).byteValue();
        }
        return Byte.valueOf(bByteValue);
    }

    public static final <T> T[] requireNoNulls(T[] tArr) {
        for (T t : tArr) {
            if (t == null) {
                RangesKt__RangesKt$$ExternalSyntheticBUOutline0.m(tArr, "null element found in ");
                return null;
            }
        }
        return tArr;
    }

    public static final <T> void reverse(T[] tArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = tArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            T t = tArr[i];
            tArr[i] = tArr[i4];
            tArr[i4] = t;
            i4--;
            i++;
        }
    }

    public static <T> List<T> reversed(T[] tArr) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<T> mutableList = toMutableList(tArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final <T> T[] reversedArray(T[] tArr) {
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) ArraysKt__ArraysJVMKt.arrayOfNulls(tArr, tArr.length);
        int lastIndex = getLastIndex(tArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                tArr2[lastIndex - i] = tArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return tArr2;
    }

    public static final <T, R> List<R> runningFold(T[] tArr, R r, Function2 function2) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        for (T t : tArr) {
            r = (R) function2.invoke(r, t);
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final <T, R> List<R> runningFoldIndexed(T[] tArr, R r, Function3 function3) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            r = (R) function3.invoke(Integer.valueOf(i), r, tArr[i]);
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final <S, T extends S> List<S> runningReduce(T[] tArr, Function2 function2) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        T t = tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(t);
        int length = tArr.length;
        int i = 1;
        Object obj = t;
        while (i < length) {
            Object objInvoke = function2.invoke(obj, tArr[i]);
            arrayList.add(objInvoke);
            i++;
            obj = objInvoke;
        }
        return arrayList;
    }

    public static final <S, T extends S> List<S> runningReduceIndexed(T[] tArr, Function3 function3) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        T t = tArr[0];
        ArrayList arrayList = new ArrayList(tArr.length);
        arrayList.add(t);
        int length = tArr.length;
        int i = 1;
        Object obj = t;
        while (i < length) {
            Object objInvoke = function3.invoke(Integer.valueOf(i), obj, tArr[i]);
            arrayList.add(objInvoke);
            i++;
            obj = objInvoke;
        }
        return arrayList;
    }

    public static final <T, R> List<R> scan(T[] tArr, R r, Function2 function2) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        for (T t : tArr) {
            r = (R) function2.invoke(r, t);
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final <T, R> List<R> scanIndexed(T[] tArr, R r, Function3 function3) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(tArr.length + 1);
        arrayList.add(r);
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            r = (R) function3.invoke(Integer.valueOf(i), r, tArr[i]);
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final <T> void shuffle(T[] tArr, Random random) {
        for (int lastIndex = getLastIndex(tArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            T t = tArr[lastIndex];
            tArr[lastIndex] = tArr[iNextInt];
            tArr[iNextInt] = t;
        }
    }

    public static final long single(long[] jArr, Function1 function1) {
        Long lValueOf = null;
        boolean z = false;
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                if (z) {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return 0L;
                }
                lValueOf = Long.valueOf(j);
                z = true;
            }
        }
        if (z) {
            return lValueOf.longValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0L;
    }

    public static final Byte singleOrNull(byte[] bArr, Function1 function1) {
        Byte bValueOf = null;
        boolean z = false;
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                if (z) {
                    return null;
                }
                bValueOf = Byte.valueOf(b);
                z = true;
            }
        }
        if (z) {
            return bValueOf;
        }
        return null;
    }

    public static final List<Byte> slice(byte[] bArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf(bArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final <T> T[] sliceArray(T[] tArr, Collection<Integer> collection) {
        T[] tArr2 = (T[]) ArraysKt__ArraysJVMKt.arrayOfNulls(tArr, collection.size());
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            tArr2[i] = tArr[it.next().intValue()];
            i++;
        }
        return tArr2;
    }

    public static final <T, R extends Comparable<? super R>> void sortBy(T[] tArr, Function1 function1) {
        if (tArr.length > 1) {
            ArraysKt___ArraysJvmKt.sortWith(tArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
        }
    }

    public static final <T, R extends Comparable<? super R>> void sortByDescending(T[] tArr, Function1 function1) {
        int i = 1;
        if (tArr.length > 1) {
            ArraysKt___ArraysJvmKt.sortWith(tArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(i, function1));
        }
    }

    public static final void sortDescending(byte[] bArr) {
        if (bArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(bArr);
            reverse(bArr);
        }
    }

    public static final List<Byte> sorted(byte[] bArr) {
        Byte[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(bArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final <T extends Comparable<? super T>> T[] sortedArray(T[] tArr) {
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) ((Comparable[]) Arrays.copyOf(tArr, tArr.length));
        ArraysKt___ArraysJvmKt.sort(tArr2);
        return tArr2;
    }

    public static final <T extends Comparable<? super T>> T[] sortedArrayDescending(T[] tArr) {
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) ((Comparable[]) Arrays.copyOf(tArr, tArr.length));
        ArraysKt___ArraysJvmKt.sortWith(tArr2, ComparisonsKt__ComparisonsKt.reverseOrder());
        return tArr2;
    }

    public static final <T> T[] sortedArrayWith(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        ArraysKt___ArraysJvmKt.sortWith(tArr2, comparator);
        return tArr2;
    }

    public static final <T, R extends Comparable<? super R>> List<T> sortedBy(T[] tArr, Function1 function1) {
        return sortedWith(tArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <T, R extends Comparable<? super R>> List<T> sortedByDescending(T[] tArr, Function1 function1) {
        return sortedWith(tArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final List<Byte> sortedDescending(byte[] bArr) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        ArraysKt___ArraysJvmKt.sort(bArrCopyOf);
        return reversed(bArrCopyOf);
    }

    public static final List<Byte> sortedWith(byte[] bArr, Comparator<? super Byte> comparator) {
        Byte[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(bArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final <T> Set<T> subtract(T[] tArr, Iterable<? extends T> iterable) {
        Set<T> mutableSet = toMutableSet(tArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final long sum(long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        return j;
    }

    @Deprecated
    public static final int sumBy(byte[] bArr, Function1 function1) {
        int iIntValue = 0;
        for (byte b : bArr) {
            iIntValue += ((Number) function1.invoke(Byte.valueOf(b))).intValue();
        }
        return iIntValue;
    }

    @Deprecated
    public static final double sumByDouble(byte[] bArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (byte b : bArr) {
            dDoubleValue += ((Number) function1.invoke(Byte.valueOf(b))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfByte(Byte[] bArr) {
        int iByteValue = 0;
        for (Byte b : bArr) {
            iByteValue += b.byteValue();
        }
        return iByteValue;
    }

    public static final double sumOfDouble(Double[] dArr) {
        double dDoubleValue = 0.0d;
        for (Double d : dArr) {
            dDoubleValue += d.doubleValue();
        }
        return dDoubleValue;
    }

    public static final float sumOfFloat(Float[] fArr) {
        float fFloatValue = 0.0f;
        for (Float f : fArr) {
            fFloatValue += f.floatValue();
        }
        return fFloatValue;
    }

    public static final int sumOfInt(Integer[] numArr) {
        int iIntValue = 0;
        for (Integer num : numArr) {
            iIntValue += num.intValue();
        }
        return iIntValue;
    }

    public static final long sumOfLong(Long[] lArr) {
        long jLongValue = 0;
        for (Long l : lArr) {
            jLongValue += l.longValue();
        }
        return jLongValue;
    }

    public static final int sumOfShort(Short[] shArr) {
        int iShortValue = 0;
        for (Short sh : shArr) {
            iShortValue += sh.shortValue();
        }
        return iShortValue;
    }

    public static final List<Byte> take(byte[] bArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= bArr.length) {
            return toList(bArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final List<Byte> takeLast(byte[] bArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = bArr.length;
        if (i >= length) {
            return toList(bArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Byte.valueOf(bArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Byte.valueOf(bArr[i2]));
        }
        return arrayList;
    }

    public static final List<Byte> takeLastWhile(byte[] bArr, Function1 function1) {
        for (int lastIndex = getLastIndex(bArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Byte.valueOf(bArr[lastIndex]))).booleanValue()) {
                return drop(bArr, lastIndex + 1);
            }
        }
        return toList(bArr);
    }

    public static final List<Byte> takeWhile(byte[] bArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (byte b : bArr) {
            if (!((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                break;
            }
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    public static final boolean[] toBooleanArray(Boolean[] boolArr) {
        int length = boolArr.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = boolArr[i].booleanValue();
        }
        return zArr;
    }

    public static final byte[] toByteArray(Byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr2[i] = bArr[i].byteValue();
        }
        return bArr2;
    }

    public static final char[] toCharArray(Character[] chArr) {
        int length = chArr.length;
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = chArr[i].charValue();
        }
        return cArr;
    }

    public static final <C extends Collection<? super Byte>> C toCollection(byte[] bArr, C c) {
        for (byte b : bArr) {
            c.add(Byte.valueOf(b));
        }
        return c;
    }

    public static final double[] toDoubleArray(Double[] dArr) {
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i = 0; i < length; i++) {
            dArr2[i] = dArr[i].doubleValue();
        }
        return dArr2;
    }

    public static float[] toFloatArray(Float[] fArr) {
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = fArr[i].floatValue();
        }
        return fArr2;
    }

    public static final HashSet<Character> toHashSet(char[] cArr) {
        int length = cArr.length;
        if (length > 128) {
            length = 128;
        }
        return (HashSet) toCollection(cArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(length)));
    }

    public static final int[] toIntArray(Integer[] numArr) {
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    public static final List<Byte> toList(byte[] bArr) {
        int length = bArr.length;
        return length != 0 ? length != 1 ? toMutableList(bArr) : CollectionsKt__CollectionsJVMKt.listOf(Byte.valueOf(bArr[0])) : CollectionsKt__CollectionsKt.emptyList();
    }

    public static final long[] toLongArray(Long[] lArr) {
        int length = lArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = lArr[i].longValue();
        }
        return jArr;
    }

    public static final List<Byte> toMutableList(byte[] bArr) {
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    public static final Set<Character> toMutableSet(char[] cArr) {
        int length = cArr.length;
        if (length > 128) {
            length = 128;
        }
        return (Set) toCollection(cArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(length)));
    }

    public static final Set<Character> toSet(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length == 1) {
            return SetsKt__SetsJVMKt.setOf(Character.valueOf(cArr[0]));
        }
        int length2 = cArr.length;
        if (length2 > 128) {
            length2 = 128;
        }
        return (Set) toCollection(cArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(length2)));
    }

    public static final short[] toShortArray(Short[] shArr) {
        int length = shArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = shArr[i].shortValue();
        }
        return sArr;
    }

    public static final <T> Set<T> union(T[] tArr, Iterable<? extends T> iterable) {
        Set<T> mutableSet = toMutableSet(tArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final Iterable<IndexedValue> withIndex(int[] iArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(8);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = iArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final <R, V> List<V> zip(byte[] bArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Byte.valueOf(bArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static int getLastIndex(byte[] bArr) {
        return bArr.length - 1;
    }

    public static int getLastIndex(short[] sArr) {
        return sArr.length - 1;
    }

    public static int getLastIndex(int[] iArr) {
        return iArr.length - 1;
    }

    public static int getLastIndex(long[] jArr) {
        return jArr.length - 1;
    }

    public static int getLastIndex(float[] fArr) {
        return fArr.length - 1;
    }

    public static final int getLastIndex(double[] dArr) {
        return dArr.length - 1;
    }

    public static boolean contains(byte[] bArr, byte b) {
        return indexOf(bArr, b) >= 0;
    }

    public static final int getLastIndex(boolean[] zArr) {
        return zArr.length - 1;
    }

    public static boolean contains(short[] sArr, short s) {
        return indexOf(sArr, s) >= 0;
    }

    public static final List<Byte> distinct(byte[] bArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(bArr));
    }

    public static int getLastIndex(char[] cArr) {
        return cArr.length - 1;
    }

    public static final Set<Byte> intersect(byte[] bArr, Iterable<Byte> iterable) {
        Set<Byte> mutableSet = toMutableSet(bArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <T extends Comparable<? super T>> void sortDescending(T[] tArr) {
        ArraysKt___ArraysJvmKt.sortWith(tArr, ComparisonsKt__ComparisonsKt.reverseOrder());
    }

    public static final <R extends Comparable<? super R>> List<Byte> sortedBy(byte[] bArr, Function1 function1) {
        return sortedWith(bArr, (Comparator<? super Byte>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Byte> sortedByDescending(byte[] bArr, Function1 function1) {
        return sortedWith(bArr, (Comparator<? super Byte>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final Set<Byte> subtract(byte[] bArr, Iterable<Byte> iterable) {
        Set<Byte> mutableSet = toMutableSet(bArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final Set<Byte> union(byte[] bArr, Iterable<Byte> iterable) {
        Set<Byte> mutableSet = toMutableSet(bArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static boolean contains(int[] iArr, int i) {
        return indexOf(iArr, i) >= 0;
    }

    public static final List<Short> distinct(short[] sArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(sArr));
    }

    public static IntRange getIndices(byte[] bArr) {
        return new IntRange(0, getLastIndex(bArr), 1);
    }

    public static final void sortDescending(short[] sArr) {
        if (sArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(sArr);
            reverse(sArr);
        }
    }

    public static final <R extends Comparable<? super R>> List<Short> sortedBy(short[] sArr, Function1 function1) {
        return sortedWith(sArr, (Comparator<? super Short>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Short> sortedByDescending(short[] sArr, Function1 function1) {
        return sortedWith(sArr, (Comparator<? super Short>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static <T> List<T> sortedWith(T[] tArr, Comparator<? super T> comparator) {
        return ArraysKt___ArraysJvmKt.asList(sortedArrayWith(tArr, comparator));
    }

    public static boolean contains(long[] jArr, long j) {
        return indexOf(jArr, j) >= 0;
    }

    public static List<Integer> distinct(int[] iArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(iArr));
    }

    public static final Set<Short> intersect(short[] sArr, Iterable<Short> iterable) {
        Set<Short> mutableSet = toMutableSet(sArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <R extends Comparable<? super R>> List<Integer> sortedBy(int[] iArr, Function1 function1) {
        return sortedWith(iArr, (Comparator<? super Integer>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Integer> sortedByDescending(int[] iArr, Function1 function1) {
        return sortedWith(iArr, (Comparator<? super Integer>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final <T extends Comparable<? super T>> List<T> sortedDescending(T[] tArr) {
        return sortedWith(tArr, ComparisonsKt__ComparisonsKt.reverseOrder());
    }

    public static final List<Short> sortedWith(short[] sArr, Comparator<? super Short> comparator) {
        Short[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(sArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final Set<Short> subtract(short[] sArr, Iterable<Short> iterable) {
        Set<Short> mutableSet = toMutableSet(sArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final int sum(short[] sArr) {
        int i = 0;
        for (short s : sArr) {
            i += s;
        }
        return i;
    }

    public static final Set<Short> union(short[] sArr, Iterable<Short> iterable) {
        Set<Short> mutableSet = toMutableSet(sArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final boolean contains(boolean[] zArr, boolean z) {
        return indexOf(zArr, z) >= 0;
    }

    public static final List<Long> distinct(long[] jArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(jArr));
    }

    public static IntRange getIndices(short[] sArr) {
        return new IntRange(0, getLastIndex(sArr), 1);
    }

    public static <T> T getOrNull(T[] tArr, int i) {
        if (i < 0 || i >= tArr.length) {
            return null;
        }
        return tArr[i];
    }

    public static final <R extends Comparable<? super R>> List<Long> sortedBy(long[] jArr, Function1 function1) {
        return sortedWith(jArr, (Comparator<? super Long>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Long> sortedByDescending(long[] jArr, Function1 function1) {
        return sortedWith(jArr, (Comparator<? super Long>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final List<Short> sortedDescending(short[] sArr) {
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        ArraysKt___ArraysJvmKt.sort(sArrCopyOf);
        return reversed(sArrCopyOf);
    }

    public static List<Integer> sortedWith(int[] iArr, Comparator<? super Integer> comparator) {
        Integer[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(iArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static int sum(int[] iArr) {
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        return i;
    }

    public static boolean contains(char[] cArr, char c) {
        return indexOf(cArr, c) >= 0;
    }

    public static final List<Float> distinct(float[] fArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(fArr));
    }

    public static final Short getOrNull(short[] sArr, int i) {
        if (i < 0 || i >= sArr.length) {
            return null;
        }
        return Short.valueOf(sArr[i]);
    }

    public static final Set<Integer> intersect(int[] iArr, Iterable<Integer> iterable) {
        Set<Integer> mutableSet = toMutableSet(iArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final void sortDescending(int[] iArr) {
        if (iArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(iArr);
            reverse(iArr);
        }
    }

    public static final <T extends Comparable<? super T>> List<T> sorted(T[] tArr) {
        return ArraysKt___ArraysJvmKt.asList(sortedArray(tArr));
    }

    public static final byte[] sortedArray(byte[] bArr) {
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        ArraysKt___ArraysJvmKt.sort(bArrCopyOf);
        return bArrCopyOf;
    }

    public static final <R extends Comparable<? super R>> List<Float> sortedBy(float[] fArr, Function1 function1) {
        return sortedWith(fArr, (Comparator<? super Float>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Float> sortedByDescending(float[] fArr, Function1 function1) {
        return sortedWith(fArr, (Comparator<? super Float>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final List<Integer> sortedDescending(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        ArraysKt___ArraysJvmKt.sort(iArrCopyOf);
        return reversed(iArrCopyOf);
    }

    public static final List<Long> sortedWith(long[] jArr, Comparator<? super Long> comparator) {
        Long[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(jArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final Set<Integer> subtract(int[] iArr, Iterable<Integer> iterable) {
        Set<Integer> mutableSet = toMutableSet(iArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final int sum(byte[] bArr) {
        int i = 0;
        for (byte b : bArr) {
            i += b;
        }
        return i;
    }

    public static final Set<Integer> union(int[] iArr, Iterable<Integer> iterable) {
        Set<Integer> mutableSet = toMutableSet(iArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final List<Double> distinct(double[] dArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(dArr));
    }

    public static IntRange getIndices(int[] iArr) {
        return new IntRange(0, getLastIndex(iArr), 1);
    }

    public static Integer getOrNull(int[] iArr, int i) {
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    public static final List<Byte> reversed(byte[] bArr) {
        if (bArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Byte> mutableList = toMutableList(bArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final List<Short> sorted(short[] sArr) {
        Short[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(sArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final <R extends Comparable<? super R>> List<Double> sortedBy(double[] dArr, Function1 function1) {
        return sortedWith(dArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Double> sortedByDescending(double[] dArr, Function1 function1) {
        return sortedWith(dArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final List<Long> sortedDescending(long[] jArr) {
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        ArraysKt___ArraysJvmKt.sort(jArrCopyOf);
        return reversed(jArrCopyOf);
    }

    public static final List<Float> sortedWith(float[] fArr, Comparator<? super Float> comparator) {
        Float[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(fArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final float sum(float[] fArr) {
        float f = 0.0f;
        for (float f2 : fArr) {
            f += f2;
        }
        return f;
    }

    public static final List<Boolean> distinct(boolean[] zArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(zArr));
    }

    public static final <T> void forEach(T[] tArr, Function1 function1) {
        for (T t : tArr) {
            function1.invoke(t);
        }
    }

    public static final Long getOrNull(long[] jArr, int i) {
        if (i < 0 || i >= jArr.length) {
            return null;
        }
        return Long.valueOf(jArr[i]);
    }

    public static final Set<Long> intersect(long[] jArr, Iterable<Long> iterable) {
        Set<Long> mutableSet = toMutableSet(jArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <T> T randomOrNull(T[] tArr, Random random) {
        if (tArr.length == 0) {
            return null;
        }
        return tArr[random.nextInt(tArr.length)];
    }

    public static final List<Integer> sorted(int[] iArr) {
        Integer[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(iArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final short[] sortedArray(short[] sArr) {
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        ArraysKt___ArraysJvmKt.sort(sArrCopyOf);
        return sArrCopyOf;
    }

    public static final <R extends Comparable<? super R>> List<Boolean> sortedBy(boolean[] zArr, Function1 function1) {
        return sortedWith(zArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Boolean> sortedByDescending(boolean[] zArr, Function1 function1) {
        return sortedWith(zArr, new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final List<Float> sortedDescending(float[] fArr) {
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        ArraysKt___ArraysJvmKt.sort(fArrCopyOf);
        return reversed(fArrCopyOf);
    }

    public static final List<Double> sortedWith(double[] dArr, Comparator<? super Double> comparator) {
        Double[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(dArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final Set<Long> subtract(long[] jArr, Iterable<Long> iterable) {
        Set<Long> mutableSet = toMutableSet(jArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final double sum(double[] dArr) {
        double d = 0.0d;
        for (double d2 : dArr) {
            d += d2;
        }
        return d;
    }

    public static final <T, C extends Collection<? super T>> C toCollection(T[] tArr, C c) {
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    public static final Set<Long> union(long[] jArr, Iterable<Long> iterable) {
        Set<Long> mutableSet = toMutableSet(jArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final List<Character> distinct(char[] cArr) {
        return CollectionsKt___CollectionsKt.toList(toMutableSet(cArr));
    }

    public static final <T, R> R fold(T[] tArr, R r, Function2 function2) {
        for (T t : tArr) {
            r = (R) function2.invoke(r, t);
        }
        return r;
    }

    public static final void forEach(short[] sArr, Function1 function1) {
        for (short s : sArr) {
            function1.invoke(Short.valueOf(s));
        }
    }

    public static IntRange getIndices(long[] jArr) {
        return new IntRange(0, getLastIndex(jArr), 1);
    }

    public static Float getOrNull(float[] fArr, int i) {
        if (i < 0 || i >= fArr.length) {
            return null;
        }
        return Float.valueOf(fArr[i]);
    }

    public static final void sortDescending(long[] jArr) {
        if (jArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(jArr);
            reverse(jArr);
        }
    }

    public static final List<Long> sorted(long[] jArr) {
        Long[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(jArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final <R extends Comparable<? super R>> List<Character> sortedBy(char[] cArr, Function1 function1) {
        return sortedWith(cArr, (Comparator<? super Character>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <R extends Comparable<? super R>> List<Character> sortedByDescending(char[] cArr, Function1 function1) {
        return sortedWith(cArr, (Comparator<? super Character>) new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final List<Double> sortedDescending(double[] dArr) {
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        ArraysKt___ArraysJvmKt.sort(dArrCopyOf);
        return reversed(dArrCopyOf);
    }

    public static final List<Boolean> sortedWith(boolean[] zArr, Comparator<? super Boolean> comparator) {
        Boolean[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(zArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final Iterable<IndexedValue> withIndex(byte[] bArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(6);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = bArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final <R> R fold(short[] sArr, R r, Function2 function2) {
        for (short s : sArr) {
            r = (R) function2.invoke(r, Short.valueOf(s));
        }
        return r;
    }

    public static final void forEach(int[] iArr, Function1 function1) {
        for (int i : iArr) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public static final Double getOrNull(double[] dArr, int i) {
        if (i < 0 || i >= dArr.length) {
            return null;
        }
        return Double.valueOf(dArr[i]);
    }

    public static final Set<Float> intersect(float[] fArr, Iterable<Float> iterable) {
        Set<Float> mutableSet = toMutableSet(fArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final byte random(byte[] bArr, Random random) {
        if (bArr.length != 0) {
            return bArr[random.nextInt(bArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (byte) 0;
    }

    public static final Short randomOrNull(short[] sArr, Random random) {
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[random.nextInt(sArr.length)]);
    }

    public static final List<Short> reversed(short[] sArr) {
        if (sArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Short> mutableList = toMutableList(sArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final List<Float> sorted(float[] fArr) {
        Float[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(fArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static int[] sortedArray(int[] iArr) {
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        ArraysKt___ArraysJvmKt.sort(iArrCopyOf);
        return iArrCopyOf;
    }

    public static final byte[] sortedArrayDescending(byte[] bArr) {
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        sortDescending(bArrCopyOf);
        return bArrCopyOf;
    }

    public static final List<Character> sortedDescending(char[] cArr) {
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        ArraysKt___ArraysJvmKt.sort(cArrCopyOf);
        return reversed(cArrCopyOf);
    }

    public static final List<Character> sortedWith(char[] cArr, Comparator<? super Character> comparator) {
        Character[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(cArr);
        ArraysKt___ArraysJvmKt.sortWith(typedArray, comparator);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final Set<Float> subtract(float[] fArr, Iterable<Float> iterable) {
        Set<Float> mutableSet = toMutableSet(fArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <C extends Collection<? super Short>> C toCollection(short[] sArr, C c) {
        for (short s : sArr) {
            c.add(Short.valueOf(s));
        }
        return c;
    }

    public static final Set<Float> union(float[] fArr, Iterable<Float> iterable) {
        Set<Float> mutableSet = toMutableSet(fArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final Iterable<IndexedValue> withIndex(short[] sArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(2);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = sArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final <R> R fold(int[] iArr, R r, Function2 function2) {
        for (int i : iArr) {
            r = (R) function2.invoke(r, Integer.valueOf(i));
        }
        return r;
    }

    public static final void forEach(long[] jArr, Function1 function1) {
        for (long j : jArr) {
            function1.invoke(Long.valueOf(j));
        }
    }

    public static final IntRange getIndices(float[] fArr) {
        return new IntRange(0, getLastIndex(fArr), 1);
    }

    public static final Boolean getOrNull(boolean[] zArr, int i) {
        if (i < 0 || i >= zArr.length) {
            return null;
        }
        return Boolean.valueOf(zArr[i]);
    }

    public static final List<Double> sorted(double[] dArr) {
        Double[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(dArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static <T> Iterable<IndexedValue> withIndex(T[] tArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(7);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = tArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final Sequence asSequence(byte[] bArr) {
        if (bArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(1);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = bArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    public static final <R> R fold(long[] jArr, R r, Function2 function2) {
        for (long j : jArr) {
            r = (R) function2.invoke(r, Long.valueOf(j));
        }
        return r;
    }

    public static final <T, R> R foldRight(T[] tArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(tArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(tArr[lastIndex], r);
        }
        return r;
    }

    public static final void forEach(float[] fArr, Function1 function1) {
        for (float f : fArr) {
            function1.invoke(Float.valueOf(f));
        }
    }

    public static final Character getOrNull(char[] cArr, int i) {
        if (i < 0 || i >= cArr.length) {
            return null;
        }
        return Character.valueOf(cArr[i]);
    }

    public static final Set<Double> intersect(double[] dArr, Iterable<Double> iterable) {
        Set<Double> mutableSet = toMutableSet(dArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <T, R, C extends Collection<? super R>> C mapTo(T[] tArr, C c, Function1 function1) {
        for (T t : tArr) {
            c.add(function1.invoke(t));
        }
        return c;
    }

    public static final Integer randomOrNull(int[] iArr, Random random) {
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[random.nextInt(iArr.length)]);
    }

    public static final void sortDescending(float[] fArr) {
        if (fArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(fArr);
            reverse(fArr);
        }
    }

    public static final List<Character> sorted(char[] cArr) {
        Character[] typedArray = ArraysKt___ArraysJvmKt.toTypedArray(cArr);
        ArraysKt___ArraysJvmKt.sort(typedArray);
        return ArraysKt___ArraysJvmKt.asList(typedArray);
    }

    public static final long[] sortedArray(long[] jArr) {
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        ArraysKt___ArraysJvmKt.sort(jArrCopyOf);
        return jArrCopyOf;
    }

    public static final short[] sortedArrayDescending(short[] sArr) {
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        sortDescending(sArrCopyOf);
        return sArrCopyOf;
    }

    public static final Set<Double> subtract(double[] dArr, Iterable<Double> iterable) {
        Set<Double> mutableSet = toMutableSet(dArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <C extends Collection<? super Integer>> C toCollection(int[] iArr, C c) {
        for (int i : iArr) {
            c.add(Integer.valueOf(i));
        }
        return c;
    }

    public static final Set<Double> union(double[] dArr, Iterable<Double> iterable) {
        Set<Double> mutableSet = toMutableSet(dArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final Iterable<IndexedValue> withIndex(long[] jArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(5);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = jArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final <R> R fold(float[] fArr, R r, Function2 function2) {
        for (float f : fArr) {
            r = (R) function2.invoke(r, Float.valueOf(f));
        }
        return r;
    }

    public static final void forEach(double[] dArr, Function1 function1) {
        for (double d : dArr) {
            function1.invoke(Double.valueOf(d));
        }
    }

    public static final IntRange getIndices(double[] dArr) {
        return new IntRange(0, getLastIndex(dArr), 1);
    }

    public static final short random(short[] sArr, Random random) {
        if (sArr.length != 0) {
            return sArr[random.nextInt(sArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (short) 0;
    }

    public static final List<Integer> reversed(int[] iArr) {
        if (iArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Integer> mutableList = toMutableList(iArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final HashSet<Byte> toHashSet(byte[] bArr) {
        return (HashSet) toCollection(bArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(bArr.length)));
    }

    public static final Set<Byte> toMutableSet(byte[] bArr) {
        return (Set) toCollection(bArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(bArr.length)));
    }

    public static Iterable<IndexedValue> withIndex(float[] fArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(3);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = fArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final Iterable<Byte> asIterable(byte[] bArr) {
        if (bArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(1);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = bArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    public static final <T, R, C extends Collection<? super R>> C flatMapTo(T[] tArr, C c, Function1 function1) {
        for (T t : tArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(t));
        }
        return c;
    }

    public static final <R> R fold(double[] dArr, R r, Function2 function2) {
        for (double d : dArr) {
            r = (R) function2.invoke(r, Double.valueOf(d));
        }
        return r;
    }

    public static final <R> R foldRight(short[] sArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(sArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Short.valueOf(sArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEach(boolean[] zArr, Function1 function1) {
        for (boolean z : zArr) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    public static final Set<Boolean> intersect(boolean[] zArr, Iterable<Boolean> iterable) {
        Set<Boolean> mutableSet = toMutableSet(zArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final String joinToString(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <R, C extends Collection<? super R>> C mapTo(short[] sArr, C c, Function1 function1) {
        for (short s : sArr) {
            c.add(function1.invoke(Short.valueOf(s)));
        }
        return c;
    }

    public static final Long randomOrNull(long[] jArr, Random random) {
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[random.nextInt(jArr.length)]);
    }

    public static final float[] sortedArray(float[] fArr) {
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        ArraysKt___ArraysJvmKt.sort(fArrCopyOf);
        return fArrCopyOf;
    }

    public static final int[] sortedArrayDescending(int[] iArr) {
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        sortDescending(iArrCopyOf);
        return iArrCopyOf;
    }

    public static final Set<Boolean> subtract(boolean[] zArr, Iterable<Boolean> iterable) {
        Set<Boolean> mutableSet = toMutableSet(zArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <C extends Collection<? super Long>> C toCollection(long[] jArr, C c) {
        for (long j : jArr) {
            c.add(Long.valueOf(j));
        }
        return c;
    }

    public static final HashSet<Short> toHashSet(short[] sArr) {
        return (HashSet) toCollection(sArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(sArr.length)));
    }

    public static <T> List<T> toMutableList(T[] tArr) {
        return new ArrayList(CollectionsKt__CollectionsKt.asCollection(tArr, false));
    }

    public static final Set<Short> toMutableSet(short[] sArr) {
        return (Set) toCollection(sArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(sArr.length)));
    }

    public static final Set<Boolean> union(boolean[] zArr, Iterable<Boolean> iterable) {
        Set<Boolean> mutableSet = toMutableSet(zArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final Iterable<IndexedValue> withIndex(double[] dArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(1);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = dArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final double average(short[] sArr) {
        double d = 0.0d;
        int i = 0;
        for (short s : sArr) {
            d += s;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static final <R> R fold(boolean[] zArr, R r, Function2 function2) {
        for (boolean z : zArr) {
            r = (R) function2.invoke(r, Boolean.valueOf(z));
        }
        return r;
    }

    public static final <T, R> R foldRightIndexed(T[] tArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(tArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), tArr[lastIndex], r);
        }
        return r;
    }

    public static final void forEach(char[] cArr, Function1 function1) {
        for (char c : cArr) {
            function1.invoke(Character.valueOf(c));
        }
    }

    public static final IntRange getIndices(boolean[] zArr) {
        return new IntRange(0, getLastIndex(zArr), 1);
    }

    public static final String joinToString(short[] sArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(sArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final void shuffle(byte[] bArr) {
        shuffle(bArr, (Random) Random.Default);
    }

    public static final void sortDescending(double[] dArr) {
        if (dArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(dArr);
            reverse(dArr);
        }
    }

    public static HashSet<Integer> toHashSet(int[] iArr) {
        return (HashSet) toCollection(iArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(iArr.length)));
    }

    public static final Set<Integer> toMutableSet(int[] iArr) {
        return (Set) toCollection(iArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(iArr.length)));
    }

    public static final Iterable<IndexedValue> withIndex(boolean[] zArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(4);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = zArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final double average(int[] iArr) {
        double d = 0.0d;
        int i = 0;
        for (int i2 : iArr) {
            d += i2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static final List<Byte> drop(byte[] bArr, int i) {
        if (i >= 0) {
            int length = bArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(bArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Byte> dropLast(byte[] bArr, int i) {
        if (i >= 0) {
            int length = bArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(bArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <R> R fold(char[] cArr, R r, Function2 function2) {
        for (char c : cArr) {
            r = (R) function2.invoke(r, Character.valueOf(c));
        }
        return r;
    }

    public static final <R> R foldRight(int[] iArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(iArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Integer.valueOf(iArr[lastIndex]), r);
        }
        return r;
    }

    public static final <T> void forEachIndexed(T[] tArr, Function2 function2) {
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), tArr[i]);
            i++;
            i2++;
        }
    }

    public static final Set<Character> intersect(char[] cArr, Iterable<Character> iterable) {
        Set<Character> mutableSet = toMutableSet(cArr);
        CollectionsKt__MutableCollectionsKt.retainAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final String joinToString(int[] iArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(iArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <R, C extends Collection<? super R>> C mapTo(int[] iArr, C c, Function1 function1) {
        for (int i : iArr) {
            c.add(function1.invoke(Integer.valueOf(i)));
        }
        return c;
    }

    public static final int random(int[] iArr, Random random) {
        if (iArr.length != 0) {
            return iArr[random.nextInt(iArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0;
    }

    public static final Float randomOrNull(float[] fArr, Random random) {
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[random.nextInt(fArr.length)]);
    }

    public static final List<Long> reversed(long[] jArr) {
        if (jArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Long> mutableList = toMutableList(jArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final void shuffle(short[] sArr) {
        shuffle(sArr, (Random) Random.Default);
    }

    public static final double[] sortedArray(double[] dArr) {
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        ArraysKt___ArraysJvmKt.sort(dArrCopyOf);
        return dArrCopyOf;
    }

    public static final long[] sortedArrayDescending(long[] jArr) {
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        sortDescending(jArrCopyOf);
        return jArrCopyOf;
    }

    public static final Set<Character> subtract(char[] cArr, Iterable<Character> iterable) {
        Set<Character> mutableSet = toMutableSet(cArr);
        CollectionsKt__MutableCollectionsKt.removeAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final <C extends Collection<? super Float>> C toCollection(float[] fArr, C c) {
        for (float f : fArr) {
            c.add(Float.valueOf(f));
        }
        return c;
    }

    public static final HashSet<Long> toHashSet(long[] jArr) {
        return (HashSet) toCollection(jArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(jArr.length)));
    }

    public static final Set<Long> toMutableSet(long[] jArr) {
        return (Set) toCollection(jArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(jArr.length)));
    }

    public static final Set<Character> union(char[] cArr, Iterable<Character> iterable) {
        Set<Character> mutableSet = toMutableSet(cArr);
        CollectionsKt__MutableCollectionsKt.addAll(mutableSet, iterable);
        return mutableSet;
    }

    public static final Iterable<IndexedValue> withIndex(char[] cArr) {
        ArraysKt___ArraysKt$$ExternalSyntheticLambda2 arraysKt___ArraysKt$$ExternalSyntheticLambda2 = new ArraysKt___ArraysKt$$ExternalSyntheticLambda2(0);
        arraysKt___ArraysKt$$ExternalSyntheticLambda2.f$0 = cArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(arraysKt___ArraysKt$$ExternalSyntheticLambda2);
    }

    public static final Sequence asSequence(short[] sArr) {
        if (sArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(2);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = sArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    public static final double average(long[] jArr) {
        double d = 0.0d;
        int i = 0;
        for (long j : jArr) {
            d += j;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(short[] sArr, C c, Function1 function1) {
        for (short s : sArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Short.valueOf(s)));
        }
        return c;
    }

    public static final <T, R> R foldIndexed(T[] tArr, R r, Function3 function3) {
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, tArr[i]);
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRightIndexed(short[] sArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(sArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Short.valueOf(sArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(short[] sArr, Function2 function2) {
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Short.valueOf(sArr[i]));
            i++;
            i2++;
        }
    }

    public static final IntRange getIndices(char[] cArr) {
        return new IntRange(0, getLastIndex(cArr), 1);
    }

    public static final String joinToString(long[] jArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(jArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final void shuffle(int[] iArr) {
        shuffle(iArr, (Random) Random.Default);
    }

    @Deprecated
    public static final <T> int sumBy(T[] tArr, Function1 function1) {
        int iIntValue = 0;
        for (T t : tArr) {
            iIntValue += ((Number) function1.invoke(t)).intValue();
        }
        return iIntValue;
    }

    public static final HashSet<Float> toHashSet(float[] fArr) {
        return (HashSet) toCollection(fArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(fArr.length)));
    }

    public static final List<Short> toMutableList(short[] sArr) {
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s : sArr) {
            arrayList.add(Short.valueOf(s));
        }
        return arrayList;
    }

    public static final Set<Float> toMutableSet(float[] fArr) {
        return (Set) toCollection(fArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(fArr.length)));
    }

    public static final double average(float[] fArr) {
        double d = 0.0d;
        int i = 0;
        for (float f : fArr) {
            d += f;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static final <R> R foldIndexed(short[] sArr, R r, Function3 function3) {
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Short.valueOf(sArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(long[] jArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(jArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Long.valueOf(jArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(int[] iArr, Function2 function2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Integer.valueOf(iArr[i]));
            i++;
            i2++;
        }
    }

    public static final String joinToString(float[] fArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(fArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <T, R> List<R> map(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(tArr.length);
        for (T t : tArr) {
            arrayList.add(function1.invoke(t));
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(long[] jArr, C c, Function1 function1) {
        for (long j : jArr) {
            c.add(function1.invoke(Long.valueOf(j)));
        }
        return c;
    }

    public static final Double randomOrNull(double[] dArr, Random random) {
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[random.nextInt(dArr.length)]);
    }

    public static final void shuffle(long[] jArr) {
        shuffle(jArr, (Random) Random.Default);
    }

    public static final void sortDescending(char[] cArr) {
        if (cArr.length > 1) {
            ArraysKt___ArraysJvmKt.sort(cArr);
            reverse(cArr);
        }
    }

    public static final char[] sortedArray(char[] cArr) {
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        ArraysKt___ArraysJvmKt.sort(cArrCopyOf);
        return cArrCopyOf;
    }

    public static final float[] sortedArrayDescending(float[] fArr) {
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        sortDescending(fArrCopyOf);
        return fArrCopyOf;
    }

    @Deprecated
    public static final <T> double sumByDouble(T[] tArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (T t : tArr) {
            dDoubleValue += ((Number) function1.invoke(t)).doubleValue();
        }
        return dDoubleValue;
    }

    public static final <C extends Collection<? super Double>> C toCollection(double[] dArr, C c) {
        for (double d : dArr) {
            c.add(Double.valueOf(d));
        }
        return c;
    }

    public static final HashSet<Double> toHashSet(double[] dArr) {
        return (HashSet) toCollection(dArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(dArr.length)));
    }

    public static final Set<Double> toMutableSet(double[] dArr) {
        return (Set) toCollection(dArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(dArr.length)));
    }

    public static final Iterable<Short> asIterable(short[] sArr) {
        if (sArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(2);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = sArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    public static final double average(double[] dArr) {
        double d = 0.0d;
        int i = 0;
        for (double d2 : dArr) {
            d += d2;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / i;
    }

    public static final <T, R> List<R> flatMap(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(t));
        }
        return arrayList;
    }

    public static final <R> R foldIndexed(int[] iArr, R r, Function3 function3) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Integer.valueOf(iArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRightIndexed(int[] iArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(iArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Integer.valueOf(iArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(long[] jArr, Function2 function2) {
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Long.valueOf(jArr[i]));
            i++;
            i2++;
        }
    }

    public static final <T> int indexOfFirst(T[] tArr, Function1 function1) {
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(tArr[i])).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final String joinToString(double[] dArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(dArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <T> T random(T[] tArr, Random random) {
        if (tArr.length != 0) {
            return tArr[random.nextInt(tArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return null;
    }

    public static final List<Float> reversed(float[] fArr) {
        if (fArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Float> mutableList = toMutableList(fArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final byte[] reversedArray(byte[] bArr) {
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        int lastIndex = getLastIndex(bArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                bArr2[lastIndex - i] = bArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return bArr2;
    }

    public static final void shuffle(float[] fArr) {
        shuffle(fArr, (Random) Random.Default);
    }

    @Deprecated
    public static final int sumBy(short[] sArr, Function1 function1) {
        int iIntValue = 0;
        for (short s : sArr) {
            iIntValue += ((Number) function1.invoke(Short.valueOf(s))).intValue();
        }
        return iIntValue;
    }

    public static final HashSet<Boolean> toHashSet(boolean[] zArr) {
        return (HashSet) toCollection(zArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(zArr.length)));
    }

    public static <T> List<T> toList(T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(tArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(tArr[0]);
    }

    public static List<Integer> toMutableList(int[] iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static final Set<Boolean> toMutableSet(boolean[] zArr) {
        return (Set) toCollection(zArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(zArr.length)));
    }

    public static final <T> boolean all(T[] tArr, Function1 function1) {
        for (T t : tArr) {
            if (!((Boolean) function1.invoke(t)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(byte[] bArr) {
        return !(bArr.length == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Byte>> M associateByTo(byte[] bArr, M m, Function1 function1) {
        for (byte b : bArr) {
            m.put(function1.invoke(Byte.valueOf(b)), Byte.valueOf(b));
        }
        return m;
    }

    public static final <T> int count(T[] tArr, Function1 function1) {
        int i = 0;
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final List<Short> drop(short[] sArr, int i) {
        if (i >= 0) {
            int length = sArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(sArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Short> dropLast(short[] sArr, int i) {
        if (i >= 0) {
            int length = sArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(sArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(int[] iArr, C c, Function1 function1) {
        for (int i : iArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Integer.valueOf(i)));
        }
        return c;
    }

    public static final <R> R foldIndexed(long[] jArr, R r, Function3 function3) {
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Long.valueOf(jArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(float[] fArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(fArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Float.valueOf(fArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(float[] fArr, Function2 function2) {
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Float.valueOf(fArr[i]));
            i++;
            i2++;
        }
    }

    public static final String joinToString(boolean[] zArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(zArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <T, R, C extends Collection<? super R>> C mapIndexedTo(T[] tArr, C c, Function2 function2) {
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(float[] fArr, C c, Function1 function1) {
        for (float f : fArr) {
            c.add(function1.invoke(Float.valueOf(f)));
        }
        return c;
    }

    public static final boolean none(byte[] bArr) {
        return bArr.length == 0;
    }

    public static final Boolean randomOrNull(boolean[] zArr, Random random) {
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[random.nextInt(zArr.length)]);
    }

    public static final void shuffle(double[] dArr) {
        shuffle(dArr, Random.Default);
    }

    public static final double[] sortedArrayDescending(double[] dArr) {
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        sortDescending(dArrCopyOf);
        return dArrCopyOf;
    }

    @Deprecated
    public static final double sumByDouble(short[] sArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (short s : sArr) {
            dDoubleValue += ((Number) function1.invoke(Short.valueOf(s))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final <C extends Collection<? super Boolean>> C toCollection(boolean[] zArr, C c) {
        for (boolean z : zArr) {
            c.add(Boolean.valueOf(z));
        }
        return c;
    }

    public static <T> HashSet<T> toHashSet(T[] tArr) {
        return (HashSet) toCollection(tArr, new HashSet(MapsKt__MapsJVMKt.mapCapacity(tArr.length)));
    }

    public static <T> Set<T> toMutableSet(T[] tArr) {
        return (Set) toCollection(tArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(tArr.length)));
    }

    public static final boolean all(short[] sArr, Function1 function1) {
        for (short s : sArr) {
            if (!((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(short[] sArr) {
        return !(sArr.length == 0);
    }

    public static final int count(short[] sArr, Function1 function1) {
        int i = 0;
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final <R> R foldIndexed(float[] fArr, R r, Function3 function3) {
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Float.valueOf(fArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRightIndexed(long[] jArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(jArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Long.valueOf(jArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(double[] dArr, Function2 function2) {
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Double.valueOf(dArr[i]));
            i++;
            i2++;
        }
    }

    public static final int indexOfFirst(short[] sArr, Function1 function1) {
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Short.valueOf(sArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final String joinToString(char[] cArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(cArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <R> List<R> map(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s : sArr) {
            arrayList.add(function1.invoke(Short.valueOf(s)));
        }
        return arrayList;
    }

    public static final boolean none(short[] sArr) {
        return sArr.length == 0;
    }

    public static final void shuffle(boolean[] zArr) {
        shuffle(zArr, Random.Default);
    }

    public static final <T extends Comparable<? super T>> void sortDescending(T[] tArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sortWith(tArr, ComparisonsKt__ComparisonsKt.reverseOrder(), i, i2);
    }

    @Deprecated
    public static final int sumBy(int[] iArr, Function1 function1) {
        int iIntValue = 0;
        for (int i : iArr) {
            iIntValue += ((Number) function1.invoke(Integer.valueOf(i))).intValue();
        }
        return iIntValue;
    }

    public static final List<Long> toMutableList(long[] jArr) {
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static final boolean all(int[] iArr, Function1 function1) {
        for (int i : iArr) {
            if (!((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(int[] iArr) {
        return !(iArr.length == 0);
    }

    public static Sequence asSequence(int[] iArr) {
        if (iArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(3);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = iArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Short>> M associateByTo(short[] sArr, M m, Function1 function1) {
        for (short s : sArr) {
            m.put(function1.invoke(Short.valueOf(s)), Short.valueOf(s));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateTo(T[] tArr, M m, Function1 function1) {
        for (T t : tArr) {
            Pair pair = (Pair) function1.invoke(t);
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final int count(int[] iArr, Function1 function1) {
        int i = 0;
        for (int i2 : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final <R> R foldIndexed(double[] dArr, R r, Function3 function3) {
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Double.valueOf(dArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(double[] dArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(dArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Double.valueOf(dArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(boolean[] zArr, Function2 function2) {
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Boolean.valueOf(zArr[i]));
            i++;
            i2++;
        }
    }

    public static int indexOf(byte[] bArr, byte b) {
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(short[] sArr, C c, Function2 function2) {
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Short.valueOf(sArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(double[] dArr, C c, Function1 function1) {
        for (double d : dArr) {
            c.add(function1.invoke(Double.valueOf(d)));
        }
        return c;
    }

    public static final boolean none(int[] iArr) {
        return iArr.length == 0;
    }

    public static final float random(float[] fArr, Random random) {
        if (fArr.length != 0) {
            return fArr[random.nextInt(fArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0.0f;
    }

    public static final Character randomOrNull(char[] cArr, Random random) {
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[random.nextInt(cArr.length)]);
    }

    public static final List<Double> reversed(double[] dArr) {
        if (dArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Double> mutableList = toMutableList(dArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final void shuffle(char[] cArr) {
        shuffle(cArr, (Random) Random.Default);
    }

    public static final void sortDescending(byte[] bArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(bArr, i, i2);
        reverse(bArr, i, i2);
    }

    public static final char[] sortedArrayDescending(char[] cArr) {
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        sortDescending(cArrCopyOf);
        return cArrCopyOf;
    }

    @Deprecated
    public static final double sumByDouble(int[] iArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (int i : iArr) {
            dDoubleValue += ((Number) function1.invoke(Integer.valueOf(i))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final <C extends Collection<? super Character>> C toCollection(char[] cArr, C c) {
        for (char c2 : cArr) {
            c.add(Character.valueOf(c2));
        }
        return c;
    }

    public static final boolean all(long[] jArr, Function1 function1) {
        for (long j : jArr) {
            if (!((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(long[] jArr) {
        return !(jArr.length == 0);
    }

    public static final int count(long[] jArr, Function1 function1) {
        int i = 0;
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final Byte firstOrNull(byte[] bArr) {
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[0]);
    }

    public static final <R> List<R> flatMap(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Short.valueOf(s)));
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(long[] jArr, C c, Function1 function1) {
        for (long j : jArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Long.valueOf(j)));
        }
        return c;
    }

    public static final <R> R foldIndexed(boolean[] zArr, R r, Function3 function3) {
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Boolean.valueOf(zArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRightIndexed(float[] fArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(fArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Float.valueOf(fArr[lastIndex]), r);
        }
        return r;
    }

    public static final void forEachIndexed(char[] cArr, Function2 function2) {
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            function2.invoke(Integer.valueOf(i2), Character.valueOf(cArr[i]));
            i++;
            i2++;
        }
    }

    public static final int indexOfFirst(int[] iArr, Function1 function1) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Integer.valueOf(iArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final <T> int indexOfLast(T[] tArr, Function1 function1) {
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(tArr[length])).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final boolean none(long[] jArr) {
        return jArr.length == 0;
    }

    public static final short[] reversedArray(short[] sArr) {
        if (sArr.length == 0) {
            return sArr;
        }
        short[] sArr2 = new short[sArr.length];
        int lastIndex = getLastIndex(sArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                sArr2[lastIndex - i] = sArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return sArr2;
    }

    public static final <T> void shuffle(T[] tArr) {
        shuffle(tArr, Random.Default);
    }

    @Deprecated
    public static final int sumBy(long[] jArr, Function1 function1) {
        int iIntValue = 0;
        for (long j : jArr) {
            iIntValue += ((Number) function1.invoke(Long.valueOf(j))).intValue();
        }
        return iIntValue;
    }

    public static final List<Short> toList(short[] sArr) {
        int length = sArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(sArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Short.valueOf(sArr[0]));
    }

    public static final List<Float> toMutableList(float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static final boolean all(float[] fArr, Function1 function1) {
        for (float f : fArr) {
            if (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(float[] fArr) {
        return !(fArr.length == 0);
    }

    public static Iterable<Integer> asIterable(int[] iArr) {
        if (iArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(3);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = iArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Integer>> M associateByTo(int[] iArr, M m, Function1 function1) {
        for (int i : iArr) {
            m.put(function1.invoke(Integer.valueOf(i)), Integer.valueOf(i));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(short[] sArr, M m, Function1 function1) {
        for (short s : sArr) {
            Pair pair = (Pair) function1.invoke(Short.valueOf(s));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final int count(float[] fArr, Function1 function1) {
        int i = 0;
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final List<Integer> drop(int[] iArr, int i) {
        if (i >= 0) {
            int length = iArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(iArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Integer> dropLast(int[] iArr, int i) {
        if (i >= 0) {
            int length = iArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(iArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <T, C extends Collection<? super T>> C filterNotTo(T[] tArr, C c, Function1 function1) {
        for (T t : tArr) {
            if (!((Boolean) function1.invoke(t)).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    public static final <T, C extends Collection<? super T>> C filterTo(T[] tArr, C c, Function1 function1) {
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    public static final Short firstOrNull(short[] sArr) {
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[0]);
    }

    public static final <R> R foldIndexed(char[] cArr, R r, Function3 function3) {
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Character.valueOf(cArr[i]));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(boolean[] zArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(zArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Boolean.valueOf(zArr[lastIndex]), r);
        }
        return r;
    }

    public static int indexOf(short[] sArr, short s) {
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final <R> List<R> map(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(function1.invoke(Integer.valueOf(i)));
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(int[] iArr, C c, Function2 function2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Integer.valueOf(iArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(boolean[] zArr, C c, Function1 function1) {
        for (boolean z : zArr) {
            c.add(function1.invoke(Boolean.valueOf(z)));
        }
        return c;
    }

    public static final boolean none(float[] fArr) {
        return fArr.length == 0;
    }

    public static final void shuffle(byte[] bArr, Random random) {
        for (int lastIndex = getLastIndex(bArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            byte b = bArr[lastIndex];
            bArr[lastIndex] = bArr[iNextInt];
            bArr[iNextInt] = b;
        }
    }

    public static final void sortDescending(short[] sArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(sArr, i, i2);
        reverse(sArr, i, i2);
    }

    @Deprecated
    public static final double sumByDouble(long[] jArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (long j : jArr) {
            dDoubleValue += ((Number) function1.invoke(Long.valueOf(j))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final boolean all(double[] dArr, Function1 function1) {
        for (double d : dArr) {
            if (!((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(double[] dArr) {
        return !(dArr.length == 0);
    }

    public static final int count(double[] dArr, Function1 function1) {
        int i = 0;
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final <C extends Collection<? super Short>> C filterNotTo(short[] sArr, C c, Function1 function1) {
        for (short s : sArr) {
            if (!((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                c.add(Short.valueOf(s));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Short>> C filterTo(short[] sArr, C c, Function1 function1) {
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                c.add(Short.valueOf(s));
            }
        }
        return c;
    }

    public static final byte first(byte[] bArr) {
        if (bArr.length != 0) {
            return bArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (byte) 0;
    }

    public static final Integer firstOrNull(int[] iArr) {
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    public static final <R> R foldRightIndexed(double[] dArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(dArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Double.valueOf(dArr[lastIndex]), r);
        }
        return r;
    }

    public static final int indexOfFirst(long[] jArr, Function1 function1) {
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Long.valueOf(jArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(short[] sArr, Function1 function1) {
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Short.valueOf(sArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final boolean none(double[] dArr) {
        return dArr.length == 0;
    }

    public static final double random(double[] dArr, Random random) {
        if (dArr.length != 0) {
            return dArr[random.nextInt(dArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0.0d;
    }

    public static void reverse(byte[] bArr) {
        int length = (bArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(bArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            byte b = bArr[i];
            bArr[i] = bArr[lastIndex];
            bArr[lastIndex] = b;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final List<Boolean> reversed(boolean[] zArr) {
        if (zArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Boolean> mutableList = toMutableList(zArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    @Deprecated
    public static final int sumBy(float[] fArr, Function1 function1) {
        int iIntValue = 0;
        for (float f : fArr) {
            iIntValue += ((Number) function1.invoke(Float.valueOf(f))).intValue();
        }
        return iIntValue;
    }

    public static final List<Double> toMutableList(double[] dArr) {
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static final boolean all(boolean[] zArr, Function1 function1) {
        for (boolean z : zArr) {
            if (!((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(boolean[] zArr) {
        return !(zArr.length == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Long>> M associateByTo(long[] jArr, M m, Function1 function1) {
        for (long j : jArr) {
            m.put(function1.invoke(Long.valueOf(j)), Long.valueOf(j));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(int[] iArr, M m, Function1 function1) {
        for (int i : iArr) {
            Pair pair = (Pair) function1.invoke(Integer.valueOf(i));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final int count(boolean[] zArr, Function1 function1) {
        int i = 0;
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final <C extends Collection<? super Integer>> C filterNotTo(int[] iArr, C c, Function1 function1) {
        for (int i : iArr) {
            if (!((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                c.add(Integer.valueOf(i));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Integer>> C filterTo(int[] iArr, C c, Function1 function1) {
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                c.add(Integer.valueOf(i));
            }
        }
        return c;
    }

    public static final Long firstOrNull(long[] jArr) {
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[0]);
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(float[] fArr, C c, Function1 function1) {
        for (float f : fArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Float.valueOf(f)));
        }
        return c;
    }

    public static final <R> R foldRight(char[] cArr, R r, Function2 function2) {
        for (int lastIndex = getLastIndex(cArr); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Character.valueOf(cArr[lastIndex]), r);
        }
        return r;
    }

    public static int indexOf(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final <T, R> List<R> mapIndexed(T[] tArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(tArr.length);
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), tArr[i]));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(long[] jArr, C c, Function2 function2) {
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Long.valueOf(jArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(char[] cArr, C c, Function1 function1) {
        for (char c2 : cArr) {
            c.add(function1.invoke(Character.valueOf(c2)));
        }
        return c;
    }

    public static final boolean none(boolean[] zArr) {
        return zArr.length == 0;
    }

    public static final void sortDescending(int[] iArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(iArr, i, i2);
        reverse(iArr, i, i2);
    }

    @Deprecated
    public static final double sumByDouble(float[] fArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (float f : fArr) {
            dDoubleValue += ((Number) function1.invoke(Float.valueOf(f))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final boolean all(char[] cArr, Function1 function1) {
        for (char c : cArr) {
            if (!((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(char[] cArr) {
        return !(cArr.length == 0);
    }

    public static final Sequence asSequence(long[] jArr) {
        if (jArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(4);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = jArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    public static final int count(char[] cArr, Function1 function1) {
        int i = 0;
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final <C extends Collection<? super Long>> C filterNotTo(long[] jArr, C c, Function1 function1) {
        for (long j : jArr) {
            if (!((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                c.add(Long.valueOf(j));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Long>> C filterTo(long[] jArr, C c, Function1 function1) {
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                c.add(Long.valueOf(j));
            }
        }
        return c;
    }

    public static Float firstOrNull(float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    public static final <R> List<R> flatMap(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Integer.valueOf(i)));
        }
        return arrayList;
    }

    public static final <R> R foldRightIndexed(boolean[] zArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(zArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Boolean.valueOf(zArr[lastIndex]), r);
        }
        return r;
    }

    public static final int indexOfFirst(float[] fArr, Function1 function1) {
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Float.valueOf(fArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(int[] iArr, Function1 function1) {
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Integer.valueOf(iArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final <R> List<R> map(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(function1.invoke(Long.valueOf(j)));
        }
        return arrayList;
    }

    public static final boolean none(char[] cArr) {
        return cArr.length == 0;
    }

    public static final int[] reversedArray(int[] iArr) {
        if (iArr.length == 0) {
            return iArr;
        }
        int[] iArr2 = new int[iArr.length];
        int lastIndex = getLastIndex(iArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                iArr2[lastIndex - i] = iArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return iArr2;
    }

    @Deprecated
    public static final int sumBy(double[] dArr, Function1 function1) {
        int iIntValue = 0;
        for (double d : dArr) {
            iIntValue += ((Number) function1.invoke(Double.valueOf(d))).intValue();
        }
        return iIntValue;
    }

    public static List<Integer> toList(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(iArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(iArr[0]));
    }

    public static final List<Boolean> toMutableList(boolean[] zArr) {
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static final <T> boolean any(T[] tArr, Function1 function1) {
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Float>> M associateByTo(float[] fArr, M m, Function1 function1) {
        for (float f : fArr) {
            m.put(function1.invoke(Float.valueOf(f)), Float.valueOf(f));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(long[] jArr, M m, Function1 function1) {
        for (long j : jArr) {
            Pair pair = (Pair) function1.invoke(Long.valueOf(j));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final List<Long> drop(long[] jArr, int i) {
        if (i >= 0) {
            int length = jArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(jArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Long> dropLast(long[] jArr, int i) {
        if (i >= 0) {
            int length = jArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(jArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <C extends Collection<? super Float>> C filterNotTo(float[] fArr, C c, Function1 function1) {
        for (float f : fArr) {
            if (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                c.add(Float.valueOf(f));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Float>> C filterTo(float[] fArr, C c, Function1 function1) {
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                c.add(Float.valueOf(f));
            }
        }
        return c;
    }

    public static final short first(short[] sArr) {
        if (sArr.length != 0) {
            return sArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (short) 0;
    }

    public static final Double firstOrNull(double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[0]);
    }

    public static int indexOf(long[] jArr, long j) {
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final Byte lastOrNull(byte[] bArr) {
        if (bArr.length == 0) {
            return null;
        }
        return Byte.valueOf(bArr[bArr.length - 1]);
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(float[] fArr, C c, Function2 function2) {
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Float.valueOf(fArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final <T> boolean none(T[] tArr, Function1 function1) {
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean random(boolean[] zArr, Random random) {
        if (zArr.length != 0) {
            return zArr[random.nextInt(zArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return false;
    }

    public static final List<Character> reversed(char[] cArr) {
        if (cArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Character> mutableList = toMutableList(cArr);
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    public static final void sortDescending(long[] jArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(jArr, i, i2);
        reverse(jArr, i, i2);
    }

    @Deprecated
    public static final double sumByDouble(double[] dArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (double d : dArr) {
            dDoubleValue += ((Number) function1.invoke(Double.valueOf(d))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final <T> boolean any(T[] tArr) {
        return !(tArr.length == 0);
    }

    public static Iterable<Long> asIterable(long[] jArr) {
        if (jArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(4);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = jArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    public static final <T> List<T> filter(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static final <T> List<T> filterNot(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (!((Boolean) function1.invoke(t)).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static final <C extends Collection<? super Double>> C filterNotTo(double[] dArr, C c, Function1 function1) {
        for (double d : dArr) {
            if (!((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                c.add(Double.valueOf(d));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Double>> C filterTo(double[] dArr, C c, Function1 function1) {
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                c.add(Double.valueOf(d));
            }
        }
        return c;
    }

    public static final Boolean firstOrNull(boolean[] zArr) {
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[0]);
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(double[] dArr, C c, Function1 function1) {
        for (double d : dArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Double.valueOf(d)));
        }
        return c;
    }

    public static final <R> R foldRightIndexed(char[] cArr, R r, Function3 function3) {
        for (int lastIndex = getLastIndex(cArr); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Character.valueOf(cArr[lastIndex]), r);
        }
        return r;
    }

    public static final int indexOfFirst(double[] dArr, Function1 function1) {
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Double.valueOf(dArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(long[] jArr, Function1 function1) {
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Long.valueOf(jArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static byte last(byte[] bArr) {
        if (bArr.length != 0) {
            return bArr[getLastIndex(bArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (byte) 0;
    }

    public static final Short lastOrNull(short[] sArr) {
        if (sArr.length == 0) {
            return null;
        }
        return Short.valueOf(sArr[sArr.length - 1]);
    }

    public static final <R> List<R> mapIndexed(short[] sArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(sArr.length);
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Short.valueOf(sArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final <T> boolean none(T[] tArr) {
        return tArr.length == 0;
    }

    public static final void shuffle(short[] sArr, Random random) {
        for (int lastIndex = getLastIndex(sArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            short s = sArr[lastIndex];
            sArr[lastIndex] = sArr[iNextInt];
            sArr[iNextInt] = s;
        }
    }

    public static byte[] sliceArray(byte[] bArr, Collection<Integer> collection) {
        byte[] bArr2 = new byte[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr2[i] = bArr[it.next().intValue()];
            i++;
        }
        return bArr2;
    }

    @Deprecated
    public static final int sumBy(boolean[] zArr, Function1 function1) {
        int iIntValue = 0;
        for (boolean z : zArr) {
            iIntValue += ((Number) function1.invoke(Boolean.valueOf(z))).intValue();
        }
        return iIntValue;
    }

    public static final List<Character> toMutableList(char[] cArr) {
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c : cArr) {
            arrayList.add(Character.valueOf(c));
        }
        return arrayList;
    }

    public static final boolean any(short[] sArr, Function1 function1) {
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Double>> M associateByTo(double[] dArr, M m, Function1 function1) {
        for (double d : dArr) {
            m.put(function1.invoke(Double.valueOf(d)), Double.valueOf(d));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(float[] fArr, M m, Function1 function1) {
        for (float f : fArr) {
            Pair pair = (Pair) function1.invoke(Float.valueOf(f));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final <C extends Collection<? super Boolean>> C filterNotTo(boolean[] zArr, C c, Function1 function1) {
        for (boolean z : zArr) {
            if (!((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                c.add(Boolean.valueOf(z));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Boolean>> C filterTo(boolean[] zArr, C c, Function1 function1) {
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                c.add(Boolean.valueOf(z));
            }
        }
        return c;
    }

    public static final Character firstOrNull(char[] cArr) {
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[0]);
    }

    public static final int indexOf(boolean[] zArr, boolean z) {
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            if (z == zArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final Integer lastOrNull(int[] iArr) {
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[iArr.length - 1]);
    }

    public static final <R> List<R> map(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(function1.invoke(Float.valueOf(f)));
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(double[] dArr, C c, Function2 function2) {
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Double.valueOf(dArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final Float maxOrNull(Float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, fArr[i].floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    public static final float maxOrThrow(Float[] fArr) {
        if (fArr.length != 0) {
            float fFloatValue = fArr[0].floatValue();
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, fArr[i].floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final Float minOrNull(Float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0].floatValue();
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, fArr[i].floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    public static final float minOrThrow(Float[] fArr) {
        if (fArr.length != 0) {
            float fFloatValue = fArr[0].floatValue();
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, fArr[i].floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final boolean none(short[] sArr, Function1 function1) {
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static void reverse(short[] sArr) {
        int length = (sArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(sArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            short s = sArr[i];
            sArr[i] = sArr[lastIndex];
            sArr[lastIndex] = s;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void sortDescending(float[] fArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(fArr, i, i2);
        reverse(fArr, i, i2);
    }

    @Deprecated
    public static final double sumByDouble(boolean[] zArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (boolean z : zArr) {
            dDoubleValue += ((Number) function1.invoke(Boolean.valueOf(z))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final <T> List<T> takeWhile(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (!((Boolean) function1.invoke(t)).booleanValue()) {
                break;
            }
            arrayList.add(t);
        }
        return arrayList;
    }

    public static final boolean any(int[] iArr, Function1 function1) {
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final <T> List<T> dropLastWhile(T[] tArr, Function1 function1) {
        for (int lastIndex = getLastIndex(tArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(tArr[lastIndex])).booleanValue()) {
                return take(tArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Short> filter(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            }
        }
        return arrayList;
    }

    public static final List<Short> filterNot(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (!((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            }
        }
        return arrayList;
    }

    public static final <C extends Collection<? super Character>> C filterNotTo(char[] cArr, C c, Function1 function1) {
        for (char c2 : cArr) {
            if (!((Boolean) function1.invoke(Character.valueOf(c2))).booleanValue()) {
                c.add(Character.valueOf(c2));
            }
        }
        return c;
    }

    public static final <C extends Collection<? super Character>> C filterTo(char[] cArr, C c, Function1 function1) {
        for (char c2 : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c2))).booleanValue()) {
                c.add(Character.valueOf(c2));
            }
        }
        return c;
    }

    public static int first(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0;
    }

    public static final <T> T firstOrNull(T[] tArr, Function1 function1) {
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    public static final <R> List<R> flatMap(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Long.valueOf(j)));
        }
        return arrayList;
    }

    public static final int indexOfFirst(boolean[] zArr, Function1 function1) {
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Boolean.valueOf(zArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(float[] fArr, Function1 function1) {
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Float.valueOf(fArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static /* synthetic */ String joinToString$default(byte[] bArr, CharSequence charSequence, Function1 function1, int i) {
        String str = (i & 2) != 0 ? "" : "[";
        String str2 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            function1 = null;
        }
        return joinToString(bArr, charSequence, str, (CharSequence) str2, -1, (CharSequence) "...", function1);
    }

    public static int lastIndexOf(byte[] bArr, byte b) {
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (b == bArr[length]) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final Long lastOrNull(long[] jArr) {
        if (jArr.length == 0) {
            return null;
        }
        return Long.valueOf(jArr[jArr.length - 1]);
    }

    public static final boolean none(int[] iArr, Function1 function1) {
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final char random(char[] cArr, Random random) {
        if (cArr.length != 0) {
            return cArr[random.nextInt(cArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (char) 0;
    }

    public static final long[] reversedArray(long[] jArr) {
        if (jArr.length == 0) {
            return jArr;
        }
        long[] jArr2 = new long[jArr.length];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                jArr2[lastIndex - i] = jArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jArr2;
    }

    public static final Byte singleOrNull(byte[] bArr) {
        if (bArr.length == 1) {
            return Byte.valueOf(bArr[0]);
        }
        return null;
    }

    @Deprecated
    public static final int sumBy(char[] cArr, Function1 function1) {
        int iIntValue = 0;
        for (char c : cArr) {
            iIntValue += ((Number) function1.invoke(Character.valueOf(c))).intValue();
        }
        return iIntValue;
    }

    public static final <T> List<T> takeLastWhile(T[] tArr, Function1 function1) {
        for (int lastIndex = getLastIndex(tArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(tArr[lastIndex])).booleanValue()) {
                return drop(tArr, lastIndex + 1);
            }
        }
        return toList(tArr);
    }

    public static final List<Long> toList(long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(jArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jArr[0]));
    }

    public static final boolean any(long[] jArr, Function1 function1) {
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final Sequence asSequence(float[] fArr) {
        if (fArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(5);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = fArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Boolean>> M associateByTo(boolean[] zArr, M m, Function1 function1) {
        for (boolean z : zArr) {
            m.put(function1.invoke(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(double[] dArr, M m, Function1 function1) {
        for (double d : dArr) {
            Pair pair = (Pair) function1.invoke(Double.valueOf(d));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final <T, K> List<T> distinctBy(T[] tArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (hashSet.add(function1.invoke(t))) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static final List<Float> drop(float[] fArr, int i) {
        if (i >= 0) {
            int length = fArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(fArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Float> dropLast(float[] fArr, int i) {
        if (i >= 0) {
            int length = fArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(fArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <T, C extends Collection<? super T>> C filterIndexedTo(T[] tArr, C c, Function2 function2) {
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            T t = tArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), t)).booleanValue()) {
                c.add(t);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static <T> T firstOrNull(T[] tArr) {
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(boolean[] zArr, C c, Function1 function1) {
        for (boolean z : zArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Boolean.valueOf(z)));
        }
        return c;
    }

    public static final <K, M extends Map<? super K, List<Byte>>> M groupByTo(byte[] bArr, M m, Function1 function1) {
        for (byte b : bArr) {
            Object objInvoke = function1.invoke(Byte.valueOf(b));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Byte.valueOf(b));
        }
        return m;
    }

    public static final int indexOf(char[] cArr, char c) {
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static /* synthetic */ String joinToString$default(float[] fArr, Function1 function1, int i) {
        String str = (i & 1) != 0 ? ", " : ",";
        if ((i & 32) != 0) {
            function1 = null;
        }
        return joinToString(fArr, (CharSequence) str, (CharSequence) "", (CharSequence) "", -1, (CharSequence) "...", function1);
    }

    public static final short last(short[] sArr) {
        if (sArr.length != 0) {
            return sArr[getLastIndex(sArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (short) 0;
    }

    public static Float lastOrNull(float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    public static final <R> List<R> mapIndexed(int[] iArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Integer.valueOf(iArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(boolean[] zArr, C c, Function2 function2) {
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Boolean.valueOf(zArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final boolean none(long[] jArr, Function1 function1) {
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final Short singleOrNull(short[] sArr) {
        if (sArr.length == 1) {
            return Short.valueOf(sArr[0]);
        }
        return null;
    }

    public static short[] sliceArray(short[] sArr, Collection<Integer> collection) {
        short[] sArr2 = new short[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            sArr2[i] = sArr[it.next().intValue()];
            i++;
        }
        return sArr2;
    }

    public static final void sortDescending(double[] dArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(dArr, i, i2);
        reverse(dArr, i, i2);
    }

    @Deprecated
    public static final double sumByDouble(char[] cArr, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (char c : cArr) {
            dDoubleValue += ((Number) function1.invoke(Character.valueOf(c))).doubleValue();
        }
        return dDoubleValue;
    }

    public static final boolean any(float[] fArr, Function1 function1) {
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final List<Integer> filter(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public static final List<Integer> filterNot(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (!((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public static final Short firstOrNull(short[] sArr, Function1 function1) {
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                return Short.valueOf(s);
            }
        }
        return null;
    }

    public static final int indexOfFirst(char[] cArr, Function1 function1) {
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (((Boolean) function1.invoke(Character.valueOf(cArr[i]))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(double[] dArr, Function1 function1) {
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Double.valueOf(dArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static int lastIndexOf(short[] sArr, short s) {
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (s == sArr[length]) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final Double lastOrNull(double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        return Double.valueOf(dArr[dArr.length - 1]);
    }

    public static final <R> List<R> map(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(function1.invoke(Double.valueOf(d)));
        }
        return arrayList;
    }

    public static final <T> T maxWithOrNull(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i];
                if (comparator.compare(t, t2) < 0) {
                    t = t2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return t;
    }

    public static final byte maxWithOrThrow(byte[] bArr, Comparator<? super Byte> comparator) {
        if (bArr.length != 0) {
            byte b = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) < 0) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    public static final <T> T minWithOrNull(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i];
                if (comparator.compare(t, t2) > 0) {
                    t = t2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return t;
    }

    public static final byte minWithOrThrow(byte[] bArr, Comparator<? super Byte> comparator) {
        if (bArr.length != 0) {
            byte b = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (comparator.compare(Byte.valueOf(b), Byte.valueOf(b2)) > 0) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    public static final boolean none(float[] fArr, Function1 function1) {
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final Integer singleOrNull(int[] iArr) {
        if (iArr.length == 1) {
            return Integer.valueOf(iArr[0]);
        }
        return null;
    }

    public static final boolean any(double[] dArr, Function1 function1) {
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static Iterable<Float> asIterable(float[] fArr) {
        if (fArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(5);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = fArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Character>> M associateByTo(char[] cArr, M m, Function1 function1) {
        for (char c : cArr) {
            m.put(function1.invoke(Character.valueOf(c)), Character.valueOf(c));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(boolean[] zArr, M m, Function1 function1) {
        for (boolean z : zArr) {
            Pair pair = (Pair) function1.invoke(Boolean.valueOf(z));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final <C extends Collection<? super Short>> C filterIndexedTo(short[] sArr, C c, Function2 function2) {
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            short s = sArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Short.valueOf(s))).booleanValue()) {
                c.add(Short.valueOf(s));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final long first(long[] jArr) {
        if (jArr.length != 0) {
            return jArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0L;
    }

    public static final Integer firstOrNull(int[] iArr, Function1 function1) {
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                return Integer.valueOf(i);
            }
        }
        return null;
    }

    public static final Boolean lastOrNull(boolean[] zArr) {
        if (zArr.length == 0) {
            return null;
        }
        return Boolean.valueOf(zArr[zArr.length - 1]);
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(char[] cArr, C c, Function2 function2) {
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c.add(function2.invoke(Integer.valueOf(i2), Character.valueOf(cArr[i])));
            i++;
            i2++;
        }
        return c;
    }

    public static final boolean none(double[] dArr, Function1 function1) {
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <S, T extends S> S reduceRightOrNull(T[] tArr, Function2 function2) {
        int lastIndex = getLastIndex(tArr);
        if (lastIndex < 0) {
            return null;
        }
        S s = (S) tArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            s = (S) function2.invoke(tArr[i], s);
        }
        return s;
    }

    public static final void shuffle(int[] iArr, Random random) {
        for (int lastIndex = getLastIndex(iArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            int i = iArr[lastIndex];
            iArr[lastIndex] = iArr[iNextInt];
            iArr[iNextInt] = i;
        }
    }

    public static final Long singleOrNull(long[] jArr) {
        if (jArr.length == 1) {
            return Long.valueOf(jArr[0]);
        }
        return null;
    }

    public static final void sortDescending(char[] cArr, int i, int i2) {
        ArraysKt___ArraysJvmKt.sort(cArr, i, i2);
        reverse(cArr, i, i2);
    }

    public static final List<Short> takeWhile(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (!((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                break;
            }
            arrayList.add(Short.valueOf(s));
        }
        return arrayList;
    }

    public static final boolean any(boolean[] zArr, Function1 function1) {
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Byte> associateBy(byte[] bArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(bArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (byte b : bArr) {
            linkedHashMap.put(function1.invoke(Byte.valueOf(b)), Byte.valueOf(b));
        }
        return linkedHashMap;
    }

    public static final List<Short> dropLastWhile(short[] sArr, Function1 function1) {
        for (int lastIndex = getLastIndex(sArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Short.valueOf(sArr[lastIndex]))).booleanValue()) {
                return take(sArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Long> filter(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    public static final List<Long> filterNot(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (!((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    public static final Long firstOrNull(long[] jArr, Function1 function1) {
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                return Long.valueOf(j);
            }
        }
        return null;
    }

    public static final <R> List<R> flatMap(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Float.valueOf(f)));
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(char[] cArr, C c, Function1 function1) {
        for (char c2 : cArr) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(Character.valueOf(c2)));
        }
        return c;
    }

    public static final int indexOfLast(boolean[] zArr, Function1 function1) {
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Boolean.valueOf(zArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static int last(int[] iArr) {
        if (iArr.length != 0) {
            return iArr[getLastIndex(iArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0;
    }

    public static int lastIndexOf(int[] iArr, int i) {
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (i == iArr[length]) {
                    return length;
                }
                if (i2 < 0) {
                    break;
                }
                length = i2;
            }
        }
        return -1;
    }

    public static final Character lastOrNull(char[] cArr) {
        if (cArr.length == 0) {
            return null;
        }
        return Character.valueOf(cArr[cArr.length - 1]);
    }

    public static final <R> List<R> mapIndexed(long[] jArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(jArr.length);
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Long.valueOf(jArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final boolean none(boolean[] zArr, Function1 function1) {
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static void reverse(int[] iArr) {
        int length = (iArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(iArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = iArr[i];
            iArr[i] = iArr[lastIndex];
            iArr[lastIndex] = i2;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final float[] reversedArray(float[] fArr) {
        if (fArr.length == 0) {
            return fArr;
        }
        float[] fArr2 = new float[fArr.length];
        int lastIndex = getLastIndex(fArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                fArr2[lastIndex - i] = fArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return fArr2;
    }

    public static final Float singleOrNull(float[] fArr) {
        if (fArr.length == 1) {
            return Float.valueOf(fArr[0]);
        }
        return null;
    }

    public static int[] sliceArray(int[] iArr, Collection<Integer> collection) {
        int[] iArr2 = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr2[i] = iArr[it.next().intValue()];
            i++;
        }
        return iArr2;
    }

    public static final List<Short> takeLastWhile(short[] sArr, Function1 function1) {
        for (int lastIndex = getLastIndex(sArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Short.valueOf(sArr[lastIndex]))).booleanValue()) {
                return drop(sArr, lastIndex + 1);
            }
        }
        return toList(sArr);
    }

    public static List<Float> toList(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(fArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(fArr[0]));
    }

    public static final boolean any(char[] cArr, Function1 function1) {
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateByTo(T[] tArr, M m, Function1 function1, Function1 function12) {
        for (T t : tArr) {
            m.put(function1.invoke(t), function12.invoke(t));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(char[] cArr, M m, Function1 function1) {
        for (char c : cArr) {
            Pair pair = (Pair) function1.invoke(Character.valueOf(c));
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    public static final List<Double> drop(double[] dArr, int i) {
        if (i >= 0) {
            int length = dArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(dArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Double> dropLast(double[] dArr, int i) {
        if (i >= 0) {
            int length = dArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(dArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <C extends Collection<? super Integer>> C filterIndexedTo(int[] iArr, C c, Function2 function2) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            int i4 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue()) {
                c.add(Integer.valueOf(i3));
            }
            i++;
            i2 = i4;
        }
        return c;
    }

    public static final Float firstOrNull(float[] fArr, Function1 function1) {
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return Float.valueOf(f);
            }
        }
        return null;
    }

    public static final <T> T lastOrNull(T[] tArr, Function1 function1) {
        int length = tArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            T t = tArr[length];
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return t;
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final <R> List<R> map(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(function1.invoke(Boolean.valueOf(z)));
        }
        return arrayList;
    }

    public static final <T extends Comparable<? super T>> T maxOrNull(T[] tArr) {
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i];
                if (t.compareTo(t2) < 0) {
                    t = t2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return t;
    }

    public static final <T extends Comparable<? super T>> T maxOrThrow(T[] tArr) {
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    if (t.compareTo(t2) < 0) {
                        t = t2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <T extends Comparable<? super T>> T minOrNull(T[] tArr) {
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                T t2 = tArr[i];
                if (t.compareTo(t2) > 0) {
                    t = t2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return t;
    }

    public static final <T extends Comparable<? super T>> T minOrThrow(T[] tArr) {
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    if (t.compareTo(t2) > 0) {
                        t = t2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final boolean none(char[] cArr, Function1 function1) {
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <S, T extends S> S reduceOrNull(T[] tArr, Function2 function2) {
        if (tArr.length == 0) {
            return null;
        }
        S s = (S) tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                s = (S) function2.invoke(s, tArr[i]);
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return s;
    }

    public static final byte reduceRight(byte[] bArr, Function2 function2) {
        int lastIndex = getLastIndex(bArr);
        if (lastIndex >= 0) {
            byte bByteValue = bArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                bByteValue = ((Number) function2.invoke(Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue))).byteValue();
            }
            return bByteValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (byte) 0;
    }

    public static final Double singleOrNull(double[] dArr) {
        if (dArr.length == 1) {
            return Double.valueOf(dArr[0]);
        }
        return null;
    }

    public static final Set<Byte> toSet(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(bArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(bArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Byte.valueOf(bArr[0]));
    }

    public static final Sequence asSequence(double[] dArr) {
        if (dArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(6);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = dArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V> Map<K, V> associate(T[] tArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(tArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (T t : tArr) {
            Pair pair = (Pair) function1.invoke(t);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final List<Float> filter(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            }
        }
        return arrayList;
    }

    public static final <T> List<T> filterIndexed(T[] tArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            T t = tArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), t)).booleanValue()) {
                arrayList.add(t);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final List<Float> filterNot(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            }
        }
        return arrayList;
    }

    public static final float first(float[] fArr) {
        if (fArr.length != 0) {
            return fArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0.0f;
    }

    public static final Double firstOrNull(double[] dArr, Function1 function1) {
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                return Double.valueOf(d);
            }
        }
        return null;
    }

    public static final <K> Map<K, List<Byte>> groupBy(byte[] bArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (byte b : bArr) {
            Object objInvoke = function1.invoke(Byte.valueOf(b));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Byte.valueOf(b));
        }
        return linkedHashMap;
    }

    public static final int indexOfLast(char[] cArr, Function1 function1) {
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) function1.invoke(Character.valueOf(cArr[length]))).booleanValue()) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static int lastIndexOf(long[] jArr, long j) {
        int length = jArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (j == jArr[length]) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final <S, T extends S> S reduceRightIndexedOrNull(T[] tArr, Function3 function3) {
        int lastIndex = getLastIndex(tArr);
        if (lastIndex < 0) {
            return null;
        }
        S s = (S) tArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            s = (S) function3.invoke(Integer.valueOf(i), tArr[i], s);
        }
        return s;
    }

    public static final Short reduceRightOrNull(short[] sArr, Function2 function2) {
        int lastIndex = getLastIndex(sArr);
        if (lastIndex < 0) {
            return null;
        }
        short sShortValue = sArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            sShortValue = ((Number) function2.invoke(Short.valueOf(sArr[i]), Short.valueOf(sShortValue))).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    public static final Boolean singleOrNull(boolean[] zArr) {
        if (zArr.length == 1) {
            return Boolean.valueOf(zArr[0]);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, M extends Map<? super K, ? super T>> M associateByTo(T[] tArr, M m, Function1 function1) {
        for (T t : tArr) {
            m.put(function1.invoke(t), t);
        }
        return m;
    }

    public static final <K> List<Short> distinctBy(short[] sArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (short s : sArr) {
            if (hashSet.add(function1.invoke(Short.valueOf(s)))) {
                arrayList.add(Short.valueOf(s));
            }
        }
        return arrayList;
    }

    public static final <C extends Collection<? super Long>> C filterIndexedTo(long[] jArr, C c, Function2 function2) {
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            long j = jArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Long.valueOf(j))).booleanValue()) {
                c.add(Long.valueOf(j));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final Boolean firstOrNull(boolean[] zArr, Function1 function1) {
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                return Boolean.valueOf(z);
            }
        }
        return null;
    }

    public static final <K, M extends Map<? super K, List<Short>>> M groupByTo(short[] sArr, M m, Function1 function1) {
        for (short s : sArr) {
            Object objInvoke = function1.invoke(Short.valueOf(s));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Short.valueOf(s));
        }
        return m;
    }

    public static final long last(long[] jArr) {
        if (jArr.length != 0) {
            return jArr[getLastIndex(jArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0L;
    }

    public static final <R> List<R> mapIndexed(float[] fArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(fArr.length);
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Float.valueOf(fArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final Short maxWithOrNull(short[] sArr, Comparator<? super Short> comparator) {
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) < 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    public static final Short minWithOrNull(short[] sArr, Comparator<? super Short> comparator) {
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) > 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    public static final byte reduce(byte[] bArr, Function2 function2) {
        if (bArr.length != 0) {
            byte bByteValue = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    bByteValue = ((Number) function2.invoke(Byte.valueOf(bByteValue), Byte.valueOf(bArr[i]))).byteValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bByteValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (byte) 0;
    }

    public static final Character singleOrNull(char[] cArr) {
        if (cArr.length == 1) {
            return Character.valueOf(cArr[0]);
        }
        return null;
    }

    public static long[] sliceArray(long[] jArr, Collection<Integer> collection) {
        long[] jArr2 = new long[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr2[i] = jArr[it.next().intValue()];
            i++;
        }
        return jArr2;
    }

    public static final List<Integer> takeWhile(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (!((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                break;
            }
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static Iterable<Double> asIterable(double[] dArr) {
        if (dArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(6);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = dArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Short> associateBy(short[] sArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(sArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (short s : sArr) {
            linkedHashMap.put(function1.invoke(Short.valueOf(s)), Short.valueOf(s));
        }
        return linkedHashMap;
    }

    public static final List<Integer> dropLastWhile(int[] iArr, Function1 function1) {
        for (int lastIndex = getLastIndex(iArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Integer.valueOf(iArr[lastIndex]))).booleanValue()) {
                return take(iArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Double> filter(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            }
        }
        return arrayList;
    }

    public static final List<Double> filterNot(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (!((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            }
        }
        return arrayList;
    }

    public static final Character firstOrNull(char[] cArr, Function1 function1) {
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                return Character.valueOf(c);
            }
        }
        return null;
    }

    public static final <R> List<R> flatMap(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Double.valueOf(d)));
        }
        return arrayList;
    }

    public static final int lastIndexOf(boolean[] zArr, boolean z) {
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (z == zArr[length]) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static <T> T lastOrNull(T[] tArr) {
        if (tArr.length == 0) {
            return null;
        }
        return tArr[tArr.length - 1];
    }

    public static final <R> List<R> map(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c : cArr) {
            arrayList.add(function1.invoke(Character.valueOf(c)));
        }
        return arrayList;
    }

    public static final short maxWithOrThrow(short[] sArr, Comparator<? super Short> comparator) {
        if (sArr.length != 0) {
            short s = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s2 = sArr[i];
                    if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) < 0) {
                        s = s2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    public static final short minWithOrThrow(short[] sArr, Comparator<? super Short> comparator) {
        if (sArr.length != 0) {
            short s = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s2 = sArr[i];
                    if (comparator.compare(Short.valueOf(s), Short.valueOf(s2)) > 0) {
                        s = s2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    public static final byte reduceRightIndexed(byte[] bArr, Function3 function3) {
        int lastIndex = getLastIndex(bArr);
        if (lastIndex >= 0) {
            byte bByteValue = bArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                bByteValue = ((Number) function3.invoke(Integer.valueOf(i), Byte.valueOf(bArr[i]), Byte.valueOf(bByteValue))).byteValue();
            }
            return bByteValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (byte) 0;
    }

    public static final double[] reversedArray(double[] dArr) {
        if (dArr.length == 0) {
            return dArr;
        }
        double[] dArr2 = new double[dArr.length];
        int lastIndex = getLastIndex(dArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                dArr2[lastIndex - i] = dArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dArr2;
    }

    public static final void shuffle(long[] jArr, Random random) {
        for (int lastIndex = getLastIndex(jArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            long j = jArr[lastIndex];
            jArr[lastIndex] = jArr[iNextInt];
            jArr[iNextInt] = j;
        }
    }

    public static final <T> T singleOrNull(T[] tArr, Function1 function1) {
        T t = null;
        boolean z = false;
        for (T t2 : tArr) {
            if (((Boolean) function1.invoke(t2)).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    public static final List<Integer> takeLastWhile(int[] iArr, Function1 function1) {
        for (int lastIndex = getLastIndex(iArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Integer.valueOf(iArr[lastIndex]))).booleanValue()) {
                return drop(iArr, lastIndex + 1);
            }
        }
        return toList(iArr);
    }

    public static final List<Double> toList(double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(dArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Double.valueOf(dArr[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(short[] sArr, M m, Function1 function1, Function1 function12) {
        for (short s : sArr) {
            m.put(function1.invoke(Short.valueOf(s)), function12.invoke(Short.valueOf(s)));
        }
        return m;
    }

    public static final List<Boolean> drop(boolean[] zArr, int i) {
        if (i >= 0) {
            int length = zArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(zArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Boolean> dropLast(boolean[] zArr, int i) {
        if (i >= 0) {
            int length = zArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(zArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Short> filterIndexed(short[] sArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = sArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            short s = sArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Short.valueOf(s))).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <C extends Collection<? super Float>> C filterIndexedTo(float[] fArr, C c, Function2 function2) {
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f = fArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Float.valueOf(f))).booleanValue()) {
                c.add(Float.valueOf(f));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final double first(double[] dArr) {
        if (dArr.length != 0) {
            return dArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0.0d;
    }

    public static final Short lastOrNull(short[] sArr, Function1 function1) {
        int length = sArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            short s = sArr[length];
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                return Short.valueOf(s);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final <S, T extends S> S reduceIndexedOrNull(T[] tArr, Function3 function3) {
        if (tArr.length == 0) {
            return null;
        }
        S s = (S) tArr[0];
        int lastIndex = getLastIndex(tArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                s = (S) function3.invoke(Integer.valueOf(i), s, tArr[i]);
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return s;
    }

    public static final Short reduceOrNull(short[] sArr, Function2 function2) {
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sShortValue = ((Number) function2.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i]))).shortValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(sShortValue);
    }

    public static final short reduceRight(short[] sArr, Function2 function2) {
        int lastIndex = getLastIndex(sArr);
        if (lastIndex >= 0) {
            short sShortValue = sArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                sShortValue = ((Number) function2.invoke(Short.valueOf(sArr[i]), Short.valueOf(sShortValue))).shortValue();
            }
            return sShortValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (short) 0;
    }

    public static final Short reduceRightIndexedOrNull(short[] sArr, Function3 function3) {
        int lastIndex = getLastIndex(sArr);
        if (lastIndex < 0) {
            return null;
        }
        short sShortValue = sArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            sShortValue = ((Number) function3.invoke(Integer.valueOf(i), Short.valueOf(sArr[i]), Short.valueOf(sShortValue))).shortValue();
        }
        return Short.valueOf(sShortValue);
    }

    public static void reverse(long[] jArr) {
        int length = (jArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(jArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            jArr[i] = jArr[lastIndex];
            jArr[lastIndex] = j;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final List<Byte> slice(byte[] bArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(bArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final Set<Short> toSet(short[] sArr) {
        int length = sArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(sArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(sArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Short.valueOf(sArr[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(short[] sArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(sArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (short s : sArr) {
            Pair pair = (Pair) function1.invoke(Short.valueOf(s));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final <T> List<T> dropWhile(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (T t : tArr) {
            if (z) {
                arrayList.add(t);
            } else if (!((Boolean) function1.invoke(t)).booleanValue()) {
                arrayList.add(t);
                z = true;
            }
        }
        return arrayList;
    }

    public static final List<Boolean> filter(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    public static final List<Boolean> filterNot(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (!((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    public static final float last(float[] fArr) {
        if (fArr.length != 0) {
            return fArr[getLastIndex(fArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0.0f;
    }

    public static final int lastIndexOf(char[] cArr, char c) {
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (c == cArr[length]) {
                    return length;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return -1;
    }

    public static final <R> List<R> mapIndexed(double[] dArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(dArr.length);
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Double.valueOf(dArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final Byte maxOrNull(byte[] bArr) {
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (b < b2) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b);
    }

    public static final Byte minOrNull(byte[] bArr) {
        if (bArr.length == 0) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (b > b2) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b);
    }

    public static final Integer reduceRightOrNull(int[] iArr, Function2 function2) {
        int lastIndex = getLastIndex(iArr);
        if (lastIndex < 0) {
            return null;
        }
        int iIntValue = iArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            iIntValue = ((Number) function2.invoke(Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue))).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static <T> T singleOrNull(T[] tArr) {
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final float[] sliceArray(float[] fArr, Collection<Integer> collection) {
        float[] fArr2 = new float[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr2[i] = fArr[it.next().intValue()];
            i++;
        }
        return fArr2;
    }

    public static final Sequence asSequence(boolean[] zArr) {
        if (zArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(7);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = zArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(int[] iArr, M m, Function1 function1, Function1 function12) {
        for (int i : iArr) {
            m.put(function1.invoke(Integer.valueOf(i)), function12.invoke(Integer.valueOf(i)));
        }
        return m;
    }

    public static final <C extends Collection<? super Double>> C filterIndexedTo(double[] dArr, C c, Function2 function2) {
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            double d = dArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Double.valueOf(d))).booleanValue()) {
                c.add(Double.valueOf(d));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final byte maxOrThrow(byte[] bArr) {
        if (bArr.length != 0) {
            byte b = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (b < b2) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    public static final byte minOrThrow(byte[] bArr) {
        if (bArr.length != 0) {
            byte b = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (b > b2) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    public static final byte reduceIndexed(byte[] bArr, Function3 function3) {
        if (bArr.length != 0) {
            byte bByteValue = bArr[0];
            int lastIndex = getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    bByteValue = ((Number) function3.invoke(Integer.valueOf(i), Byte.valueOf(bByteValue), Byte.valueOf(bArr[i]))).byteValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return bByteValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (byte) 0;
    }

    public static final Short singleOrNull(short[] sArr, Function1 function1) {
        Short shValueOf = null;
        boolean z = false;
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                if (z) {
                    return null;
                }
                shValueOf = Short.valueOf(s);
                z = true;
            }
        }
        if (z) {
            return shValueOf;
        }
        return null;
    }

    public static final List<Short> slice(short[] sArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(sArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final List<Long> takeWhile(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (!((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                break;
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static final <R, V> List<V> zip(byte[] bArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Byte.valueOf(bArr[i]), rArr[i]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Integer> associateBy(int[] iArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(iArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i : iArr) {
            linkedHashMap.put(function1.invoke(Integer.valueOf(i)), Integer.valueOf(i));
        }
        return linkedHashMap;
    }

    public static final List<Long> dropLastWhile(long[] jArr, Function1 function1) {
        for (int lastIndex = getLastIndex(jArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Long.valueOf(jArr[lastIndex]))).booleanValue()) {
                return take(jArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Character> filter(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            }
        }
        return arrayList;
    }

    public static final List<Integer> filterIndexed(int[] iArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = iArr[i];
            int i4 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue()) {
                arrayList.add(Integer.valueOf(i3));
            }
            i++;
            i2 = i4;
        }
        return arrayList;
    }

    public static final List<Character> filterNot(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (!((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            }
        }
        return arrayList;
    }

    public static boolean first(boolean[] zArr) {
        if (zArr.length != 0) {
            return zArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return false;
    }

    public static final <R> List<R> flatMap(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Boolean.valueOf(z)));
        }
        return arrayList;
    }

    public static final Integer lastOrNull(int[] iArr, Function1 function1) {
        int length = iArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            int i2 = iArr[length];
            if (((Boolean) function1.invoke(Integer.valueOf(i2))).booleanValue()) {
                return Integer.valueOf(i2);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final short reduce(short[] sArr, Function2 function2) {
        if (sArr.length != 0) {
            short sShortValue = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    sShortValue = ((Number) function2.invoke(Short.valueOf(sShortValue), Short.valueOf(sArr[i]))).shortValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sShortValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (short) 0;
    }

    public static final short reduceRightIndexed(short[] sArr, Function3 function3) {
        int lastIndex = getLastIndex(sArr);
        if (lastIndex >= 0) {
            short sShortValue = sArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                sShortValue = ((Number) function3.invoke(Integer.valueOf(i), Short.valueOf(sArr[i]), Short.valueOf(sShortValue))).shortValue();
            }
            return sShortValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (short) 0;
    }

    public static final boolean[] reversedArray(boolean[] zArr) {
        if (zArr.length == 0) {
            return zArr;
        }
        boolean[] zArr2 = new boolean[zArr.length];
        int lastIndex = getLastIndex(zArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                zArr2[lastIndex - i] = zArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return zArr2;
    }

    public static final List<Long> takeLastWhile(long[] jArr, Function1 function1) {
        for (int lastIndex = getLastIndex(jArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Long.valueOf(jArr[lastIndex]))).booleanValue()) {
                return drop(jArr, lastIndex + 1);
            }
        }
        return toList(jArr);
    }

    public static final List<Boolean> toList(boolean[] zArr) {
        int length = zArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(zArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Boolean.valueOf(zArr[0]));
    }

    public static final Iterable<Boolean> asIterable(boolean[] zArr) {
        if (zArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(7);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = zArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(long[] jArr, M m, Function1 function1, Function1 function12) {
        for (long j : jArr) {
            m.put(function1.invoke(Long.valueOf(j)), function12.invoke(Long.valueOf(j)));
        }
        return m;
    }

    public static final <K> List<Integer> distinctBy(int[] iArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (hashSet.add(function1.invoke(Integer.valueOf(i)))) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public static final List<Character> drop(char[] cArr, int i) {
        if (i >= 0) {
            int length = cArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return takeLast(cArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final List<Character> dropLast(char[] cArr, int i) {
        if (i >= 0) {
            int length = cArr.length - i;
            if (length < 0) {
                length = 0;
            }
            return take(cArr, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <C extends Collection<? super Boolean>> C filterIndexedTo(boolean[] zArr, C c, Function2 function2) {
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            boolean z = zArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue()) {
                c.add(Boolean.valueOf(z));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final <K> Map<K, List<Short>> groupBy(short[] sArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s : sArr) {
            Object objInvoke = function1.invoke(Short.valueOf(s));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Short.valueOf(s));
        }
        return linkedHashMap;
    }

    public static final <K, M extends Map<? super K, List<Integer>>> M groupByTo(int[] iArr, M m, Function1 function1) {
        for (int i : iArr) {
            Object objInvoke = function1.invoke(Integer.valueOf(i));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Integer.valueOf(i));
        }
        return m;
    }

    public static final double last(double[] dArr) {
        if (dArr.length != 0) {
            return dArr[getLastIndex(dArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0.0d;
    }

    public static final <R> List<R> mapIndexed(boolean[] zArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(zArr.length);
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Boolean.valueOf(zArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final Integer maxWithOrNull(int[] iArr, Comparator<? super Integer> comparator) {
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i3)) < 0) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static final Integer minWithOrNull(int[] iArr, Comparator<? super Integer> comparator) {
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i3)) > 0) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static final Short reduceIndexedOrNull(short[] sArr, Function3 function3) {
        if (sArr.length == 0) {
            return null;
        }
        short sShortValue = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                sShortValue = ((Number) function3.invoke(Integer.valueOf(i), Short.valueOf(sShortValue), Short.valueOf(sArr[i]))).shortValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(sShortValue);
    }

    public static final int reduceRight(int[] iArr, Function2 function2) {
        int lastIndex = getLastIndex(iArr);
        if (lastIndex >= 0) {
            int iIntValue = iArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                iIntValue = ((Number) function2.invoke(Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue))).intValue();
            }
            return iIntValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0;
    }

    public static final Integer reduceRightIndexedOrNull(int[] iArr, Function3 function3) {
        int lastIndex = getLastIndex(iArr);
        if (lastIndex < 0) {
            return null;
        }
        int iIntValue = iArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            iIntValue = ((Number) function3.invoke(Integer.valueOf(i), Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue))).intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static final void shuffle(float[] fArr, Random random) {
        for (int lastIndex = getLastIndex(fArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            float f = fArr[lastIndex];
            fArr[lastIndex] = fArr[iNextInt];
            fArr[iNextInt] = f;
        }
    }

    public static final List<Integer> slice(int[] iArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(iArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final double[] sliceArray(double[] dArr, Collection<Integer> collection) {
        double[] dArr2 = new double[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            dArr2[i] = dArr[it.next().intValue()];
            i++;
        }
        return dArr2;
    }

    public static Set<Integer> toSet(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(iArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(iArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Integer.valueOf(iArr[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(int[] iArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(iArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i : iArr) {
            Pair pair = (Pair) function1.invoke(Integer.valueOf(i));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final int maxWithOrThrow(int[] iArr, Comparator<? super Integer> comparator) {
        if (iArr.length != 0) {
            int i = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i3)) < 0) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final int minWithOrThrow(int[] iArr, Comparator<? super Integer> comparator) {
        if (iArr.length != 0) {
            int i = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (comparator.compare(Integer.valueOf(i), Integer.valueOf(i3)) > 0) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final Integer reduceOrNull(int[] iArr, Function2 function2) {
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iIntValue = ((Number) function2.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i]))).intValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    public static final Long reduceRightOrNull(long[] jArr, Function2 function2) {
        int lastIndex = getLastIndex(jArr);
        if (lastIndex < 0) {
            return null;
        }
        long jLongValue = jArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            jLongValue = ((Number) function2.invoke(Long.valueOf(jArr[i]), Long.valueOf(jLongValue))).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static final void reverse(float[] fArr) {
        int length = (fArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(fArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            float f = fArr[i];
            fArr[i] = fArr[lastIndex];
            fArr[lastIndex] = f;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final Integer singleOrNull(int[] iArr, Function1 function1) {
        Integer numValueOf = null;
        boolean z = false;
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                if (z) {
                    return null;
                }
                numValueOf = Integer.valueOf(i);
                z = true;
            }
        }
        if (z) {
            return numValueOf;
        }
        return null;
    }

    public static final <R, V> List<V> zip(short[] sArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Short.valueOf(sArr[i]), rArr[i]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(float[] fArr, M m, Function1 function1, Function1 function12) {
        for (float f : fArr) {
            m.put(function1.invoke(Float.valueOf(f)), function12.invoke(Float.valueOf(f)));
        }
        return m;
    }

    public static final List<Short> dropWhile(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (short s : sArr) {
            if (z) {
                arrayList.add(Short.valueOf(s));
            } else if (!((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                arrayList.add(Short.valueOf(s));
                z = true;
            }
        }
        return arrayList;
    }

    public static final List<Long> filterIndexed(long[] jArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = jArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            long j = jArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Long.valueOf(j))).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <C extends Collection<? super Character>> C filterIndexedTo(char[] cArr, C c, Function2 function2) {
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char c2 = cArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Character.valueOf(c2))).booleanValue()) {
                c.add(Character.valueOf(c2));
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final char first(char[] cArr) {
        if (cArr.length != 0) {
            return cArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (char) 0;
    }

    public static final Long lastOrNull(long[] jArr, Function1 function1) {
        int length = jArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            long j = jArr[length];
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                return Long.valueOf(j);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final Short maxOrNull(short[] sArr) {
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (s < s2) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    public static final Short minOrNull(short[] sArr) {
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (s > s2) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    public static final List<Long> slice(long[] jArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(jArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final List<Float> takeWhile(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                break;
            }
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static <T> Sequence asSequence(T[] tArr) {
        if (tArr.length == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 arraysKt___ArraysKt$asSequence$$inlined$Sequence$1 = new ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1(0);
        arraysKt___ArraysKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = tArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Long> associateBy(long[] jArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(jArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (long j : jArr) {
            linkedHashMap.put(function1.invoke(Long.valueOf(j)), Long.valueOf(j));
        }
        return linkedHashMap;
    }

    public static final List<Float> dropLastWhile(float[] fArr, Function1 function1) {
        for (int lastIndex = getLastIndex(fArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Float.valueOf(fArr[lastIndex]))).booleanValue()) {
                return take(fArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final <R> List<R> flatMap(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) function1.invoke(Character.valueOf(c)));
        }
        return arrayList;
    }

    public static final boolean last(boolean[] zArr) {
        if (zArr.length != 0) {
            return zArr[getLastIndex(zArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return false;
    }

    public static final <R> List<R> mapIndexed(char[] cArr, Function2 function2) {
        ArrayList arrayList = new ArrayList(cArr.length);
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Character.valueOf(cArr[i])));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final short maxOrThrow(short[] sArr) {
        if (sArr.length != 0) {
            short s = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s2 = sArr[i];
                    if (s < s2) {
                        s = s2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    public static final short minOrThrow(short[] sArr) {
        if (sArr.length != 0) {
            short s = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s2 = sArr[i];
                    if (s > s2) {
                        s = s2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    public static final <T> Pair<List<T>, List<T>> partition(T[] tArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final short reduceIndexed(short[] sArr, Function3 function3) {
        if (sArr.length != 0) {
            short sShortValue = sArr[0];
            int lastIndex = getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    sShortValue = ((Number) function3.invoke(Integer.valueOf(i), Short.valueOf(sShortValue), Short.valueOf(sArr[i]))).shortValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return sShortValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (short) 0;
    }

    public static final int reduceRightIndexed(int[] iArr, Function3 function3) {
        int lastIndex = getLastIndex(iArr);
        if (lastIndex >= 0) {
            int iIntValue = iArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                iIntValue = ((Number) function3.invoke(Integer.valueOf(i), Integer.valueOf(iArr[i]), Integer.valueOf(iIntValue))).intValue();
            }
            return iIntValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0;
    }

    public static final char[] reversedArray(char[] cArr) {
        if (cArr.length == 0) {
            return cArr;
        }
        char[] cArr2 = new char[cArr.length];
        int lastIndex = getLastIndex(cArr);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                cArr2[lastIndex - i] = cArr[i];
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cArr2;
    }

    public static final byte single(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return (byte) 0;
        }
        if (length == 1) {
            return bArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return (byte) 0;
    }

    public static final boolean[] sliceArray(boolean[] zArr, Collection<Integer> collection) {
        boolean[] zArr2 = new boolean[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr2[i] = zArr[it.next().intValue()];
            i++;
        }
        return zArr2;
    }

    public static final List<Float> takeLastWhile(float[] fArr, Function1 function1) {
        for (int lastIndex = getLastIndex(fArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Float.valueOf(fArr[lastIndex]))).booleanValue()) {
                return drop(fArr, lastIndex + 1);
            }
        }
        return toList(fArr);
    }

    public static List<Character> toList(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (length != 1) {
            return toMutableList(cArr);
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Character.valueOf(cArr[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(double[] dArr, M m, Function1 function1, Function1 function12) {
        for (double d : dArr) {
            m.put(function1.invoke(Double.valueOf(d)), function12.invoke(Double.valueOf(d)));
        }
        return m;
    }

    public static final int reduce(int[] iArr, Function2 function2) {
        if (iArr.length != 0) {
            int iIntValue = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    iIntValue = ((Number) function2.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iArr[i]))).intValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iIntValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0;
    }

    public static final <S, T extends S> S reduceRight(T[] tArr, Function2 function2) {
        int lastIndex = getLastIndex(tArr);
        if (lastIndex >= 0) {
            S s = (S) tArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                s = (S) function2.invoke(tArr[i], s);
            }
            return s;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return null;
    }

    public static final Long reduceRightIndexedOrNull(long[] jArr, Function3 function3) {
        int lastIndex = getLastIndex(jArr);
        if (lastIndex < 0) {
            return null;
        }
        long jLongValue = jArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            jLongValue = ((Number) function3.invoke(Integer.valueOf(i), Long.valueOf(jArr[i]), Long.valueOf(jLongValue))).longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static final Long singleOrNull(long[] jArr, Function1 function1) {
        Long lValueOf = null;
        boolean z = false;
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                if (z) {
                    return null;
                }
                lValueOf = Long.valueOf(j);
                z = true;
            }
        }
        if (z) {
            return lValueOf;
        }
        return null;
    }

    public static final List<Float> slice(float[] fArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(fArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final Set<Long> toSet(long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(jArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(jArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Long.valueOf(jArr[0]));
    }

    public static final <R, V> List<V> zip(int[] iArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Integer.valueOf(iArr[i]), rArr[i]));
        }
        return arrayList;
    }

    public static <T> Iterable<T> asIterable(T[] tArr) {
        if (tArr.length == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 arraysKt___ArraysKt$asIterable$$inlined$Iterable$1 = new ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(0);
        arraysKt___ArraysKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = tArr;
        VarHandle.storeStoreFence();
        return arraysKt___ArraysKt$asIterable$$inlined$Iterable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(long[] jArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(jArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (long j : jArr) {
            Pair pair = (Pair) function1.invoke(Long.valueOf(j));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final List<Float> filterIndexed(float[] fArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = fArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            float f = fArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Float.valueOf(f))).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <T> T first(T[] tArr, Function1 function1) {
        for (T t : tArr) {
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return t;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return null;
    }

    public static final Float lastOrNull(float[] fArr, Function1 function1) {
        int length = fArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            float f = fArr[length];
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return Float.valueOf(f);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final <R extends Comparable<? super R>> byte maxByOrThrow(byte[] bArr, Function1 function1) {
        if (bArr.length != 0) {
            byte b = bArr[0];
            int lastIndex = getLastIndex(bArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Byte.valueOf(b));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        byte b2 = bArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Byte.valueOf(b2));
                        if (comparable.compareTo(comparable2) < 0) {
                            b = b2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    public static final <R extends Comparable<? super R>> byte minByOrThrow(byte[] bArr, Function1 function1) {
        if (bArr.length != 0) {
            byte b = bArr[0];
            int lastIndex = getLastIndex(bArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Byte.valueOf(b));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        byte b2 = bArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Byte.valueOf(b2));
                        if (comparable.compareTo(comparable2) > 0) {
                            b = b2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    public static final Integer reduceIndexedOrNull(int[] iArr, Function3 function3) {
        if (iArr.length == 0) {
            return null;
        }
        int iIntValue = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                iIntValue = ((Number) function3.invoke(Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i]))).intValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Integer.valueOf(iIntValue);
    }

    public static final Float reduceRightOrNull(float[] fArr, Function2 function2) {
        int lastIndex = getLastIndex(fArr);
        if (lastIndex < 0) {
            return null;
        }
        float fFloatValue = fArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            fFloatValue = ((Number) function2.invoke(Float.valueOf(fArr[i]), Float.valueOf(fFloatValue))).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    public static final void shuffle(double[] dArr, Random random) {
        for (int lastIndex = getLastIndex(dArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            double d = dArr[lastIndex];
            dArr[lastIndex] = dArr[iNextInt];
            dArr[iNextInt] = d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(boolean[] zArr, M m, Function1 function1, Function1 function12) {
        for (boolean z : zArr) {
            m.put(function1.invoke(Boolean.valueOf(z)), function12.invoke(Boolean.valueOf(z)));
        }
        return m;
    }

    public static final <K> List<Long> distinctBy(long[] jArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            if (hashSet.add(function1.invoke(Long.valueOf(j)))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    public static final <K, M extends Map<? super K, List<Long>>> M groupByTo(long[] jArr, M m, Function1 function1) {
        for (long j : jArr) {
            Object objInvoke = function1.invoke(Long.valueOf(j));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Long.valueOf(j));
        }
        return m;
    }

    public static final <T, A extends Appendable> A joinTo(T[] tArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (T t : tArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            StringsKt__AppendableKt.appendElement(a, t, function1);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final char last(char[] cArr) {
        if (cArr.length != 0) {
            return cArr[getLastIndex(cArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (char) 0;
    }

    public static final Long maxWithOrNull(long[] jArr, Comparator<? super Long> comparator) {
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) < 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    public static final Long minWithOrNull(long[] jArr, Comparator<? super Long> comparator) {
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(Long.valueOf(j), Long.valueOf(j2)) > 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    public static final Long reduceOrNull(long[] jArr, Function2 function2) {
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jLongValue = ((Number) function2.invoke(Long.valueOf(jLongValue), Long.valueOf(jArr[i]))).longValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(jLongValue);
    }

    public static final void reverse(double[] dArr) {
        int length = (dArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(dArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            double d = dArr[i];
            dArr[i] = dArr[lastIndex];
            dArr[lastIndex] = d;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final List<Double> slice(double[] dArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(dArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final char[] sliceArray(char[] cArr, Collection<Integer> collection) {
        char[] cArr2 = new char[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            cArr2[i] = cArr[it.next().intValue()];
            i++;
        }
        return cArr2;
    }

    public static final List<Double> takeWhile(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (!((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                break;
            }
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Float> associateBy(float[] fArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(fArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (float f : fArr) {
            linkedHashMap.put(function1.invoke(Float.valueOf(f)), Float.valueOf(f));
        }
        return linkedHashMap;
    }

    public static final List<Double> dropLastWhile(double[] dArr, Function1 function1) {
        for (int lastIndex = getLastIndex(dArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Double.valueOf(dArr[lastIndex]))).booleanValue()) {
                return take(dArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Integer> dropWhile(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (int i : iArr) {
            if (z) {
                arrayList.add(Integer.valueOf(i));
            } else if (!((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
                z = true;
            }
        }
        return arrayList;
    }

    public static final byte first(byte[] bArr, Function1 function1) {
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                return b;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (byte) 0;
    }

    public static final <K> Map<K, List<Integer>> groupBy(int[] iArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i : iArr) {
            Object objInvoke = function1.invoke(Integer.valueOf(i));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Integer.valueOf(i));
        }
        return linkedHashMap;
    }

    public static final Integer maxOrNull(int[] iArr) {
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (i < i3) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static final <T> T maxWithOrThrow(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    if (comparator.compare(t, t2) < 0) {
                        t = t2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final Integer minOrNull(int[] iArr) {
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (i > i3) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static final <T> T minWithOrThrow(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    if (comparator.compare(t, t2) > 0) {
                        t = t2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <S, T extends S> S reduceRightIndexed(T[] tArr, Function3 function3) {
        int lastIndex = getLastIndex(tArr);
        if (lastIndex >= 0) {
            S s = (S) tArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                s = (S) function3.invoke(Integer.valueOf(i), tArr[i], s);
            }
            return s;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return null;
    }

    public static final short single(short[] sArr) {
        int length = sArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return (short) 0;
        }
        if (length == 1) {
            return sArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return (short) 0;
    }

    public static final Float singleOrNull(float[] fArr, Function1 function1) {
        Float fValueOf = null;
        boolean z = false;
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                if (z) {
                    return null;
                }
                fValueOf = Float.valueOf(f);
                z = true;
            }
        }
        if (z) {
            return fValueOf;
        }
        return null;
    }

    public static final List<Double> takeLastWhile(double[] dArr, Function1 function1) {
        for (int lastIndex = getLastIndex(dArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Double.valueOf(dArr[lastIndex]))).booleanValue()) {
                return drop(dArr, lastIndex + 1);
            }
        }
        return toList(dArr);
    }

    public static final <R, V> List<V> zip(long[] jArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Long.valueOf(jArr[i]), rArr[i]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(char[] cArr, M m, Function1 function1, Function1 function12) {
        for (char c : cArr) {
            m.put(function1.invoke(Character.valueOf(c)), function12.invoke(Character.valueOf(c)));
        }
        return m;
    }

    public static final List<Double> filterIndexed(double[] dArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            double d = dArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Double.valueOf(d))).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final Double lastOrNull(double[] dArr, Function1 function1) {
        int length = dArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            double d = dArr[length];
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                return Double.valueOf(d);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static int maxOrThrow(int[] iArr) {
        if (iArr.length != 0) {
            int i = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (i < i3) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final int minOrThrow(int[] iArr) {
        if (iArr.length != 0) {
            int i = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (i > i3) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final int reduceIndexed(int[] iArr, Function3 function3) {
        if (iArr.length != 0) {
            int iIntValue = iArr[0];
            int lastIndex = getLastIndex(iArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    iIntValue = ((Number) function3.invoke(Integer.valueOf(i), Integer.valueOf(iIntValue), Integer.valueOf(iArr[i]))).intValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return iIntValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0;
    }

    public static final float reduceRight(float[] fArr, Function2 function2) {
        int lastIndex = getLastIndex(fArr);
        if (lastIndex >= 0) {
            float fFloatValue = fArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                fFloatValue = ((Number) function2.invoke(Float.valueOf(fArr[i]), Float.valueOf(fFloatValue))).floatValue();
            }
            return fFloatValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0f;
    }

    public static final Float reduceRightIndexedOrNull(float[] fArr, Function3 function3) {
        int lastIndex = getLastIndex(fArr);
        if (lastIndex < 0) {
            return null;
        }
        float fFloatValue = fArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            fFloatValue = ((Number) function3.invoke(Integer.valueOf(i), Float.valueOf(fArr[i]), Float.valueOf(fFloatValue))).floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    public static final List<Boolean> slice(boolean[] zArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(zArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final Set<Float> toSet(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(fArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(fArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Float.valueOf(fArr[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(float[] fArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(fArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (float f : fArr) {
            Pair pair = (Pair) function1.invoke(Float.valueOf(f));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final short first(short[] sArr, Function1 function1) {
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                return s;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (short) 0;
    }

    public static final <T> T last(T[] tArr, Function1 function1) {
        int length = tArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                T t = tArr[length];
                if (!((Boolean) function1.invoke(t)).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return t;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return null;
    }

    public static final <T, R extends Comparable<? super R>> T maxByOrNull(T[] tArr, Function1 function1) {
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        if (lastIndex != 0) {
            Comparable comparable = (Comparable) function1.invoke(t);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    Comparable comparable2 = (Comparable) function1.invoke(t2);
                    if (comparable.compareTo(comparable2) < 0) {
                        t = t2;
                        comparable = comparable2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return t;
    }

    public static final <T, R extends Comparable<? super R>> T minByOrNull(T[] tArr, Function1 function1) {
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = getLastIndex(tArr);
        if (lastIndex != 0) {
            Comparable comparable = (Comparable) function1.invoke(t);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    Comparable comparable2 = (Comparable) function1.invoke(t2);
                    if (comparable.compareTo(comparable2) > 0) {
                        t = t2;
                        comparable = comparable2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return t;
    }

    public static final <S, T extends S> S reduce(T[] tArr, Function2 function2) {
        if (tArr.length != 0) {
            S s = (S) tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    s = (S) function2.invoke(s, tArr[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return null;
    }

    public static final Double reduceRightOrNull(double[] dArr, Function2 function2) {
        int lastIndex = getLastIndex(dArr);
        if (lastIndex < 0) {
            return null;
        }
        double dDoubleValue = dArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            dDoubleValue = ((Number) function2.invoke(Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue))).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final <T> T[] sliceArray(T[] tArr, IntRange intRange) {
        return intRange.isEmpty() ? (T[]) ArraysKt___ArraysJvmKt.copyOfRange(tArr, 0, 0) : (T[]) ArraysKt___ArraysJvmKt.copyOfRange(tArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final Pair<List<Short>, List<Short>> partition(short[] sArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                arrayList.add(Short.valueOf(s));
            } else {
                arrayList2.add(Short.valueOf(s));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final Long reduceIndexedOrNull(long[] jArr, Function3 function3) {
        if (jArr.length == 0) {
            return null;
        }
        long jLongValue = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                jLongValue = ((Number) function3.invoke(Integer.valueOf(i), Long.valueOf(jLongValue), Long.valueOf(jArr[i]))).longValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(jLongValue);
    }

    public static final void shuffle(boolean[] zArr, Random random) {
        for (int lastIndex = getLastIndex(zArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            boolean z = zArr[lastIndex];
            zArr[lastIndex] = zArr[iNextInt];
            zArr[iNextInt] = z;
        }
    }

    public static final Double singleOrNull(double[] dArr, Function1 function1) {
        Double dValueOf = null;
        boolean z = false;
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                if (z) {
                    return null;
                }
                dValueOf = Double.valueOf(d);
                z = true;
            }
        }
        if (z) {
            return dValueOf;
        }
        return null;
    }

    public static final List<Character> slice(char[] cArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(cArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final List<Boolean> takeWhile(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (!((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                break;
            }
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static final <R, V> List<V> zip(float[] fArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(fArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Float.valueOf(fArr[i]), rArr[i]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Double> associateBy(double[] dArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(dArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (double d : dArr) {
            linkedHashMap.put(function1.invoke(Double.valueOf(d)), Double.valueOf(d));
        }
        return linkedHashMap;
    }

    public static final List<Boolean> dropLastWhile(boolean[] zArr, Function1 function1) {
        for (int lastIndex = getLastIndex(zArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Boolean.valueOf(zArr[lastIndex]))).booleanValue()) {
                return take(zArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Boolean> filterIndexed(boolean[] zArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = zArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            boolean z = zArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final int first(int[] iArr, Function1 function1) {
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                return i;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0;
    }

    public static final Boolean lastOrNull(boolean[] zArr, Function1 function1) {
        int length = zArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            boolean z = zArr[length];
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                return Boolean.valueOf(z);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final Float reduceOrNull(float[] fArr, Function2 function2) {
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = ((Number) function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i]))).floatValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    public static final float reduceRightIndexed(float[] fArr, Function3 function3) {
        int lastIndex = getLastIndex(fArr);
        if (lastIndex >= 0) {
            float fFloatValue = fArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                fFloatValue = ((Number) function3.invoke(Integer.valueOf(i), Float.valueOf(fArr[i]), Float.valueOf(fFloatValue))).floatValue();
            }
            return fFloatValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0f;
    }

    public static final void reverse(boolean[] zArr) {
        int length = (zArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(zArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            boolean z = zArr[i];
            zArr[i] = zArr[lastIndex];
            zArr[lastIndex] = z;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final int single(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return 0;
        }
        if (length == 1) {
            return iArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return 0;
    }

    public static byte[] sliceArray(byte[] bArr, IntRange intRange) {
        return intRange.isEmpty() ? new byte[0] : ArraysKt___ArraysJvmKt.copyOfRange(bArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final List<Boolean> takeLastWhile(boolean[] zArr, Function1 function1) {
        for (int lastIndex = getLastIndex(zArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Boolean.valueOf(zArr[lastIndex]))).booleanValue()) {
                return drop(zArr, lastIndex + 1);
            }
        }
        return toList(zArr);
    }

    public static final <K> List<Float> distinctBy(float[] fArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (float f : fArr) {
            if (hashSet.add(function1.invoke(Float.valueOf(f)))) {
                arrayList.add(Float.valueOf(f));
            }
        }
        return arrayList;
    }

    public static final List<Long> dropWhile(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (long j : jArr) {
            if (z) {
                arrayList.add(Long.valueOf(j));
            } else if (!((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                arrayList.add(Long.valueOf(j));
                z = true;
            }
        }
        return arrayList;
    }

    public static final <K, M extends Map<? super K, List<Float>>> M groupByTo(float[] fArr, M m, Function1 function1) {
        for (float f : fArr) {
            Object objInvoke = function1.invoke(Float.valueOf(f));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Float.valueOf(f));
        }
        return m;
    }

    public static final <A extends Appendable> A joinTo(short[] sArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (short s : sArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Short.valueOf(s)));
            } else {
                a.append(String.valueOf((int) s));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final Long maxOrNull(long[] jArr) {
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (j < j2) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    public static final Float maxWithOrNull(float[] fArr, Comparator<? super Float> comparator) {
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f2 = fArr[i];
                if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) < 0) {
                    f = f2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(f);
    }

    public static final Long minOrNull(long[] jArr) {
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (j > j2) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    public static final Float minWithOrNull(float[] fArr, Comparator<? super Float> comparator) {
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f2 = fArr[i];
                if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) > 0) {
                    f = f2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(f);
    }

    public static final double reduceRight(double[] dArr, Function2 function2) {
        int lastIndex = getLastIndex(dArr);
        if (lastIndex >= 0) {
            double dDoubleValue = dArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                dDoubleValue = ((Number) function2.invoke(Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue))).doubleValue();
            }
            return dDoubleValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0d;
    }

    public static final Double reduceRightIndexedOrNull(double[] dArr, Function3 function3) {
        int lastIndex = getLastIndex(dArr);
        if (lastIndex < 0) {
            return null;
        }
        double dDoubleValue = dArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            dDoubleValue = ((Number) function3.invoke(Integer.valueOf(i), Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue))).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final <T> List<T> slice(T[] tArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(tArr[it.next().intValue()]);
        }
        return arrayList;
    }

    public static final Set<Double> toSet(double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(dArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(dArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Double.valueOf(dArr[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(double[] dArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(dArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (double d : dArr) {
            Pair pair = (Pair) function1.invoke(Double.valueOf(d));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static <T> T first(T[] tArr) {
        if (tArr.length != 0) {
            return tArr[0];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return null;
    }

    public static final byte last(byte[] bArr, Function1 function1) {
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                byte b = bArr[length];
                if (!((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return b;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (byte) 0;
    }

    public static final <R extends Comparable<? super R>> short maxByOrThrow(short[] sArr, Function1 function1) {
        if (sArr.length != 0) {
            short s = sArr[0];
            int lastIndex = getLastIndex(sArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Short.valueOf(s));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        short s2 = sArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Short.valueOf(s2));
                        if (comparable.compareTo(comparable2) < 0) {
                            s = s2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    public static final long maxOrThrow(long[] jArr) {
        if (jArr.length != 0) {
            long j = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j2 = jArr[i];
                    if (j < j2) {
                        j = j2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return j;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    public static final float maxWithOrThrow(float[] fArr, Comparator<? super Float> comparator) {
        if (fArr.length != 0) {
            float f = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    float f2 = fArr[i];
                    if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) < 0) {
                        f = f2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return f;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final <R extends Comparable<? super R>> short minByOrThrow(short[] sArr, Function1 function1) {
        if (sArr.length != 0) {
            short s = sArr[0];
            int lastIndex = getLastIndex(sArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Short.valueOf(s));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        short s2 = sArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Short.valueOf(s2));
                        if (comparable.compareTo(comparable2) > 0) {
                            s = s2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    public static final long minOrThrow(long[] jArr) {
        if (jArr.length != 0) {
            long j = jArr[0];
            int lastIndex = getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j2 = jArr[i];
                    if (j > j2) {
                        j = j2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return j;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    public static final float minWithOrThrow(float[] fArr, Comparator<? super Float> comparator) {
        if (fArr.length != 0) {
            float f = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    float f2 = fArr[i];
                    if (comparator.compare(Float.valueOf(f), Float.valueOf(f2)) > 0) {
                        f = f2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return f;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final <S, T extends S> S reduceIndexed(T[] tArr, Function3 function3) {
        if (tArr.length != 0) {
            S s = (S) tArr[0];
            int lastIndex = getLastIndex(tArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    s = (S) function3.invoke(Integer.valueOf(i), s, tArr[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return null;
    }

    public static final Boolean reduceRightOrNull(boolean[] zArr, Function2 function2) {
        int lastIndex = getLastIndex(zArr);
        if (lastIndex < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            zBooleanValue = ((Boolean) function2.invoke(Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue))).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static final Boolean singleOrNull(boolean[] zArr, Function1 function1) {
        Boolean boolValueOf = null;
        boolean z = false;
        for (boolean z2 : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z2))).booleanValue()) {
                if (z) {
                    return null;
                }
                boolValueOf = Boolean.valueOf(z2);
                z = true;
            }
        }
        if (z) {
            return boolValueOf;
        }
        return null;
    }

    public static short[] sliceArray(short[] sArr, IntRange intRange) {
        return intRange.isEmpty() ? new short[0] : ArraysKt___ArraysJvmKt.copyOfRange(sArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final <R, V> List<V> zip(double[] dArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(dArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Double.valueOf(dArr[i]), rArr[i]));
        }
        return arrayList;
    }

    public static final List<Character> filterIndexed(char[] cArr, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char c = cArr[i];
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Character.valueOf(c))).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <K> Map<K, List<Long>> groupBy(long[] jArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j : jArr) {
            Object objInvoke = function1.invoke(Long.valueOf(j));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Long.valueOf(j));
        }
        return linkedHashMap;
    }

    public static final Character lastOrNull(char[] cArr, Function1 function1) {
        int length = cArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            char c = cArr[length];
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                return Character.valueOf(c);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final float reduce(float[] fArr, Function2 function2) {
        if (fArr.length != 0) {
            float fFloatValue = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = ((Number) function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fArr[i]))).floatValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0f;
    }

    public static final <T> List<T> takeLast(T[] tArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = tArr.length;
        if (i >= length) {
            return toList(tArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(tArr[i2]);
        }
        return arrayList;
    }

    public static final List<Character> takeWhile(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (!((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                break;
            }
            arrayList.add(Character.valueOf(c));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Boolean> associateBy(boolean[] zArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(zArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (boolean z : zArr) {
            linkedHashMap.put(function1.invoke(Boolean.valueOf(z)), Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    public static final List<Character> dropLastWhile(char[] cArr, Function1 function1) {
        for (int lastIndex = getLastIndex(cArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Character.valueOf(cArr[lastIndex]))).booleanValue()) {
                return take(cArr, lastIndex + 1);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final Float reduceIndexedOrNull(float[] fArr, Function3 function3) {
        if (fArr.length == 0) {
            return null;
        }
        float fFloatValue = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = ((Number) function3.invoke(Integer.valueOf(i), Float.valueOf(fFloatValue), Float.valueOf(fArr[i]))).floatValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    public static final double reduceRightIndexed(double[] dArr, Function3 function3) {
        int lastIndex = getLastIndex(dArr);
        if (lastIndex >= 0) {
            double dDoubleValue = dArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                dDoubleValue = ((Number) function3.invoke(Integer.valueOf(i), Double.valueOf(dArr[i]), Double.valueOf(dDoubleValue))).doubleValue();
            }
            return dDoubleValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0d;
    }

    public static final void shuffle(char[] cArr, Random random) {
        for (int lastIndex = getLastIndex(cArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            char c = cArr[lastIndex];
            cArr[lastIndex] = cArr[iNextInt];
            cArr[iNextInt] = c;
        }
    }

    public static final long single(long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return 0L;
        }
        if (length == 1) {
            return jArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return 0L;
    }

    public static int[] sliceArray(int[] iArr, IntRange intRange) {
        return intRange.isEmpty() ? new int[0] : ArraysKt___ArraysJvmKt.copyOfRange(iArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final List<Character> takeLastWhile(char[] cArr, Function1 function1) {
        for (int lastIndex = getLastIndex(cArr); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Character.valueOf(cArr[lastIndex]))).booleanValue()) {
                return drop(cArr, lastIndex + 1);
            }
        }
        return toList(cArr);
    }

    public static final float first(float[] fArr, Function1 function1) {
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return f;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0.0f;
    }

    public static final <R extends Comparable<? super R>> Short maxByOrNull(short[] sArr, Function1 function1) {
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = getLastIndex(sArr);
        if (lastIndex == 0) {
            return Short.valueOf(s);
        }
        Comparable comparable = (Comparable) function1.invoke(Short.valueOf(s));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Short.valueOf(s2));
                if (comparable.compareTo(comparable2) < 0) {
                    s = s2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    public static final <R extends Comparable<? super R>> Short minByOrNull(short[] sArr, Function1 function1) {
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = getLastIndex(sArr);
        if (lastIndex == 0) {
            return Short.valueOf(s);
        }
        Comparable comparable = (Comparable) function1.invoke(Short.valueOf(s));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Short.valueOf(s2));
                if (comparable.compareTo(comparable2) > 0) {
                    s = s2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    public static final Double reduceOrNull(double[] dArr, Function2 function2) {
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = ((Number) function2.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i]))).doubleValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final boolean reduceRight(boolean[] zArr, Function2 function2) {
        int lastIndex = getLastIndex(zArr);
        if (lastIndex >= 0) {
            boolean zBooleanValue = zArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                zBooleanValue = ((Boolean) function2.invoke(Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue))).booleanValue();
            }
            return zBooleanValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return false;
    }

    public static final Boolean reduceRightIndexedOrNull(boolean[] zArr, Function3 function3) {
        int lastIndex = getLastIndex(zArr);
        if (lastIndex < 0) {
            return null;
        }
        boolean zBooleanValue = zArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            zBooleanValue = ((Boolean) function3.invoke(Integer.valueOf(i), Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue))).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static final void reverse(char[] cArr) {
        int length = (cArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(cArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            char c = cArr[i];
            cArr[i] = cArr[lastIndex];
            cArr[lastIndex] = c;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final Character singleOrNull(char[] cArr, Function1 function1) {
        Character chValueOf = null;
        boolean z = false;
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                if (z) {
                    return null;
                }
                chValueOf = Character.valueOf(c);
                z = true;
            }
        }
        if (z) {
            return chValueOf;
        }
        return null;
    }

    public static final Set<Boolean> toSet(boolean[] zArr) {
        int length = zArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(zArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(zArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(Boolean.valueOf(zArr[0]));
    }

    public static final <R, V> List<V> zip(boolean[] zArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(zArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Boolean.valueOf(zArr[i]), rArr[i]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(boolean[] zArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(zArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (boolean z : zArr) {
            Pair pair = (Pair) function1.invoke(Boolean.valueOf(z));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final List<Float> dropWhile(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (float f : fArr) {
            if (z) {
                arrayList.add(Float.valueOf(f));
            } else if (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                arrayList.add(Float.valueOf(f));
                z = true;
            }
        }
        return arrayList;
    }

    public static final short last(short[] sArr, Function1 function1) {
        int length = sArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                short s = sArr[length];
                if (!((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return s;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (short) 0;
    }

    public static final Float maxOrNull(float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        float fMax = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fMax = Math.max(fMax, fArr[i]);
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fMax);
    }

    public static final Float minOrNull(float[] fArr) {
        if (fArr.length == 0) {
            return null;
        }
        float fMin = fArr[0];
        int lastIndex = getLastIndex(fArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fMin = Math.min(fMin, fArr[i]);
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fMin);
    }

    public static final Pair<List<Integer>, List<Integer>> partition(int[] iArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            } else {
                arrayList2.add(Integer.valueOf(i));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final Character reduceRightOrNull(char[] cArr, Function2 function2) {
        int lastIndex = getLastIndex(cArr);
        if (lastIndex < 0) {
            return null;
        }
        char cCharValue = cArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharValue = ((Character) function2.invoke(Character.valueOf(cArr[i]), Character.valueOf(cCharValue))).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    public static final <T> List<T> slice(T[] tArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : ArraysKt___ArraysJvmKt.asList(ArraysKt___ArraysJvmKt.copyOfRange(tArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static long[] sliceArray(long[] jArr, IntRange intRange) {
        return intRange.isEmpty() ? new long[0] : ArraysKt___ArraysJvmKt.copyOfRange(jArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final <K> List<Double> distinctBy(double[] dArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (double d : dArr) {
            if (hashSet.add(function1.invoke(Double.valueOf(d)))) {
                arrayList.add(Double.valueOf(d));
            }
        }
        return arrayList;
    }

    public static final double first(double[] dArr, Function1 function1) {
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                return d;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0.0d;
    }

    public static final <K, M extends Map<? super K, List<Double>>> M groupByTo(double[] dArr, M m, Function1 function1) {
        for (double d : dArr) {
            Object objInvoke = function1.invoke(Double.valueOf(d));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Double.valueOf(d));
        }
        return m;
    }

    public static float maxOrThrow(float[] fArr) {
        if (fArr.length != 0) {
            float fMax = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fMax = Math.max(fMax, fArr[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fMax;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final Double maxWithOrNull(double[] dArr, Comparator<? super Double> comparator) {
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d2 = dArr[i];
                if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) < 0) {
                    d = d2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(d);
    }

    public static float minOrThrow(float[] fArr) {
        if (fArr.length != 0) {
            float fMin = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fMin = Math.min(fMin, fArr[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fMin;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final Double minWithOrNull(double[] dArr, Comparator<? super Double> comparator) {
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d2 = dArr[i];
                if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) > 0) {
                    d = d2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(d);
    }

    public static final float reduceIndexed(float[] fArr, Function3 function3) {
        if (fArr.length != 0) {
            float fFloatValue = fArr[0];
            int lastIndex = getLastIndex(fArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = ((Number) function3.invoke(Integer.valueOf(i), Float.valueOf(fFloatValue), Float.valueOf(fArr[i]))).floatValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0f;
    }

    public static <T> List<T> take(T[] tArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= tArr.length) {
            return toList(tArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(tArr[0]);
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (T t : tArr) {
            arrayList.add(t);
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Character> associateBy(char[] cArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(cArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (char c : cArr) {
            linkedHashMap.put(function1.invoke(Character.valueOf(c)), Character.valueOf(c));
        }
        return linkedHashMap;
    }

    public static final <A extends Appendable> A joinTo(int[] iArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (int i3 : iArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Integer.valueOf(i3)));
            } else {
                a.append(String.valueOf(i3));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final double maxWithOrThrow(double[] dArr, Comparator<? super Double> comparator) {
        if (dArr.length != 0) {
            double d = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    double d2 = dArr[i];
                    if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) < 0) {
                        d = d2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return d;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    public static final double minWithOrThrow(double[] dArr, Comparator<? super Double> comparator) {
        if (dArr.length != 0) {
            double d = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    double d2 = dArr[i];
                    if (comparator.compare(Double.valueOf(d), Double.valueOf(d2)) > 0) {
                        d = d2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return d;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    public static final double reduce(double[] dArr, Function2 function2) {
        if (dArr.length != 0) {
            double dDoubleValue = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = ((Number) function2.invoke(Double.valueOf(dDoubleValue), Double.valueOf(dArr[i]))).doubleValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0d;
    }

    public static final boolean reduceRightIndexed(boolean[] zArr, Function3 function3) {
        int lastIndex = getLastIndex(zArr);
        if (lastIndex >= 0) {
            boolean zBooleanValue = zArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                zBooleanValue = ((Boolean) function3.invoke(Integer.valueOf(i), Boolean.valueOf(zArr[i]), Boolean.valueOf(zBooleanValue))).booleanValue();
            }
            return zBooleanValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return false;
    }

    public static final float single(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return 0.0f;
        }
        if (length == 1) {
            return fArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return 0.0f;
    }

    public static final List<Short> slice(short[] sArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Short.valueOf(sArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final float[] sliceArray(float[] fArr, IntRange intRange) {
        return intRange.isEmpty() ? new float[0] : ArraysKt___ArraysJvmKt.copyOfRange(fArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final <R, V> List<V> zip(char[] cArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(cArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Character.valueOf(cArr[i]), rArr[i]));
        }
        return arrayList;
    }

    public static final boolean first(boolean[] zArr, Function1 function1) {
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                return z;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return false;
    }

    public static final Double reduceIndexedOrNull(double[] dArr, Function3 function3) {
        if (dArr.length == 0) {
            return null;
        }
        double dDoubleValue = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = ((Number) function3.invoke(Integer.valueOf(i), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i]))).doubleValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final char reduceRight(char[] cArr, Function2 function2) {
        int lastIndex = getLastIndex(cArr);
        if (lastIndex >= 0) {
            char cCharValue = cArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                cCharValue = ((Character) function2.invoke(Character.valueOf(cArr[i]), Character.valueOf(cCharValue))).charValue();
            }
            return cCharValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (char) 0;
    }

    public static final Character reduceRightIndexedOrNull(char[] cArr, Function3 function3) {
        int lastIndex = getLastIndex(cArr);
        if (lastIndex < 0) {
            return null;
        }
        char cCharValue = cArr[lastIndex];
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharValue = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cArr[i]), Character.valueOf(cCharValue))).charValue();
        }
        return Character.valueOf(cCharValue);
    }

    public static <T> Set<T> toSet(T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length != 1) {
            return (Set) toCollection(tArr, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(tArr.length)));
        }
        return SetsKt__SetsJVMKt.setOf(tArr[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(char[] cArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(cArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (char c : cArr) {
            Pair pair = (Pair) function1.invoke(Character.valueOf(c));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final <K> Map<K, List<Float>> groupBy(float[] fArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f : fArr) {
            Object objInvoke = function1.invoke(Float.valueOf(f));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Float.valueOf(f));
        }
        return linkedHashMap;
    }

    public static final int last(int[] iArr, Function1 function1) {
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                int i2 = iArr[length];
                if (!((Boolean) function1.invoke(Integer.valueOf(i2))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return i2;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0;
    }

    public static final <R extends Comparable<? super R>> int maxByOrThrow(int[] iArr, Function1 function1) {
        if (iArr.length != 0) {
            int i = iArr[0];
            int lastIndex = getLastIndex(iArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Integer.valueOf(i));
                int i2 = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        int i3 = iArr[i2];
                        Comparable comparable2 = (Comparable) function1.invoke(Integer.valueOf(i3));
                        if (comparable.compareTo(comparable2) < 0) {
                            i = i3;
                            comparable = comparable2;
                        }
                        if (i2 == lastIndex) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final <R extends Comparable<? super R>> int minByOrThrow(int[] iArr, Function1 function1) {
        if (iArr.length != 0) {
            int i = iArr[0];
            int lastIndex = getLastIndex(iArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Integer.valueOf(i));
                int i2 = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        int i3 = iArr[i2];
                        Comparable comparable2 = (Comparable) function1.invoke(Integer.valueOf(i3));
                        if (comparable.compareTo(comparable2) > 0) {
                            i = i3;
                            comparable = comparable2;
                        }
                        if (i2 == lastIndex) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final Boolean reduceOrNull(boolean[] zArr, Function2 function2) {
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                zBooleanValue = ((Boolean) function2.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i]))).booleanValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static <T> void reverse(T[] tArr) {
        int length = (tArr.length / 2) - 1;
        if (length < 0) {
            return;
        }
        int lastIndex = getLastIndex(tArr);
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            T t = tArr[i];
            tArr[i] = tArr[lastIndex];
            tArr[lastIndex] = t;
            lastIndex--;
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final double[] sliceArray(double[] dArr, IntRange intRange) {
        return intRange.isEmpty() ? new double[0] : ArraysKt___ArraysJvmKt.copyOfRange(dArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final List<Double> dropWhile(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (double d : dArr) {
            if (z) {
                arrayList.add(Double.valueOf(d));
            } else if (!((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                arrayList.add(Double.valueOf(d));
                z = true;
            }
        }
        return arrayList;
    }

    public static final char first(char[] cArr, Function1 function1) {
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                return c;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (char) 0;
    }

    public static final <T, R, V> List<V> zip(T[] tArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(tArr[i], r));
            i++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V> Map<K, V> associateBy(T[] tArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(tArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (T t : tArr) {
            linkedHashMap.put(function1.invoke(t), function12.invoke(t));
        }
        return linkedHashMap;
    }

    public static final Double maxOrNull(double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        double dMax = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dMax = Math.max(dMax, dArr[i]);
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dMax);
    }

    public static final Double minOrNull(double[] dArr) {
        if (dArr.length == 0) {
            return null;
        }
        double dMin = dArr[0];
        int lastIndex = getLastIndex(dArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dMin = Math.min(dMin, dArr[i]);
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dMin);
    }

    public static final double reduceIndexed(double[] dArr, Function3 function3) {
        if (dArr.length != 0) {
            double dDoubleValue = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dDoubleValue = ((Number) function3.invoke(Integer.valueOf(i), Double.valueOf(dDoubleValue), Double.valueOf(dArr[i]))).doubleValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dDoubleValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return 0.0d;
    }

    public static final char reduceRightIndexed(char[] cArr, Function3 function3) {
        int lastIndex = getLastIndex(cArr);
        if (lastIndex >= 0) {
            char cCharValue = cArr[lastIndex];
            for (int i = lastIndex - 1; i >= 0; i--) {
                cCharValue = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cArr[i]), Character.valueOf(cCharValue))).charValue();
            }
            return cCharValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (char) 0;
    }

    public static final double single(double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return 0.0d;
        }
        if (length == 1) {
            return dArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return 0.0d;
    }

    public static final boolean[] sliceArray(boolean[] zArr, IntRange intRange) {
        return intRange.isEmpty() ? new boolean[0] : ArraysKt___ArraysJvmKt.copyOfRange(zArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final List<Short> takeLast(short[] sArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = sArr.length;
        if (i >= length) {
            return toList(sArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Short.valueOf(sArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Short.valueOf(sArr[i2]));
        }
        return arrayList;
    }

    public static final <K> List<Boolean> distinctBy(boolean[] zArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (hashSet.add(function1.invoke(Boolean.valueOf(z)))) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList;
    }

    public static final <K, M extends Map<? super K, List<Boolean>>> M groupByTo(boolean[] zArr, M m, Function1 function1) {
        for (boolean z : zArr) {
            Object objInvoke = function1.invoke(Boolean.valueOf(z));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Boolean.valueOf(z));
        }
        return m;
    }

    public static final double maxOrThrow(double[] dArr) {
        if (dArr.length != 0) {
            double dMax = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dMax = Math.max(dMax, dArr[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dMax;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    public static final Boolean maxWithOrNull(boolean[] zArr, Comparator<? super Boolean> comparator) {
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i];
                if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) < 0) {
                    z = z2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final double minOrThrow(double[] dArr) {
        if (dArr.length != 0) {
            double dMin = dArr[0];
            int lastIndex = getLastIndex(dArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    dMin = Math.min(dMin, dArr[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return dMin;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    public static final Boolean minWithOrNull(boolean[] zArr, Comparator<? super Boolean> comparator) {
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i];
                if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) > 0) {
                    z = z2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final Pair<List<Long>, List<Long>> partition(long[] jArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (long j : jArr) {
            if (((Boolean) function1.invoke(Long.valueOf(j))).booleanValue()) {
                arrayList.add(Long.valueOf(j));
            } else {
                arrayList2.add(Long.valueOf(j));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final boolean reduce(boolean[] zArr, Function2 function2) {
        if (zArr.length != 0) {
            boolean zBooleanValue = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    zBooleanValue = ((Boolean) function2.invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i]))).booleanValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return zBooleanValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return false;
    }

    public static final List<Integer> slice(int[] iArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static <T> T last(T[] tArr) {
        if (tArr.length != 0) {
            return tArr[getLastIndex(tArr)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return null;
    }

    public static final <R extends Comparable<? super R>> Integer maxByOrNull(int[] iArr, Function1 function1) {
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = getLastIndex(iArr);
        if (lastIndex == 0) {
            return Integer.valueOf(i);
        }
        Comparable comparable = (Comparable) function1.invoke(Integer.valueOf(i));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                Comparable comparable2 = (Comparable) function1.invoke(Integer.valueOf(i3));
                if (comparable.compareTo(comparable2) < 0) {
                    i = i3;
                    comparable = comparable2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static final boolean maxWithOrThrow(boolean[] zArr, Comparator<? super Boolean> comparator) {
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    boolean z2 = zArr[i];
                    if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) < 0) {
                        z = z2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return z;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public static final <R extends Comparable<? super R>> Integer minByOrNull(int[] iArr, Function1 function1) {
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = getLastIndex(iArr);
        if (lastIndex == 0) {
            return Integer.valueOf(i);
        }
        Comparable comparable = (Comparable) function1.invoke(Integer.valueOf(i));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                Comparable comparable2 = (Comparable) function1.invoke(Integer.valueOf(i3));
                if (comparable.compareTo(comparable2) > 0) {
                    i = i3;
                    comparable = comparable2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    public static final boolean minWithOrThrow(boolean[] zArr, Comparator<? super Boolean> comparator) {
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    boolean z2 = zArr[i];
                    if (comparator.compare(Boolean.valueOf(z), Boolean.valueOf(z2)) > 0) {
                        z = z2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return z;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public static final Boolean reduceIndexedOrNull(boolean[] zArr, Function3 function3) {
        if (zArr.length == 0) {
            return null;
        }
        boolean zBooleanValue = zArr[0];
        int lastIndex = getLastIndex(zArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                zBooleanValue = ((Boolean) function3.invoke(Integer.valueOf(i), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i]))).booleanValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static final char[] sliceArray(char[] cArr, IntRange intRange) {
        return intRange.isEmpty() ? new char[0] : ArraysKt___ArraysJvmKt.copyOfRange(cArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final <A extends Appendable> A joinTo(long[] jArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (long j : jArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Long.valueOf(j)));
            } else {
                a.append(String.valueOf(j));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final Character reduceOrNull(char[] cArr, Function2 function2) {
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharValue = ((Character) function2.invoke(Character.valueOf(cCharValue), Character.valueOf(cArr[i]))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharValue);
    }

    public static void reverse(byte[] bArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = bArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            byte b = bArr[i];
            bArr[i] = bArr[i4];
            bArr[i4] = b;
            i4--;
            i++;
        }
    }

    public static final <T, R, V> List<V> zip(T[] tArr, R[] rArr, Function2 function2) {
        int iMin = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(tArr[i], rArr[i]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K> Map<K, T> associateBy(T[] tArr, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(tArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (T t : tArr) {
            linkedHashMap.put(function1.invoke(t), t);
        }
        return linkedHashMap;
    }

    public static final List<Boolean> dropWhile(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (boolean z2 : zArr) {
            if (z) {
                arrayList.add(Boolean.valueOf(z2));
            } else if (!((Boolean) function1.invoke(Boolean.valueOf(z2))).booleanValue()) {
                arrayList.add(Boolean.valueOf(z2));
                z = true;
            }
        }
        return arrayList;
    }

    public static final boolean single(boolean[] zArr) {
        int length = zArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return false;
        }
        if (length == 1) {
            return zArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return false;
    }

    public static final List<Short> take(short[] sArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= sArr.length) {
            return toList(sArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Short.valueOf(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (short s : sArr) {
            arrayList.add(Short.valueOf(s));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final <K> Map<K, List<Double>> groupBy(double[] dArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d : dArr) {
            Object objInvoke = function1.invoke(Double.valueOf(d));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Double.valueOf(d));
        }
        return linkedHashMap;
    }

    public static final float last(float[] fArr, Function1 function1) {
        int length = fArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                float f = fArr[length];
                if (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return f;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0.0f;
    }

    public static final boolean reduceIndexed(boolean[] zArr, Function3 function3) {
        if (zArr.length != 0) {
            boolean zBooleanValue = zArr[0];
            int lastIndex = getLastIndex(zArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    zBooleanValue = ((Boolean) function3.invoke(Integer.valueOf(i), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zArr[i]))).booleanValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return zBooleanValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return false;
    }

    public static final <T, R extends Comparable<? super R>> T maxByOrThrow(T[] tArr, Function1 function1) {
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(t);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        T t2 = tArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(t2);
                        if (comparable.compareTo(comparable2) < 0) {
                            t = t2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final Character maxOrNull(char[] cArr) {
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c2 = cArr[i];
                if (Intrinsics.compare((int) c, (int) c2) < 0) {
                    c = c2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c);
    }

    public static final <T, R extends Comparable<? super R>> T minByOrThrow(T[] tArr, Function1 function1) {
        if (tArr.length != 0) {
            T t = tArr[0];
            int lastIndex = getLastIndex(tArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(t);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        T t2 = tArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(t2);
                        if (comparable.compareTo(comparable2) > 0) {
                            t = t2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final Character minOrNull(char[] cArr) {
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c2 = cArr[i];
                if (Intrinsics.compare((int) c, (int) c2) > 0) {
                    c = c2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c);
    }

    public static final char reduce(char[] cArr, Function2 function2) {
        if (cArr.length != 0) {
            char cCharValue = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    cCharValue = ((Character) function2.invoke(Character.valueOf(cCharValue), Character.valueOf(cArr[i]))).charValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return cCharValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (char) 0;
    }

    public static final List<Long> slice(long[] jArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(jArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final <R, V> List<V> zip(short[] sArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Short.valueOf(sArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <K> List<Character> distinctBy(char[] cArr, Function1 function1) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (char c : cArr) {
            if (hashSet.add(function1.invoke(Character.valueOf(c)))) {
                arrayList.add(Character.valueOf(c));
            }
        }
        return arrayList;
    }

    public static final <K, M extends Map<? super K, List<Character>>> M groupByTo(char[] cArr, M m, Function1 function1) {
        for (char c : cArr) {
            Object objInvoke = function1.invoke(Character.valueOf(c));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Character.valueOf(c));
        }
        return m;
    }

    public static final char maxOrThrow(char[] cArr) {
        if (cArr.length != 0) {
            char c = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c2 = cArr[i];
                    if (Intrinsics.compare((int) c, (int) c2) < 0) {
                        c = c2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return c;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (char) 0;
    }

    public static final Character maxWithOrNull(char[] cArr, Comparator<? super Character> comparator) {
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c2 = cArr[i];
                if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) < 0) {
                    c = c2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c);
    }

    public static final char minOrThrow(char[] cArr) {
        if (cArr.length != 0) {
            char c = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c2 = cArr[i];
                    if (Intrinsics.compare((int) c, (int) c2) > 0) {
                        c = c2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return c;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (char) 0;
    }

    public static final Character minWithOrNull(char[] cArr, Comparator<? super Character> comparator) {
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c2 = cArr[i];
                if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) > 0) {
                    c = c2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c);
    }

    public static final Character reduceIndexedOrNull(char[] cArr, Function3 function3) {
        if (cArr.length == 0) {
            return null;
        }
        char cCharValue = cArr[0];
        int lastIndex = getLastIndex(cArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharValue = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cCharValue), Character.valueOf(cArr[i]))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(short[] sArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(sArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (short s : sArr) {
            linkedHashMap.put(function1.invoke(Short.valueOf(s)), function12.invoke(Short.valueOf(s)));
        }
        return linkedHashMap;
    }

    public static final char maxWithOrThrow(char[] cArr, Comparator<? super Character> comparator) {
        if (cArr.length != 0) {
            char c = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c2 = cArr[i];
                    if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) < 0) {
                        c = c2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return c;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (char) 0;
    }

    public static final char minWithOrThrow(char[] cArr, Comparator<? super Character> comparator) {
        if (cArr.length != 0) {
            char c = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char c2 = cArr[i];
                    if (comparator.compare(Character.valueOf(c), Character.valueOf(c2)) > 0) {
                        c = c2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return c;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (char) 0;
    }

    public static final Pair<List<Float>, List<Float>> partition(float[] fArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                arrayList.add(Float.valueOf(f));
            } else {
                arrayList2.add(Float.valueOf(f));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static void reverse(short[] sArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = sArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            short s = sArr[i];
            sArr[i] = sArr[i4];
            sArr[i4] = s;
            i4--;
            i++;
        }
    }

    public static char single(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return (char) 0;
    }

    public static final List<Character> dropWhile(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (char c : cArr) {
            if (z) {
                arrayList.add(Character.valueOf(c));
            } else if (!((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                arrayList.add(Character.valueOf(c));
                z = true;
            }
        }
        return arrayList;
    }

    public static final double last(double[] dArr, Function1 function1) {
        int length = dArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                double d = dArr[length];
                if (!((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return d;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0.0d;
    }

    public static final List<Integer> takeLast(int[] iArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = iArr.length;
        if (i >= length) {
            return toList(iArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(iArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Integer.valueOf(iArr[i2]));
        }
        return arrayList;
    }

    public static final <A extends Appendable> A joinTo(float[] fArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (float f : fArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Float.valueOf(f)));
            } else {
                a.append(String.valueOf(f));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final char reduceIndexed(char[] cArr, Function3 function3) {
        if (cArr.length != 0) {
            char cCharValue = cArr[0];
            int lastIndex = getLastIndex(cArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    cCharValue = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cCharValue), Character.valueOf(cArr[i]))).charValue();
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return cCharValue;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m("Empty array can't be reduced.");
        return (char) 0;
    }

    public static final <R, V> List<V> zip(int[] iArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Integer.valueOf(iArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R extends Comparable<? super R>> Long maxByOrNull(long[] jArr, Function1 function1) {
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex == 0) {
            return Long.valueOf(j);
        }
        Comparable comparable = (Comparable) function1.invoke(Long.valueOf(j));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Long.valueOf(j2));
                if (comparable.compareTo(comparable2) < 0) {
                    j = j2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    public static final <R extends Comparable<? super R>> Long minByOrNull(long[] jArr, Function1 function1) {
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = getLastIndex(jArr);
        if (lastIndex == 0) {
            return Long.valueOf(j);
        }
        Comparable comparable = (Comparable) function1.invoke(Long.valueOf(j));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Long.valueOf(j2));
                if (comparable.compareTo(comparable2) > 0) {
                    j = j2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    public static final List<Float> slice(float[] fArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(fArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(int[] iArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(iArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i : iArr) {
            linkedHashMap.put(function1.invoke(Integer.valueOf(i)), function12.invoke(Integer.valueOf(i)));
        }
        return linkedHashMap;
    }

    public static final <K> Map<K, List<Boolean>> groupBy(boolean[] zArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z : zArr) {
            Object objInvoke = function1.invoke(Boolean.valueOf(z));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Boolean.valueOf(z));
        }
        return linkedHashMap;
    }

    public static final <T> T single(T[] tArr, Function1 function1) {
        T t = null;
        boolean z = false;
        for (T t2 : tArr) {
            if (((Boolean) function1.invoke(t2)).booleanValue()) {
                if (z) {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return null;
    }

    public static final <T, K, V, M extends Map<? super K, List<V>>> M groupByTo(T[] tArr, M m, Function1 function1, Function1 function12) {
        for (T t : tArr) {
            Object objInvoke = function1.invoke(t);
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(t));
        }
        return m;
    }

    public static final boolean last(boolean[] zArr, Function1 function1) {
        int length = zArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                boolean z = zArr[length];
                if (!((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return z;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return false;
    }

    public static void reverse(int[] iArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = iArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            int i5 = iArr[i];
            iArr[i] = iArr[i4];
            iArr[i4] = i5;
            i4--;
            i++;
        }
    }

    public static final List<Integer> take(int[] iArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= iArr.length) {
            return toList(iArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (int i3 : iArr) {
            arrayList.add(Integer.valueOf(i3));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final <R extends Comparable<? super R>> float maxByOrThrow(float[] fArr, Function1 function1) {
        if (fArr.length != 0) {
            float f = fArr[0];
            int lastIndex = getLastIndex(fArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Float.valueOf(f));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        float f2 = fArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Float.valueOf(f2));
                        if (comparable.compareTo(comparable2) < 0) {
                            f = f2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return f;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final <R extends Comparable<? super R>> float minByOrThrow(float[] fArr, Function1 function1) {
        if (fArr.length != 0) {
            float f = fArr[0];
            int lastIndex = getLastIndex(fArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Float.valueOf(f));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        float f2 = fArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Float.valueOf(f2));
                        if (comparable.compareTo(comparable2) > 0) {
                            f = f2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return f;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final <R, V> List<V> zip(long[] jArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Long.valueOf(jArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final Pair<List<Double>, List<Double>> partition(double[] dArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                arrayList.add(Double.valueOf(d));
            } else {
                arrayList2.add(Double.valueOf(d));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(long[] jArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(jArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (long j : jArr) {
            linkedHashMap.put(function1.invoke(Long.valueOf(j)), function12.invoke(Long.valueOf(j)));
        }
        return linkedHashMap;
    }

    public static final byte single(byte[] bArr, Function1 function1) {
        Byte bValueOf = null;
        boolean z = false;
        for (byte b : bArr) {
            if (((Boolean) function1.invoke(Byte.valueOf(b))).booleanValue()) {
                if (!z) {
                    bValueOf = Byte.valueOf(b);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return (byte) 0;
                }
            }
        }
        if (z) {
            return bValueOf.byteValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (byte) 0;
    }

    public static final List<Double> slice(double[] dArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(dArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final <A extends Appendable> A joinTo(double[] dArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (double d : dArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Double.valueOf(d)));
            } else {
                a.append(String.valueOf(d));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final char last(char[] cArr, Function1 function1) {
        int length = cArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char c = cArr[length];
                if (!((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return c;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (char) 0;
    }

    public static void reverse(long[] jArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = jArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            long j = jArr[i];
            jArr[i] = jArr[i4];
            jArr[i4] = j;
            i4--;
            i++;
        }
    }

    public static final List<Long> takeLast(long[] jArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = jArr.length;
        if (i >= length) {
            return toList(jArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Long.valueOf(jArr[i2]));
        }
        return arrayList;
    }

    public static final <R, V> List<V> zip(float[] fArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Float.valueOf(fArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <K> Map<K, List<Character>> groupBy(char[] cArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c : cArr) {
            Object objInvoke = function1.invoke(Character.valueOf(c));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Character.valueOf(c));
        }
        return linkedHashMap;
    }

    public static final <T, K, M extends Map<? super K, List<T>>> M groupByTo(T[] tArr, M m, Function1 function1) {
        for (T t : tArr) {
            Object objInvoke = function1.invoke(t);
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(t);
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(float[] fArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(fArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (float f : fArr) {
            linkedHashMap.put(function1.invoke(Float.valueOf(f)), function12.invoke(Float.valueOf(f)));
        }
        return linkedHashMap;
    }

    public static final <R extends Comparable<? super R>> Float maxByOrNull(float[] fArr, Function1 function1) {
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int lastIndex = getLastIndex(fArr);
        if (lastIndex == 0) {
            return Float.valueOf(f);
        }
        Comparable comparable = (Comparable) function1.invoke(Float.valueOf(f));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f2 = fArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Float.valueOf(f2));
                if (comparable.compareTo(comparable2) < 0) {
                    f = f2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(f);
    }

    public static final <R extends Comparable<? super R>> Float minByOrNull(float[] fArr, Function1 function1) {
        if (fArr.length == 0) {
            return null;
        }
        float f = fArr[0];
        int lastIndex = getLastIndex(fArr);
        if (lastIndex == 0) {
            return Float.valueOf(f);
        }
        Comparable comparable = (Comparable) function1.invoke(Float.valueOf(f));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f2 = fArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Float.valueOf(f2));
                if (comparable.compareTo(comparable2) > 0) {
                    f = f2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(f);
    }

    public static final List<Boolean> slice(boolean[] zArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(zArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final <R extends Comparable<? super R>> double maxByOrThrow(double[] dArr, Function1 function1) {
        if (dArr.length != 0) {
            double d = dArr[0];
            int lastIndex = getLastIndex(dArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Double.valueOf(d));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        double d2 = dArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Double.valueOf(d2));
                        if (comparable.compareTo(comparable2) < 0) {
                            d = d2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return d;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    public static final <R extends Comparable<? super R>> double minByOrThrow(double[] dArr, Function1 function1) {
        if (dArr.length != 0) {
            double d = dArr[0];
            int lastIndex = getLastIndex(dArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Double.valueOf(d));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        double d2 = dArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Double.valueOf(d2));
                        if (comparable.compareTo(comparable2) > 0) {
                            d = d2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return d;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0d;
    }

    public static final Pair<List<Boolean>, List<Boolean>> partition(boolean[] zArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (boolean z : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                arrayList.add(Boolean.valueOf(z));
            } else {
                arrayList2.add(Boolean.valueOf(z));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final short single(short[] sArr, Function1 function1) {
        Short shValueOf = null;
        boolean z = false;
        for (short s : sArr) {
            if (((Boolean) function1.invoke(Short.valueOf(s))).booleanValue()) {
                if (!z) {
                    shValueOf = Short.valueOf(s);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return (short) 0;
                }
            }
        }
        if (z) {
            return shValueOf.shortValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (short) 0;
    }

    public static final List<Long> take(long[] jArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= jArr.length) {
            return toList(jArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final <R, V> List<V> zip(double[] dArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Double.valueOf(dArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final void reverse(float[] fArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = fArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            float f = fArr[i];
            fArr[i] = fArr[i4];
            fArr[i4] = f;
            i4--;
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(double[] dArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(dArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (double d : dArr) {
            linkedHashMap.put(function1.invoke(Double.valueOf(d)), function12.invoke(Double.valueOf(d)));
        }
        return linkedHashMap;
    }

    public static final <A extends Appendable> A joinTo(boolean[] zArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (boolean z : zArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Boolean.valueOf(z)));
            } else {
                a.append(String.valueOf(z));
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(short[] sArr, M m, Function1 function1, Function1 function12) {
        for (short s : sArr) {
            Object objInvoke = function1.invoke(Short.valueOf(s));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Short.valueOf(s)));
        }
        return m;
    }

    public static final <T, K, V> Map<K, List<V>> groupBy(T[] tArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : tArr) {
            Object objInvoke = function1.invoke(t);
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(t));
        }
        return linkedHashMap;
    }

    public static final List<Character> slice(char[] cArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Character.valueOf(cArr[it.next().intValue()]));
        }
        return arrayList;
    }

    public static final <R, V> List<V> zip(boolean[] zArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Boolean.valueOf(zArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final List<Float> takeLast(float[] fArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = fArr.length;
        if (i >= length) {
            return toList(fArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(fArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Float.valueOf(fArr[i2]));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(boolean[] zArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(zArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (boolean z : zArr) {
            linkedHashMap.put(function1.invoke(Boolean.valueOf(z)), function12.invoke(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    public static final void reverse(double[] dArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = dArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            double d = dArr[i];
            dArr[i] = dArr[i4];
            dArr[i4] = d;
            i4--;
            i++;
        }
    }

    public static final int single(int[] iArr, Function1 function1) {
        Integer numValueOf = null;
        boolean z = false;
        for (int i : iArr) {
            if (((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue()) {
                if (!z) {
                    numValueOf = Integer.valueOf(i);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return 0;
                }
            }
        }
        if (z) {
            return numValueOf.intValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0;
    }

    public static final <R extends Comparable<? super R>> Double maxByOrNull(double[] dArr, Function1 function1) {
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int lastIndex = getLastIndex(dArr);
        if (lastIndex == 0) {
            return Double.valueOf(d);
        }
        Comparable comparable = (Comparable) function1.invoke(Double.valueOf(d));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d2 = dArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Double.valueOf(d2));
                if (comparable.compareTo(comparable2) < 0) {
                    d = d2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(d);
    }

    public static final <R extends Comparable<? super R>> Double minByOrNull(double[] dArr, Function1 function1) {
        if (dArr.length == 0) {
            return null;
        }
        double d = dArr[0];
        int lastIndex = getLastIndex(dArr);
        if (lastIndex == 0) {
            return Double.valueOf(d);
        }
        Comparable comparable = (Comparable) function1.invoke(Double.valueOf(d));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d2 = dArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Double.valueOf(d2));
                if (comparable.compareTo(comparable2) > 0) {
                    d = d2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(d);
    }

    public static final Pair<List<Character>, List<Character>> partition(char[] cArr, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                arrayList.add(Character.valueOf(c));
            } else {
                arrayList2.add(Character.valueOf(c));
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final <R extends Comparable<? super R>> boolean maxByOrThrow(boolean[] zArr, Function1 function1) {
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Boolean.valueOf(z));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        boolean z2 = zArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Boolean.valueOf(z2));
                        if (comparable.compareTo(comparable2) < 0) {
                            z = z2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return z;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public static final <R extends Comparable<? super R>> boolean minByOrThrow(boolean[] zArr, Function1 function1) {
        if (zArr.length != 0) {
            boolean z = zArr[0];
            int lastIndex = getLastIndex(zArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Boolean.valueOf(z));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        boolean z2 = zArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Boolean.valueOf(z2));
                        if (comparable.compareTo(comparable2) > 0) {
                            z = z2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return z;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public static final <R, V> List<V> zip(char[] cArr, Iterable<? extends R> iterable, Function2 function2) {
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(function2.invoke(Character.valueOf(cArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(int[] iArr, M m, Function1 function1, Function1 function12) {
        for (int i : iArr) {
            Object objInvoke = function1.invoke(Integer.valueOf(i));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Integer.valueOf(i)));
        }
        return m;
    }

    public static final <A extends Appendable> A joinTo(char[] cArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (char c : cArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (function1 != null) {
                a.append((CharSequence) function1.invoke(Character.valueOf(c)));
            } else {
                a.append(c);
            }
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final List<Float> take(float[] fArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= fArr.length) {
            return toList(fArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(char[] cArr, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(cArr.length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (char c : cArr) {
            linkedHashMap.put(function1.invoke(Character.valueOf(c)), function12.invoke(Character.valueOf(c)));
        }
        return linkedHashMap;
    }

    public static final <T, K> Map<K, List<T>> groupBy(T[] tArr, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : tArr) {
            Object objInvoke = function1.invoke(t);
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(t);
        }
        return linkedHashMap;
    }

    public static final void reverse(boolean[] zArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = zArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            boolean z = zArr[i];
            zArr[i] = zArr[i4];
            zArr[i4] = z;
            i4--;
            i++;
        }
    }

    public static final <T> T single(T[] tArr) {
        int length = tArr.length;
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
            return null;
        }
        if (length == 1) {
            return tArr[0];
        }
        Path$$ExternalSyntheticBUOutline0.m("Array has more than one element.");
        return null;
    }

    public static final <V> List<V> zip(byte[] bArr, byte[] bArr2, Function2 function2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Byte.valueOf(bArr[i]), Byte.valueOf(bArr2[i])));
        }
        return arrayList;
    }

    public static final List<Double> takeLast(double[] dArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = dArr.length;
        if (i >= length) {
            return toList(dArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Double.valueOf(dArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Double.valueOf(dArr[i2]));
        }
        return arrayList;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(long[] jArr, M m, Function1 function1, Function1 function12) {
        for (long j : jArr) {
            Object objInvoke = function1.invoke(Long.valueOf(j));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Long.valueOf(j)));
        }
        return m;
    }

    public static final <V> List<V> zip(short[] sArr, short[] sArr2, Function2 function2) {
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Short.valueOf(sArr[i]), Short.valueOf(sArr2[i])));
        }
        return arrayList;
    }

    public static final <R extends Comparable<? super R>> Boolean maxByOrNull(boolean[] zArr, Function1 function1) {
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        if (lastIndex == 0) {
            return Boolean.valueOf(z);
        }
        Comparable comparable = (Comparable) function1.invoke(Boolean.valueOf(z));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Boolean.valueOf(z2));
                if (comparable.compareTo(comparable2) < 0) {
                    z = z2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final <R extends Comparable<? super R>> char maxByOrThrow(char[] cArr, Function1 function1) {
        if (cArr.length != 0) {
            char c = cArr[0];
            int lastIndex = getLastIndex(cArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Character.valueOf(c));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        char c2 = cArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(c2));
                        if (comparable.compareTo(comparable2) < 0) {
                            c = c2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return c;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (char) 0;
    }

    public static final <R extends Comparable<? super R>> Boolean minByOrNull(boolean[] zArr, Function1 function1) {
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = getLastIndex(zArr);
        if (lastIndex == 0) {
            return Boolean.valueOf(z);
        }
        Comparable comparable = (Comparable) function1.invoke(Boolean.valueOf(z));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Boolean.valueOf(z2));
                if (comparable.compareTo(comparable2) > 0) {
                    z = z2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final <R extends Comparable<? super R>> char minByOrThrow(char[] cArr, Function1 function1) {
        if (cArr.length != 0) {
            char c = cArr[0];
            int lastIndex = getLastIndex(cArr);
            if (lastIndex != 0) {
                Comparable comparable = (Comparable) function1.invoke(Character.valueOf(c));
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        char c2 = cArr[i];
                        Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(c2));
                        if (comparable.compareTo(comparable2) > 0) {
                            c = c2;
                            comparable = comparable2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
            }
            return c;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (char) 0;
    }

    public static final void reverse(char[] cArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = cArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = (i + i2) / 2;
        if (i == i3) {
            return;
        }
        int i4 = i2 - 1;
        while (i < i3) {
            char c = cArr[i];
            cArr[i] = cArr[i4];
            cArr[i4] = c;
            i4--;
            i++;
        }
    }

    public static final float single(float[] fArr, Function1 function1) {
        Float fValueOf = null;
        boolean z = false;
        for (float f : fArr) {
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                if (!z) {
                    fValueOf = Float.valueOf(f);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return 0.0f;
                }
            }
        }
        if (z) {
            return fValueOf.floatValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0.0f;
    }

    public static final <K, V> Map<K, List<V>> groupBy(short[] sArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (short s : sArr) {
            Object objInvoke = function1.invoke(Short.valueOf(s));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Short.valueOf(s)));
        }
        return linkedHashMap;
    }

    public static final List<Double> take(double[] dArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= dArr.length) {
            return toList(dArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final <V> List<V> zip(int[] iArr, int[] iArr2, Function2 function2) {
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Integer.valueOf(iArr[i]), Integer.valueOf(iArr2[i])));
        }
        return arrayList;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(float[] fArr, M m, Function1 function1, Function1 function12) {
        for (float f : fArr) {
            Object objInvoke = function1.invoke(Float.valueOf(f));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Float.valueOf(f)));
        }
        return m;
    }

    public static final <V> List<V> zip(long[] jArr, long[] jArr2, Function2 function2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Long.valueOf(jArr[i]), Long.valueOf(jArr2[i])));
        }
        return arrayList;
    }

    public static final double single(double[] dArr, Function1 function1) {
        Double dValueOf = null;
        boolean z = false;
        for (double d : dArr) {
            if (((Boolean) function1.invoke(Double.valueOf(d))).booleanValue()) {
                if (!z) {
                    dValueOf = Double.valueOf(d);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return 0.0d;
                }
            }
        }
        if (z) {
            return dValueOf.doubleValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return 0.0d;
    }

    public static final List<Boolean> takeLast(boolean[] zArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = zArr.length;
        if (i >= length) {
            return toList(zArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Boolean.valueOf(zArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Boolean.valueOf(zArr[i2]));
        }
        return arrayList;
    }

    public static final <V> List<V> zip(float[] fArr, float[] fArr2, Function2 function2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Float.valueOf(fArr[i]), Float.valueOf(fArr2[i])));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, List<V>> groupBy(int[] iArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i : iArr) {
            Object objInvoke = function1.invoke(Integer.valueOf(i));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Integer.valueOf(i)));
        }
        return linkedHashMap;
    }

    public static final <R extends Comparable<? super R>> Character maxByOrNull(char[] cArr, Function1 function1) {
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int lastIndex = getLastIndex(cArr);
        if (lastIndex == 0) {
            return Character.valueOf(c);
        }
        Comparable comparable = (Comparable) function1.invoke(Character.valueOf(c));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c2 = cArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(c2));
                if (comparable.compareTo(comparable2) < 0) {
                    c = c2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c);
    }

    public static final <R extends Comparable<? super R>> Character minByOrNull(char[] cArr, Function1 function1) {
        if (cArr.length == 0) {
            return null;
        }
        char c = cArr[0];
        int lastIndex = getLastIndex(cArr);
        if (lastIndex == 0) {
            return Character.valueOf(c);
        }
        Comparable comparable = (Comparable) function1.invoke(Character.valueOf(c));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c2 = cArr[i];
                Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(c2));
                if (comparable.compareTo(comparable2) > 0) {
                    c = c2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c);
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(double[] dArr, M m, Function1 function1, Function1 function12) {
        for (double d : dArr) {
            Object objInvoke = function1.invoke(Double.valueOf(d));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Double.valueOf(d)));
        }
        return m;
    }

    public static final List<Boolean> take(boolean[] zArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= zArr.length) {
            return toList(zArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final <V> List<V> zip(double[] dArr, double[] dArr2, Function2 function2) {
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Double.valueOf(dArr[i]), Double.valueOf(dArr2[i])));
        }
        return arrayList;
    }

    public static final boolean single(boolean[] zArr, Function1 function1) {
        Boolean boolValueOf = null;
        boolean z = false;
        for (boolean z2 : zArr) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z2))).booleanValue()) {
                if (!z) {
                    boolValueOf = Boolean.valueOf(z2);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return false;
                }
            }
        }
        if (z) {
            return boolValueOf.booleanValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return false;
    }

    public static final <V> List<V> zip(boolean[] zArr, boolean[] zArr2, Function2 function2) {
        int iMin = Math.min(zArr.length, zArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Boolean.valueOf(zArr[i]), Boolean.valueOf(zArr2[i])));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, List<V>> groupBy(long[] jArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (long j : jArr) {
            Object objInvoke = function1.invoke(Long.valueOf(j));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Long.valueOf(j)));
        }
        return linkedHashMap;
    }

    public static final List<Character> takeLast(char[] cArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = cArr.length;
        if (i >= length) {
            return toList(cArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Character.valueOf(cArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(Character.valueOf(cArr[i2]));
        }
        return arrayList;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(boolean[] zArr, M m, Function1 function1, Function1 function12) {
        for (boolean z : zArr) {
            Object objInvoke = function1.invoke(Boolean.valueOf(z));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Boolean.valueOf(z)));
        }
        return m;
    }

    public static final <V> List<V> zip(char[] cArr, char[] cArr2, Function2 function2) {
        int iMin = Math.min(cArr.length, cArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Character.valueOf(cArr[i]), Character.valueOf(cArr2[i])));
        }
        return arrayList;
    }

    public static final char single(char[] cArr, Function1 function1) {
        Character chValueOf = null;
        boolean z = false;
        for (char c : cArr) {
            if (((Boolean) function1.invoke(Character.valueOf(c))).booleanValue()) {
                if (!z) {
                    chValueOf = Character.valueOf(c);
                    z = true;
                } else {
                    Path$$ExternalSyntheticBUOutline0.m("Array contains more than one matching element.");
                    return (char) 0;
                }
            }
        }
        if (z) {
            return chValueOf.charValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
        return (char) 0;
    }

    public static final List<Character> take(char[] cArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= cArr.length) {
            return toList(cArr);
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(Character.valueOf(cArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (char c : cArr) {
            arrayList.add(Character.valueOf(c));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static final <T, R> List<Pair<T, R>> zip(T[] tArr, R[] rArr) {
        int iMin = Math.min(tArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(tArr[i], rArr[i]));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, List<V>> groupBy(float[] fArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f : fArr) {
            Object objInvoke = function1.invoke(Float.valueOf(f));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Float.valueOf(f)));
        }
        return linkedHashMap;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(char[] cArr, M m, Function1 function1, Function1 function12) {
        for (char c : cArr) {
            Object objInvoke = function1.invoke(Character.valueOf(c));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Character.valueOf(c)));
        }
        return m;
    }

    public static final <R> List<Pair<Byte, R>> zip(byte[] bArr, R[] rArr) {
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            byte b = bArr[i];
            arrayList.add(TuplesKt.to(Byte.valueOf(b), rArr[i]));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, List<V>> groupBy(double[] dArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (double d : dArr) {
            Object objInvoke = function1.invoke(Double.valueOf(d));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Double.valueOf(d)));
        }
        return linkedHashMap;
    }

    public static final <R> List<Pair<Short, R>> zip(short[] sArr, R[] rArr) {
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            short s = sArr[i];
            arrayList.add(TuplesKt.to(Short.valueOf(s), rArr[i]));
        }
        return arrayList;
    }

    public static final <R> List<Pair<Integer, R>> zip(int[] iArr, R[] rArr) {
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int i2 = iArr[i];
            arrayList.add(TuplesKt.to(Integer.valueOf(i2), rArr[i]));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, List<V>> groupBy(boolean[] zArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (boolean z : zArr) {
            Object objInvoke = function1.invoke(Boolean.valueOf(z));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Boolean.valueOf(z)));
        }
        return linkedHashMap;
    }

    public static final <R> List<Pair<Long, R>> zip(long[] jArr, R[] rArr) {
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            long j = jArr[i];
            arrayList.add(TuplesKt.to(Long.valueOf(j), rArr[i]));
        }
        return arrayList;
    }

    public static final <K, V> Map<K, List<V>> groupBy(char[] cArr, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (char c : cArr) {
            Object objInvoke = function1.invoke(Character.valueOf(c));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Character.valueOf(c)));
        }
        return linkedHashMap;
    }

    public static final <R> List<Pair<Float, R>> zip(float[] fArr, R[] rArr) {
        int iMin = Math.min(fArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            float f = fArr[i];
            arrayList.add(TuplesKt.to(Float.valueOf(f), rArr[i]));
        }
        return arrayList;
    }

    public static final <R> List<Pair<Double, R>> zip(double[] dArr, R[] rArr) {
        int iMin = Math.min(dArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            double d = dArr[i];
            arrayList.add(TuplesKt.to(Double.valueOf(d), rArr[i]));
        }
        return arrayList;
    }

    public static final <R> List<Pair<Boolean, R>> zip(boolean[] zArr, R[] rArr) {
        int iMin = Math.min(zArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            boolean z = zArr[i];
            arrayList.add(TuplesKt.to(Boolean.valueOf(z), rArr[i]));
        }
        return arrayList;
    }

    public static final <R> List<Pair<Character, R>> zip(char[] cArr, R[] rArr) {
        int iMin = Math.min(cArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            char c = cArr[i];
            arrayList.add(TuplesKt.to(Character.valueOf(c), rArr[i]));
        }
        return arrayList;
    }

    public static final <T, R> List<Pair<T, R>> zip(T[] tArr, Iterable<? extends R> iterable) {
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(tArr[i], r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Byte, R>> zip(byte[] bArr, Iterable<? extends R> iterable) {
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Byte.valueOf(bArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Short, R>> zip(short[] sArr, Iterable<? extends R> iterable) {
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Short.valueOf(sArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Integer, R>> zip(int[] iArr, Iterable<? extends R> iterable) {
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(iArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Long, R>> zip(long[] jArr, Iterable<? extends R> iterable) {
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Long.valueOf(jArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Float, R>> zip(float[] fArr, Iterable<? extends R> iterable) {
        int length = fArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Float.valueOf(fArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Double, R>> zip(double[] dArr, Iterable<? extends R> iterable) {
        int length = dArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Double.valueOf(dArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Boolean, R>> zip(boolean[] zArr, Iterable<? extends R> iterable) {
        int length = zArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Boolean.valueOf(zArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final <R> List<Pair<Character, R>> zip(char[] cArr, Iterable<? extends R> iterable) {
        int length = cArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(Character.valueOf(cArr[i]), r));
            i++;
        }
        return arrayList;
    }

    public static final List<Pair<Byte, Byte>> zip(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Byte.valueOf(bArr[i]), Byte.valueOf(bArr2[i])));
        }
        return arrayList;
    }

    public static final List<Pair<Short, Short>> zip(short[] sArr, short[] sArr2) {
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Short.valueOf(sArr[i]), Short.valueOf(sArr2[i])));
        }
        return arrayList;
    }

    public static List<Pair<Integer, Integer>> zip(int[] iArr, int[] iArr2) {
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Integer.valueOf(iArr[i]), Integer.valueOf(iArr2[i])));
        }
        return arrayList;
    }

    public static final List<Pair<Long, Long>> zip(long[] jArr, long[] jArr2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Long.valueOf(jArr[i]), Long.valueOf(jArr2[i])));
        }
        return arrayList;
    }

    public static final List<Pair<Float, Float>> zip(float[] fArr, float[] fArr2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Float.valueOf(fArr[i]), Float.valueOf(fArr2[i])));
        }
        return arrayList;
    }

    public static final List<Pair<Double, Double>> zip(double[] dArr, double[] dArr2) {
        int iMin = Math.min(dArr.length, dArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Double.valueOf(dArr[i]), Double.valueOf(dArr2[i])));
        }
        return arrayList;
    }

    public static final List<Pair<Boolean, Boolean>> zip(boolean[] zArr, boolean[] zArr2) {
        int iMin = Math.min(zArr.length, zArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Boolean.valueOf(zArr[i]), Boolean.valueOf(zArr2[i])));
        }
        return arrayList;
    }

    public static final List<Pair<Character, Character>> zip(char[] cArr, char[] cArr2) {
        int iMin = Math.min(cArr.length, cArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Character.valueOf(cArr[i]), Character.valueOf(cArr2[i])));
        }
        return arrayList;
    }
}
