package com.android.mechanics.behavior;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EdgeContainerExpansionBackgroundNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContentDrawScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((LayoutNodeDrawScope) this.f$0).drawContent();
        return Unit.INSTANCE;
    }
}
