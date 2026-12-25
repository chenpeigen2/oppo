package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$lambda$0$1$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ MutableInteractionSource $interactionSource$inlined;
    public /* synthetic */ MutableState $pressedInteraction$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        MutableState mutableState = this.$pressedInteraction$inlined;
        PressInteraction.Press press = (PressInteraction.Press) mutableState.getValue();
        if (press != null) {
            PressInteraction.Cancel cancel = new PressInteraction.Cancel(press);
            MutableInteractionSource mutableInteractionSource = this.$interactionSource$inlined;
            if (mutableInteractionSource != null) {
                ((MutableInteractionSourceImpl) mutableInteractionSource).tryEmit(cancel);
            }
            mutableState.setValue(null);
        }
    }
}
