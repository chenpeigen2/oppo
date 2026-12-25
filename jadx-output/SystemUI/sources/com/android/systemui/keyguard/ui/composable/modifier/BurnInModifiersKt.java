package com.android.systemui.keyguard.ui.composable.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import com.android.systemui.keyguard.ui.viewmodel.BurnInMovementState;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BurnInModifiersKt {
    public static final Modifier burnInAware(Modifier modifier, BurnInMovementState burnInMovementState, boolean z) {
        BurnInModifiersKt$$ExternalSyntheticLambda0 burnInModifiersKt$$ExternalSyntheticLambda0 = new BurnInModifiersKt$$ExternalSyntheticLambda0();
        burnInModifiersKt$$ExternalSyntheticLambda0.f$0 = z;
        burnInModifiersKt$$ExternalSyntheticLambda0.f$1 = burnInMovementState;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifier, burnInModifiersKt$$ExternalSyntheticLambda0);
    }
}
