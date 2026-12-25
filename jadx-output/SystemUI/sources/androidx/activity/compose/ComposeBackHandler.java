package androidx.activity.compose;

import androidx.activity.compose.internal.BackHandlerCompat;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComposeBackHandler extends BackHandlerCompat {
    private Function0 currentOnBackCompleted;

    public ComposeBackHandler(BackHandlerInfo backHandlerInfo) {
        super(backHandlerInfo);
        this.currentOnBackCompleted = new ComposeBackHandler$$ExternalSyntheticLambda0();
    }

    public final Function0 getCurrentOnBackCompleted() {
        return this.currentOnBackCompleted;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public final void onBackCompleted() {
        this.currentOnBackCompleted.invoke();
    }

    public final void setCurrentOnBackCompleted(Function0 function0) {
        this.currentOnBackCompleted = function0;
    }
}
