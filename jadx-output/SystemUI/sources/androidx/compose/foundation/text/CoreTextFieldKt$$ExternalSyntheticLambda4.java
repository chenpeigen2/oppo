package androidx.compose.foundation.text;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ LegacyTextFieldState f$1;
    public /* synthetic */ Modifier f$10;
    public /* synthetic */ Modifier f$11;
    public /* synthetic */ Modifier f$12;
    public /* synthetic */ BringIntoViewRequester f$13;
    public /* synthetic */ TextFieldSelectionManager f$14;
    public /* synthetic */ boolean f$15;
    public /* synthetic */ boolean f$16;
    public /* synthetic */ WindowInfo f$17;
    public /* synthetic */ CoroutineScope f$18;
    public /* synthetic */ Function1 f$19;
    public /* synthetic */ TextStyle f$2;
    public /* synthetic */ OffsetMapping f$20;
    public /* synthetic */ Density f$21;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ TextFieldScrollerPosition f$5;
    public /* synthetic */ TextFieldValue f$6;
    public /* synthetic */ VisualTransformation f$7;
    public /* synthetic */ OverscrollEffect f$8;
    public /* synthetic */ Modifier f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function3 function3 = this.f$0;
        LegacyTextFieldState legacyTextFieldState = this.f$1;
        TextStyle textStyle = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        TextFieldScrollerPosition textFieldScrollerPosition = this.f$5;
        TextFieldValue textFieldValue = this.f$6;
        VisualTransformation visualTransformation = this.f$7;
        OverscrollEffect overscrollEffect = this.f$8;
        Modifier modifier = this.f$9;
        Modifier modifier2 = this.f$10;
        Modifier modifier3 = this.f$11;
        Modifier modifier4 = this.f$12;
        BringIntoViewRequester bringIntoViewRequester = this.f$13;
        TextFieldSelectionManager textFieldSelectionManager = this.f$14;
        boolean z = this.f$15;
        boolean z2 = this.f$16;
        WindowInfo windowInfo = this.f$17;
        CoroutineScope coroutineScope = this.f$18;
        Function1 function1 = this.f$19;
        OffsetMapping offsetMapping = this.f$20;
        Density density = this.f$21;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-814563849, iIntValue, -1, "androidx.compose.foundation.text.CoreTextField.<anonymous> (CoreTextField.kt:548)");
            }
            CoreTextFieldKt$$ExternalSyntheticLambda16 coreTextFieldKt$$ExternalSyntheticLambda16 = new CoreTextFieldKt$$ExternalSyntheticLambda16();
            coreTextFieldKt$$ExternalSyntheticLambda16.f$0 = legacyTextFieldState;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$1 = textStyle;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$2 = i;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$3 = i2;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$4 = textFieldScrollerPosition;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$5 = textFieldValue;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$6 = visualTransformation;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$7 = overscrollEffect;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$8 = modifier;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$9 = modifier2;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$10 = modifier3;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$11 = modifier4;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$12 = bringIntoViewRequester;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$13 = textFieldSelectionManager;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$14 = z;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$15 = z2;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$16 = windowInfo;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$17 = coroutineScope;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$18 = function1;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$19 = offsetMapping;
            coreTextFieldKt$$ExternalSyntheticLambda16.f$20 = density;
            VarHandle.storeStoreFence();
            function3.invoke(ComposableLambdaKt.rememberComposableLambda(-44346382, true, coreTextFieldKt$$ExternalSyntheticLambda16, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
