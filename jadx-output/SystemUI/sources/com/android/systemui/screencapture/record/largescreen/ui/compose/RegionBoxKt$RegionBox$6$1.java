package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RegionBoxKt$RegionBox$6$1 implements PointerInputEventHandler {
    public /* synthetic */ Function1 $onRegionSelected;
    public /* synthetic */ RegionBoxState $state;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        RegionBoxState regionBoxState = this.$state;
        RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda0 regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda0 = new RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda0();
        regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda0.f$0 = regionBoxState;
        VarHandle.storeStoreFence();
        Function1 function1 = this.$onRegionSelected;
        RegionBoxKt$$ExternalSyntheticLambda10 regionBoxKt$$ExternalSyntheticLambda10 = new RegionBoxKt$$ExternalSyntheticLambda10(4);
        regionBoxKt$$ExternalSyntheticLambda10.f$0 = regionBoxState;
        regionBoxKt$$ExternalSyntheticLambda10.f$1 = function1;
        VarHandle.storeStoreFence();
        RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda2 regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda2 = new RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda2();
        regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda2.f$0 = regionBoxState;
        VarHandle.storeStoreFence();
        RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda3 regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda3 = new RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda3();
        regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda3.f$0 = regionBoxState;
        VarHandle.storeStoreFence();
        Object objDetectDragGestures = DragGestureDetectorKt.detectDragGestures(pointerInputScope, null, regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda0, regionBoxKt$$ExternalSyntheticLambda10, regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda2, new DragGestureDetectorKt$$ExternalSyntheticLambda2(0), regionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda3, continuation);
        return objDetectDragGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGestures : Unit.INSTANCE;
    }
}
