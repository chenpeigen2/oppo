package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AbstractClickableNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MutableInteractionSource f$0;
    public /* synthetic */ PressInteraction.Cancel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((MutableInteractionSourceImpl) this.f$0).tryEmit(this.f$1);
        return Unit.INSTANCE;
    }
}
