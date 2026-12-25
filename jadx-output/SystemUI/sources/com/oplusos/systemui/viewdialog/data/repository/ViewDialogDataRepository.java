package com.oplusos.systemui.viewdialog.data.repository;

import com.oplusos.systemui.common.viewdialog.model.ViewDialogAdapter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ViewDialogDataRepository {
    private final MutableSharedFlow _backActionEvent;
    private final MutableSharedFlow _cancelAnimationActionEvent;
    private final MutableSharedFlow _dismissDialogEvent;
    private final MutableSharedFlow _showDialogEvent;
    private final SharedFlow backActionEvent;
    private final SharedFlow cancelAnimationActionEvent;
    private final SharedFlow dismissDialogEvent;
    private final SharedFlow showDialogEvent;

    public ViewDialogDataRepository() {
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._showDialogEvent = mutableSharedFlowMutableSharedFlow$default;
        this.showDialogEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._dismissDialogEvent = mutableSharedFlowMutableSharedFlow$default2;
        this.dismissDialogEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default3 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._backActionEvent = mutableSharedFlowMutableSharedFlow$default3;
        this.backActionEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default3);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default4 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._cancelAnimationActionEvent = mutableSharedFlowMutableSharedFlow$default4;
        this.cancelAnimationActionEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default4);
    }

    public final Object cancelDetailAnimation(Continuation continuation) {
        MutableSharedFlow mutableSharedFlow = this._cancelAnimationActionEvent;
        Unit unit = Unit.INSTANCE;
        Object objEmit = mutableSharedFlow.emit(unit, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : unit;
    }

    public final Object dismissDialog(String str, Continuation continuation) {
        Object objEmit = this._dismissDialogEvent.emit(str, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    public final SharedFlow getBackActionEvent() {
        return this.backActionEvent;
    }

    public final SharedFlow getCancelAnimationActionEvent() {
        return this.cancelAnimationActionEvent;
    }

    public final SharedFlow getDismissDialogEvent() {
        return this.dismissDialogEvent;
    }

    public final SharedFlow getShowDialogEvent() {
        return this.showDialogEvent;
    }

    public final Object onBackAction(Continuation continuation) {
        MutableSharedFlow mutableSharedFlow = this._backActionEvent;
        Unit unit = Unit.INSTANCE;
        Object objEmit = mutableSharedFlow.emit(unit, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : unit;
    }

    public final Object showDialog(ViewDialogAdapter viewDialogAdapter, Continuation continuation) {
        Object objEmit = this._showDialogEvent.emit(viewDialogAdapter, continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
