package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda2;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda3;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.communal.ui.compose.extensions.PointerInputScopeExtKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$UmoLegacy$1$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    public /* synthetic */ CommunalHubKt$UmoLegacy$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
                CommunalHubKt$$ExternalSyntheticLambda37 communalHubKt$$ExternalSyntheticLambda37 = new CommunalHubKt$$ExternalSyntheticLambda37(3);
                communalHubKt$$ExternalSyntheticLambda37.f$0 = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                Object objDetectHorizontalDragGestures = DragGestureDetectorKt.detectHorizontalDragGestures(pointerInputScope, new DragGestureDetectorKt$$ExternalSyntheticLambda3(), new DragGestureDetectorKt$$ExternalSyntheticLambda2(1), new DragGestureDetectorKt$$ExternalSyntheticLambda2(2), communalHubKt$$ExternalSyntheticLambda37, continuation);
                if (objDetectHorizontalDragGestures != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new CommunalHubKt$CommunalHub$5$1$1(this.$viewModel, null), continuation);
                if (objAwaitPointerEventScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                BaseCommunalViewModel baseCommunalViewModel2 = this.$viewModel;
                CommunalHubKt$WidgetContent$4$1$1 communalHubKt$WidgetContent$4$1$1 = new CommunalHubKt$WidgetContent$4$1$1(0);
                communalHubKt$WidgetContent$4$1$1.$viewModel = baseCommunalViewModel2;
                VarHandle.storeStoreFence();
                Object objObserveTaps$default = PointerInputScopeExtKt.observeTaps$default(pointerInputScope, communalHubKt$WidgetContent$4$1$1, continuation, 1);
                if (objObserveTaps$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
