package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalHubKt$CommunalHubLazyGrid$2$4$6$1 implements Function1 {
    public /* synthetic */ State $itemAlpha;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                State state = this.$itemAlpha;
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(state != null ? ((Number) state.getValue()).floatValue() : 1.0f);
                break;
            default:
                GraphicsLayerScope graphicsLayerScope2 = (GraphicsLayerScope) obj;
                State state2 = this.$itemAlpha;
                ((ReusableGraphicsLayerScope) graphicsLayerScope2).setAlpha(state2 != null ? ((Number) state2.getValue()).floatValue() : 1.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
