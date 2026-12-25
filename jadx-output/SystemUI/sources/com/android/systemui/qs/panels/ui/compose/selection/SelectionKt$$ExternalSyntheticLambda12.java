package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        State state = this.f$0;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        switch (i) {
            case 0:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(((Number) state.getValue()).floatValue());
                break;
            case 1:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(((Number) state.getValue()).floatValue());
                break;
            default:
                ((ReusableGraphicsLayerScope) graphicsLayerScope).setAlpha(((Number) state.getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
