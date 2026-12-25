package androidx.compose.foundation.style;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.state.ToggleableState;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StyleState {
    public abstract <T> T get(StyleStateKey styleStateKey);

    public abstract InteractionSource getInteractionSource$foundation();

    public abstract ToggleableState getTriStateToggle();

    public abstract Object processInteractions$foundation(InteractionSource interactionSource, Continuation continuation);
}
