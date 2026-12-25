package androidx.compose.foundation;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BorderKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Brush f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ DrawStyle f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Brush brush = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        DrawStyle drawStyle = this.f$3;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        DrawScope.m3252drawRectAsUm42w$default(layoutNodeDrawScope, brush, j, j2, 0.0f, drawStyle, null, 0, 104);
        return Unit.INSTANCE;
    }
}
