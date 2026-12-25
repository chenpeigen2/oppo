package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContextMenuUiKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContextMenuColors f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    public /* synthetic */ ContextMenuUiKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ContextMenuColors contextMenuColors = this.f$0;
                Modifier modifier = this.f$1;
                Function3 function3 = (Function3) this.f$2;
                int i = this.f$3;
                int i2 = this.f$4;
                ((Integer) obj2).intValue();
                ContextMenuUiKt.ContextMenuColumn(contextMenuColors, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Modifier modifier2 = this.f$1;
                ContextMenuColors contextMenuColors2 = this.f$0;
                Function1 function1 = (Function1) this.f$2;
                int i3 = this.f$3;
                int i4 = this.f$4;
                ((Integer) obj2).intValue();
                ContextMenuUiKt.ContextMenuColumnBuilder(modifier2, contextMenuColors2, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
