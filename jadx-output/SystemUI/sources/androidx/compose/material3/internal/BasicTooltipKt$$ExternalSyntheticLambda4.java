package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ PopupPositionProvider f$0;
    public /* synthetic */ TooltipState f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PopupPositionProvider popupPositionProvider = this.f$0;
        TooltipState tooltipState = this.f$1;
        Function0 function0 = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        boolean z = this.f$4;
        MutableState mutableState = this.f$5;
        Function2 function2 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        BasicTooltipKt.TooltipPopup(popupPositionProvider, tooltipState, function0, coroutineScope, z, mutableState, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
