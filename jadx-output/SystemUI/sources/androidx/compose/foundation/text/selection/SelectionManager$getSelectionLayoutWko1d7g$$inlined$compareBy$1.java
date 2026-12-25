package androidx.compose.foundation.text.selection;

import androidx.collection.MutableLongIntMap;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: androidx.compose.foundation.text.selection.SelectionManager$getSelectionLayout-Wko1d7g$$inlined$compareBy$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class SelectionManager$getSelectionLayoutWko1d7g$$inlined$compareBy$1 implements Comparator {
    public /* synthetic */ MutableLongIntMap $idToIndexMap$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(this.$idToIndexMap$inlined.get(((Number) obj).longValue())), Integer.valueOf(this.$idToIndexMap$inlined.get(((Number) obj2).longValue())));
    }
}
