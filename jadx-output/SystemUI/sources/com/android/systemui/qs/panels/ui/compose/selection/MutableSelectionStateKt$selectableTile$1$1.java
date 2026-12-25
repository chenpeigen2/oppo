package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.common.ui.compose.gestures.EagerTapKt;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableSelectionStateKt$selectableTile$1$1 implements PointerInputEventHandler {
    public /* synthetic */ MutableInteractionSource $interactionSource;
    public /* synthetic */ MutableSelectionState $selectionState;
    public /* synthetic */ TileSpec $tileSpec;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        MutableInteractionSource mutableInteractionSource = this.$interactionSource;
        MutableSelectionState mutableSelectionState = this.$selectionState;
        MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0 = new MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0();
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0.f$0 = mutableSelectionState;
        VarHandle.storeStoreFence();
        TileSpec tileSpec = this.$tileSpec;
        MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1 = new MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1();
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1.f$0 = mutableSelectionState;
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1.f$1 = tileSpec;
        VarHandle.storeStoreFence();
        MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2 mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2 = new MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2();
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2.f$0 = mutableSelectionState;
        mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2.f$1 = tileSpec;
        VarHandle.storeStoreFence();
        Object objDetectEagerTapGestures = EagerTapKt.detectEagerTapGestures(pointerInputScope, mutableInteractionSource, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda0, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1, mutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda2, continuation);
        return objDetectEagerTapGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectEagerTapGestures : Unit.INSTANCE;
    }
}
