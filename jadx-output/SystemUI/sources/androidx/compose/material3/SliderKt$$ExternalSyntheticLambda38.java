package androidx.compose.material3;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda38 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SliderState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        SliderState sliderState = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (!z) {
            SemanticsPropertiesKt.disabled(semanticsPropertyReceiver);
        }
        SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, String.valueOf(MathKt.roundToInt(sliderState.getValue() * 100.0f) / 100.0f));
        SliderKt$$ExternalSyntheticLambda35 sliderKt$$ExternalSyntheticLambda35 = new SliderKt$$ExternalSyntheticLambda35(2);
        sliderKt$$ExternalSyntheticLambda35.f$0 = sliderState;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setProgress(semanticsPropertyReceiver, null, sliderKt$$ExternalSyntheticLambda35);
        return Unit.INSTANCE;
    }
}
