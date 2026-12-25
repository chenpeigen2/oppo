package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ToggleButtonKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function3 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ToggleButtonShapes f$4;
    public /* synthetic */ ToggleButtonColors f$5;
    public /* synthetic */ ButtonElevation f$6;
    public /* synthetic */ BorderStroke f$7;
    public /* synthetic */ PaddingValues f$8;
    public /* synthetic */ MutableInteractionSource f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function1 function1 = this.f$1;
                Modifier modifier = this.f$2;
                boolean z2 = this.f$3;
                ToggleButtonShapes toggleButtonShapes = this.f$4;
                ToggleButtonColors toggleButtonColors = this.f$5;
                ButtonElevation buttonElevation = this.f$6;
                BorderStroke borderStroke = this.f$7;
                PaddingValues paddingValues = this.f$8;
                MutableInteractionSource mutableInteractionSource = this.f$9;
                Function3 function3 = this.f$10;
                int i = this.f$11;
                int i2 = this.f$12;
                int i3 = this.f$13;
                ((Integer) obj2).intValue();
                ToggleButtonKt.ElevatedToggleButton(z, function1, modifier, z2, toggleButtonShapes, toggleButtonColors, buttonElevation, borderStroke, paddingValues, mutableInteractionSource, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            case 1:
                boolean z3 = this.f$0;
                Function1 function12 = this.f$1;
                Modifier modifier2 = this.f$2;
                boolean z4 = this.f$3;
                ToggleButtonShapes toggleButtonShapes2 = this.f$4;
                ToggleButtonColors toggleButtonColors2 = this.f$5;
                ButtonElevation buttonElevation2 = this.f$6;
                BorderStroke borderStroke2 = this.f$7;
                PaddingValues paddingValues2 = this.f$8;
                MutableInteractionSource mutableInteractionSource2 = this.f$9;
                Function3 function32 = this.f$10;
                int i4 = this.f$11;
                int i5 = this.f$12;
                int i6 = this.f$13;
                ((Integer) obj2).intValue();
                ToggleButtonKt.ToggleButton(z3, function12, modifier2, z4, toggleButtonShapes2, toggleButtonColors2, buttonElevation2, borderStroke2, paddingValues2, mutableInteractionSource2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
            case 2:
                boolean z5 = this.f$0;
                Function1 function13 = this.f$1;
                Modifier modifier3 = this.f$2;
                boolean z6 = this.f$3;
                ToggleButtonShapes toggleButtonShapes3 = this.f$4;
                ToggleButtonColors toggleButtonColors3 = this.f$5;
                ButtonElevation buttonElevation3 = this.f$6;
                BorderStroke borderStroke3 = this.f$7;
                PaddingValues paddingValues3 = this.f$8;
                MutableInteractionSource mutableInteractionSource3 = this.f$9;
                Function3 function33 = this.f$10;
                int i7 = this.f$11;
                int i8 = this.f$12;
                int i9 = this.f$13;
                ((Integer) obj2).intValue();
                ToggleButtonKt.TonalToggleButton(z5, function13, modifier3, z6, toggleButtonShapes3, toggleButtonColors3, buttonElevation3, borderStroke3, paddingValues3, mutableInteractionSource3, function33, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1), RecomposeScopeImplKt.updateChangedFlags(i8), i9);
                break;
            default:
                boolean z7 = this.f$0;
                Function1 function14 = this.f$1;
                Modifier modifier4 = this.f$2;
                boolean z8 = this.f$3;
                ToggleButtonShapes toggleButtonShapes4 = this.f$4;
                ToggleButtonColors toggleButtonColors4 = this.f$5;
                ButtonElevation buttonElevation4 = this.f$6;
                BorderStroke borderStroke4 = this.f$7;
                PaddingValues paddingValues4 = this.f$8;
                MutableInteractionSource mutableInteractionSource4 = this.f$9;
                Function3 function34 = this.f$10;
                int i10 = this.f$11;
                int i11 = this.f$12;
                int i12 = this.f$13;
                ((Integer) obj2).intValue();
                ToggleButtonKt.OutlinedToggleButton(z7, function14, modifier4, z8, toggleButtonShapes4, toggleButtonColors4, buttonElevation4, borderStroke4, paddingValues4, mutableInteractionSource4, function34, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i10 | 1), RecomposeScopeImplKt.updateChangedFlags(i11), i12);
                break;
        }
        return Unit.INSTANCE;
    }
}
