package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContextMenuScope$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ContextMenuScope f$0;
    public /* synthetic */ ContextMenuColors f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContextMenuScope contextMenuScope = this.f$0;
        ContextMenuColors contextMenuColors = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        contextMenuScope.Content$foundation(contextMenuColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
