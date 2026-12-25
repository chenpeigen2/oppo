package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VectorizedCombinedSpec implements VectorizedFiniteAnimationSpec {
    private final List<Pair<Long, VectorizedFiniteAnimationSpec>> animations;

    /* JADX WARN: Multi-variable type inference failed */
    public VectorizedCombinedSpec(List<? extends Pair<Long, ? extends VectorizedFiniteAnimationSpec>> list) {
        this.animations = list;
    }

    public final Pair chooseAnimation(long j) {
        Pair<Long, VectorizedFiniteAnimationSpec> pairPrevious;
        List<Pair<Long, VectorizedFiniteAnimationSpec>> list = this.animations;
        ListIterator<Pair<Long, VectorizedFiniteAnimationSpec>> listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                pairPrevious = null;
                break;
            }
            pairPrevious = listIterator.previous();
            if (((Number) pairPrevious.component1()).longValue() <= j) {
                break;
            }
        }
        Pair<Long, VectorizedFiniteAnimationSpec> pair = pairPrevious;
        return pair == null ? (Pair) CollectionsKt___CollectionsKt.first((List) this.animations) : pair;
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        Pair pair = (Pair) CollectionsKt___CollectionsKt.last((List) this.animations);
        return ((VectorizedFiniteAnimationSpec) pair.component2()).getDurationNanos(animationVector, animationVector2, animationVector3) + ((Number) pair.component1()).longValue();
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public /* bridge */ /* synthetic */ AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return super.getEndVelocity(animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        Pair pairChooseAnimation = chooseAnimation(j);
        return ((VectorizedFiniteAnimationSpec) pairChooseAnimation.component2()).getValueFromNanos(j - ((Number) pairChooseAnimation.component1()).longValue(), animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        Pair pairChooseAnimation = chooseAnimation(j);
        return ((VectorizedFiniteAnimationSpec) pairChooseAnimation.component2()).getVelocityFromNanos(j - ((Number) pairChooseAnimation.component1()).longValue(), animationVector, animationVector2, animationVector3);
    }
}
