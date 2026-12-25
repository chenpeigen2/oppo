package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda30 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TypographyKeyTokens f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ State f$2;

    public /* synthetic */ ListItemKt$$ExternalSyntheticLambda30(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = false;
                TypographyKeyTokens typographyKeyTokens = this.f$0;
                Function2 function2 = this.f$1;
                State state = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if ((iIntValue & 3) != 2) {
                    z = true;
                }
                if (composer.shouldExecute(z, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1884904385, iIntValue, -1, "androidx.compose.material3.InteractiveListItem.<anonymous>.<anonymous> (ListItem.kt:1460)");
                    }
                    ListItemKt.m1450OverlineDecorator3JVO9M(((Color) state.getValue()).value, typographyKeyTokens, function2, composer, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                boolean z2 = false;
                TypographyKeyTokens typographyKeyTokens2 = this.f$0;
                Function2 function22 = this.f$1;
                State state2 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if ((iIntValue2 & 3) != 2) {
                    z2 = true;
                }
                if (composer2.shouldExecute(z2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1634967360, iIntValue2, -1, "androidx.compose.material3.InteractiveListItem.<anonymous>.<anonymous> (ListItem.kt:1467)");
                    }
                    ListItemKt.m1452SupportingDecorator3JVO9M(((Color) state2.getValue()).value, typographyKeyTokens2, function22, composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                TypographyKeyTokens typographyKeyTokens3 = this.f$0;
                Function2 function23 = this.f$1;
                State state3 = this.f$2;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(859871809, iIntValue3, -1, "androidx.compose.material3.InteractiveListItem.<anonymous>.<anonymous> (ListItem.kt:1474)");
                    }
                    ListItemKt.m1447ContentDecorator3JVO9M(((Color) state3.getValue()).value, typographyKeyTokens3, function23, composer3, 48);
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
