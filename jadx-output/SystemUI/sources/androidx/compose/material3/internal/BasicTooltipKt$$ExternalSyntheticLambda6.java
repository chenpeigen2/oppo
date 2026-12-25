package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ TooltipState f$2;

    public /* synthetic */ BasicTooltipKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.f$0, null, null, new BasicTooltipKt$keyboardBehavior$1$1((FocusState) obj, (MutableState) this.f$1, this.f$2, null), 3);
                break;
            default:
                String str = (String) this.f$1;
                CoroutineScope coroutineScope = this.f$0;
                TooltipState tooltipState = this.f$2;
                BasicTooltipKt$$ExternalSyntheticLambda9 basicTooltipKt$$ExternalSyntheticLambda9 = new BasicTooltipKt$$ExternalSyntheticLambda9();
                basicTooltipKt$$ExternalSyntheticLambda9.f$0 = coroutineScope;
                basicTooltipKt$$ExternalSyntheticLambda9.f$1 = tooltipState;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.onLongClick((SemanticsPropertyReceiver) obj, str, basicTooltipKt$$ExternalSyntheticLambda9);
                break;
        }
        return Unit.INSTANCE;
    }
}
