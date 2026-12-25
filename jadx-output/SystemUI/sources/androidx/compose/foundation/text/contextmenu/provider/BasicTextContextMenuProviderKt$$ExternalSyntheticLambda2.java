package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextContextMenuProviderKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ProvidableCompositionLocal f$0;
    public /* synthetic */ Function5 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ProvidableCompositionLocal providableCompositionLocal = this.f$0;
        Function5 function5 = this.f$1;
        Function2 function2 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(providableCompositionLocal, function5, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
