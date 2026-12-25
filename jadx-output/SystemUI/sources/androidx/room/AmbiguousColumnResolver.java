package androidx.room;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.ranges.IntRange;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AmbiguousColumnResolver {
    public static final AmbiguousColumnResolver INSTANCE = new AmbiguousColumnResolver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Match {
        private final List<Integer> resultIndices;
        private final IntRange resultRange;

        public Match(IntRange intRange, List<Integer> list) {
            this.resultRange = intRange;
            this.resultIndices = list;
        }

        public final List<Integer> getResultIndices() {
            return this.resultIndices;
        }

        public final IntRange getResultRange() {
            return this.resultRange;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ResultColumn {
        public final int index;
        private final String name;

        public ResultColumn(String str, int i) {
            this.name = str;
            this.index = i;
        }

        public final String component1() {
            return this.name;
        }

        public final ResultColumn copy(String str, int i) {
            return new ResultColumn(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ResultColumn)) {
                return false;
            }
            ResultColumn resultColumn = (ResultColumn) obj;
            return Intrinsics.areEqual(this.name, resultColumn.name) && this.index == resultColumn.index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            return Integer.hashCode(this.index) + (this.name.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ResultColumn(name=");
            sb.append(this.name);
            sb.append(", index=");
            return FloatList$$ExternalSyntheticOutline0.m(sb, this.index, ')');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Solution implements Comparable {
        public static final Companion Companion = new Companion();
        private static final Solution NO_SOLUTION = new Solution(CollectionsKt__CollectionsKt.emptyList(), Integer.MAX_VALUE, Integer.MAX_VALUE);
        public final int coverageOffset;
        private final List<Match> matches;
        public final int overlaps;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final Solution build(List<Match> list) {
                List<Match> list2 = list;
                int i = 0;
                int last = 0;
                for (Match match : list2) {
                    last += ((match.getResultRange().getLast() - match.getResultRange().getFirst()) + 1) - match.getResultIndices().size();
                }
                Iterator<T> it = list2.iterator();
                if (!it.hasNext()) {
                    Regex$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                int first = ((Match) it.next()).getResultRange().getFirst();
                while (it.hasNext()) {
                    int first2 = ((Match) it.next()).getResultRange().getFirst();
                    if (first > first2) {
                        first = first2;
                    }
                }
                Iterator<T> it2 = list2.iterator();
                if (!it2.hasNext()) {
                    Regex$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                int last2 = ((Match) it2.next()).getResultRange().getLast();
                while (it2.hasNext()) {
                    int last3 = ((Match) it2.next()).getResultRange().getLast();
                    if (last2 < last3) {
                        last2 = last3;
                    }
                }
                Iterable intRange = new IntRange(first, last2, 1);
                if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                    Iterator it3 = intRange.iterator();
                    int i2 = 0;
                    while (it3.hasNext()) {
                        int iNextInt = ((IntIterator) it3).nextInt();
                        Iterator<T> it4 = list2.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (((Match) it4.next()).getResultRange().contains(iNextInt)) {
                                i3++;
                            }
                            if (i3 > 1) {
                                i2++;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                    throw null;
                                }
                            }
                        }
                    }
                    i = i2;
                }
                return new Solution(list, last, i);
            }

            public final Solution getNO_SOLUTION() {
                return Solution.NO_SOLUTION;
            }
        }

        public Solution(List<Match> list, int i, int i2) {
            this.matches = list;
            this.coverageOffset = i;
            this.overlaps = i2;
        }

        @Override // java.lang.Comparable
        public int compareTo(Solution solution) {
            int iCompare = Intrinsics.compare(this.overlaps, solution.overlaps);
            return iCompare != 0 ? iCompare : Intrinsics.compare(this.coverageOffset, solution.coverageOffset);
        }

        public final int getCoverageOffset() {
            return this.coverageOffset;
        }

        public final List<Match> getMatches() {
            return this.matches;
        }

        public final int getOverlaps() {
            return this.overlaps;
        }
    }

    public static void dfs(List list, List list2, int i, Function1 function1) {
        ArrayList arrayList = (ArrayList) list;
        if (i == arrayList.size()) {
            function1.invoke(CollectionsKt___CollectionsKt.toList(list2));
            return;
        }
        Iterator it = ((Iterable) arrayList.get(i)).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            INSTANCE.getClass();
            dfs(list, list2, i + 1, function1);
            list2.remove(CollectionsKt__CollectionsKt.getLastIndex(list2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.room.AmbiguousColumnResolver$Solution] */
    public static final int[][] resolve(String[] strArr, String[][] strArr2) {
        int[][] iArr;
        int length = strArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String strM = strArr[i2];
            if (strM.charAt(0) == '`' && strM.charAt(strM.length() - 1) == '`') {
                strM = LayoutNode$$ExternalSyntheticOutline0.m(1, 1, strM);
            }
            strArr[i2] = strM.toLowerCase(Locale.ROOT);
        }
        int length2 = strArr2.length;
        for (int i3 = 0; i3 < length2; i3++) {
            int length3 = strArr2[i3].length;
            for (int i4 = 0; i4 < length3; i4++) {
                String[] strArr3 = strArr2[i3];
                strArr3[i4] = strArr3[i4].toLowerCase(Locale.ROOT);
            }
        }
        Set setCreateSetBuilder = SetsKt__SetsJVMKt.createSetBuilder();
        for (String[] strArr4 : strArr2) {
            CollectionsKt__MutableCollectionsKt.addAll(setCreateSetBuilder, strArr4);
        }
        Set setBuild = SetsKt__SetsJVMKt.build(setCreateSetBuilder);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int length4 = strArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length4) {
            String str = strArr[i5];
            int i7 = i6 + 1;
            if (setBuild.contains(str)) {
                listCreateListBuilder.add(new ResultColumn(str, i6));
            }
            i5++;
            i6 = i7;
        }
        List<ResultColumn> listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        int length5 = strArr2.length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i8 = 0; i8 < length5; i8++) {
            arrayList.add(new ArrayList());
        }
        int length6 = strArr2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length6) {
            String[] strArr5 = strArr2[i9];
            int i11 = i10 + 1;
            AmbiguousColumnResolver ambiguousColumnResolver = INSTANCE;
            AmbiguousColumnResolver$$ExternalSyntheticLambda0 ambiguousColumnResolver$$ExternalSyntheticLambda0 = new AmbiguousColumnResolver$$ExternalSyntheticLambda0();
            ambiguousColumnResolver$$ExternalSyntheticLambda0.f$0 = strArr5;
            ambiguousColumnResolver$$ExternalSyntheticLambda0.f$1 = arrayList;
            ambiguousColumnResolver$$ExternalSyntheticLambda0.f$2 = i10;
            VarHandle.storeStoreFence();
            ambiguousColumnResolver.getClass();
            int length7 = strArr5.length;
            int i12 = i;
            int iHashCode = i12;
            while (i12 < length7) {
                iHashCode += strArr5[i12].hashCode();
                i12++;
            }
            int length8 = strArr5.length;
            Iterator it = listBuild.subList(i, length8).iterator();
            int iHashCode2 = i;
            while (it.hasNext()) {
                iHashCode2 += ((ResultColumn) it.next()).getName().hashCode();
            }
            int i13 = i;
            while (true) {
                if (iHashCode == iHashCode2) {
                    iArr = null;
                    ambiguousColumnResolver$$ExternalSyntheticLambda0.invoke(Integer.valueOf(i13), Integer.valueOf(length8), listBuild.subList(i13, length8));
                } else {
                    iArr = null;
                }
                int i14 = i13 + 1;
                int i15 = length8 + 1;
                if (i15 > listBuild.size()) {
                    break;
                }
                iHashCode2 = (iHashCode2 - ((ResultColumn) listBuild.get(i13)).getName().hashCode()) + ((ResultColumn) listBuild.get(length8)).getName().hashCode();
                i13 = i14;
                length8 = i15;
            }
            if (((List) arrayList.get(i10)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr5.length);
                for (String str2 : strArr5) {
                    List listCreateListBuilder2 = CollectionsKt__CollectionsJVMKt.createListBuilder();
                    for (ResultColumn resultColumn : listBuild) {
                        if (Intrinsics.areEqual(str2, resultColumn.getName())) {
                            listCreateListBuilder2.add(Integer.valueOf(resultColumn.getIndex()));
                        }
                    }
                    List listBuild2 = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder2);
                    if (listBuild2.isEmpty()) {
                        Path$$ExternalSyntheticBUOutline0.m((Object) Bundler$$ExternalSyntheticOutline0.m("Column ", str2, " not found in result"));
                        return iArr;
                    }
                    arrayList2.add(listBuild2);
                }
                AmbiguousColumnResolver ambiguousColumnResolver2 = INSTANCE;
                AmbiguousColumnResolver$$ExternalSyntheticLambda1 ambiguousColumnResolver$$ExternalSyntheticLambda1 = new AmbiguousColumnResolver$$ExternalSyntheticLambda1();
                ambiguousColumnResolver$$ExternalSyntheticLambda1.f$0 = arrayList;
                ambiguousColumnResolver$$ExternalSyntheticLambda1.f$1 = i10;
                VarHandle.storeStoreFence();
                ArrayList arrayList3 = new ArrayList();
                ambiguousColumnResolver2.getClass();
                dfs(arrayList2, arrayList3, 0, ambiguousColumnResolver$$ExternalSyntheticLambda1);
            }
            i9++;
            i10 = i11;
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj = arrayList.get(i16);
                i16++;
                if (((List) obj).isEmpty()) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Failed to find matches for all mappings");
                    return null;
                }
            }
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = Solution.Companion.getNO_SOLUTION();
        AmbiguousColumnResolver ambiguousColumnResolver3 = INSTANCE;
        AmbiguousColumnResolver$$ExternalSyntheticLambda2 ambiguousColumnResolver$$ExternalSyntheticLambda2 = new AmbiguousColumnResolver$$ExternalSyntheticLambda2();
        ambiguousColumnResolver$$ExternalSyntheticLambda2.f$0 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        ArrayList arrayList4 = new ArrayList();
        ambiguousColumnResolver3.getClass();
        dfs(arrayList, arrayList4, 0, ambiguousColumnResolver$$ExternalSyntheticLambda2);
        List<Match> matches = ((Solution) ref$ObjectRef.element).getMatches();
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(matches, 10));
        Iterator<T> it2 = matches.iterator();
        while (it2.hasNext()) {
            arrayList5.add(CollectionsKt___CollectionsKt.toIntArray(((Match) it2.next()).getResultIndices()));
        }
        return (int[][]) arrayList5.toArray(new int[0][]);
    }

    public static final int[][] resolve(List<String> list, String[][] strArr) {
        return resolve((String[]) list.toArray(new String[0]), strArr);
    }
}
