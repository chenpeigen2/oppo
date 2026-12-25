package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrimKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Modifier modifier = this.f$1;
        Function0 function0 = this.f$2;
        Function0 function02 = this.f$3;
        long j = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        ScrimKt.m1560ScrimyrwZFoE(str, modifier, function0, function02, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
