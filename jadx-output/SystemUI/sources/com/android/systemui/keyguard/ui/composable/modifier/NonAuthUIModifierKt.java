package com.android.systemui.keyguard.ui.composable.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NonAuthUIModifierKt {
    public static final Modifier nonAuthUI(Modifier modifier, LockscreenContentViewModel lockscreenContentViewModel) {
        NonAuthUIModifierKt$$ExternalSyntheticLambda0 nonAuthUIModifierKt$$ExternalSyntheticLambda0 = new NonAuthUIModifierKt$$ExternalSyntheticLambda0();
        nonAuthUIModifierKt$$ExternalSyntheticLambda0.f$0 = lockscreenContentViewModel;
        VarHandle.storeStoreFence();
        return GraphicsLayerModifierKt.graphicsLayer(modifier, nonAuthUIModifierKt$$ExternalSyntheticLambda0);
    }
}
