package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CommonContextMenuAreaKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ CommonContextMenuAreaKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) this.f$0;
                Function2 function2 = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                CommonContextMenuAreaKt.CommonContextMenuArea(textFieldSelectionManager, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                SelectionManager selectionManager = (SelectionManager) this.f$0;
                Function2 function22 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                CommonContextMenuAreaKt.CommonContextMenuArea(selectionManager, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
