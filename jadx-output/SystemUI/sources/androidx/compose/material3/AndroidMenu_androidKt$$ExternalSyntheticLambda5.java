package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ MutableTransitionState f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        MutableTransitionState mutableTransitionState = this.f$1;
        MutableState mutableState = this.f$2;
        Function3 function3 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        AndroidMenu_androidKt.DropdownMenuPopupContent(modifier, mutableTransitionState, mutableState, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
