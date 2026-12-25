package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        State state = this.f$0;
        if (((DragAndDropState) state.getValue()).getDragInProgress()) {
            ((EditTileListState) ((DragAndDropState) state.getValue())).onDrop();
            return Unit.INSTANCE;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        return null;
    }
}
