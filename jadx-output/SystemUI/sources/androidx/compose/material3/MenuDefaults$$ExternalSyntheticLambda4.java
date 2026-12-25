package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuDefaults$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ MenuDefaults f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MenuDefaults menuDefaults = this.f$0;
        Function2 function2 = this.f$1;
        Function2 function22 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        menuDefaults.LabelWithSupportingText(function2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
