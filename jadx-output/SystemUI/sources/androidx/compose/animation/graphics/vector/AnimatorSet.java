package androidx.compose.animation.graphics.vector;

import androidx.collection.MutableScatterMap;
import java.util.Collection;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatorSet extends Animator {
    private final List<Animator> animators;
    private final Ordering ordering;
    public final int totalDuration;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List, java.util.List<? extends androidx.compose.animation.graphics.vector.Animator>, java.util.List<androidx.compose.animation.graphics.vector.Animator>] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public AnimatorSet(List<? extends Animator> list, Ordering ordering) {
        this.animators = list;
        this.ordering = ordering;
        int iOrdinal = ordering.ordinal();
        Animator animator = null;
        int totalDuration = 0;
        int i = 1;
        if (iOrdinal == 0) {
            if (!list.isEmpty()) {
                ?? r8 = list.get(0);
                int totalDuration2 = ((Animator) r8).getTotalDuration();
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
                boolean z = r8;
                if (1 <= lastIndex) {
                    while (true) {
                        Object obj = list.get(i);
                        int totalDuration3 = ((Animator) obj).getTotalDuration();
                        r8 = z;
                        if (totalDuration2 < totalDuration3) {
                            r8 = obj;
                            totalDuration2 = totalDuration3;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                        z = r8;
                    }
                }
                animator = r8;
            }
            Animator animator2 = animator;
            if (animator2 != null) {
                totalDuration = animator2.getTotalDuration();
            }
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                throw null;
            }
            int size = ((Collection) list).size();
            int totalDuration4 = 0;
            while (totalDuration < size) {
                totalDuration4 += ((Animator) list.get(totalDuration)).getTotalDuration();
                totalDuration++;
            }
            totalDuration = totalDuration4;
        }
        this.totalDuration = totalDuration;
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public void collectPropertyValues(MutableScatterMap mutableScatterMap, int i, int i2) {
        int iOrdinal = this.ordering.ordinal();
        int i3 = 0;
        if (iOrdinal == 0) {
            List<Animator> list = this.animators;
            int size = list.size();
            while (i3 < size) {
                list.get(i3).collectPropertyValues(mutableScatterMap, i, i2);
                i3++;
            }
            return;
        }
        if (iOrdinal != 1) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        List<Animator> list2 = this.animators;
        int size2 = list2.size();
        while (i3 < size2) {
            Animator animator = list2.get(i3);
            animator.collectPropertyValues(mutableScatterMap, i, i2);
            i2 += animator.getTotalDuration();
            i3++;
        }
    }

    public final List<Animator> component1() {
        return this.animators;
    }

    public final Ordering component2() {
        return this.ordering;
    }

    public final AnimatorSet copy(List<? extends Animator> list, Ordering ordering) {
        return new AnimatorSet(list, ordering);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimatorSet)) {
            return false;
        }
        AnimatorSet animatorSet = (AnimatorSet) obj;
        return Intrinsics.areEqual(this.animators, animatorSet.animators) && this.ordering == animatorSet.ordering;
    }

    public final List<Animator> getAnimators() {
        return this.animators;
    }

    public final Ordering getOrdering() {
        return this.ordering;
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public int getTotalDuration() {
        return this.totalDuration;
    }

    public final int hashCode() {
        return this.ordering.hashCode() + (this.animators.hashCode() * 31);
    }

    public String toString() {
        return "AnimatorSet(animators=" + this.animators + ", ordering=" + this.ordering + ')';
    }
}
