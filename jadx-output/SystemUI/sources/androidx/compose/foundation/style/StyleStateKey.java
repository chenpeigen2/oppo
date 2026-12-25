package androidx.compose.foundation.style;

import androidx.compose.foundation.interaction.Interaction;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StyleStateKey {
    public final Object defaultValue;
    public static final Companion Companion = new Companion();
    private static final StyleStateKey Pressed = new BooleanPredefinedKey(1, false);
    private static final StyleStateKey Hovered = new BooleanPredefinedKey(2, false);
    private static final StyleStateKey Focused = new BooleanPredefinedKey(4, false);
    private static final StyleStateKey Selected = new BooleanPredefinedKey(8, false);
    private static final StyleStateKey Enabled = new BooleanPredefinedKey(16, true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StyleStateKey getEnabled() {
            return StyleStateKey.Enabled;
        }

        public final StyleStateKey getFocused() {
            return StyleStateKey.Focused;
        }

        public final StyleStateKey getHovered() {
            return StyleStateKey.Hovered;
        }

        public final StyleStateKey getPressed() {
            return StyleStateKey.Pressed;
        }

        public final StyleStateKey getSelected() {
            return StyleStateKey.Selected;
        }

        public final StyleStateKey getToggle() {
            return PredefinedToggleStateKey.INSTANCE;
        }
    }

    public StyleStateKey(Object obj) {
        this.defaultValue = obj;
    }

    public final Object getDefaultValue$foundation() {
        return this.defaultValue;
    }

    public Object getValueFrom$foundation(MutableStyleState mutableStyleState) {
        return mutableStyleState.getCustomValue$foundation(this);
    }

    public Object processInteraction(Interaction interaction, MutableStyleState mutableStyleState, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final Object processInteractionAccess$foundation(Interaction interaction, MutableStyleState mutableStyleState, Continuation continuation) {
        Object objProcessInteraction = processInteraction(interaction, mutableStyleState, continuation);
        return objProcessInteraction == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessInteraction : Unit.INSTANCE;
    }

    public void setValueTo$foundation(Object obj, MutableStyleState mutableStyleState) {
        mutableStyleState.setCustomValue$foundation(this, obj);
    }
}
