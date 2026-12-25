package androidx.compose.runtime;

import java.util.Collection;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComposerKt$extractMovableContentAtCurrent$movableContentRecomposeScopeOwner$1 implements RecomposeScopeOwner {
    public /* synthetic */ ControlledComposition $composition;
    public /* synthetic */ MovableContentStateReference $reference;

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final InvalidationResult invalidate(RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        InvalidationResult invalidationResultInvalidate;
        ControlledComposition controlledComposition = this.$composition;
        RecomposeScopeOwner recomposeScopeOwner = controlledComposition instanceof RecomposeScopeOwner ? (RecomposeScopeOwner) controlledComposition : null;
        if (recomposeScopeOwner == null || (invalidationResultInvalidate = recomposeScopeOwner.invalidate(recomposeScopeImpl, obj)) == null) {
            invalidationResultInvalidate = InvalidationResult.IGNORED;
        }
        if (invalidationResultInvalidate != InvalidationResult.IGNORED) {
            return invalidationResultInvalidate;
        }
        MovableContentStateReference movableContentStateReference = this.$reference;
        movableContentStateReference.setInvalidations$runtime(CollectionsKt___CollectionsKt.plus((Collection<? extends Pair>) movableContentStateReference.getInvalidations$runtime(), TuplesKt.to(recomposeScopeImpl, obj)));
        return InvalidationResult.SCHEDULED;
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void recomposeScopeReleased(RecomposeScopeImpl recomposeScopeImpl) {
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void recordReadOf(Object obj) {
    }
}
