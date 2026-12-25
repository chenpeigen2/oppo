package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import com.android.systemui.bouncer.ui.viewmodel.PatternBouncerViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PatternBouncerKt$PatternBouncer$4$3$1$1$1$startDrag$1 implements Function1 {
    public /* synthetic */ PatternBouncerViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PatternBouncerViewModel patternBouncerViewModel = this.$viewModel;
        patternBouncerViewModel.onDown();
        PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt___CollectionsKt.firstOrNull((List) ((PointerEvent) obj).getChanges());
        if (pointerInputChange == null) {
            return null;
        }
        pointerInputChange.consume();
        patternBouncerViewModel.m5523onDragStartk4lQ0M(pointerInputChange.m3776getPositionF1C5BW0());
        return Unit.INSTANCE;
    }
}
