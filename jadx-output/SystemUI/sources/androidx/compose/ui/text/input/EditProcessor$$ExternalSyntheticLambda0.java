package androidx.compose.ui.text.input;

import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EditProcessor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EditCommand f$0;
    public /* synthetic */ EditProcessor f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strConcat;
        EditCommand editCommand = (EditCommand) obj;
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(this.f$0 == editCommand ? " > " : "   ");
        if (editCommand instanceof CommitTextCommand) {
            StringBuilder sb = new StringBuilder("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand;
            sb.append(commitTextCommand.getText().length());
            sb.append(", newCursorPosition=");
            sb.append(commitTextCommand.getNewCursorPosition());
            sb.append(')');
            strConcat = sb.toString();
        } else if (editCommand instanceof SetComposingTextCommand) {
            StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand;
            sb2.append(setComposingTextCommand.getText().length());
            sb2.append(", newCursorPosition=");
            sb2.append(setComposingTextCommand.getNewCursorPosition());
            sb2.append(')');
            strConcat = sb2.toString();
        } else if (editCommand instanceof SetComposingRegionCommand) {
            strConcat = ((SetComposingRegionCommand) editCommand).toString();
        } else if (editCommand instanceof DeleteSurroundingTextCommand) {
            strConcat = ((DeleteSurroundingTextCommand) editCommand).toString();
        } else if (editCommand instanceof DeleteSurroundingTextInCodePointsCommand) {
            strConcat = ((DeleteSurroundingTextInCodePointsCommand) editCommand).toString();
        } else if (editCommand instanceof SetSelectionCommand) {
            strConcat = ((SetSelectionCommand) editCommand).toString();
        } else if (editCommand instanceof FinishComposingTextCommand) {
            strConcat = ((FinishComposingTextCommand) editCommand).toString();
        } else if (editCommand instanceof DeleteAllCommand) {
            strConcat = ((DeleteAllCommand) editCommand).toString();
        } else {
            String simpleName = Reflection.getOrCreateKotlinClass(editCommand.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "{anonymous EditCommand}";
            }
            strConcat = "Unknown EditCommand: ".concat(simpleName);
        }
        sbM.append(strConcat);
        return sbM.toString();
    }
}
