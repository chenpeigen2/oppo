package androidx.compose.material3;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ IconKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ColorProducer colorProducer = (ColorProducer) obj2;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                GraphicsLayer graphicsLayerObtainGraphicsLayer = cacheDrawScope.obtainGraphicsLayer();
                CacheDrawScope.m2743recordTdoYBX4$default(cacheDrawScope, graphicsLayerObtainGraphicsLayer, 0L, new IconKt$$ExternalSyntheticLambda6(), 7);
                if (colorProducer != null) {
                    graphicsLayerObtainGraphicsLayer.setColorFilter(ColorFilter.Companion.m3036tintxETnrds(colorProducer.mo1245invoke0d7_KjU(), BlendMode.Companion.m2964getSrcIn0nO6VwU()));
                }
                IconKt$$ExternalSyntheticLambda1 iconKt$$ExternalSyntheticLambda1 = new IconKt$$ExternalSyntheticLambda1(2);
                iconKt$$ExternalSyntheticLambda1.f$0 = graphicsLayerObtainGraphicsLayer;
                VarHandle.storeStoreFence();
                break;
            case 1:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, (String) obj2);
                SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4078getImageo7Vup1c());
                break;
            default:
                GraphicsLayerKt.drawLayer((ContentDrawScope) obj, (GraphicsLayer) obj2);
                break;
        }
        return Unit.INSTANCE;
    }
}
