package androidx.compose.material3;

import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldMeasurePolicy$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FloatProducer f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        FloatProducer floatProducer = this.f$0;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        switch (i) {
            case 0:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(floatProducer.invoke());
                break;
            case 1:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(floatProducer.invoke());
                break;
            case 2:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(floatProducer.invoke());
                break;
            case 3:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(floatProducer.invoke());
                break;
            case 4:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(floatProducer.invoke());
                break;
            default:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(floatProducer.invoke());
                break;
        }
        return Unit.INSTANCE;
    }
}
