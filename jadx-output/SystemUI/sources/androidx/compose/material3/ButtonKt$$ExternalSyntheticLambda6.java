package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ButtonKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ButtonShapes f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ButtonColors f$4;
    public /* synthetic */ ButtonElevation f$5;
    public /* synthetic */ BorderStroke f$6;
    public /* synthetic */ PaddingValues f$7;
    public /* synthetic */ MutableInteractionSource f$8;
    public /* synthetic */ Function3 f$9;

    public /* synthetic */ ButtonKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                ButtonShapes buttonShapes = this.f$1;
                Modifier modifier = this.f$2;
                boolean z = this.f$3;
                ButtonColors buttonColors = this.f$4;
                ButtonElevation buttonElevation = this.f$5;
                BorderStroke borderStroke = this.f$6;
                PaddingValues paddingValues = this.f$7;
                MutableInteractionSource mutableInteractionSource = this.f$8;
                Function3 function3 = this.f$9;
                int i = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).intValue();
                ButtonKt.Button(function0, buttonShapes, modifier, z, buttonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                Function0 function02 = this.f$0;
                ButtonShapes buttonShapes2 = this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z2 = this.f$3;
                ButtonColors buttonColors2 = this.f$4;
                ButtonElevation buttonElevation2 = this.f$5;
                BorderStroke borderStroke2 = this.f$6;
                PaddingValues paddingValues2 = this.f$7;
                MutableInteractionSource mutableInteractionSource2 = this.f$8;
                Function3 function32 = this.f$9;
                int i3 = this.f$10;
                int i4 = this.f$11;
                ((Integer) obj2).intValue();
                ButtonKt.ElevatedButton(function02, buttonShapes2, modifier2, z2, buttonColors2, buttonElevation2, borderStroke2, paddingValues2, mutableInteractionSource2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            case 2:
                Function0 function03 = this.f$0;
                ButtonShapes buttonShapes3 = this.f$1;
                Modifier modifier3 = this.f$2;
                boolean z3 = this.f$3;
                ButtonColors buttonColors3 = this.f$4;
                ButtonElevation buttonElevation3 = this.f$5;
                BorderStroke borderStroke3 = this.f$6;
                PaddingValues paddingValues3 = this.f$7;
                MutableInteractionSource mutableInteractionSource3 = this.f$8;
                Function3 function33 = this.f$9;
                int i5 = this.f$10;
                int i6 = this.f$11;
                ((Integer) obj2).intValue();
                ButtonKt.TextButton(function03, buttonShapes3, modifier3, z3, buttonColors3, buttonElevation3, borderStroke3, paddingValues3, mutableInteractionSource3, function33, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
            case 3:
                Function0 function04 = this.f$0;
                ButtonShapes buttonShapes4 = this.f$1;
                Modifier modifier4 = this.f$2;
                boolean z4 = this.f$3;
                ButtonColors buttonColors4 = this.f$4;
                ButtonElevation buttonElevation4 = this.f$5;
                BorderStroke borderStroke4 = this.f$6;
                PaddingValues paddingValues4 = this.f$7;
                MutableInteractionSource mutableInteractionSource4 = this.f$8;
                Function3 function34 = this.f$9;
                int i7 = this.f$10;
                int i8 = this.f$11;
                ((Integer) obj2).intValue();
                ButtonKt.OutlinedButton(function04, buttonShapes4, modifier4, z4, buttonColors4, buttonElevation4, borderStroke4, paddingValues4, mutableInteractionSource4, function34, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1), i8);
                break;
            default:
                Function0 function05 = this.f$0;
                ButtonShapes buttonShapes5 = this.f$1;
                Modifier modifier5 = this.f$2;
                boolean z5 = this.f$3;
                ButtonColors buttonColors5 = this.f$4;
                ButtonElevation buttonElevation5 = this.f$5;
                BorderStroke borderStroke5 = this.f$6;
                PaddingValues paddingValues5 = this.f$7;
                MutableInteractionSource mutableInteractionSource5 = this.f$8;
                Function3 function35 = this.f$9;
                int i9 = this.f$10;
                int i10 = this.f$11;
                ((Integer) obj2).intValue();
                ButtonKt.FilledTonalButton(function05, buttonShapes5, modifier5, z5, buttonColors5, buttonElevation5, borderStroke5, paddingValues5, mutableInteractionSource5, function35, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i9 | 1), i10);
                break;
        }
        return Unit.INSTANCE;
    }
}
