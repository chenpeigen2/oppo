package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Shape f$0;
    public /* synthetic */ State f$1;

    public /* synthetic */ FloatingToolbarKt$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Shape shape = this.f$0;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setShadowElevation(reusableGraphicsLayerScope.getDensity() * ((Dp) this.f$1.getValue()).value);
                reusableGraphicsLayerScope.setShape(shape);
                reusableGraphicsLayerScope.setClip(true);
                break;
            default:
                Shape shape2 = this.f$0;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope2.setShadowElevation(reusableGraphicsLayerScope2.getDensity() * ((Dp) this.f$1.getValue()).value);
                reusableGraphicsLayerScope2.setShape(shape2);
                reusableGraphicsLayerScope2.setClip(true);
                break;
        }
        return Unit.INSTANCE;
    }
}
