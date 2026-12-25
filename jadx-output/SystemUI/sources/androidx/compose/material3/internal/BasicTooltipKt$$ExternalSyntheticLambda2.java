package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TooltipState f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        TooltipState tooltipState = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        MutableState mutableState = this.f$3;
        if (function0 != null) {
            function0.invoke();
        } else if (tooltipState.isVisible()) {
            BuildersKt.launch$default(coroutineScope, null, null, new BasicTooltipKt$TooltipPopup$1$1$1(tooltipState, null), 3);
            mutableState.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
