package androidx.compose.ui.semantics;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.node.LayoutNode;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SemanticsSortKt {
    private static final Function2 UnmergedConfigComparator;
    private static final Comparator<SemanticsNode>[] semanticComparators;

    static {
        Comparator<SemanticsNode>[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            Comparator comparator = i == 0 ? RtlBoundsComparator.INSTANCE : LtrBoundsComparator.INSTANCE;
            Comparator<LayoutNode> zComparator$ui = LayoutNode.Companion.getZComparator$ui();
            SemanticsSortKt$special$$inlined$thenBy$1 semanticsSortKt$special$$inlined$thenBy$1 = new SemanticsSortKt$special$$inlined$thenBy$1();
            semanticsSortKt$special$$inlined$thenBy$1.$this_thenBy = comparator;
            semanticsSortKt$special$$inlined$thenBy$1.$comparator = zComparator$ui;
            VarHandle.storeStoreFence();
            SemanticsSortKt$special$$inlined$thenBy$2 semanticsSortKt$special$$inlined$thenBy$2 = new SemanticsSortKt$special$$inlined$thenBy$2();
            semanticsSortKt$special$$inlined$thenBy$2.$this_thenBy = semanticsSortKt$special$$inlined$thenBy$1;
            VarHandle.storeStoreFence();
            comparatorArr[i] = semanticsSortKt$special$$inlined$thenBy$2;
            i++;
        }
        semanticComparators = comparatorArr;
        UnmergedConfigComparator = new Function2() { // from class: androidx.compose.ui.semantics.SemanticsSortKt$UnmergedConfigComparator$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SemanticsConfiguration unmergedConfig$ui = ((SemanticsNode) obj).getUnmergedConfig$ui();
                SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
                return Integer.valueOf(Float.compare(((Number) unmergedConfig$ui.getOrElse(semanticsProperties.getTraversalIndex(), new Function0() { // from class: androidx.compose.ui.semantics.SemanticsSortKt$UnmergedConfigComparator$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        return Float.valueOf(0.0f);
                    }
                })).floatValue(), ((Number) ((SemanticsNode) obj2).getUnmergedConfig$ui().getOrElse(semanticsProperties.getTraversalIndex(), new Function0() { // from class: androidx.compose.ui.semantics.SemanticsSortKt$UnmergedConfigComparator$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Object invoke() {
                        return Float.valueOf(0.0f);
                    }
                })).floatValue()));
            }
        };
    }

    public static final void geometryDepthFirstSearch(SemanticsNode semanticsNode, ArrayList arrayList, Function1 function1, Function1 function12, MutableIntObjectMap mutableIntObjectMap) {
        boolean zBooleanValue = ((Boolean) semanticsNode.getUnmergedConfig$ui().getOrElse(SemanticsProperties.INSTANCE.getIsTraversalGroup(), new Function0() { // from class: androidx.compose.ui.semantics.SemanticsSortKt$geometryDepthFirstSearch$isTraversalGroup$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Boolean.FALSE;
            }
        })).booleanValue();
        if ((zBooleanValue || ((Boolean) function12.invoke(semanticsNode)).booleanValue()) && ((Boolean) function1.invoke(semanticsNode)).booleanValue()) {
            arrayList.add(semanticsNode);
        }
        if (zBooleanValue) {
            mutableIntObjectMap.set(semanticsNode.getId(), subtreeSortedByGeometryGrouping(semanticsNode, function1, function12, semanticsNode.getChildren()));
            return;
        }
        List<SemanticsNode> children = semanticsNode.getChildren();
        int size = children.size();
        for (int i = 0; i < size; i++) {
            geometryDepthFirstSearch(children.get(i), arrayList, function1, function12, mutableIntObjectMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae A[EDGE_INSN: B:49:0x00ae->B:29:0x00ae BREAK  A[LOOP:1: B:18:0x004d->B:28:0x00ab]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4 A[LOOP:0: B:9:0x0027->B:31:0x00c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8 A[EDGE_INSN: B:47:0x00c8->B:32:0x00c8 BREAK  A[LOOP:0: B:9:0x0027->B:31:0x00c4], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<androidx.compose.ui.semantics.SemanticsNode> sortByGeometryGroupings(androidx.compose.ui.semantics.SemanticsNode r16, java.util.List<androidx.compose.ui.semantics.SemanticsNode> r17, kotlin.jvm.functions.Function1 r18, androidx.collection.IntObjectMap r19) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.semantics.SemanticsSortKt.sortByGeometryGroupings(androidx.compose.ui.semantics.SemanticsNode, java.util.List, kotlin.jvm.functions.Function1, androidx.collection.IntObjectMap):java.util.List");
    }

    public static final List<SemanticsNode> subtreeSortedByGeometryGrouping(SemanticsNode semanticsNode, Function1 function1, Function1 function12, List<SemanticsNode> list) {
        MutableIntObjectMap mutableIntObjectMapMutableIntObjectMapOf = IntObjectMapKt.mutableIntObjectMapOf();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            geometryDepthFirstSearch(list.get(i), arrayList, function1, function12, mutableIntObjectMapMutableIntObjectMapOf);
        }
        return sortByGeometryGroupings(semanticsNode, arrayList, function12, mutableIntObjectMapMutableIntObjectMapOf);
    }
}
