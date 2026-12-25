package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyLayoutItemAnimator$ItemInfo$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LazyLayoutItemAnimator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DrawModifierNode drawModifierNode = this.f$0.displayingNode;
        if (drawModifierNode != null) {
            DrawModifierNodeKt.invalidateDraw(drawModifierNode);
        }
        return Unit.INSTANCE;
    }
}
