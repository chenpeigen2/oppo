package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        State state2 = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setScaleX(((Number) state.getValue()).floatValue());
        reusableGraphicsLayerScope.setScaleY(((Number) state.getValue()).floatValue());
        reusableGraphicsLayerScope.setAlpha(((Number) state2.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
