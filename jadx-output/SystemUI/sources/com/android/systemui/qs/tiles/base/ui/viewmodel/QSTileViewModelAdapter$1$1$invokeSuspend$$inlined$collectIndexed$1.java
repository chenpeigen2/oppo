package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSTileViewModelAdapter$1$1$invokeSuspend$$inlined$collectIndexed$1 implements FlowCollector {
    public int index;
    public /* synthetic */ QSTileViewModelAdapter this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        QSTileViewModelAdapter qSTileViewModelAdapter = this.this$0;
        int i = this.index;
        this.index = i + 1;
        if (i < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue && qSTileViewModelAdapter.qsTileViewModel.getConfig().getAutoRemoveOnUnavailable()) {
            qSTileViewModelAdapter.qsHost.removeTile(qSTileViewModelAdapter.getTileSpec());
        }
        if (i <= 0 || !zBooleanValue) {
            return Unit.INSTANCE;
        }
        Expressions$28$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Turning on tile is not supported now. Tile spec: ", qSTileViewModelAdapter.getTileSpec()));
        return null;
    }
}
