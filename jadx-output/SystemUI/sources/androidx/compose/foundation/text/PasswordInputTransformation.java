package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextRange;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PasswordInputTransformation implements InputTransformation {
    private final MutableIntState revealCodepointIndex$delegate = SnapshotIntStateKt.mutableIntStateOf(-1);
    private final Function0 scheduleHide;

    public PasswordInputTransformation(Function0 function0) {
        this.scheduleHide = function0;
    }

    private final void setRevealCodepointIndex(int i) {
        ((SnapshotMutableIntStateImpl) this.revealCodepointIndex$delegate).setIntValue(i);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public /* bridge */ /* synthetic */ void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        super.applySemantics(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public /* bridge */ /* synthetic */ KeyboardOptions getKeyboardOptions() {
        return super.getKeyboardOptions();
    }

    public final int getRevealCodepointIndex$foundation() {
        return ((SnapshotMutableIntStateImpl) this.revealCodepointIndex$delegate).getIntValue();
    }

    public final Function0 getScheduleHide() {
        return this.scheduleHide;
    }

    public final void hide() {
        setRevealCodepointIndex(-1);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(TextFieldBuffer textFieldBuffer) {
        if (textFieldBuffer.getChanges().getChangeCount() != 1 || TextRange.m4216getLengthimpl(((ChangeTracker) textFieldBuffer.getChanges()).m827getRangejx7JFs(0)) != 1 || !TextRange.m4215getCollapsedimpl(textFieldBuffer.m807getSelectiond9O1mEE())) {
            setRevealCodepointIndex(-1);
            return;
        }
        int iM4218getMinimpl = TextRange.m4218getMinimpl(((ChangeTracker) textFieldBuffer.getChanges()).m827getRangejx7JFs(0));
        if (getRevealCodepointIndex$foundation() != iM4218getMinimpl) {
            this.scheduleHide.invoke();
            setRevealCodepointIndex(iM4218getMinimpl);
        }
    }
}
