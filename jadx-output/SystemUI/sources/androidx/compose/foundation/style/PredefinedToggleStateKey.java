package androidx.compose.foundation.style;

import androidx.compose.ui.state.ToggleableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PredefinedToggleStateKey extends StyleStateKey implements PredefinedKey {
    public static final PredefinedToggleStateKey INSTANCE = new PredefinedToggleStateKey(ToggleableState.Off);

    @Override // androidx.compose.foundation.style.StyleStateKey
    public ToggleableState getValueFrom$foundation(MutableStyleState mutableStyleState) {
        int predefinedState$foundation = mutableStyleState.getPredefinedState$foundation() & 96;
        return predefinedState$foundation != 0 ? predefinedState$foundation != 32 ? ToggleableState.Indeterminate : ToggleableState.On : ToggleableState.Off;
    }

    @Override // androidx.compose.foundation.style.StyleStateKey
    public void setValueTo$foundation(ToggleableState toggleableState, MutableStyleState mutableStyleState) {
        int predefinedState$foundation = mutableStyleState.getPredefinedState$foundation() & (-97);
        int iOrdinal = toggleableState.ordinal();
        mutableStyleState.setPredefinedState$foundation(predefinedState$foundation | (iOrdinal != 0 ? iOrdinal != 1 ? 64 : 0 : 32));
    }
}
