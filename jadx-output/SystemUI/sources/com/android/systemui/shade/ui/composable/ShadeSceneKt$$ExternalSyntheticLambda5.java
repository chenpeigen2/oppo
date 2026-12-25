package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeSceneContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ShadeSceneContentViewModel shadeSceneContentViewModel = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(MathKt.roundToInt(shadeSceneContentViewModel.getUnfoldTranslationXForStartSide()));
            default:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setTranslationX(shadeSceneContentViewModel.getUnfoldTranslationXForStartSide());
                return Unit.INSTANCE;
        }
    }
}
