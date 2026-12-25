package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ MutableInteractionSource f$2;
    public /* synthetic */ TextFieldColors f$3;
    public /* synthetic */ Shape f$4;

    public /* synthetic */ OutlinedTextFieldKt$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                boolean z2 = this.f$1;
                MutableInteractionSource mutableInteractionSource = this.f$2;
                TextFieldColors textFieldColors = this.f$3;
                Shape shape = this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-98391231, iIntValue, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:291)");
                    }
                    OutlinedTextFieldDefaults.INSTANCE.m1511Container4EFweAY(z, z2, mutableInteractionSource, null, textFieldColors, shape, 0.0f, 0.0f, composer, 100663296, 200);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                boolean z3 = this.f$0;
                boolean z4 = this.f$1;
                MutableInteractionSource mutableInteractionSource2 = this.f$2;
                TextFieldColors textFieldColors2 = this.f$3;
                Shape shape2 = this.f$4;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1409265477, iIntValue2, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:623)");
                    }
                    OutlinedTextFieldDefaults.INSTANCE.m1511Container4EFweAY(z3, z4, mutableInteractionSource2, null, textFieldColors2, shape2, 0.0f, 0.0f, composer2, 100663296, 200);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                boolean z5 = this.f$0;
                boolean z6 = this.f$1;
                MutableInteractionSource mutableInteractionSource3 = this.f$2;
                TextFieldColors textFieldColors3 = this.f$3;
                Shape shape3 = this.f$4;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-656940872, iIntValue3, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous>.<anonymous> (OutlinedTextField.kt:456)");
                    }
                    OutlinedTextFieldDefaults.INSTANCE.m1511Container4EFweAY(z5, z6, mutableInteractionSource3, null, textFieldColors3, shape3, 0.0f, 0.0f, composer3, 100663296, 200);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
