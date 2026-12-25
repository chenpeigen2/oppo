package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarDefaults$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ TextFieldColors f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldColors textFieldColors = this.f$0;
        boolean z = this.f$1;
        Shape shape = this.f$2;
        State state = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(907393001, iIntValue, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.kt:2199)");
            }
            BoxKt.Box(TextFieldImplKt.textFieldBackground(Modifier.Companion, new SearchBarKt$sam$androidx_compose_ui_graphics_ColorProducer$0(new SearchBarDefaults$InputField$8$1(SingleValueAnimationKt.m74animateColorAsStateeuL9pac(textFieldColors.m1665containerColorXeAY9LY(z, false, ((Boolean) state.getValue()).booleanValue()), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composer, 6), null, null, composer, 0, 12), State.class, "value", "getValue()Ljava/lang/Object;", 0)), shape), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
