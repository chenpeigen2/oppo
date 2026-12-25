package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContextMenuUiKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ PopupPositionProvider f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PopupPositionProvider popupPositionProvider = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        Function1 function1 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        ContextMenuUiKt.ContextMenuPopup(popupPositionProvider, function0, modifier, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
