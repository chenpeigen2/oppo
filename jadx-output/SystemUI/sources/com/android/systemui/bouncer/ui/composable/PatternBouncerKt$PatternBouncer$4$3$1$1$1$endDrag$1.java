package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PatternBouncerKt$PatternBouncer$4$3$1$1$1$endDrag$1 implements Function1 {
    public /* synthetic */ State $isAnimationEnabled$delegate;
    public /* synthetic */ Map $lineFadeOutAnimatables;
    public /* synthetic */ CoroutineScope $scope;
    public /* synthetic */ PatternBouncerViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt___CollectionsKt.firstOrNull((List) ((PointerEvent) obj).getChanges());
        if (pointerInputChange != null) {
            pointerInputChange.consume();
        }
        this.$viewModel.onDragEnd();
        if (PatternBouncerKt.PatternBouncer$lambda$6(this.$isAnimationEnabled$delegate)) {
            Collection collectionValues = this.$lineFadeOutAnimatables.values();
            CoroutineScope coroutineScope = this.$scope;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                BuildersKt.launch$default(coroutineScope, null, null, new PatternBouncerKt$PatternBouncer$4$3$1$1$1$endDrag$1$1$1((Animatable) it.next(), null), 3);
            }
        }
        return Unit.INSTANCE;
    }
}
