package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CheckboxKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ToggleableState f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ CheckboxColors f$3;
    public /* synthetic */ Stroke f$4;
    public /* synthetic */ Stroke f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        ToggleableState toggleableState = this.f$1;
        Modifier modifier = this.f$2;
        CheckboxColors checkboxColors = this.f$3;
        Stroke stroke = this.f$4;
        Stroke stroke2 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).intValue();
        CheckboxKt.CheckboxImpl(z, toggleableState, modifier, checkboxColors, stroke, stroke2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
