package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOrigin;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ MutableTransitionState f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ State f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        MutableTransitionState mutableTransitionState = this.f$1;
        MutableState mutableState = this.f$2;
        State state = this.f$3;
        State state2 = this.f$4;
        float fFloatValue = 0.8f;
        float fFloatValue2 = 1.0f;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setScaleX(!z ? ((Number) state.getValue()).floatValue() : ((Boolean) mutableTransitionState.getTargetState()).booleanValue() ? 1.0f : 0.8f);
        if (!z) {
            fFloatValue = ((Number) state.getValue()).floatValue();
        } else if (((Boolean) mutableTransitionState.getTargetState()).booleanValue()) {
            fFloatValue = 1.0f;
        }
        reusableGraphicsLayerScope.setScaleY(fFloatValue);
        if (!z) {
            fFloatValue2 = ((Number) state2.getValue()).floatValue();
        } else if (!((Boolean) mutableTransitionState.getTargetState()).booleanValue()) {
            fFloatValue2 = 0.0f;
        }
        reusableGraphicsLayerScope.setAlpha(fFloatValue2);
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(((TransformOrigin) mutableState.getValue()).packedValue);
        return Unit.INSTANCE;
    }
}
