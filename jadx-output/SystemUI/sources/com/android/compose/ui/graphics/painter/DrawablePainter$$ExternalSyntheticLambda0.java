package com.android.compose.ui.graphics.painter;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DrawablePainter$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DrawablePainter f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DrawablePainter drawablePainter = this.f$0;
        DrawablePainter$callback$2$1 drawablePainter$callback$2$1 = new DrawablePainter$callback$2$1();
        drawablePainter$callback$2$1.this$0 = drawablePainter;
        VarHandle.storeStoreFence();
        return drawablePainter$callback$2$1;
    }
}
