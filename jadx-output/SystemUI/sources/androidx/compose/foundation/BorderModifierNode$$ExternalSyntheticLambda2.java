package androidx.compose.foundation;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BorderModifierNode$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Brush f$1;

    public /* synthetic */ BorderModifierNode$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                AndroidPath androidPath = (AndroidPath) this.f$0;
                Brush brush = this.f$1;
                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                layoutNodeDrawScope.drawContent();
                DrawScope.m3250drawPathGBMwjPU$default(layoutNodeDrawScope, androidPath, brush, 0.0f, null, null, 0, 60);
                break;
            default:
                Outline.Generic generic = (Outline.Generic) this.f$0;
                Brush brush2 = this.f$1;
                LayoutNodeDrawScope layoutNodeDrawScope2 = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
                layoutNodeDrawScope2.drawContent();
                DrawScope.m3250drawPathGBMwjPU$default(layoutNodeDrawScope2, generic.getPath(), brush2, 0.0f, null, null, 0, 60);
                break;
        }
        return Unit.INSTANCE;
    }
}
