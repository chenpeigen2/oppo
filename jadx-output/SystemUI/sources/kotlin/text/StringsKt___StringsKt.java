package kotlin.text;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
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
import kotlin.collections.ArraysKt___ArraysKt$$ExternalSyntheticOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterable;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SlidingWindowKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StringsKt___StringsKt extends StringsKt___StringsJvmKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.text.StringsKt___StringsKt$groupingBy$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Grouping {
        public /* synthetic */ Function1 $keySelector;
        public /* synthetic */ CharSequence $this_groupingBy;

        @Override // kotlin.collections.Grouping
        public final Object keyOf(Object obj) {
            Character ch = (Character) obj;
            ch.charValue();
            return this.$keySelector.invoke(ch);
        }

        @Override // kotlin.collections.Grouping
        public final Iterator sourceIterator() {
            return StringsKt__StringsKt.iterator(this.$this_groupingBy);
        }
    }

    public static final boolean all(CharSequence charSequence, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(CharSequence charSequence, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final Iterable<Character> asIterable(CharSequence charSequence) {
        if ((charSequence instanceof String) && ((String) charSequence).length() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        StringsKt___StringsKt$asIterable$$inlined$Iterable$1 stringsKt___StringsKt$asIterable$$inlined$Iterable$1 = new StringsKt___StringsKt$asIterable$$inlined$Iterable$1();
        stringsKt___StringsKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = charSequence;
        VarHandle.storeStoreFence();
        return stringsKt___StringsKt$asIterable$$inlined$Iterable$1;
    }

    public static final Sequence asSequence(CharSequence charSequence) {
        if ((charSequence instanceof String) && ((String) charSequence).length() == 0) {
            return SequencesKt__SequencesKt.emptySequence();
        }
        StringsKt___StringsKt$asSequence$$inlined$Sequence$1 stringsKt___StringsKt$asSequence$$inlined$Sequence$1 = new StringsKt___StringsKt$asSequence$$inlined$Sequence$1();
        stringsKt___StringsKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = charSequence;
        VarHandle.storeStoreFence();
        return stringsKt___StringsKt$asSequence$$inlined$Sequence$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associate(CharSequence charSequence, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(charSequence.length());
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i = 0; i < charSequence.length(); i++) {
            Pair pair = (Pair) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateBy(CharSequence charSequence, Function1 function1, Function1 function12) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(charSequence.length());
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(function1.invoke(Character.valueOf(cCharAt)), function12.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(CharSequence charSequence, M m, Function1 function1, Function1 function12) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(function1.invoke(Character.valueOf(cCharAt)), function12.invoke(Character.valueOf(cCharAt)));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(CharSequence charSequence, M m, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            Pair pair = (Pair) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1);
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <V> Map<Character, V> associateWith(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length();
        if (length > 128) {
            length = 128;
        }
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(length);
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(Character.valueOf(cCharAt), function1.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <V, M extends Map<? super Character, ? super V>> M associateWithTo(CharSequence charSequence, M m, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(Character.valueOf(cCharAt), function1.invoke(Character.valueOf(cCharAt)));
        }
        return m;
    }

    public static List<String> chunked(CharSequence charSequence, int i) {
        return windowed(charSequence, i, i, true);
    }

    public static final Sequence chunkedSequence(CharSequence charSequence, int i) {
        return chunkedSequence(charSequence, i, new StringsKt___StringsKt$$ExternalSyntheticLambda0(2));
    }

    public static final int count(CharSequence charSequence, Function1 function1) {
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i2, function1)).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public static final CharSequence drop(CharSequence charSequence, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(i, charSequence.length());
    }

    public static final CharSequence dropLast(CharSequence charSequence, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length() - i;
        if (length < 0) {
            length = 0;
        }
        return take(charSequence, length);
    }

    public static final String dropLastWhile(String str, Function1 function1) {
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(str); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Character.valueOf(str.charAt(lastIndex)))).booleanValue()) {
                return str.substring(0, lastIndex + 1);
            }
        }
        return "";
    }

    public static final String dropWhile(String str, Function1 function1) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!((Boolean) function1.invoke(Character.valueOf(str.charAt(i)))).booleanValue()) {
                return str.substring(i);
            }
        }
        return "";
    }

    public static final String filter(String str, Function1 function1) throws IOException {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static final String filterIndexed(String str, Function2 function2) throws IOException {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return sb.toString();
    }

    public static final <C extends Appendable> C filterIndexedTo(CharSequence charSequence, C c, Function2 function2) throws IOException {
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Character.valueOf(cCharAt))).booleanValue()) {
                c.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final String filterNot(String str, Function1 function1) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static final <C extends Appendable> C filterNotTo(CharSequence charSequence, C c, Function1 function1) throws IOException {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                c.append(cCharAt);
            }
        }
        return c;
    }

    public static final <C extends Appendable> C filterTo(CharSequence charSequence, C c, Function1 function1) throws IOException {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                c.append(cCharAt);
            }
        }
        return c;
    }

    public static final char first(CharSequence charSequence, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                return cCharAt;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence contains no character matching the predicate.");
        return (char) 0;
    }

    public static final Character firstOrNull(CharSequence charSequence, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    public static final <R> List<R> flatMap(CharSequence charSequence, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < charSequence.length(); i++) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1));
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C flatMapTo(CharSequence charSequence, C c, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1));
        }
        return c;
    }

    public static final <R> R fold(CharSequence charSequence, R r, Function2 function2) {
        for (int i = 0; i < charSequence.length(); i++) {
            r = (R) function2.invoke(r, Character.valueOf(charSequence.charAt(i)));
        }
        return r;
    }

    public static final <R> R foldIndexed(CharSequence charSequence, R r, Function3 function3) {
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, Character.valueOf(charSequence.charAt(i)));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(CharSequence charSequence, R r, Function2 function2) {
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence); lastIndex >= 0; lastIndex--) {
            r = (R) function2.invoke(Character.valueOf(charSequence.charAt(lastIndex)), r);
        }
        return r;
    }

    public static final <R> R foldRightIndexed(CharSequence charSequence, R r, Function3 function3) {
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence); lastIndex >= 0; lastIndex--) {
            r = (R) function3.invoke(Integer.valueOf(lastIndex), Character.valueOf(charSequence.charAt(lastIndex)), r);
        }
        return r;
    }

    public static final void forEach(CharSequence charSequence, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            function1.invoke(Character.valueOf(charSequence.charAt(i)));
        }
    }

    public static final void forEachIndexed(CharSequence charSequence, Function2 function2) {
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            function2.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            i++;
            i2++;
        }
    }

    public static final Character getOrNull(CharSequence charSequence, int i) {
        if (i < 0 || i >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    public static final <K, V> Map<K, List<V>> groupBy(CharSequence charSequence, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Object objInvoke = function1.invoke(Character.valueOf(cCharAt));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(CharSequence charSequence, M m, Function1 function1, Function1 function12) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Object objInvoke = function1.invoke(Character.valueOf(cCharAt));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(Character.valueOf(cCharAt)));
        }
        return m;
    }

    public static final <K> Grouping groupingBy(CharSequence charSequence, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_groupingBy = charSequence;
        anonymousClass1.$keySelector = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final int indexOfFirst(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, length, function1)).booleanValue()) {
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

    public static final char last(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char cCharAt = charSequence.charAt(length);
                if (!((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                    if (i < 0) {
                        break;
                    }
                    length = i;
                } else {
                    return cCharAt;
                }
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence contains no character matching the predicate.");
        return (char) 0;
    }

    public static final Character lastOrNull(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length() - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = charSequence.charAt(length);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final <R> List<R> map(CharSequence charSequence, Function1 function1) {
        ArrayList arrayList = new ArrayList(charSequence.length());
        for (int i = 0; i < charSequence.length(); i++) {
            arrayList.add(function1.invoke(Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    public static final <R> List<R> mapIndexed(CharSequence charSequence, Function2 function2) {
        ArrayList arrayList = new ArrayList(charSequence.length());
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            arrayList.add(function2.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    public static final <R> List<R> mapIndexedNotNull(CharSequence charSequence, Function2 function2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i2 + 1;
            Object objInvoke = function2.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedNotNullTo(CharSequence charSequence, C c, Function2 function2) {
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i2 + 1;
            Object objInvoke = function2.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            if (objInvoke != null) {
                c.add(objInvoke);
            }
            i++;
            i2 = i3;
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapIndexedTo(CharSequence charSequence, C c, Function2 function2) {
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            c.add(function2.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return c;
    }

    public static final <R> List<R> mapNotNull(CharSequence charSequence, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < charSequence.length(); i++) {
            Object objM = StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1);
            if (objM != null) {
                arrayList.add(objM);
            }
        }
        return arrayList;
    }

    public static final <R, C extends Collection<? super R>> C mapNotNullTo(CharSequence charSequence, C c, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            Object objM = StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1);
            if (objM != null) {
                c.add(objM);
            }
        }
        return c;
    }

    public static final <R, C extends Collection<? super R>> C mapTo(CharSequence charSequence, C c, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            c.add(function1.invoke(Character.valueOf(charSequence.charAt(i))));
        }
        return c;
    }

    public static final <R extends Comparable<? super R>> Character maxByOrNull(CharSequence charSequence, Function1 function1) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return Character.valueOf(cCharAt);
        }
        Comparable comparable = (Comparable) function1.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(cCharAt2));
                if (comparable.compareTo(comparable2) < 0) {
                    cCharAt = cCharAt2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final <R extends Comparable<? super R>> char maxByOrThrow(CharSequence charSequence, Function1 function1) {
        if (charSequence.length() == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex != 0) {
            Comparable comparable = (Comparable) function1.invoke(Character.valueOf(cCharAt));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char cCharAt2 = charSequence.charAt(i);
                    Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(cCharAt2));
                    if (comparable.compareTo(comparable2) < 0) {
                        cCharAt = cCharAt2;
                        comparable = comparable2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return cCharAt;
    }

    public static final Character maxOrNull(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (Intrinsics.compare((int) cCharAt, (int) cCharAt2) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final char maxOrThrow(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (Intrinsics.compare((int) cCharAt, (int) cCharAt2) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final Character maxWithOrNull(CharSequence charSequence, Comparator<? super Character> comparator) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final char maxWithOrThrow(CharSequence charSequence, Comparator<? super Character> comparator) {
        if (charSequence.length() == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final <R extends Comparable<? super R>> Character minByOrNull(CharSequence charSequence, Function1 function1) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return Character.valueOf(cCharAt);
        }
        Comparable comparable = (Comparable) function1.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(cCharAt2));
                if (comparable.compareTo(comparable2) > 0) {
                    cCharAt = cCharAt2;
                    comparable = comparable2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final <R extends Comparable<? super R>> char minByOrThrow(CharSequence charSequence, Function1 function1) {
        if (charSequence.length() == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex != 0) {
            Comparable comparable = (Comparable) function1.invoke(Character.valueOf(cCharAt));
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    char cCharAt2 = charSequence.charAt(i);
                    Comparable comparable2 = (Comparable) function1.invoke(Character.valueOf(cCharAt2));
                    if (comparable.compareTo(comparable2) > 0) {
                        cCharAt = cCharAt2;
                        comparable = comparable2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return cCharAt;
    }

    public static final Character minOrNull(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (Intrinsics.compare((int) cCharAt, (int) cCharAt2) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final char minOrThrow(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (Intrinsics.compare((int) cCharAt, (int) cCharAt2) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final Character minWithOrNull(CharSequence charSequence, Comparator<? super Character> comparator) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final char minWithOrThrow(CharSequence charSequence, Comparator<? super Character> comparator) {
        if (charSequence.length() == 0) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final boolean none(CharSequence charSequence, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <S extends CharSequence> S onEach(S s, Function1 function1) {
        for (int i = 0; i < s.length(); i++) {
            function1.invoke(Character.valueOf(s.charAt(i)));
        }
        return s;
    }

    public static final <S extends CharSequence> S onEachIndexed(S s, Function2 function2) {
        int i = 0;
        int i2 = 0;
        while (i < s.length()) {
            function2.invoke(Integer.valueOf(i2), Character.valueOf(s.charAt(i)));
            i++;
            i2++;
        }
        return s;
    }

    public static final Pair<String, String> partition(String str, Function1 function1) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        return new Pair<>(sb.toString(), sb2.toString());
    }

    public static final char random(CharSequence charSequence, Random random) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(random.nextInt(charSequence.length()));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence is empty.");
        return (char) 0;
    }

    public static final Character randomOrNull(CharSequence charSequence, Random random) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(random.nextInt(charSequence.length())));
    }

    public static final char reduce(CharSequence charSequence, Function2 function2) {
        if (charSequence.length() == 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty char sequence can't be reduced.");
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = ((Character) function2.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final char reduceIndexed(CharSequence charSequence, Function3 function3) {
        if (charSequence.length() == 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty char sequence can't be reduced.");
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final Character reduceIndexedOrNull(CharSequence charSequence, Function3 function3) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final Character reduceOrNull(CharSequence charSequence, Function2 function2) {
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = ((Character) function2.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final char reduceRight(CharSequence charSequence, Function2 function2) {
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex < 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty char sequence can't be reduced.");
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = ((Character) function2.invoke(Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt))).charValue();
        }
        return cCharAt;
    }

    public static final char reduceRightIndexed(CharSequence charSequence, Function3 function3) {
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex < 0) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty char sequence can't be reduced.");
            return (char) 0;
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt))).charValue();
        }
        return cCharAt;
    }

    public static final Character reduceRightIndexedOrNull(CharSequence charSequence, Function3 function3) {
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = ((Character) function3.invoke(Integer.valueOf(i), Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt))).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    public static final Character reduceRightOrNull(CharSequence charSequence, Function2 function2) {
        int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence);
        if (lastIndex < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = ((Character) function2.invoke(Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt))).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    public static final CharSequence reversed(CharSequence charSequence) {
        return new StringBuilder(charSequence).reverse();
    }

    public static final <R> List<R> runningFold(CharSequence charSequence, R r, Function2 function2) {
        if (charSequence.length() == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        for (int i = 0; i < charSequence.length(); i++) {
            r = (R) function2.invoke(r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final <R> List<R> runningFoldIndexed(CharSequence charSequence, R r, Function3 function3) {
        if (charSequence.length() == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            r = (R) function3.invoke(Integer.valueOf(i), r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final List<Character> runningReduce(CharSequence charSequence, Function2 function2) {
        if (charSequence.length() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i = 1;
        while (i < length) {
            Character ch = (Character) function2.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)));
            char cCharValue = ch.charValue();
            arrayList.add(ch);
            i++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    public static final List<Character> runningReduceIndexed(CharSequence charSequence, Function3 function3) {
        if (charSequence.length() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i = 1;
        while (i < length) {
            Character ch = (Character) function3.invoke(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)));
            char cCharValue = ch.charValue();
            arrayList.add(ch);
            i++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    public static final <R> List<R> scan(CharSequence charSequence, R r, Function2 function2) {
        if (charSequence.length() == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        for (int i = 0; i < charSequence.length(); i++) {
            r = (R) function2.invoke(r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final <R> List<R> scanIndexed(CharSequence charSequence, R r, Function3 function3) {
        if (charSequence.length() == 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            r = (R) function3.invoke(Integer.valueOf(i), r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    public static final char single(CharSequence charSequence, Function1 function1) {
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                if (z) {
                    Path$$ExternalSyntheticBUOutline0.m("Char sequence contains more than one matching element.");
                    return (char) 0;
                }
                chValueOf = Character.valueOf(cCharAt);
                z = true;
            }
        }
        if (z) {
            return chValueOf.charValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence contains no character matching the predicate.");
        return (char) 0;
    }

    public static final Character singleOrNull(CharSequence charSequence, Function1 function1) {
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                if (z) {
                    return null;
                }
                chValueOf = Character.valueOf(cCharAt);
                z = true;
            }
        }
        if (z) {
            return chValueOf;
        }
        return null;
    }

    public static final CharSequence slice(CharSequence charSequence, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(charSequence.charAt(it.next().intValue()));
        }
        return sb;
    }

    @Deprecated
    public static final int sumBy(CharSequence charSequence, Function1 function1) {
        int iIntValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            iIntValue += ((Number) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).intValue();
        }
        return iIntValue;
    }

    @Deprecated
    public static final double sumByDouble(CharSequence charSequence, Function1 function1) {
        double dDoubleValue = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            dDoubleValue += ((Number) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).doubleValue();
        }
        return dDoubleValue;
    }

    public static final CharSequence take(CharSequence charSequence, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static final CharSequence takeLast(CharSequence charSequence, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(length - i, length);
    }

    public static final CharSequence takeLastWhile(CharSequence charSequence, Function1 function1) {
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, lastIndex, function1)).booleanValue()) {
                return charSequence.subSequence(lastIndex + 1, charSequence.length());
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    public static final CharSequence takeWhile(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return charSequence.subSequence(0, i);
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    public static <C extends Collection<? super Character>> C toCollection(CharSequence charSequence, C c) {
        for (int i = 0; i < charSequence.length(); i++) {
            c.add(Character.valueOf(charSequence.charAt(i)));
        }
        return c;
    }

    public static final HashSet<Character> toHashSet(CharSequence charSequence) {
        int length = charSequence.length();
        if (length > 128) {
            length = 128;
        }
        return (HashSet) toCollection(charSequence, new HashSet(MapsKt__MapsJVMKt.mapCapacity(length)));
    }

    public static List<Character> toList(CharSequence charSequence) {
        int length = charSequence.length();
        return length != 0 ? length != 1 ? toMutableList(charSequence) : CollectionsKt__CollectionsJVMKt.listOf(Character.valueOf(charSequence.charAt(0))) : CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<Character> toMutableList(CharSequence charSequence) {
        return (List) toCollection(charSequence, new ArrayList(charSequence.length()));
    }

    public static final Set<Character> toSet(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length == 1) {
            return SetsKt__SetsJVMKt.setOf(Character.valueOf(charSequence.charAt(0)));
        }
        int length2 = charSequence.length();
        if (length2 > 128) {
            length2 = 128;
        }
        return (Set) toCollection(charSequence, new LinkedHashSet(MapsKt__MapsJVMKt.mapCapacity(length2)));
    }

    public static final <R> List<R> windowed(CharSequence charSequence, int i, int i2, boolean z, Function1 function1) {
        SlidingWindowKt.checkWindowSizeStep(i, i2);
        int length = charSequence.length();
        int i3 = 0;
        ArrayList arrayList = new ArrayList((length / i2) + (length % i2 == 0 ? 0 : 1));
        while (i3 >= 0 && i3 < length) {
            int i4 = i3 + i;
            if (i4 < 0 || i4 > length) {
                if (!z) {
                    break;
                }
                i4 = length;
            }
            arrayList.add(function1.invoke(charSequence.subSequence(i3, i4)));
            i3 += i2;
        }
        return arrayList;
    }

    public static final <R> Sequence windowedSequence(CharSequence charSequence, int i, int i2, boolean z, Function1 function1) {
        SlidingWindowKt.checkWindowSizeStep(i, i2);
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.step(z ? StringsKt__StringsKt.getIndices(charSequence) : RangesKt___RangesKt.until(0, (charSequence.length() - i) + 1), i2));
        StringsKt___StringsKt$$ExternalSyntheticLambda4 stringsKt___StringsKt$$ExternalSyntheticLambda4 = new StringsKt___StringsKt$$ExternalSyntheticLambda4();
        stringsKt___StringsKt$$ExternalSyntheticLambda4.f$0 = i;
        stringsKt___StringsKt$$ExternalSyntheticLambda4.f$1 = charSequence;
        stringsKt___StringsKt$$ExternalSyntheticLambda4.f$2 = function1;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.map(sequenceAsSequence, stringsKt___StringsKt$$ExternalSyntheticLambda4);
    }

    public static final Iterable<IndexedValue> withIndex(CharSequence charSequence) {
        StringsKt___StringsKt$$ExternalSyntheticLambda3 stringsKt___StringsKt$$ExternalSyntheticLambda3 = new StringsKt___StringsKt$$ExternalSyntheticLambda3();
        stringsKt___StringsKt$$ExternalSyntheticLambda3.f$0 = charSequence;
        VarHandle.storeStoreFence();
        return new IndexingIterable(stringsKt___StringsKt$$ExternalSyntheticLambda3);
    }

    public static final <V> List<V> zip(CharSequence charSequence, CharSequence charSequence2, Function2 function2) {
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(function2.invoke(Character.valueOf(charSequence.charAt(i)), Character.valueOf(charSequence2.charAt(i))));
        }
        return arrayList;
    }

    public static final <R> List<R> zipWithNext(CharSequence charSequence, Function2 function2) {
        int length = charSequence.length() - 1;
        if (length < 1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i));
            i++;
            arrayList.add(function2.invoke(chValueOf, Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    public static final <R> List<R> chunked(CharSequence charSequence, int i, Function1 function1) {
        return windowed(charSequence, i, i, true, function1);
    }

    public static final <R> Sequence chunkedSequence(CharSequence charSequence, int i, Function1 function1) {
        return windowedSequence(charSequence, i, i, true, function1);
    }

    public static final boolean any(CharSequence charSequence) {
        return !(charSequence.length() == 0);
    }

    public static final boolean none(CharSequence charSequence) {
        return charSequence.length() == 0;
    }

    public static String dropLast(String str, int i) {
        if (i >= 0) {
            int length = str.length() - i;
            if (length < 0) {
                length = 0;
            }
            return take(str, length);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
        return null;
    }

    public static String take(String str, int i) {
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            return str.substring(0, i);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
        return null;
    }

    public static String takeLast(String str, int i) {
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            return str.substring(length - i);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
        return null;
    }

    public static String drop(String str, int i) {
        if (i >= 0) {
            int length = str.length();
            if (i > length) {
                i = length;
            }
            return str.substring(i);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested character count ", " is less than zero."));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, M extends Map<? super K, ? super Character>> M associateByTo(CharSequence charSequence, M m, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(function1.invoke(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return m;
    }

    public static Character firstOrNull(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    public static final String takeWhile(String str, Function1 function1) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!((Boolean) function1.invoke(Character.valueOf(str.charAt(i)))).booleanValue()) {
                return str.substring(0, i);
            }
        }
        return str;
    }

    public static final CharSequence dropWhile(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static char first(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence is empty.");
        return (char) 0;
    }

    public static final CharSequence dropLastWhile(CharSequence charSequence, Function1 function1) {
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(charSequence); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, lastIndex, function1)).booleanValue()) {
                return charSequence.subSequence(0, lastIndex + 1);
            }
        }
        return "";
    }

    public static char last(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(StringsKt__StringsKt.getLastIndex(charSequence));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence is empty.");
        return (char) 0;
    }

    public static Character lastOrNull(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    public static final CharSequence filter(CharSequence charSequence, Function1 function1) throws IOException {
        StringBuilder sb = new StringBuilder();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    public static final CharSequence filterNot(CharSequence charSequence, Function1 function1) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    public static final String takeLastWhile(String str, Function1 function1) {
        for (int lastIndex = StringsKt__StringsKt.getLastIndex(str); -1 < lastIndex; lastIndex--) {
            if (!((Boolean) function1.invoke(Character.valueOf(str.charAt(lastIndex)))).booleanValue()) {
                return str.substring(lastIndex + 1);
            }
        }
        return str;
    }

    public static final Character singleOrNull(CharSequence charSequence) {
        if (charSequence.length() == 1) {
            return Character.valueOf(charSequence.charAt(0));
        }
        return null;
    }

    public static final String slice(String str, IntRange intRange) {
        return intRange.isEmpty() ? "" : StringsKt__StringsKt.substring(str, intRange);
    }

    public static final <K, M extends Map<? super K, List<Character>>> M groupByTo(CharSequence charSequence, M m, Function1 function1) {
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Object objInvoke = function1.invoke(Character.valueOf(cCharAt));
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(Character.valueOf(cCharAt));
        }
        return m;
    }

    public static final CharSequence slice(CharSequence charSequence, IntRange intRange) {
        return intRange.isEmpty() ? "" : StringsKt__StringsKt.subSequence(charSequence, intRange);
    }

    public static final List<Pair<Character, Character>> zip(CharSequence charSequence, CharSequence charSequence2) {
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(Character.valueOf(charSequence.charAt(i)), Character.valueOf(charSequence2.charAt(i))));
        }
        return arrayList;
    }

    public static final List<Pair<Character, Character>> zipWithNext(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        if (length < 1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            i++;
            arrayList.add(TuplesKt.to(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    public static final Sequence windowedSequence(CharSequence charSequence, int i, int i2, boolean z) {
        return windowedSequence(charSequence, i, i2, z, new StringsKt___StringsKt$$ExternalSyntheticLambda0(1));
    }

    public static final List<String> windowed(CharSequence charSequence, int i, int i2, boolean z) {
        return windowed(charSequence, i, i2, z, new StringsKt___StringsKt$$ExternalSyntheticLambda0(0));
    }

    public static final CharSequence filterIndexed(CharSequence charSequence, Function2 function2) throws IOException {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            int i3 = i2 + 1;
            if (((Boolean) function2.invoke(Integer.valueOf(i2), Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return sb;
    }

    public static final <K> Map<K, List<Character>> groupBy(CharSequence charSequence, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Object objInvoke = function1.invoke(Character.valueOf(cCharAt));
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K> Map<K, Character> associateBy(CharSequence charSequence, Function1 function1) {
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(charSequence.length());
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(function1.invoke(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    public static final char single(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Char sequence is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        Path$$ExternalSyntheticBUOutline0.m("Char sequence has more than one element.");
        return (char) 0;
    }

    public static final Pair<CharSequence, CharSequence> partition(CharSequence charSequence, Function1 function1) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        return new Pair<>(sb, sb2);
    }
}
