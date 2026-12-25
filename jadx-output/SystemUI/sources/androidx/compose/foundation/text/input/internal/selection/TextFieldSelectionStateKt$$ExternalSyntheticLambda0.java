package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.TextLayoutStateKt;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionStateKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TextFieldSelectionState f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        TextFieldSelectionState textFieldSelectionState = this.f$1;
        Function0 function02 = this.f$2;
        Offset offset = (Offset) obj;
        function0.invoke();
        if (textFieldSelectionState.getEnabled() && textFieldSelectionState.isFocused) {
            if (!textFieldSelectionState.getReadOnly()) {
                function02.invoke();
                if (textFieldSelectionState.getTextFieldState$foundation().getVisualText().length() > 0) {
                    textFieldSelectionState.setShowCursorHandle(true);
                }
            }
            textFieldSelectionState.updateTextToolbarState(TextToolbarState.None);
            textFieldSelectionState.m911placeCursorAtNearestOffsetk4lQ0M(TextLayoutStateKt.m878fromDecorationToTextLayoutUv8p0NA(textFieldSelectionState.getTextLayoutState$foundation(), textFieldSelectionState.getTextLayoutState$foundation().m871coercedInVisibleBoundsOfInputTextMKHz9U$foundation(offset.packedValue)));
        }
        return Unit.INSTANCE;
    }
}
