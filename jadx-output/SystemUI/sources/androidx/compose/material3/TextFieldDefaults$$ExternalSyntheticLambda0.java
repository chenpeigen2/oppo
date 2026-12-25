package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDefaults$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ InteractionSource f$2;
    public /* synthetic */ TextFieldColors f$3;
    public /* synthetic */ Shape f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        InteractionSource interactionSource = this.f$2;
        TextFieldColors textFieldColors = this.f$3;
        Shape shape = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(417908150, iIntValue, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:392)");
            }
            TextFieldDefaults.INSTANCE.m1717Container4EFweAY(z, z2, interactionSource, Modifier.Companion, textFieldColors, shape, TextFieldDefaults.FocusedIndicatorThickness, TextFieldDefaults.UnfocusedIndicatorThickness, composer, 114822144, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
