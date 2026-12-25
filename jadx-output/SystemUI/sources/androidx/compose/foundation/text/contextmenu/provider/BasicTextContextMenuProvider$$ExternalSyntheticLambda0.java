package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextContextMenuProvider$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BasicTextContextMenuProvider f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BasicTextContextMenuProvider basicTextContextMenuProvider = this.f$0;
                Function0 function0 = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                basicTextContextMenuProvider.ContextMenu(function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                BasicTextContextMenuProvider basicTextContextMenuProvider2 = this.f$0;
                Function0 function02 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                basicTextContextMenuProvider2.ContextMenu(function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
