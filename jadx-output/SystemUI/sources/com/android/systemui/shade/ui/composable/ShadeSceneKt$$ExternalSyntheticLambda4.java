package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setAlpha(((Number) ((State) obj2).getValue()).floatValue());
                reusableGraphicsLayerScope.mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3052getModulateAlphaNrFUSI());
                return Unit.INSTANCE;
            case 1:
                return Integer.valueOf(((Density) obj).mo233roundToPx0680j_4(((Dp) ((Function0) obj2).invoke()).value));
            case 2:
                int iIntValue = ((Number) ((Function1) obj2).invoke((Density) obj)).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                return IntOffset.m4547boximpl((iIntValue / 2) & 4294967295L);
            default:
                MutableState mutableState = (MutableState) obj2;
                mutableState.setValue(Boolean.TRUE);
                ShadeSceneKt$SingleShade$lambda$44$lambda$34$lambda$30$lambda$24$lambda$23$$inlined$onStopOrDispose$1 shadeSceneKt$SingleShade$lambda$44$lambda$34$lambda$30$lambda$24$lambda$23$$inlined$onStopOrDispose$1 = new ShadeSceneKt$SingleShade$lambda$44$lambda$34$lambda$30$lambda$24$lambda$23$$inlined$onStopOrDispose$1();
                shadeSceneKt$SingleShade$lambda$44$lambda$34$lambda$30$lambda$24$lambda$23$$inlined$onStopOrDispose$1.$listening$delegate$inlined = mutableState;
                VarHandle.storeStoreFence();
                return shadeSceneKt$SingleShade$lambda$44$lambda$34$lambda$30$lambda$24$lambda$23$$inlined$onStopOrDispose$1;
        }
    }
}
