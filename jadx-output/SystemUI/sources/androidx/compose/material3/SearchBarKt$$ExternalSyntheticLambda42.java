package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda42 implements Function2 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ MutableFloatState f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ MutableState f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ WindowInsets f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Animatable animatable = this.f$0;
        MutableFloatState mutableFloatState = this.f$1;
        MutableState mutableState = this.f$2;
        MutableState mutableState2 = this.f$3;
        Modifier modifier = this.f$4;
        WindowInsets windowInsets = this.f$5;
        Function2 function2 = this.f$6;
        Function2 function22 = this.f$7;
        Function2 function23 = this.f$8;
        int i = this.f$9;
        ((Integer) obj2).intValue();
        SearchBarKt.SearchBarLayout(animatable, mutableFloatState, mutableState, mutableState2, modifier, windowInsets, function2, function22, function23, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
