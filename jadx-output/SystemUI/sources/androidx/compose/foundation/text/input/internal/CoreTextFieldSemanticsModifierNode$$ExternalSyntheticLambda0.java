package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.CoreTextFieldKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoreTextFieldSemanticsModifierNode f$0;

    public /* synthetic */ CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = this.f$0;
        switch (i) {
            case 0:
                DelegatableNodeKt.requestAutofill(coreTextFieldSemanticsModifierNode);
                break;
            case 1:
                coreTextFieldSemanticsModifierNode.manager.enterSelectionMode$foundation(true);
                break;
            case 2:
                coreTextFieldSemanticsModifierNode.manager.copy$foundation(true);
                break;
            case 3:
                coreTextFieldSemanticsModifierNode.manager.cut$foundation();
                break;
            case 4:
                DelegatableNodeKt.requestAutofill(coreTextFieldSemanticsModifierNode);
                break;
            case 5:
                coreTextFieldSemanticsModifierNode.manager.paste$foundation();
                break;
            case 6:
                coreTextFieldSemanticsModifierNode.state.getOnImeActionPerformed().invoke(ImeAction.m4302boximpl(coreTextFieldSemanticsModifierNode.imeOptions.m4324getImeActioneUduSuo()));
                break;
            default:
                CoreTextFieldKt.requestFocusAndShowKeyboardIfNeeded(coreTextFieldSemanticsModifierNode.state, coreTextFieldSemanticsModifierNode.focusRequester, !coreTextFieldSemanticsModifierNode.readOnly);
                break;
        }
        return Boolean.TRUE;
    }
}
