package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.text.input.TextFieldState;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeywordChoiceScreenKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ SelectionHandler f$0;
    public /* synthetic */ TextFieldState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SelectionHandler selectionHandler = this.f$0;
        String lowerCase = this.f$1.getText().toString().toLowerCase(Locale.ROOT);
        EditScreenKt$EditScreen$selectionHandler$1 editScreenKt$EditScreen$selectionHandler$1 = (EditScreenKt$EditScreen$selectionHandler$1) selectionHandler;
        if (!editScreenKt$EditScreen$selectionHandler$1.$currentSelection.contains(lowerCase)) {
            editScreenKt$EditScreen$selectionHandler$1.$currentSelection.add(lowerCase);
        }
        return Unit.INSTANCE;
    }
}
