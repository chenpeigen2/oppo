package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                reusableGraphicsLayerScope.setAlpha(((Number) this.f$1.getValue()).floatValue());
                float fFloatValue = ((Number) function0.invoke()).floatValue();
                reusableGraphicsLayerScope.setScaleX(fFloatValue);
                reusableGraphicsLayerScope.setScaleY(fFloatValue);
                break;
            default:
                State state = this.f$1;
                State state2 = (State) this.f$0;
                DrawScope drawScope = (DrawScope) obj;
                long j = ((Color) state.getValue()).value;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) * ((Number) state2.getValue()).floatValue();
                DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, 0L, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), null, 0.0f, 0, 246);
                break;
        }
        return Unit.INSTANCE;
    }
}
