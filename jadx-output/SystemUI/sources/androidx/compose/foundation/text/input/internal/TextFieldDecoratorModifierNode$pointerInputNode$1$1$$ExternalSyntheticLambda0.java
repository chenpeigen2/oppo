package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDecoratorModifierNode$pointerInputNode$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextFieldSelectionState f$0;
    public /* synthetic */ TextFieldDecoratorModifierNode f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextFieldSelectionState textFieldSelectionState = this.f$0;
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.f$1;
        if (!textFieldSelectionState.isFocused) {
            textFieldDecoratorModifierNode.requestFocus();
        }
        return Unit.INSTANCE;
    }
}
