package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.Interaction;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IndicatorLineNode$trackFocusState$2 implements FlowCollector {
    public /* synthetic */ List $focusInteractions;
    public /* synthetic */ IndicatorLineNode this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Interaction interaction = (Interaction) obj;
        if (interaction instanceof FocusInteraction$Focus) {
            this.$focusInteractions.add(interaction);
        } else if (interaction instanceof FocusInteraction$Unfocus) {
            this.$focusInteractions.remove(((FocusInteraction$Unfocus) interaction).getFocus());
        }
        boolean z = !this.$focusInteractions.isEmpty();
        IndicatorLineNode indicatorLineNode = this.this$0;
        if (z != indicatorLineNode.focused) {
            indicatorLineNode.focused = z;
            indicatorLineNode.invalidateIndicator();
        }
        return Unit.INSTANCE;
    }
}
