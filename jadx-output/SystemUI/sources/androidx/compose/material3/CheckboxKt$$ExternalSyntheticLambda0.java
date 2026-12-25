package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CheckboxKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ToggleableState f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Stroke f$2;
    public /* synthetic */ Stroke f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ CheckboxColors f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToggleableState toggleableState = this.f$0;
        Function0 function0 = this.f$1;
        Stroke stroke = this.f$2;
        Stroke stroke2 = this.f$3;
        Modifier modifier = this.f$4;
        boolean z = this.f$5;
        CheckboxColors checkboxColors = this.f$6;
        MutableInteractionSource mutableInteractionSource = this.f$7;
        int i = this.f$8;
        int i2 = this.f$9;
        ((Integer) obj2).intValue();
        CheckboxKt.TriStateCheckbox(toggleableState, function0, stroke, stroke2, modifier, z, checkboxColors, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
