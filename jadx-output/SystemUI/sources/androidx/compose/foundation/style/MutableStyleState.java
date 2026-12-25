package androidx.compose.foundation.style;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.state.ToggleableState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableStyleState extends StyleState {
    private final InteractionSource interactionSource;
    private SnapshotStateMap customStates = SnapshotStateKt.mutableStateMapOf();
    private final MutableIntState predefinedState$delegate = SnapshotIntStateKt.mutableIntStateOf(16);

    public MutableStyleState(InteractionSource interactionSource) {
        this.interactionSource = interactionSource;
    }

    @Override // androidx.compose.foundation.style.StyleState
    public <T> T get(StyleStateKey styleStateKey) {
        return (T) styleStateKey.getValueFrom$foundation(this);
    }

    public final SnapshotStateMap getCustomStates$foundation() {
        return this.customStates;
    }

    public final <T> T getCustomValue$foundation(StyleStateKey styleStateKey) {
        T t = (T) this.customStates.get(styleStateKey);
        return t == null ? (T) styleStateKey.getDefaultValue$foundation() : t;
    }

    @Override // androidx.compose.foundation.style.StyleState
    public InteractionSource getInteractionSource$foundation() {
        return this.interactionSource;
    }

    public final int getPredefinedState$foundation() {
        return ((SnapshotMutableIntStateImpl) this.predefinedState$delegate).getIntValue();
    }

    @Override // androidx.compose.foundation.style.StyleState
    public ToggleableState getTriStateToggle() {
        return PredefinedToggleStateKey.INSTANCE.getValueFrom$foundation(this);
    }

    @Override // androidx.compose.foundation.style.StyleState
    public Object processInteractions$foundation(InteractionSource interactionSource, Continuation continuation) {
        InteractionSet interactionSet = new InteractionSet();
        InteractionSet interactionSet2 = new InteractionSet();
        InteractionSet interactionSet3 = new InteractionSet();
        setPressed(false);
        setHovered(false);
        setFocused(false);
        Flow interactions = ((MutableInteractionSourceImpl) interactionSource).getInteractions();
        MutableStyleState$processInteractions$2 mutableStyleState$processInteractions$2 = new MutableStyleState$processInteractions$2();
        mutableStyleState$processInteractions$2.$pressedInteractions = interactionSet;
        mutableStyleState$processInteractions$2.this$0 = this;
        mutableStyleState$processInteractions$2.$hoveredInteractions = interactionSet2;
        mutableStyleState$processInteractions$2.$focusedInteractions = interactionSet3;
        VarHandle.storeStoreFence();
        Object objCollect = interactions.collect(mutableStyleState$processInteractions$2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final <T> void remove(StyleStateKey styleStateKey) {
        if (styleStateKey instanceof PredefinedKey) {
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot remove an internal StyleStateKey");
        } else {
            this.customStates.remove(styleStateKey);
        }
    }

    public final <T> void set(StyleStateKey styleStateKey, T t) {
        styleStateKey.setValueTo$foundation(t, this);
    }

    public void setChecked(boolean z) {
        PredefinedToggleStateKey.INSTANCE.setValueTo$foundation(z ? ToggleableState.On : ToggleableState.Off, this);
    }

    public final void setCustomStates$foundation(SnapshotStateMap snapshotStateMap) {
        this.customStates = snapshotStateMap;
    }

    public final <T> void setCustomValue$foundation(StyleStateKey styleStateKey, T t) {
        this.customStates.put(styleStateKey, t);
    }

    public void setEnabled(boolean z) {
        setPredefinedState$foundation((z ? 16 : 0) | (getPredefinedState$foundation() & (-17)));
    }

    public void setFocused(boolean z) {
        setPredefinedState$foundation((z ? 4 : 0) | (getPredefinedState$foundation() & (-5)));
    }

    public void setHovered(boolean z) {
        setPredefinedState$foundation((z ? 2 : 0) | (getPredefinedState$foundation() & (-3)));
    }

    public final void setPredefinedState$foundation(int i) {
        ((SnapshotMutableIntStateImpl) this.predefinedState$delegate).setIntValue(i);
    }

    public void setPressed(boolean z) {
        setPredefinedState$foundation((z ? 1 : 0) | (getPredefinedState$foundation() & (-2)));
    }

    public void setSelected(boolean z) {
        setPredefinedState$foundation((z ? 8 : 0) | (getPredefinedState$foundation() & (-9)));
    }

    public void setTriStateToggle(ToggleableState toggleableState) {
        PredefinedToggleStateKey.INSTANCE.setValueTo$foundation(toggleableState, this);
    }
}
