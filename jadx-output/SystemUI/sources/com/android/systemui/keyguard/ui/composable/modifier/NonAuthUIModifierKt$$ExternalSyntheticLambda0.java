package com.android.systemui.keyguard.ui.composable.modifier;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NonAuthUIModifierKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LockscreenContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setAlpha(this.f$0.getNonAuthUIAlpha());
        return Unit.INSTANCE;
    }
}
