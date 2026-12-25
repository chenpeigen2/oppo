package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComposableSingletons$CoreTextFieldKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2 = (Function2) obj;
        Composer composer = (Composer) obj2;
        Integer num = (Integer) obj3;
        switch (this.$r8$classId) {
            case 0:
                int iIntValue = num.intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changedInstance(function2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(559628295, iIntValue, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda$559628295.<anonymous> (CoreTextField.kt:206)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, iIntValue & 14)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer.changedInstance(function2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(759698998, iIntValue2, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$759698998.<anonymous> (BasicTextField.kt:775)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, iIntValue2 & 14)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 2:
                int iIntValue3 = num.intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer.changedInstance(function2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(486633673, iIntValue3, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$486633673.<anonymous> (BasicTextField.kt:932)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, iIntValue3 & 14)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 3:
                int iIntValue4 = num.intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= composer.changedInstance(function2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue4 & 19) != 18, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(444370233, iIntValue4, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$444370233.<anonymous> (BasicTextField.kt:976)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, iIntValue4 & 14)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                int iIntValue5 = num.intValue();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= composer.changedInstance(function2) ? 4 : 2;
                }
                if (composer.shouldExecute((iIntValue5 & 19) != 18, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-665310900, iIntValue5, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda$-665310900.<anonymous> (BasicTextField.kt:1016)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, iIntValue5 & 14)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
