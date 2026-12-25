package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CombinedSpec implements FiniteAnimationSpec {
    private final List<Pair<Integer, FiniteAnimationSpec>> specs;

    /* JADX WARN: Multi-variable type inference failed */
    public CombinedSpec(List<? extends Pair<Integer, ? extends FiniteAnimationSpec>> list) {
        this.specs = list;
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends AnimationVector> VectorizedFiniteAnimationSpec vectorize(TwoWayConverter twoWayConverter) {
        List<Pair<Integer, FiniteAnimationSpec>> list = this.specs;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(TuplesKt.to(Long.valueOf(((Number) r3.component1()).intValue() * 1000000), ((FiniteAnimationSpec) list.get(i).component2()).vectorize(twoWayConverter)));
        }
        return new VectorizedCombinedSpec(arrayList);
    }
}
