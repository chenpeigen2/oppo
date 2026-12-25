package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ TooltipState f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        TooltipState tooltipState = this.f$1;
        MutableState mutableState = this.f$2;
        boolean z2 = this.f$3;
        Modifier modifier = this.f$4;
        Function2 function2 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        BasicTooltipKt.WrappedAnchor(z, tooltipState, mutableState, z2, modifier, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
