package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntOffset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LazyGridItemScope {
    static /* synthetic */ Modifier animateItem$default(LazyGridItemScope lazyGridItemScope, Modifier modifier, SpringSpec springSpec, int i) {
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        if ((i & 2) != 0) {
            springSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m4547boximpl(VisibilityThresholdsKt.getVisibilityThreshold(IntOffset.Companion)), 1);
        }
        return ((LazyGridItemScopeImpl) lazyGridItemScope).animateItem(modifier, springSpecSpring$default, springSpec, (i & 4) != 0 ? AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5) : null);
    }

    Modifier animateItem(Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, FiniteAnimationSpec finiteAnimationSpec2, FiniteAnimationSpec finiteAnimationSpec3);
}
