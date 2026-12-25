package kotlin.text;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class StringsKt__StringsKt extends StringsKt__StringsJVMKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.text.StringsKt__StringsKt$iterator$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends CharIterator {
        public /* synthetic */ CharSequence $this_iterator;
        public int index;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.index < this.$this_iterator.length();
        }

        @Override // kotlin.collections.CharIterator
        public final char nextChar() {
            CharSequence charSequence = this.$this_iterator;
            int i = this.index;
            this.index = i + 1;
            return charSequence.charAt(i);
        }
    }

    public static final String commonPrefixWith(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        int i = 0;
        while (i < iMin && CharsKt__CharKt.equals(charSequence.charAt(i), charSequence2.charAt(i), z)) {
            i++;
        }
        int i2 = i - 1;
        if (hasSurrogatePairAt(charSequence, i2) || hasSurrogatePairAt(charSequence2, i2)) {
            i--;
        }
        return charSequence.subSequence(0, i).toString();
    }

    public static final String commonSuffixWith(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        int length = charSequence.length();
        int iMin = Math.min(length, charSequence2.length());
        int i = 0;
        while (i < iMin && CharsKt__CharKt.equals(charSequence.charAt((length - i) - 1), charSequence2.charAt((r1 - i) - 1), z)) {
            i++;
        }
        if (hasSurrogatePairAt(charSequence, (length - i) - 1) || hasSurrogatePairAt(charSequence2, (r1 - i) - 1)) {
            i--;
        }
        return charSequence.subSequence(length - i, length).toString();
    }

    public static boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        if (charSequence2 instanceof String) {
            if (indexOf$default(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (indexOf$StringsKt__StringsKt(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static final boolean contentEqualsIgnoreCaseImpl(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return StringsKt__StringsJVMKt.equals((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!CharsKt__CharKt.equals(charSequence.charAt(i), charSequence2.charAt(i), true)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean contentEqualsImpl(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean endsWith(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? StringsKt__StringsJVMKt.endsWith((String) charSequence, (String) charSequence2, false) : regionMatchesImpl(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static final Pair<Integer, String> findAnyOf(CharSequence charSequence, Collection<String> collection, int i, boolean z) {
        return findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, false);
    }

    public static final Pair findAnyOf$StringsKt__StringsKt(CharSequence charSequence, Collection collection, int i, boolean z, boolean z2) {
        IntProgression intProgressionDownTo;
        Object next;
        Object next2;
        if (z || collection.size() != 1) {
            if (z2) {
                int lastIndex = getLastIndex(charSequence);
                intProgressionDownTo = RangesKt___RangesKt.downTo(i > lastIndex ? lastIndex : i, 0);
            } else {
                intProgressionDownTo = new IntRange(i < 0 ? 0 : i, charSequence.length(), 1);
            }
            if (charSequence instanceof String) {
                int first = intProgressionDownTo.getFirst();
                int last = intProgressionDownTo.getLast();
                int step = intProgressionDownTo.getStep();
                if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                    int i2 = first;
                    while (true) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                            String str = (String) next2;
                            if (StringsKt__StringsJVMKt.regionMatches(str, 0, (String) charSequence, i2, str.length(), z)) {
                                break;
                            }
                        }
                        String str2 = (String) next2;
                        if (str2 == null) {
                            if (i2 == last) {
                                break;
                            }
                            i2 += step;
                        } else {
                            return TuplesKt.to(Integer.valueOf(i2), str2);
                        }
                    }
                }
            } else {
                int first2 = intProgressionDownTo.getFirst();
                int last2 = intProgressionDownTo.getLast();
                int step2 = intProgressionDownTo.getStep();
                if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                    int i3 = first2;
                    while (true) {
                        Iterator it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            String str3 = (String) next;
                            if (regionMatchesImpl(str3, 0, charSequence, i3, str3.length(), z)) {
                                break;
                            }
                        }
                        String str4 = (String) next;
                        if (str4 == null) {
                            if (i3 == last2) {
                                break;
                            }
                            i3 += step2;
                        } else {
                            return TuplesKt.to(Integer.valueOf(i3), str4);
                        }
                    }
                }
            }
        } else {
            String str5 = (String) CollectionsKt___CollectionsKt.single(collection);
            int iIndexOf$default = !z2 ? indexOf$default(charSequence, str5, i, false, 4) : lastIndexOf$default(charSequence, str5, i, 4);
            if (iIndexOf$default >= 0) {
                return TuplesKt.to(Integer.valueOf(iIndexOf$default), str5);
            }
        }
        return null;
    }

    public static final Pair<Integer, String> findLastAnyOf(CharSequence charSequence, Collection<String> collection, int i, boolean z) {
        return findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, true);
    }

    public static IntRange getIndices(CharSequence charSequence) {
        return new IntRange(0, charSequence.length() - 1, 1);
    }

    public static int getLastIndex(CharSequence charSequence) {
        return charSequence.length() - 1;
    }

    public static final boolean hasSurrogatePairAt(CharSequence charSequence, int i) {
        return i >= 0 && i <= charSequence.length() + (-2) && Character.isHighSurrogate(charSequence.charAt(i)) && Character.isLowSurrogate(charSequence.charAt(i + 1));
    }

    public static final int indexOf(CharSequence charSequence, String str, int i, boolean z) {
        return (z || !(charSequence instanceof String)) ? indexOf$StringsKt__StringsKt(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int indexOf$StringsKt__StringsKt(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        IntProgression intProgressionDownTo;
        if (z2) {
            int lastIndex = getLastIndex(charSequence);
            if (i > lastIndex) {
                i = lastIndex;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            intProgressionDownTo = RangesKt___RangesKt.downTo(i, i2);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            intProgressionDownTo = new IntRange(i, i2, 1);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int first = intProgressionDownTo.getFirst();
            int last = intProgressionDownTo.getLast();
            int step = intProgressionDownTo.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                return -1;
            }
            int i3 = first;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (StringsKt__StringsJVMKt.regionMatches(str, 0, (String) charSequence, i3, str.length(), z3)) {
                    return i3;
                }
                if (i3 == last) {
                    return -1;
                }
                i3 += step;
                z = z3;
            }
        } else {
            boolean z4 = z;
            int first2 = intProgressionDownTo.getFirst();
            int last2 = intProgressionDownTo.getLast();
            int step2 = intProgressionDownTo.getStep();
            if ((step2 <= 0 || first2 > last2) && (step2 >= 0 || last2 > first2)) {
                return -1;
            }
            int i4 = first2;
            while (true) {
                boolean z5 = z4;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z4 = z5;
                if (regionMatchesImpl(charSequence4, 0, charSequence3, i4, charSequence2.length(), z5)) {
                    return i4;
                }
                if (i4 == last2) {
                    return -1;
                }
                i4 += step2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static /* synthetic */ int indexOf$default(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return indexOf(charSequence, c, i, z);
    }

    public static final int indexOfAny(CharSequence charSequence, char[] cArr, int i, boolean z) {
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ArraysKt___ArraysKt.single(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int lastIndex = getLastIndex(charSequence);
        if (i > lastIndex) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (CharsKt__CharKt.equals(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == lastIndex) {
                return -1;
            }
            i++;
        }
    }

    public static boolean isBlank(CharSequence charSequence) {
        for (int i = 0; i < charSequence.length(); i++) {
            if (!CharsKt__CharJVMKt.isWhitespace(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final CharIterator iterator(CharSequence charSequence) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_iterator = charSequence;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final int lastIndexOf(CharSequence charSequence, char c, int i, boolean z) {
        return (z || !(charSequence instanceof String)) ? lastIndexOfAny(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static /* synthetic */ int lastIndexOf$default(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = getLastIndex(charSequence);
        }
        return lastIndexOf(charSequence, str, i, false);
    }

    public static final int lastIndexOfAny(CharSequence charSequence, char[] cArr, int i, boolean z) {
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ArraysKt___ArraysKt.single(cArr), i);
        }
        int lastIndex = getLastIndex(charSequence);
        if (i > lastIndex) {
            i = lastIndex;
        }
        while (-1 < i) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (CharsKt__CharKt.equals(c, cCharAt, z)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    public static Sequence lineSequence(CharSequence charSequence) {
        StringsKt__StringsKt$lineSequence$$inlined$Sequence$1 stringsKt__StringsKt$lineSequence$$inlined$Sequence$1 = new StringsKt__StringsKt$lineSequence$$inlined$Sequence$1();
        stringsKt__StringsKt$lineSequence$$inlined$Sequence$1.$this_lineSequence$inlined = charSequence;
        VarHandle.storeStoreFence();
        return stringsKt__StringsKt$lineSequence$$inlined$Sequence$1;
    }

    public static List<String> lines(CharSequence charSequence) {
        return SequencesKt___SequencesKt.toList(lineSequence(charSequence));
    }

    public static final CharSequence padEnd(CharSequence charSequence, int i, char c) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(charSequence);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return sb;
    }

    public static final CharSequence padStart(CharSequence charSequence, int i, char c) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static DelimitedRangesSequence rangesDelimitedBy$StringsKt__StringsKt$default(CharSequence charSequence, String[] strArr, boolean z, int i) {
        requireNonNegativeLimit(i);
        List listAsList = ArraysKt___ArraysJvmKt.asList(strArr);
        StringsKt__StringsKt$$ExternalSyntheticLambda2 stringsKt__StringsKt$$ExternalSyntheticLambda2 = new StringsKt__StringsKt$$ExternalSyntheticLambda2(1);
        stringsKt__StringsKt$$ExternalSyntheticLambda2.f$0 = listAsList;
        stringsKt__StringsKt$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        return new DelimitedRangesSequence(charSequence, 0, i, stringsKt__StringsKt$$ExternalSyntheticLambda2);
    }

    public static final boolean regionMatchesImpl(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!CharsKt__CharKt.equals(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final CharSequence removePrefix(CharSequence charSequence, CharSequence charSequence2) {
        return startsWith(charSequence, charSequence2, false) ? charSequence.subSequence(charSequence2.length(), charSequence.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static final CharSequence removeRange(CharSequence charSequence, int i, int i2) {
        if (i2 < i) {
            EmptyList$$ExternalSyntheticBUOutline0.m(MutableVectorKt$$ExternalSyntheticOutline0.m("End index (", i2, i, ") is less than start index (", ")."));
            return null;
        }
        if (i2 == i) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i2 - i));
        sb.append(charSequence, 0, i);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final CharSequence removeSuffix(CharSequence charSequence, CharSequence charSequence2) {
        return endsWith(charSequence, charSequence2, false) ? charSequence.subSequence(0, charSequence.length() - charSequence2.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static final CharSequence removeSurrounding(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return (charSequence.length() >= charSequence3.length() + charSequence2.length() && startsWith(charSequence, charSequence2, false) && endsWith(charSequence, charSequence3, false)) ? charSequence.subSequence(charSequence2.length(), charSequence.length() - charSequence3.length()) : charSequence.subSequence(0, charSequence.length());
    }

    public static final String replaceAfter(String str, String str2, String str3, String str4) {
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6);
        return iIndexOf$default == -1 ? str4 : replaceRange(str, str2.length() + iIndexOf$default, str.length(), str3).toString();
    }

    public static final String replaceAfterLast(String str, String str2, String str3, String str4) {
        int iLastIndexOf$default = lastIndexOf$default(str, str2, 0, 6);
        return iLastIndexOf$default == -1 ? str4 : replaceRange(str, str2.length() + iLastIndexOf$default, str.length(), str3).toString();
    }

    public static final String replaceBefore(String str, char c, String str2, String str3) {
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6);
        return iIndexOf$default == -1 ? str3 : replaceRange(str, 0, iIndexOf$default, str2).toString();
    }

    public static final String replaceBeforeLast(String str, String str2, String str3, String str4) {
        int iLastIndexOf$default = lastIndexOf$default(str, str2, 0, 6);
        return iLastIndexOf$default == -1 ? str4 : replaceRange(str, 0, iLastIndexOf$default, str3).toString();
    }

    public static CharSequence replaceRange(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        if (i2 < i) {
            EmptyList$$ExternalSyntheticBUOutline0.m(MutableVectorKt$$ExternalSyntheticOutline0.m("End index (", i2, i, ") is less than start index (", ")."));
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void requireNonNegativeLimit(int i) {
        if (i >= 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Limit must be non-negative, but was "));
    }

    public static final List<String> split(CharSequence charSequence, String[] strArr, boolean z, int i) {
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return split$StringsKt__StringsKt(charSequence, str, i, z);
            }
        }
        Iterable iterableAsIterable = SequencesKt___SequencesKt.asIterable(rangesDelimitedBy$StringsKt__StringsKt$default(charSequence, strArr, z, i));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableAsIterable, 10));
        Iterator it = iterableAsIterable.iterator();
        while (it.hasNext()) {
            arrayList.add(substring(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    public static final List split$StringsKt__StringsKt(CharSequence charSequence, String str, int i, boolean z) {
        requireNonNegativeLimit(i);
        int length = 0;
        int iIndexOf = indexOf(charSequence, str, 0, z);
        if (iIndexOf == -1 || i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iIndexOf).toString());
            length = str.length() + iIndexOf;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iIndexOf = indexOf(charSequence, str, length, z);
        } while (iIndexOf != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static final Sequence splitToSequence(CharSequence charSequence, String[] strArr, boolean z, int i) {
        DelimitedRangesSequence delimitedRangesSequenceRangesDelimitedBy$StringsKt__StringsKt$default = rangesDelimitedBy$StringsKt__StringsKt$default(charSequence, strArr, z, i);
        StringsKt__StringsKt$$ExternalSyntheticLambda1 stringsKt__StringsKt$$ExternalSyntheticLambda1 = new StringsKt__StringsKt$$ExternalSyntheticLambda1(1);
        stringsKt__StringsKt$$ExternalSyntheticLambda1.f$0 = charSequence;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.map(delimitedRangesSequenceRangesDelimitedBy$StringsKt__StringsKt$default, stringsKt__StringsKt$$ExternalSyntheticLambda1);
    }

    public static final boolean startsWith(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? StringsKt__StringsJVMKt.startsWith((String) charSequence, (String) charSequence2, false) : regionMatchesImpl(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static final CharSequence subSequence(CharSequence charSequence, IntRange intRange) {
        return charSequence.subSequence(intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final String substring(CharSequence charSequence, IntRange intRange) {
        return charSequence.subSequence(intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1).toString();
    }

    public static String substringAfter(String str, String str2, String str3) {
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6);
        return iIndexOf$default == -1 ? str3 : str.substring(str2.length() + iIndexOf$default, str.length());
    }

    public static String substringAfterLast(String str, String str2, String str3) {
        int iLastIndexOf$default = lastIndexOf$default(str, str2, 0, 6);
        return iLastIndexOf$default == -1 ? str3 : str.substring(str2.length() + iLastIndexOf$default, str.length());
    }

    public static final String substringBefore(String str, char c, String str2) {
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6);
        return iIndexOf$default == -1 ? str2 : str.substring(0, iIndexOf$default);
    }

    public static final String substringBeforeLast(String str, String str2, String str3) {
        int iLastIndexOf$default = lastIndexOf$default(str, str2, 0, 6);
        return iLastIndexOf$default == -1 ? str3 : str.substring(0, iLastIndexOf$default);
    }

    public static final boolean toBooleanStrict(String str) {
        if (Intrinsics.areEqual(str, "true")) {
            return true;
        }
        if (Intrinsics.areEqual(str, "false")) {
            return false;
        }
        Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("The string doesn't represent a boolean value: ", str));
        return false;
    }

    public static Boolean toBooleanStrictOrNull(String str) {
        if (Intrinsics.areEqual(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final String trim(String str, Function1 function1) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zBooleanValue = ((Boolean) function1.invoke(Character.valueOf(str.charAt(!z ? i : length)))).booleanValue();
            if (z) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static final String trimEnd(String str, Function1 function1) {
        CharSequence charSequenceSubSequence;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!((Boolean) function1.invoke(Character.valueOf(str.charAt(length)))).booleanValue()) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static final String trimStart(String str, Function1 function1) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!((Boolean) function1.invoke(Character.valueOf(str.charAt(i)))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                break;
            }
            i++;
        }
        return charSequenceSubSequence.toString();
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, String[] strArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return split(charSequence, strArr, false, i);
    }

    public static /* synthetic */ int lastIndexOf$default(CharSequence charSequence, char c) {
        return lastIndexOf(charSequence, c, getLastIndex(charSequence), false);
    }

    public static final String substringBefore(String str, String str2, String str3) {
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6);
        return iIndexOf$default == -1 ? str3 : str.substring(0, iIndexOf$default);
    }

    public static final String substringBeforeLast(String str, char c, String str2) {
        int iLastIndexOf$default = lastIndexOf$default(str, c);
        return iLastIndexOf$default == -1 ? str2 : str.substring(0, iLastIndexOf$default);
    }

    public static /* synthetic */ int indexOf$default(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return indexOf(charSequence, str, i, z);
    }

    public static final String replaceBefore(String str, String str2, String str3, String str4) {
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6);
        return iIndexOf$default == -1 ? str4 : replaceRange(str, 0, iIndexOf$default, str3).toString();
    }

    public static final String replaceBeforeLast(String str, char c, String str2, String str3) {
        int iLastIndexOf$default = lastIndexOf$default(str, c);
        return iLastIndexOf$default == -1 ? str3 : replaceRange(str, 0, iLastIndexOf$default, str2).toString();
    }

    public static final Sequence splitToSequence(CharSequence charSequence, char[] cArr, boolean z, int i) {
        DelimitedRangesSequence delimitedRangesSequenceRangesDelimitedBy$StringsKt__StringsKt$default = rangesDelimitedBy$StringsKt__StringsKt$default(charSequence, cArr, z, i);
        StringsKt__StringsKt$$ExternalSyntheticLambda1 stringsKt__StringsKt$$ExternalSyntheticLambda1 = new StringsKt__StringsKt$$ExternalSyntheticLambda1(0);
        stringsKt__StringsKt$$ExternalSyntheticLambda1.f$0 = charSequence;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.map(delimitedRangesSequenceRangesDelimitedBy$StringsKt__StringsKt$default, stringsKt__StringsKt$$ExternalSyntheticLambda1);
    }

    public static final String substringAfter(String str, char c, String str2) {
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6);
        return iIndexOf$default == -1 ? str2 : str.substring(iIndexOf$default + 1, str.length());
    }

    public static String substringAfterLast(String str, char c, String str2) {
        int iLastIndexOf$default = lastIndexOf$default(str, c);
        return iLastIndexOf$default == -1 ? str2 : str.substring(iLastIndexOf$default + 1, str.length());
    }

    public static final int lastIndexOf(CharSequence charSequence, String str, int i, boolean z) {
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(str, i);
        }
        return indexOf$StringsKt__StringsKt(charSequence, str, i, 0, z, true);
    }

    public static DelimitedRangesSequence rangesDelimitedBy$StringsKt__StringsKt$default(CharSequence charSequence, char[] cArr, boolean z, int i) {
        requireNonNegativeLimit(i);
        StringsKt__StringsKt$$ExternalSyntheticLambda2 stringsKt__StringsKt$$ExternalSyntheticLambda2 = new StringsKt__StringsKt$$ExternalSyntheticLambda2(0);
        stringsKt__StringsKt$$ExternalSyntheticLambda2.f$0 = cArr;
        stringsKt__StringsKt$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        return new DelimitedRangesSequence(charSequence, 0, i, stringsKt__StringsKt$$ExternalSyntheticLambda2);
    }

    public static String substring(String str, IntRange intRange) {
        return str.substring(intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final int indexOf(CharSequence charSequence, char c, int i, boolean z) {
        return (z || !(charSequence instanceof String)) ? indexOfAny(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final String replaceAfter(String str, char c, String str2, String str3) {
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6);
        return iIndexOf$default == -1 ? str3 : replaceRange(str, iIndexOf$default + 1, str.length(), str2).toString();
    }

    public static final String replaceAfterLast(String str, char c, String str2, String str3) {
        int iLastIndexOf$default = lastIndexOf$default(str, c);
        return iLastIndexOf$default == -1 ? str3 : replaceRange(str, iLastIndexOf$default + 1, str.length(), str2).toString();
    }

    public static String removePrefix(String str, CharSequence charSequence) {
        return startsWith((CharSequence) str, charSequence, false) ? str.substring(charSequence.length()) : str;
    }

    public static String removeSuffix(String str, CharSequence charSequence) {
        return endsWith((CharSequence) str, charSequence, false) ? str.substring(0, str.length() - charSequence.length()) : str;
    }

    public static final boolean contains(CharSequence charSequence, char c, boolean z) {
        return indexOf$default(charSequence, c, 0, z, 2) >= 0;
    }

    public static final boolean startsWith(CharSequence charSequence, char c, boolean z) {
        return charSequence.length() > 0 && CharsKt__CharKt.equals(charSequence.charAt(0), c, z);
    }

    public static final boolean startsWith(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        if (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return StringsKt__StringsJVMKt.startsWith((String) charSequence, (String) charSequence2, i, false);
        }
        return regionMatchesImpl(charSequence, i, charSequence2, 0, charSequence2.length(), z);
    }

    public static final CharSequence replaceRange(CharSequence charSequence, IntRange intRange, CharSequence charSequence2) {
        return replaceRange(charSequence, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1, charSequence2);
    }

    public static final boolean endsWith(CharSequence charSequence, char c, boolean z) {
        return charSequence.length() > 0 && CharsKt__CharKt.equals(charSequence.charAt(getLastIndex(charSequence)), c, z);
    }

    public static final CharSequence trimStart(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, i, function1)).booleanValue()) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static final CharSequence trimEnd(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, length, function1)).booleanValue()) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static final CharSequence trimStart(CharSequence charSequence, char... cArr) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!ArraysKt___ArraysKt.contains(cArr, charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static final CharSequence removeRange(CharSequence charSequence, IntRange intRange) {
        return removeRange(charSequence, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1);
    }

    public static final int lastIndexOfAny(CharSequence charSequence, Collection<String> collection, int i, boolean z) {
        Pair pairFindAnyOf$StringsKt__StringsKt = findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, true);
        if (pairFindAnyOf$StringsKt__StringsKt != null) {
            return ((Number) pairFindAnyOf$StringsKt__StringsKt.getFirst()).intValue();
        }
        return -1;
    }

    public static final String removeSurrounding(String str, CharSequence charSequence, CharSequence charSequence2) {
        return (str.length() >= charSequence2.length() + charSequence.length() && startsWith((CharSequence) str, charSequence, false) && endsWith((CharSequence) str, charSequence2, false)) ? str.substring(charSequence.length(), str.length() - charSequence2.length()) : str;
    }

    public static final CharSequence trimEnd(CharSequence charSequence, char... cArr) {
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!ArraysKt___ArraysKt.contains(cArr, charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static final String padEnd(String str, int i, char c) {
        return padEnd((CharSequence) str, i, c).toString();
    }

    public static String padStart(String str, int i, char c) {
        return padStart((CharSequence) str, i, c).toString();
    }

    public static final String trimStart(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i < length) {
                if (!ArraysKt___ArraysKt.contains(cArr, str.charAt(i))) {
                    charSequenceSubSequence = str.subSequence(i, str.length());
                    break;
                }
                i++;
            } else {
                charSequenceSubSequence = "";
                break;
            }
        }
        return charSequenceSubSequence.toString();
    }

    public static final int indexOfAny(CharSequence charSequence, Collection<String> collection, int i, boolean z) {
        Pair pairFindAnyOf$StringsKt__StringsKt = findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, false);
        if (pairFindAnyOf$StringsKt__StringsKt != null) {
            return ((Number) pairFindAnyOf$StringsKt__StringsKt.getFirst()).intValue();
        }
        return -1;
    }

    public static final CharSequence trim(CharSequence charSequence, Function1 function1) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zBooleanValue = ((Boolean) StringsKt__StringsKt$$ExternalSyntheticOutline0.m(charSequence, !z ? i : length, function1)).booleanValue();
            if (z) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final CharSequence removeSurrounding(CharSequence charSequence, CharSequence charSequence2) {
        return removeSurrounding(charSequence, charSequence2, charSequence2);
    }

    public static final String removeSurrounding(String str, CharSequence charSequence) {
        return removeSurrounding(str, charSequence, charSequence);
    }

    public static String trimEnd(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!ArraysKt___ArraysKt.contains(cArr, str.charAt(length))) {
                    charSequenceSubSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = "";
        } else {
            charSequenceSubSequence = "";
        }
        return charSequenceSubSequence.toString();
    }

    public static final CharSequence trim(CharSequence charSequence, char... cArr) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zContains = ArraysKt___ArraysKt.contains(cArr, charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zContains) {
                    break;
                }
                length--;
            } else if (zContains) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final CharSequence trimStart(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!CharsKt__CharJVMKt.isWhitespace(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static final List<String> split(CharSequence charSequence, char[] cArr, boolean z, int i) {
        if (cArr.length == 1) {
            return split$StringsKt__StringsKt(charSequence, String.valueOf(cArr[0]), i, z);
        }
        Iterable iterableAsIterable = SequencesKt___SequencesKt.asIterable(rangesDelimitedBy$StringsKt__StringsKt$default(charSequence, cArr, z, i));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableAsIterable, 10));
        Iterator it = iterableAsIterable.iterator();
        while (it.hasNext()) {
            arrayList.add(substring(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    public static final String trim(String str, char... cArr) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zContains = ArraysKt___ArraysKt.contains(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zContains) {
                    break;
                }
                length--;
            } else if (zContains) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static CharSequence trimEnd(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!CharsKt__CharJVMKt.isWhitespace(charSequence.charAt(length))) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static CharSequence trim(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zIsWhitespace = CharsKt__CharJVMKt.isWhitespace(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zIsWhitespace) {
                    break;
                }
                length--;
            } else if (zIsWhitespace) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }
}
