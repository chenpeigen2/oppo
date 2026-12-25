package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.FiniteAnimationSpec;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimatorAnimationSpecsKt {
    public static final <T> FiniteAnimationSpec combined(List<? extends Pair<Integer, ? extends FiniteAnimationSpec>> list) {
        return new CombinedSpec(list);
    }

    public static final <T> FiniteAnimationSpec reversed(FiniteAnimationSpec finiteAnimationSpec, int i) {
        return new ReversedSpec(finiteAnimationSpec, i);
    }
}
