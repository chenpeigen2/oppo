package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldDecoratorModifierNode f$0;

    public /* synthetic */ TextFieldDecoratorModifierNode$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.f$0;
        switch (i) {
            case 0:
                BuildersKt.launch$default(textFieldDecoratorModifierNode.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode$applySemantics$12$1(textFieldDecoratorModifierNode, null), 3);
                break;
            case 1:
                BuildersKt.launch$default(textFieldDecoratorModifierNode.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode$applySemantics$11$1(textFieldDecoratorModifierNode, null), 3);
                break;
            case 2:
                BuildersKt.launch$default(textFieldDecoratorModifierNode.getCoroutineScope(), null, null, new TextFieldDecoratorModifierNode$applySemantics$10$1(textFieldDecoratorModifierNode, null), 3);
                break;
            case 3:
                break;
            case 4:
                DelegatableNodeKt.requestAutofill(textFieldDecoratorModifierNode);
                break;
            case 5:
                DelegatableNodeKt.requestAutofill(textFieldDecoratorModifierNode);
                break;
            case 6:
                break;
            case 7:
                if (ReceiveContentConfigurationKt.getReceiveContentConfiguration(textFieldDecoratorModifierNode) == null) {
                    break;
                } else {
                    break;
                }
            case 8:
                break;
            case 9:
                break;
            case 10:
                if (!textFieldDecoratorModifierNode.isFocused$1()) {
                    textFieldDecoratorModifierNode.requestFocus();
                } else if (!textFieldDecoratorModifierNode.readOnly) {
                    ((DelegatingSoftwareKeyboardController) textFieldDecoratorModifierNode.requireKeyboardController()).show();
                }
                break;
            case 11:
                TextFieldDecoratorModifierNode.$r8$lambda$Qwr7kgwdUXuPDoTK5wMzev8fa8Y(textFieldDecoratorModifierNode);
                break;
            case 12:
                if (textFieldDecoratorModifierNode.inputSessionJob != null) {
                    ((DelegatingSoftwareKeyboardController) textFieldDecoratorModifierNode.requireKeyboardController()).show();
                } else {
                    textFieldDecoratorModifierNode.startInputSession(true);
                }
                break;
            default:
                textFieldDecoratorModifierNode.getTextFieldSelectionState().updateTextToolbarState(TextToolbarState.Selection);
                break;
        }
        return Unit.INSTANCE;
    }
}
