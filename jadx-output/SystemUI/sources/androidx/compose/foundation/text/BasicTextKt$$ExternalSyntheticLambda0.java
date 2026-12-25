package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SelectionRegistrar f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        long jNextSelectableId;
        int i = this.$r8$classId;
        SelectionRegistrar selectionRegistrar = this.f$0;
        switch (i) {
            case 0:
                jNextSelectableId = ((SelectionRegistrarImpl) selectionRegistrar).nextSelectableId();
                break;
            default:
                jNextSelectableId = ((SelectionRegistrarImpl) selectionRegistrar).nextSelectableId();
                break;
        }
        return Long.valueOf(jNextSelectableId);
    }
}
