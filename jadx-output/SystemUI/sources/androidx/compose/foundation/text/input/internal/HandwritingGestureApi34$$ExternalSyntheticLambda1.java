package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HandwritingGestureApi34$$ExternalSyntheticLambda1 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HandwritingGestureApi34$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) obj;
                TextFieldState textFieldState = transformedTextFieldState.textFieldState;
                InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
                TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
                textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
                TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
                mainBuffer$foundation.clearHighlight$foundation();
                transformedTextFieldState.updateWedgeAffinity(mainBuffer$foundation);
                TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, true, textFieldEditUndoBehavior);
                textFieldState.setUserCommit(true);
                break;
            default:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) obj;
                if (textFieldSelectionManager != null) {
                    textFieldSelectionManager.clearPreviewHighlight$foundation();
                    break;
                }
                break;
        }
    }
}
