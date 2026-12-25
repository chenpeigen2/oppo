package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultTextContextMenuDropdownProvider_androidKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ TextContextMenuSession f$0;
    public /* synthetic */ TextContextMenuDataProvider f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextContextMenuSession textContextMenuSession = this.f$0;
        TextContextMenuDataProvider textContextMenuDataProvider = this.f$1;
        Function0 function0 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        DefaultTextContextMenuDropdownProvider_androidKt.OpenContextMenu(textContextMenuSession, textContextMenuDataProvider, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
