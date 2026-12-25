package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.text.AnnotatedString;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoreTextFieldSemanticsModifierNode f$0;

    public /* synthetic */ CoreTextFieldSemanticsModifierNode$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        CoreTextFieldSemanticsModifierNode coreTextFieldSemanticsModifierNode = this.f$0;
        switch (i) {
            case 0:
                CoreTextFieldSemanticsModifierNode.$r8$lambda$3gv9SuBqeUuRO5d0AvnBfXBKj5M(coreTextFieldSemanticsModifierNode, (FillableData) obj);
                return Boolean.TRUE;
            case 1:
                return Boolean.valueOf(CoreTextFieldSemanticsModifierNode.$r8$lambda$vbrPtQOCpP_4RNBlmKZxSlbPaRA(coreTextFieldSemanticsModifierNode, (List) obj));
            default:
                CoreTextFieldSemanticsModifierNode.handleTextUpdateFromSemantics(coreTextFieldSemanticsModifierNode.state, ((AnnotatedString) obj).getText(), coreTextFieldSemanticsModifierNode.readOnly, coreTextFieldSemanticsModifierNode.enabled);
                return Boolean.TRUE;
        }
    }
}
