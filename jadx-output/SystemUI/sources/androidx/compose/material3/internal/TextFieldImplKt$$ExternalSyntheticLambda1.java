package androidx.compose.material3.internal;

import androidx.compose.animation.core.Transition;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ State f$0;
    public /* synthetic */ TextFieldColors f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Transition f$6;
    public /* synthetic */ TextStyle f$7;
    public /* synthetic */ TextStyle f$8;
    public /* synthetic */ Function3 f$9;

    public /* synthetic */ TextFieldImplKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                State state = this.f$0;
                TextFieldColors textFieldColors = this.f$1;
                boolean z = this.f$2;
                boolean z2 = this.f$3;
                boolean z3 = this.f$4;
                boolean z4 = this.f$5;
                Transition transition = this.f$6;
                TextStyle textStyle = this.f$7;
                boolean z5 = true;
                TextStyle textStyle2 = this.f$8;
                Function3 function3 = this.f$9;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if ((iIntValue & 3) == 2) {
                    z5 = false;
                }
                if (composer.shouldExecute(z5, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1632654811, iIntValue, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:138)");
                    }
                    TextFieldImplKt.DecoratedLabel(state, textFieldColors, z, z2, z3, z4, transition, textStyle, textStyle2, function3, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                TextFieldImplKt.DecoratedLabel(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
