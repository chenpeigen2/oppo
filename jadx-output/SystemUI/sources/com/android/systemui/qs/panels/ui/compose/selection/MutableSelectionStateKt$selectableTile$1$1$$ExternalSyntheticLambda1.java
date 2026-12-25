package com.android.systemui.qs.panels.ui.compose.selection;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MutableSelectionStateKt$selectableTile$1$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MutableSelectionState f$0;
    public /* synthetic */ TileSpec f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.enterPlacementMode(this.f$1);
        return Unit.INSTANCE;
    }
}
