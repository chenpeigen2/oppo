package androidx.compose.foundation.interaction;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MutableInteractionSource extends InteractionSource {
    Object emit(Interaction interaction, Continuation continuation);

    @Override // androidx.compose.foundation.interaction.InteractionSource
    /* synthetic */ Flow getInteractions();

    boolean tryEmit(Interaction interaction);
}
