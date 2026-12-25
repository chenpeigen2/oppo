package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda27 implements Function1 {
    public /* synthetic */ Density f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Density density = this.f$0;
        Shape shape = this.f$1;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setShadowElevation(density.mo239toPx0680j_4(((Dp) this.f$2.getValue()).value));
        reusableGraphicsLayerScope.setShape(shape);
        reusableGraphicsLayerScope.setClip(false);
        return Unit.INSTANCE;
    }
}
