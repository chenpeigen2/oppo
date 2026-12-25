package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda28 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PaddingValues f$0;
    public /* synthetic */ LayoutDirection f$1;
    public /* synthetic */ TypographyKeyTokens f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ State f$4;

    public /* synthetic */ ListItemKt$$ExternalSyntheticLambda28(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                PaddingValues paddingValues = this.f$0;
                LayoutDirection layoutDirection = this.f$1;
                TypographyKeyTokens typographyKeyTokens = this.f$2;
                Function2 function2 = this.f$3;
                State state = this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-334713283, iIntValue, -1, "androidx.compose.material3.InteractiveListItem.<anonymous>.<anonymous> (ListItem.kt:1444)");
                    }
                    ListItemKt.m1448LeadingDecorator8s8adOk(PaddingKt.calculateStartPadding(paddingValues, layoutDirection), ((Color) state.getValue()).value, typographyKeyTokens, function2, composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                PaddingValues paddingValues2 = this.f$0;
                LayoutDirection layoutDirection2 = this.f$1;
                TypographyKeyTokens typographyKeyTokens2 = this.f$2;
                Function2 function22 = this.f$3;
                State state2 = this.f$4;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1109808834, iIntValue2, -1, "androidx.compose.material3.InteractiveListItem.<anonymous>.<anonymous> (ListItem.kt:1452)");
                    }
                    ListItemKt.m1453TrailingDecorator8s8adOk(PaddingKt.calculateEndPadding(paddingValues2, layoutDirection2), ((Color) state2.getValue()).value, typographyKeyTokens2, function22, composer2, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
